package com.whatsappscheduler.app.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

@Entity(tableName = "scheduled_tasks")
data class ScheduledTask(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val message: String,
    val recipients: List<Contact>,
    val attachments: List<Attachment>,
    val scheduleTimes: List<Long>, // Unix timestamps in milliseconds
    val sendCount: Int,
    val remainingSends: Int,
    val isEnabled: Boolean,
    val createdAt: Long = System.currentTimeMillis(),
    val schedulingMode: SchedulingMode = SchedulingMode.CUSTOM_TIMES,
    val repeatInterval: Int? = null, // minutes for repeat mode
    val currentSendIndex: Int = 0
)

data class Contact(
    val name: String,
    val phoneNumber: String,
    val normalizedNumber: String = phoneNumber
)

data class Attachment(
    val uri: String,
    val type: String, // "image", "video", "audio", "document"
    val name: String
)

enum class SchedulingMode {
    CUSTOM_TIMES,
    REPEAT_INTERVAL
}

// Type converters for Room
class Converters {
    private val gson = Gson()
    
    @TypeConverter
    fun fromContactList(value: List<Contact>): String {
        return gson.toJson(value)
    }
    
    @TypeConverter
    fun toContactList(value: String): List<Contact> {
        val listType = object : TypeToken<List<Contact>>() {}.type
        return gson.fromJson(value, listType)
    }
    
    @TypeConverter
    fun fromAttachmentList(value: List<Attachment>): String {
        return gson.toJson(value)
    }
    
    @TypeConverter
    fun toAttachmentList(value: String): List<Attachment> {
        val listType = object : TypeToken<List<Attachment>>() {}.type
        return gson.fromJson(value, listType)
    }
    
    @TypeConverter
    fun fromLongList(value: List<Long>): String {
        return gson.toJson(value)
    }
    
    @TypeConverter
    fun toLongList(value: String): List<Long> {
        val listType = object : TypeToken<List<Long>>() {}.type
        return gson.fromJson(value, listType)
    }
    
    @TypeConverter
    fun fromSchedulingMode(value: SchedulingMode): String {
        return value.name
    }
    
    @TypeConverter
    fun toSchedulingMode(value: String): SchedulingMode {
        return SchedulingMode.valueOf(value)
    }
}
