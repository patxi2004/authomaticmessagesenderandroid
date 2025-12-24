package com.whatsappscheduler.app.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {
    @Query("SELECT * FROM scheduled_tasks ORDER BY createdAt DESC")
    fun getAllTasks(): Flow<List<ScheduledTask>>
    
    @Query("SELECT * FROM scheduled_tasks WHERE id = :taskId")
    suspend fun getTaskById(taskId: Long): ScheduledTask?
    
    @Query("SELECT * FROM scheduled_tasks WHERE isEnabled = 1")
    suspend fun getEnabledTasks(): List<ScheduledTask>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(task: ScheduledTask): Long
    
    @Update
    suspend fun updateTask(task: ScheduledTask)
    
    @Delete
    suspend fun deleteTask(task: ScheduledTask)
    
    @Query("DELETE FROM scheduled_tasks WHERE id = :taskId")
    suspend fun deleteTaskById(taskId: Long)
    
    @Query("UPDATE scheduled_tasks SET isEnabled = :enabled WHERE id = :taskId")
    suspend fun setTaskEnabled(taskId: Long, enabled: Boolean)
    
    @Query("UPDATE scheduled_tasks SET remainingSends = :count WHERE id = :taskId")
    suspend fun updateRemainingSends(taskId: Long, count: Int)
    
    @Query("UPDATE scheduled_tasks SET currentSendIndex = :index WHERE id = :taskId")
    suspend fun updateCurrentSendIndex(taskId: Long, index: Int)
}
