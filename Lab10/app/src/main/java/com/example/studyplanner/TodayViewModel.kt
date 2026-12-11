package com.example.studyplanner

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TodayViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = TaskRepository(StudyDatabase.get(application).taskDao())
    private val message = MutableStateFlow<String?>(null)

    val uiState = combine(repository.tasks, message) { tasks, feedback ->
        TodayUiState(isLoading = false, tasks = tasks, message = feedback)
    }.catch {
        emit(TodayUiState(isLoading = false, message = "Couldn't load tasks"))
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), TodayUiState())

    fun addTask(title: String) {
        val trimmed = title.trim()
        if (trimmed.isNotEmpty()) {
            save("Task added") { repository.add(trimmed) }
        }
    }

    fun onTaskCheckedChange(task: StudyTask, done: Boolean) {
        save(if (done) "Marked as done" else null) {
            repository.setDone(task.id, done)
        }
    }

    fun onMessageShown() {
        message.value = null
    }

    private fun save(feedback: String?, action: suspend () -> Unit) {
        viewModelScope.launch {
            try {
                action()
                message.value = feedback
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (_: Exception) {
                message.value = "Couldn't save the task"
            }
        }
    }
}
