package com.example.data

import kotlinx.coroutines.flow.Flow

class StudentResultRepository(private val dao: StudentResultDao) {
    val allResults: Flow<List<StudentResult>> = dao.getAllResults()

    suspend fun insertResult(result: StudentResult) {
        dao.insertResult(result)
    }

    suspend fun deleteResultById(id: Int) {
        dao.deleteResultById(id)
    }

    suspend fun deleteAllResults() {
        dao.deleteAllResults()
    }
}
