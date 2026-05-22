package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "student_results")
data class StudentResult(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val studentName: String,
    val studentPhone: String,
    val score: Int,
    val mathScore: Int,
    val englishScore: Int,
    val timestamp: Long = System.currentTimeMillis()
)
