package com.whatsappscheduler.app.data

import kotlinx.coroutines.flow.Flow

class TaskRepository(private val taskDao: TaskDao) {
    
    val allTasks: Flow<List<ScheduledTask>> = taskDao.getAllTasks()
    
    suspend fun getTaskById(taskId: Long): ScheduledTask? {
        return taskDao.getTaskById(taskId)
    }
    
    suspend fun getEnabledTasks(): List<ScheduledTask> {
        return taskDao.getEnabledTasks()
    }
    
    suspend fun insertTask(task: ScheduledTask): Long {
        return taskDao.insertTask(task)
    }
    
    suspend fun updateTask(task: ScheduledTask) {
        taskDao.updateTask(task)
    }
    
    suspend fun deleteTask(task: ScheduledTask) {
        taskDao.deleteTask(task)
    }
    
    suspend fun deleteTaskById(taskId: Long) {
        taskDao.deleteTaskById(taskId)
    }
    
    suspend fun setTaskEnabled(taskId: Long, enabled: Boolean) {
        taskDao.setTaskEnabled(taskId, enabled)
    }
    
    suspend fun updateRemainingSends(taskId: Long, count: Int) {
        taskDao.updateRemainingSends(taskId, count)
    }
    
    suspend fun updateCurrentSendIndex(taskId: Long, index: Int) {
        taskDao.updateCurrentSendIndex(taskId, index)
    }
}
