package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AppDatabase
import com.example.data.Question
import com.example.data.QuestionBank
import com.example.data.StudentResult
import com.example.data.StudentResultRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ExamViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: StudentResultRepository

    init {
        val database = AppDatabase.getDatabase(application)
        repository = StudentResultRepository(database.studentResultDao())
    }

    // Faculty results observed reactively
    val studentResults: StateFlow<List<StudentResult>> = repository.allResults
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Form registration state
    val regName = MutableStateFlow("")
    val regPhone = MutableStateFlow("")

    // Dialog states
    val showTermsDialog = MutableStateFlow(false)
    val showThankYouDialog = MutableStateFlow(false)

    // Faculty secure space authentication
    private val _isFacultyAuthorized = MutableStateFlow(false)
    val isFacultyAuthorized: StateFlow<Boolean> = _isFacultyAuthorized.asStateFlow()

    private val _facultyPasswordError = MutableStateFlow<String?>(null)
    val facultyPasswordError: StateFlow<String?> = _facultyPasswordError.asStateFlow()

    // Active exam states
    private val _isExamRunning = MutableStateFlow(false)
    val isExamRunning: StateFlow<Boolean> = _isExamRunning.asStateFlow()

    private val _activeQuestions = MutableStateFlow<List<Question>>(emptyList())
    val activeQuestions: StateFlow<List<Question>> = _activeQuestions.asStateFlow()

    // Key: QuestionId, Value: Selected Option Index
    private val _selectedAnswers = MutableStateFlow<Map<String, Int>>(emptyMap())
    val selectedAnswers: StateFlow<Map<String, Int>> = _selectedAnswers.asStateFlow()

    private val _currentQuestionIndex = MutableStateFlow(0)
    val currentQuestionIndex: StateFlow<Int> = _currentQuestionIndex.asStateFlow()

    // Timer (40 minutes = 2400 seconds)
    private val _timeLeftSeconds = MutableStateFlow(2400)
    val timeLeftSeconds: StateFlow<Int> = _timeLeftSeconds.asStateFlow()

    private var timerJob: Job? = null

    fun updateRegName(name: String) {
        regName.value = name
    }

    fun updateRegPhone(phone: String) {
        // Simple numeric/clearing filter for standard phone field inputs
        regPhone.value = phone.filter { it.isDigit() }
    }

    // Faculty credentials verification
    fun authenticateFaculty(username: String, password: String): Boolean {
        val validUsernames = listOf("admin", "faculty", "seu")
        val validPasswords = listOf("admin", "seu2026")
        
        return if (username.lowercase().trim() in validUsernames && password in validPasswords) {
            _isFacultyAuthorized.value = true
            _facultyPasswordError.value = null
            true
        } else {
            _facultyPasswordError.value = "Incorrect username or passcode. Please try again."
            false
        }
    }

    fun logoutFaculty() {
        _isFacultyAuthorized.value = false
        _facultyPasswordError.value = null
    }

    // Exam launch handlers
    fun triggerRegistrationSubmit() {
        showTermsDialog.value = true
    }

    fun startExam() {
        showTermsDialog.value = false
        // Generate absolutely unique set representing 30 random SAT style items (no repetitions!)
        _activeQuestions.value = QuestionBank.generateTestPaper()
        _selectedAnswers.value = emptyMap()
        _currentQuestionIndex.value = 0
        _timeLeftSeconds.value = 2400 // Reset timer to 40 minutes (2400s)
        _isExamRunning.value = true

        startTimer()
    }

    private fun startTimer() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (_timeLeftSeconds.value > 0) {
                delay(1000)
                _timeLeftSeconds.value -= 1
            }
            // Auto submit when time runs out!
            submitExam()
        }
    }

    fun selectAnswer(questionId: String, optionIndex: Int) {
        val currentAnswers = _selectedAnswers.value.toMutableMap()
        currentAnswers[questionId] = optionIndex
        _selectedAnswers.value = currentAnswers
    }

    fun goToNextQuestion() {
        if (_currentQuestionIndex.value < _activeQuestions.value.size - 1) {
            _currentQuestionIndex.value += 1
        }
    }

    fun goToPreviousQuestion() {
        if (_currentQuestionIndex.value > 0) {
            _currentQuestionIndex.value -= 1
        }
    }

    fun jumpToQuestion(index: Int) {
        if (index in _activeQuestions.value.indices) {
            _currentQuestionIndex.value = index
        }
    }

    fun submitExam() {
        timerJob?.cancel()
        val questions = _activeQuestions.value
        val answers = _selectedAnswers.value

        var correctMath = 0
        var correctEng = 0

        questions.forEach { question ->
            val selectedOption = answers[question.id]
            if (selectedOption != null && selectedOption == question.correctIndex) {
                if (question.category == "Math") {
                    correctMath++
                } else {
                    correctEng++
                }
            }
        }

        val totalScore = correctMath + correctEng

        // Record the student details with scores in Database
        viewModelScope.launch {
            repository.insertResult(
                StudentResult(
                    studentName = regName.value.trim(),
                    studentPhone = regPhone.value.trim(),
                    score = totalScore,
                    mathScore = correctMath,
                    englishScore = correctEng
                )
            )

            // Reset student info inputs and running flags
            regName.value = ""
            regPhone.value = ""
            _isExamRunning.value = false
            showThankYouDialog.value = true
        }
    }

    fun resetThankYouState() {
        showThankYouDialog.value = false
    }

    fun clearAllResults() {
        viewModelScope.launch {
            repository.deleteAllResults()
        }
    }

    fun deleteResult(id: Int) {
        viewModelScope.launch {
            repository.deleteResultById(id)
        }
    }

    override fun onCleared() {
        super.onCleared()
        timerJob?.cancel()
    }
}
