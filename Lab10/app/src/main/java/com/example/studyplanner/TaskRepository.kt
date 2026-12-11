package com.example.studyplanner

class TaskRepository(private val dao: StudyTaskDao) {
    val tasks = dao.observeTasks()

    suspend fun add(title: String) = dao.insert(StudyTask(title = title))

    suspend fun setDone(id: Long, done: Boolean) = dao.setDone(id, done)
}
