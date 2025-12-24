package com.whatsappscheduler.app.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.whatsappscheduler.app.data.AppDatabase
import com.whatsappscheduler.app.data.ScheduledTask
import com.whatsappscheduler.app.data.TaskRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TaskViewModel(application: Application) : AndroidViewModel(application) {
    
    private val repository: TaskRepository
    
    val allTasks: StateFlow<List<ScheduledTask>>
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading
    
    init {
        val taskDao = AppDatabase.getDatabase(application).taskDao()
        repository = TaskRepository(taskDao)
        
        allTasks = repository.allTasks.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    }
    
    fun insertTask(task: ScheduledTask, onSuccess: (Long) -> Unit = {}) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val id = repository.insertTask(task)
                onSuccess(id)
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun updateTask(task: ScheduledTask, onSuccess: () -> Unit = {}) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                repository.updateTask(task)
                onSuccess()
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun deleteTask(task: ScheduledTask) {
        viewModelScope.launch {
            repository.deleteTask(task)
        }
    }
    
    fun deleteTaskById(taskId: Long) {
        viewModelScope.launch {
            repository.deleteTaskById(taskId)
        }
    }
    
    fun toggleTaskEnabled(taskId: Long, enabled: Boolean) {
        viewModelScope.launch {
            repository.setTaskEnabled(taskId, enabled)
        }
    }
    
    fun getTaskById(taskId: Long, onResult: (ScheduledTask?) -> Unit) {
        viewModelScope.launch {
            val task = repository.getTaskById(taskId)
            onResult(task)
        }
    }
    
    fun updateRemainingSends(taskId: Long, count: Int) {
        viewModelScope.launch {
            repository.updateRemainingSends(taskId, count)
        }
    }
    
    fun updateCurrentSendIndex(taskId: Long, index: Int) {
        viewModelScope.launch {
            repository.updateCurrentSendIndex(taskId, index)
        }
    }
}
