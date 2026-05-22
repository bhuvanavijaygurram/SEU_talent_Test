package com.example.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface StudentResultDao {
    @Query("SELECT * FROM student_results ORDER BY timestamp DESC")
    fun getAllResults(): Flow<List<StudentResult>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertResult(result: StudentResult)

    @Query("DELETE FROM student_results")
    suspend fun deleteAllResults()

    @Query("DELETE FROM student_results WHERE id = :id")
    suspend fun deleteResultById(id: Int)
}
