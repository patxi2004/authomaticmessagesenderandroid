package com.whatsappscheduler.app.scheduler

import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.core.app.NotificationCompat
import com.whatsappscheduler.app.MainActivity
import com.whatsappscheduler.app.R
import com.whatsappscheduler.app.WhatsAppSchedulerApp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class AlarmReceiver : BroadcastReceiver() {
    
    override fun onReceive(context: Context, intent: Intent) {
        when (intent.action) {
            "com.whatsappscheduler.app.SEND_MESSAGE" -> {
                handleMessageAlarm(context, intent)
            }
            Intent.ACTION_BOOT_COMPLETED -> {
                // Reschedule all alarms after device reboot
                CoroutineScope(Dispatchers.IO).launch {
                    // You would need to load all enabled tasks from database and reschedule
                    // This is a placeholder for that functionality
                }
            }
        }
    }
    
    private fun handleMessageAlarm(context: Context, intent: Intent) {
        val taskId = intent.getLongExtra("TASK_ID", -1)
        val message = intent.getStringExtra("MESSAGE") ?: return
        val recipients = intent.getStringArrayExtra("RECIPIENTS") ?: return
        val recipientNames = intent.getStringArrayExtra("RECIPIENT_NAMES") ?: emptyArray()
        val scheduleIndex = intent.getIntExtra("SCHEDULE_INDEX", 0)
        val attachmentUris = intent.getStringArrayExtra("ATTACHMENT_URIS")
        val autoSend = intent.getBooleanExtra("AUTO_SEND", true)
        
        if (recipients.isEmpty()) return
        
        // Get the first recipient for this notification
        val recipientNumber = recipients.first()
        val recipientName = recipientNames.firstOrNull() ?: recipientNumber
        
        // Create intent to open WhatsApp with prefilled message
        val whatsappIntent = if (attachmentUris != null && attachmentUris.isNotEmpty()) {
            createWhatsAppIntentWithAttachments(context, recipientNumber, message, attachmentUris)
        } else {
            createWhatsAppIntent(recipientNumber, message)
        }
        
        // Enable auto-send if requested
        if (autoSend) {
            com.whatsappscheduler.app.service.WhatsAppAccessibilityService.enableAutoSend()
            
            // Automatically open WhatsApp instead of waiting for user to tap notification
            context.startActivity(whatsappIntent)
        }
        
        val pendingIntent = PendingIntent.getActivity(
            context,
            taskId.toInt(),
            whatsappIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        
        // Show notification (informational only when auto-send is enabled)
        val notification = NotificationCompat.Builder(context, WhatsAppSchedulerApp.CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle(if (autoSend) "Sending message..." else "Time to send message")
            .setContentText(if (autoSend) "Message to $recipientName is being sent automatically" else "Tap to send message to $recipientName")
            .setStyle(
                NotificationCompat.BigTextStyle()
                    .bigText(message)
            )
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setCategory(NotificationCompat.CATEGORY_REMINDER)
            .setAutoCancel(true)
            .setContentIntent(pendingIntent)
            .apply {
                // Only add "Send Now" action if auto-send is disabled
                if (!autoSend) {
                    addAction(
                        R.drawable.ic_notification,
                        "Send Now",
                        pendingIntent
                    )
                }
            }
            .build()
        
        val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        notificationManager.notify(taskId.toInt() + scheduleIndex, notification)
    }
    
    private fun createWhatsAppIntent(phoneNumber: String, message: String): Intent {
        // Format phone number (remove non-digit characters except +)
        val formattedNumber = phoneNumber.replace(Regex("[^0-9+]"), "")
        
        // Use ACTION_VIEW with wa.me URL to open directly to the contact's chat
        val url = "https://wa.me/$formattedNumber?text=${Uri.encode(message)}"
        return Intent(Intent.ACTION_VIEW).apply {
            data = Uri.parse(url)
            setPackage("com.whatsapp")
            flags = Intent.FLAG_ACTIVITY_NEW_TASK
        }
    }
    
    private fun createWhatsAppIntentWithAttachments(
        context: Context,
        phoneNumber: String,
        message: String,
        attachmentUris: Array<String>
    ): Intent {
        val formattedNumber = phoneNumber.replace(Regex("[^0-9+]"), "")
        
        // For attachments, we need to use ACTION_SEND but with a workaround
        // First, we'll open the chat, then the user's accessibility service can handle the rest
        // Or we use ACTION_SEND which opens share dialog - user will need to select contact
        
        return if (attachmentUris.size == 1) {
            // Single attachment - open directly to contact via wa.me, attachment in clipboard
            // Note: WhatsApp doesn't support direct attachment+contact via intent
            // Best we can do is open the chat with message
            val url = "https://wa.me/$formattedNumber?text=${Uri.encode(message)}"
            Intent(Intent.ACTION_VIEW).apply {
                data = Uri.parse(url)
                setPackage("com.whatsapp")
                flags = Intent.FLAG_ACTIVITY_NEW_TASK
            }
        } else {
            // Multiple attachments - same approach
            val url = "https://wa.me/$formattedNumber?text=${Uri.encode(message)}"
            Intent(Intent.ACTION_VIEW).apply {
                data = Uri.parse(url)
                setPackage("com.whatsapp")
                flags = Intent.FLAG_ACTIVITY_NEW_TASK
            }
        }
    }
}
