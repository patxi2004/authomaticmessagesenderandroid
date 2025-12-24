package com.whatsappscheduler.app.ui.screens

import android.app.Activity
import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.whatsappscheduler.app.data.*
import com.whatsappscheduler.app.utils.ContactUtils
import com.whatsappscheduler.app.utils.PermissionUtils
import com.whatsappscheduler.app.viewmodel.TaskViewModel
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskEditorScreen(
    viewModel: TaskViewModel,
    taskId: Long,
    onNavigateBack: () -> Unit
) {
    val context = LocalContext.current
    val isEditMode = taskId != -1L
    
    var message by remember { mutableStateOf("") }
    var selectedContacts by remember { mutableStateOf<List<Contact>>(emptyList()) }
    var attachments by remember { mutableStateOf<List<Attachment>>(emptyList()) }
    var sendCount by remember { mutableStateOf("1") }
    var scheduleTimes by remember { mutableStateOf<List<Long>>(emptyList()) }
    var showContactPicker by remember { mutableStateOf(false) }
    var showDateTimePicker by remember { mutableStateOf(false) }
    var schedulingMode by remember { mutableStateOf(SchedulingMode.CUSTOM_TIMES) }
    var repeatInterval by remember { mutableStateOf("60") }
    var repeatCount by remember { mutableStateOf("5") }
    var startTime by remember { mutableStateOf<Long?>(null) }
    
    // Load task if editing
    LaunchedEffect(taskId) {
        if (isEditMode) {
            viewModel.getTaskById(taskId) { task ->
                task?.let {
                    message = it.message
                    selectedContacts = it.recipients
                    attachments = it.attachments
                    sendCount = it.sendCount.toString()
                    scheduleTimes = it.scheduleTimes
                    schedulingMode = it.schedulingMode
                    repeatInterval = it.repeatInterval?.toString() ?: "60"
                    if (it.scheduleTimes.isNotEmpty()) {
                        startTime = it.scheduleTimes.first()
                    }
                }
            }
        }
    }
    
    // File picker launcher
    val filePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            val fileName = "attachment_${attachments.size + 1}"
            val contentType = context.contentResolver.getType(it) ?: "unknown"
            val type = when {
                contentType.startsWith("image") -> "image"
                contentType.startsWith("video") -> "video"
                contentType.startsWith("audio") -> "audio"
                else -> "document"
            }
            attachments = attachments + Attachment(it.toString(), type, fileName)
        }
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (isEditMode) "Edit Task" else "Create Task") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // Message section
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                "Message to send",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            IconButton(
                                onClick = {
                                    if (PermissionUtils.hasStoragePermission(context)) {
                                        filePickerLauncher.launch("*/*")
                                    }
                                }
                            ) {
                                Icon(
                                    Icons.Default.AttachFile,
                                    contentDescription = "Add attachment",
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                        
                        Spacer(modifier = Modifier.height(8.dp))
                        
                        OutlinedTextField(
                            value = message,
                            onValueChange = { message = it },
                            modifier = Modifier.fillMaxWidth(),
                            placeholder = { Text("Enter your message") },
                            minLines = 3,
                            maxLines = 6,
                            shape = RoundedCornerShape(8.dp)
                        )
                        
                        if (attachments.isNotEmpty()) {
                            Spacer(modifier = Modifier.height(8.dp))
                            attachments.forEachIndexed { index, attachment ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            when (attachment.type) {
                                                "image" -> Icons.Default.Image
                                                "video" -> Icons.Default.VideoLibrary
                                                "audio" -> Icons.Default.AudioFile
                                                else -> Icons.Default.InsertDriveFile
                                            },
                                            contentDescription = null,
                                            modifier = Modifier.size(20.dp),
                                            tint = MaterialTheme.colorScheme.primary
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            attachment.name,
                                            style = MaterialTheme.typography.bodySmall
                                        )
                                    }
                                    IconButton(
                                        onClick = {
                                            attachments = attachments.filterIndexed { i, _ -> i != index }
                                        }
                                    ) {
                                        Icon(
                                            Icons.Default.Close,
                                            contentDescription = "Remove",
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
            
            // Send count section
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        Text(
                            "Number of times to send",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        OutlinedTextField(
                            value = sendCount,
                            onValueChange = { if (it.isEmpty() || it.toIntOrNull() != null) sendCount = it },
                            modifier = Modifier.fillMaxWidth(),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            shape = RoundedCornerShape(8.dp),
                            suffix = { Text("times") }
                        )
                    }
                }
            }
            
            // Recipients section
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                "Recipients",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            FilledTonalButton(
                                onClick = { showContactPicker = true },
                                shape = CircleShape
                            ) {
                                Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Add Contact")
                            }
                        }
                        
                        if (selectedContacts.isNotEmpty()) {
                            Spacer(modifier = Modifier.height(12.dp))
                            selectedContacts.forEach { contact ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 6.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(36.dp)
                                                .clip(CircleShape)
                                                .background(MaterialTheme.colorScheme.primaryContainer),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Icon(
                                                Icons.Default.Person,
                                                contentDescription = null,
                                                modifier = Modifier.size(20.dp),
                                                tint = MaterialTheme.colorScheme.onPrimaryContainer
                                            )
                                        }
                                        Spacer(modifier = Modifier.width(12.dp))
                                        Column {
                                            Text(
                                                contact.name,
                                                style = MaterialTheme.typography.bodyMedium,
                                                fontWeight = FontWeight.Medium
                                            )
                                            Text(
                                                contact.phoneNumber,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                            )
                                        }
                                    }
                                    IconButton(
                                        onClick = {
                                            selectedContacts = selectedContacts.filter { it != contact }
                                        }
                                    ) {
                                        Icon(
                                            Icons.Default.Close,
                                            contentDescription = "Remove",
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                }
                            }
                        } else {
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                "No recipients added yet",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                            )
                        }
                    }
                }
            }
            
            // Scheduling mode selector
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        Text(
                            "Scheduling Mode",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            FilterChip(
                                selected = schedulingMode == SchedulingMode.CUSTOM_TIMES,
                                onClick = { schedulingMode = SchedulingMode.CUSTOM_TIMES },
                                label = { Text("Custom Times") },
                                modifier = Modifier.weight(1f)
                            )
                            FilterChip(
                                selected = schedulingMode == SchedulingMode.REPEAT_INTERVAL,
                                onClick = { schedulingMode = SchedulingMode.REPEAT_INTERVAL },
                                label = { Text("Repeat Interval") },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }
            
            // Schedule section
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        if (schedulingMode == SchedulingMode.CUSTOM_TIMES) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    "Schedule Times",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                FilledTonalButton(
                                    onClick = { showDateTimePicker = true },
                                    shape = CircleShape
                                ) {
                                    Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Add Time")
                                }
                            }
                            
                            if (scheduleTimes.isNotEmpty()) {
                                Spacer(modifier = Modifier.height(12.dp))
                                val dateFormatter = SimpleDateFormat("MMM dd, yyyy 'at' hh:mm a", Locale.getDefault())
                                scheduleTimes.sortedBy { it }.forEach { time ->
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(vertical = 4.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Icon(
                                                Icons.Default.Schedule,
                                                contentDescription = null,
                                                modifier = Modifier.size(20.dp),
                                                tint = MaterialTheme.colorScheme.primary
                                            )
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Text(
                                                dateFormatter.format(Date(time)),
                                                style = MaterialTheme.typography.bodyMedium
                                            )
                                        }
                                        IconButton(
                                            onClick = {
                                                scheduleTimes = scheduleTimes.filter { it != time }
                                            }
                                        ) {
                                            Icon(
                                                Icons.Default.Close,
                                                contentDescription = "Remove",
                                                modifier = Modifier.size(18.dp)
                                            )
                                        }
                                    }
                                }
                            } else {
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    "No schedule times added yet",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                                )
                            }
                        } else {
                            // Repeat interval mode
                            Text(
                                "Repeat Interval Settings",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            
                            // Start time
                            OutlinedCard(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { showDateTimePicker = true },
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column {
                                        Text(
                                            "Start Time",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                        )
                                        Text(
                                            startTime?.let {
                                                SimpleDateFormat("MMM dd, yyyy 'at' hh:mm a", Locale.getDefault()).format(Date(it))
                                            } ?: "Not set",
                                            style = MaterialTheme.typography.bodyMedium
                                        )
                                    }
                                    Icon(Icons.Default.Schedule, contentDescription = null)
                                }
                            }
                            
                            Spacer(modifier = Modifier.height(12.dp))
                            
                            // Repeat count
                            OutlinedTextField(
                                value = repeatCount,
                                onValueChange = { if (it.isEmpty() || it.toIntOrNull() != null) repeatCount = it },
                                modifier = Modifier.fillMaxWidth(),
                                label = { Text("Number of repetitions") },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                shape = RoundedCornerShape(8.dp)
                            )
                            
                            Spacer(modifier = Modifier.height(12.dp))
                            
                            // Interval
                            OutlinedTextField(
                                value = repeatInterval,
                                onValueChange = { if (it.isEmpty() || it.toIntOrNull() != null) repeatInterval = it },
                                modifier = Modifier.fillMaxWidth(),
                                label = { Text("Interval between messages") },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                shape = RoundedCornerShape(8.dp),
                                suffix = { Text("minutes") }
                            )
                        }
                    }
                }
            }
            
            // Save button
            item {
                Button(
                    onClick = {
                        val finalScheduleTimes = if (schedulingMode == SchedulingMode.REPEAT_INTERVAL) {
                            // Generate times based on interval
                            startTime?.let { start ->
                                val count = repeatCount.toIntOrNull() ?: 1
                                val interval = (repeatInterval.toIntOrNull() ?: 60) * 60 * 1000L
                                List(count) { index -> start + (interval * index) }
                            } ?: emptyList()
                        } else {
                            scheduleTimes
                        }
                        
                        val task = ScheduledTask(
                            id = if (isEditMode) taskId else 0,
                            message = message,
                            recipients = selectedContacts,
                            attachments = attachments,
                            scheduleTimes = finalScheduleTimes,
                            sendCount = sendCount.toIntOrNull() ?: 1,
                            remainingSends = sendCount.toIntOrNull() ?: 1,
                            isEnabled = true,
                            schedulingMode = schedulingMode,
                            repeatInterval = if (schedulingMode == SchedulingMode.REPEAT_INTERVAL) 
                                repeatInterval.toIntOrNull() else null
                        )
                        
                        if (isEditMode) {
                            viewModel.updateTask(task) {
                                onNavigateBack()
                            }
                        } else {
                            viewModel.insertTask(task) { taskId ->
                                // Schedule alarms for the new task
                                com.whatsappscheduler.app.scheduler.AlarmScheduler.scheduleTaskAlarms(context, task.copy(id = taskId))
                                onNavigateBack()
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(12.dp),
                    enabled = message.isNotEmpty() && selectedContacts.isNotEmpty() && 
                            (scheduleTimes.isNotEmpty() || (schedulingMode == SchedulingMode.REPEAT_INTERVAL && startTime != null))
                ) {
                    Icon(Icons.Default.Check, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Save Task", style = MaterialTheme.typography.titleMedium)
                }
            }
        }
    }
    
    // Contact picker dialog
    if (showContactPicker) {
        ContactPickerDialog(
            onDismiss = { showContactPicker = false },
            onContactsSelected = { contacts ->
                selectedContacts = (selectedContacts + contacts).distinctBy { it.normalizedNumber }
                showContactPicker = false
            }
        )
    }
    
    // Date/Time picker
    if (showDateTimePicker) {
        val calendar = Calendar.getInstance()
        
        DatePickerDialog(
            context,
            { _, year, month, day ->
                TimePickerDialog(
                    context,
                    { _, hour, minute ->
                        calendar.set(year, month, day, hour, minute, 0)
                        val time = calendar.timeInMillis
                        
                        if (time > System.currentTimeMillis()) {
                            if (schedulingMode == SchedulingMode.CUSTOM_TIMES) {
                                scheduleTimes = scheduleTimes + time
                            } else {
                                startTime = time
                            }
                        }
                        showDateTimePicker = false
                    },
                    calendar.get(Calendar.HOUR_OF_DAY),
                    calendar.get(Calendar.MINUTE),
                    false
                ).show()
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        ).apply {
            datePicker.minDate = System.currentTimeMillis()
            setOnCancelListener { showDateTimePicker = false }
        }.show()
    }
}

@Composable
fun ContactPickerDialog(
    onDismiss: () -> Unit,
    onContactsSelected: (List<Contact>) -> Unit
) {
    val context = LocalContext.current
    var searchQuery by remember { mutableStateOf("") }
    var allContacts by remember { mutableStateOf<List<Contact>>(emptyList()) }
    var selectedContacts by remember { mutableStateOf<Set<Contact>>(emptySet()) }
    
    LaunchedEffect(Unit) {
        if (PermissionUtils.hasContactsPermission(context)) {
            allContacts = ContactUtils.getAllWhatsAppContacts(context.contentResolver)
        }
    }
    
    val filteredContacts = remember(allContacts, searchQuery) {
        ContactUtils.filterContacts(allContacts, searchQuery)
    }
    
    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(max = 600.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth()
            ) {
                // Header
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "Select Contacts",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "Close")
                    }
                }
                
                // Search bar
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    placeholder = { Text("Search contacts") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    shape = RoundedCornerShape(8.dp),
                    singleLine = true
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                // Contact list
                LazyColumn(
                    modifier = Modifier.weight(1f)
                ) {
                    items(filteredContacts) { contact ->
                        val isSelected = selectedContacts.contains(contact)
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    selectedContacts = if (isSelected) {
                                        selectedContacts - contact
                                    } else {
                                        selectedContacts + contact
                                    }
                                }
                                .padding(horizontal = 16.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                checked = isSelected,
                                onCheckedChange = null
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(CircleShape)
                                    .background(MaterialTheme.colorScheme.primaryContainer),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    Icons.Default.Person,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    contact.name,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Medium
                                )
                                Text(
                                    contact.phoneNumber,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                )
                            }
                        }
                    }
                }
                
                // Action buttons
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.End
                ) {
                    TextButton(onClick = onDismiss) {
                        Text("Cancel")
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(
                        onClick = { onContactsSelected(selectedContacts.toList()) },
                        enabled = selectedContacts.isNotEmpty()
                    ) {
                        Text("Add (${selectedContacts.size})")
                    }
                }
            }
        }
    }
}
