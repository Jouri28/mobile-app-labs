package com.example.studyplanner

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface StudyTaskDao {
    @Query("SELECT * FROM study_tasks ORDER BY id")
    fun observeTasks(): Flow<List<StudyTask>>

    @Insert
    suspend fun insert(task: StudyTask)

    @Query("UPDATE study_tasks SET isDone = :done WHERE id = :id")
    suspend fun setDone(id: Long, done: Boolean)
}
