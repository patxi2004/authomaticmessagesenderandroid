package com.whatsappscheduler.app.scheduler

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import com.whatsappscheduler.app.data.ScheduledTask

object AlarmScheduler {
    
    fun scheduleTaskAlarms(context: Context, task: ScheduledTask) {
        if (!task.isEnabled) return
        
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        
        task.scheduleTimes.forEachIndexed { index, time ->
            if (time > System.currentTimeMillis()) {
                val intent = Intent(context, AlarmReceiver::class.java).apply {
                    action = "com.whatsappscheduler.app.SEND_MESSAGE"
                    putExtra("TASK_ID", task.id)
                    putExtra("MESSAGE", task.message)
                    putExtra("RECIPIENTS", task.recipients.map { it.normalizedNumber }.toTypedArray())
                    putExtra("RECIPIENT_NAMES", task.recipients.map { it.name }.toTypedArray())
                    putExtra("SCHEDULE_INDEX", index)
                    putExtra("TIMESTAMP", time)
                    putExtra("AUTO_SEND", true) // Enable auto-send
                    
                    // Add attachments if any
                    if (task.attachments.isNotEmpty()) {
                        putExtra("ATTACHMENT_URIS", task.attachments.map { it.uri }.toTypedArray())
                    }
                }
                
                val requestCode = (task.id.toString() + index.toString()).hashCode()
                val pendingIntent = PendingIntent.getBroadcast(
                    context,
                    requestCode,
                    intent,
                    PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
                )
                
                // Schedule exact alarm
                try {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                        if (alarmManager.canScheduleExactAlarms()) {
                            alarmManager.setExactAndAllowWhileIdle(
                                AlarmManager.RTC_WAKEUP,
                                time,
                                pendingIntent
                            )
                        } else {
                            // Fallback to inexact alarm
                            alarmManager.setAndAllowWhileIdle(
                                AlarmManager.RTC_WAKEUP,
                                time,
                                pendingIntent
                            )
                        }
                    } else {
                        alarmManager.setExactAndAllowWhileIdle(
                            AlarmManager.RTC_WAKEUP,
                            time,
                            pendingIntent
                        )
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                    // Fallback to regular alarm
                    alarmManager.set(
                        AlarmManager.RTC_WAKEUP,
                        time,
                        pendingIntent
                    )
                }
            }
        }
    }
    
    fun cancelTaskAlarms(context: Context, taskId: Long) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        
        // Cancel all potential alarms for this task (we don't know exactly how many)
        for (index in 0 until 100) {
            val intent = Intent(context, AlarmReceiver::class.java).apply {
                action = "com.whatsappscheduler.app.SEND_MESSAGE"
            }
            
            val requestCode = (taskId.toString() + index.toString()).hashCode()
            val pendingIntent = PendingIntent.getBroadcast(
                context,
                requestCode,
                intent,
                PendingIntent.FLAG_NO_CREATE or PendingIntent.FLAG_IMMUTABLE
            )
            
            pendingIntent?.let {
                alarmManager.cancel(it)
                it.cancel()
            }
        }
    }
    
    fun rescheduleAllAlarms(context: Context, tasks: List<ScheduledTask>) {
        tasks.forEach { task ->
            if (task.isEnabled) {
                scheduleTaskAlarms(context, task)
            }
        }
    }
}
