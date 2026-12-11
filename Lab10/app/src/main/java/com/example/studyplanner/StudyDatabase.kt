package com.example.studyplanner

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [StudyTask::class], version = 1, exportSchema = false)
abstract class StudyDatabase : RoomDatabase() {
    abstract fun taskDao(): StudyTaskDao

    companion object {
        private var instance: StudyDatabase? = null

        @Synchronized
        fun get(context: Context): StudyDatabase =
            instance ?: Room.databaseBuilder(
                context.applicationContext,
                StudyDatabase::class.java,
                "study_planner.db"
            ).build().also { instance = it }
    }
}
