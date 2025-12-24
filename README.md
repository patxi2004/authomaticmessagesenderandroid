# WhatsApp Scheduler MVP

A modern Android app for scheduling WhatsApp messages on your Galaxy S24 FE. Schedule messages to be sent at specific times with automatic reminders that open WhatsApp with your message prefilled.

## Features

✨ **Rich Message Composition**
- Write messages with WhatsApp-like interface
- Attach multiple files (images, videos, audio, documents)
- Preview attachments before scheduling

📱 **Smart Contact Selection**
- Search and select contacts from your phone
- Add multiple recipients per message
- Visual contact cards with names and numbers

⏰ **Flexible Scheduling**
- **Custom Times**: Pick multiple specific dates and times
- **Repeat Interval**: Set a start time, repeat count, and interval (in minutes)
- Minute-precise scheduling with exact alarms
- No past dates allowed

🔔 **Intelligent Notifications**
- Notifications at scheduled times
- Tap to open WhatsApp with prefilled message
- One tap away from sending

🎨 **Modern UI**
- Beautiful Material Design 3 interface
- WhatsApp-inspired green theme
- Smooth animations and transitions
- Dark mode support

💾 **Persistent Storage**
- Tasks saved to local database
- Survives app restarts
- Enable/disable tasks individually
- Edit or delete scheduled messages

## Prerequisites

Before building, ensure you have:

- **JDK 17** - [Download here](https://adoptium.net/)
- **Android SDK** with Platform Tools (`adb`)
  - Android Studio includes this, or install command-line tools
- **Galaxy S24 FE** (or any Android 10+ device)
  - Developer options enabled
  - USB debugging enabled
- **WhatsApp** installed on the device

### Optional
- Gradle 8.x (or use the included wrapper scripts)

## Environment Setup

### Windows (PowerShell)

1. Set environment variables (adjust paths to your installation):

```powershell
# JDK 17
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-17.0.8.7-hotspot"

# Android SDK (typical location)
$env:ANDROID_HOME = "$env:LOCALAPPDATA\Android\sdk"

# Add platform-tools to PATH
$env:PATH += ";$env:ANDROID_HOME\platform-tools"
```

2. Verify setup:

```powershell
java -version    # Should show Java 17
adb version      # Should show Android Debug Bridge
```

### macOS/Linux

1. Add to `~/.bashrc` or `~/.zshrc`:

```bash
export JAVA_HOME="/Library/Java/JavaVirtualMachines/temurin-17.jdk/Contents/Home"
export ANDROID_HOME="$HOME/Library/Android/sdk"
export PATH="$PATH:$ANDROID_HOME/platform-tools"
```

2. Reload and verify:

```bash
source ~/.bashrc  # or source ~/.zshrc
java -version
adb version
```

## Building and Installing

### 1. Connect Your Device

```powershell
# Connect via USB and allow debugging on phone
adb devices
# You should see your device listed
```

### 2. Build the APK

#### Windows (PowerShell)

```powershell
# Navigate to project directory
cd "d:\VScodeProjects\automate sender"

# Build debug APK
.\gradlew.bat assembleDebug
```

#### macOS/Linux

```bash
cd "/path/to/automate sender"

# Make gradlew executable
chmod +x gradlew

# Build debug APK
./gradlew assembleDebug
```

### 3. Install on Device

#### Windows

```powershell
adb install -r app\build\outputs\apk\debug\app-debug.apk
```

#### macOS/Linux

```bash
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

## First Run Setup

### 1. Grant Permissions

On first launch, the app will request:
- ✅ **Notifications** - Required for message reminders
- ✅ **Contacts** - To select recipients from your phone
- ✅ **Storage/Media** - To attach files to messages

Tap "Allow" for each permission.

### 2. Enable Exact Alarms (Recommended)

For minute-precise scheduling:

**Option A: From the app**
1. You'll see a banner at the top of the home screen
2. Tap "Enable"
3. Toggle on "Schedule exact alarms"

**Option B: From Settings**
1. Open **Settings** → **Apps**
2. Find **WhatsApp Scheduler**
3. Tap **Schedule exact alarms**
4. Toggle **ON**

### 3. Battery Optimization (Samsung Devices)

For reliable notifications on Samsung devices:

1. **Settings** → **Apps** → **WhatsApp Scheduler**
2. **Battery** → Set to **Unrestricted**
3. **Settings** → **Battery** → **Background usage limits**
4. Ensure **Put unused apps to sleep** doesn't include WhatsApp Scheduler

## Using the App

### Creating a Task

1. **Home Screen** → Tap the **+** (floating action button)

2. **Enter Message**
   - Type your message in the text field
   - Tap the 📎 (paperclip) icon to attach files
   - Supports images, videos, audio, and documents

3. **Set Send Count**
   - Enter how many times to send this message
   - Useful for recurring reminders

4. **Add Recipients**
   - Tap "Add Contact"
   - Search contacts by name or number
   - Select one or multiple recipients
   - Selected contacts show with names and numbers

5. **Choose Scheduling Mode**

   **Custom Times** (default):
   - Tap "Add Time"
   - Pick date and time for each send
   - Add multiple custom times
   - Great for irregular schedules

   **Repeat Interval**:
   - Set start date/time
   - Enter number of repetitions
   - Set interval in minutes between each send
   - Perfect for regular reminders (e.g., every 30 minutes)

6. **Save Task**
   - Tap "Save Task" at the bottom
   - Task appears on home screen
   - Alarms are automatically scheduled

### Managing Tasks

**Home Screen** shows all your tasks:

- 🟢 **Green Switch** - Task is enabled (alarms active)
- ⚪ **Gray Switch** - Task is disabled (no alarms)
- **Edit** - Modify message, recipients, or schedule
- **Delete** - Remove task permanently

### At Scheduled Time

1. **Notification appears** with your message
2. **Tap the notification**
3. **WhatsApp opens** with:
   - Chat to first recipient
   - Message prefilled
   - Cursor ready
4. **Review and tap Send** in WhatsApp

## Limitations and Compliance

### WhatsApp Restrictions

- ⚠️ **No Auto-Send**: WhatsApp's API doesn't allow third-party apps to send messages automatically
- ✅ **Manual Confirmation**: You must tap "Send" in WhatsApp for each message
- ✅ **Prefilled Messages**: The app opens WhatsApp with everything ready to send

### Attachments

- 📎 **Selection Supported**: You can select files in the app
- ⚠️ **Manual Sending**: Attachments must be manually sent in WhatsApp
- 💡 **Future Feature**: We're exploring ways to streamline this workflow

### Multiple Recipients

Currently, notifications open the first recipient's chat. Future versions may:
- **Option A**: Sequential flow - send to recipient 1, notification for recipient 2, etc.
- **Option B**: Individual notifications per recipient

## Troubleshooting

### Notifications Not Appearing

1. **Check Notification Permission**
   - Settings → Apps → WhatsApp Scheduler → Notifications → Enable

2. **Check Notification Channel**
   - Long-press a notification (if you got one before)
   - Ensure "Message Reminders" channel is enabled

3. **Battery Saver Mode**
   - Disable battery saver or add app to exemptions

### Exact Alarms Not Working

1. **Verify Permission**
   - Settings → Apps → WhatsApp Scheduler → Schedule exact alarms → ON

2. **Check App**
   - Open WhatsApp Scheduler
   - Tap the refresh icon in the top bar
   - The yellow banner should disappear if permission is granted

### Contacts Not Loading

1. **Grant Permission**
   - Settings → Apps → WhatsApp Scheduler → Permissions → Contacts → Allow

2. **Restart App**
   - Force close and reopen

### WhatsApp Doesn't Open

1. **Verify WhatsApp Installed**
   - Ensure WhatsApp (not WhatsApp Business) is installed
   - Update to latest version

2. **Check Phone Number Format**
   - App uses E.164 format (with country code)
   - Example: +15551234567

### "Put Unused Apps to Sleep" (Samsung)

If your scheduled messages stop working after a few days:

1. **Settings** → **Battery** → **Background usage limits**
2. Tap **Sleeping apps** or **Deep sleeping apps**
3. Remove **WhatsApp Scheduler** from these lists
4. **Settings** → **Apps** → **WhatsApp Scheduler** → **Battery**
5. Select **Unrestricted**

## Project Structure

```
app/
├── src/main/
│   ├── java/com/whatsappscheduler/app/
│   │   ├── data/                    # Database entities & DAOs
│   │   │   ├── AppDatabase.kt
│   │   │   ├── ScheduledTask.kt
│   │   │   ├── TaskDao.kt
│   │   │   └── TaskRepository.kt
│   │   ├── scheduler/               # Alarm management
│   │   │   ├── AlarmScheduler.kt
│   │   │   └── AlarmReceiver.kt
│   │   ├── ui/
│   │   │   ├── screens/             # Compose UI screens
│   │   │   │   ├── HomeScreen.kt
│   │   │   │   └── TaskEditorScreen.kt
│   │   │   └── theme/               # Material Design theme
│   │   │       ├── Theme.kt
│   │   │       └── Type.kt
│   │   ├── utils/                   # Utilities
│   │   │   ├── ContactUtils.kt
│   │   │   └── PermissionUtils.kt
│   │   ├── viewmodel/               # MVVM ViewModels
│   │   │   └── TaskViewModel.kt
│   │   ├── MainActivity.kt
│   │   └── WhatsAppSchedulerApp.kt
│   ├── res/                         # Resources
│   │   ├── drawable/                # Icons
│   │   ├── values/                  # Strings, colors, themes
│   │   └── xml/                     # Backup rules
│   └── AndroidManifest.xml
├── build.gradle.kts                 # App dependencies
└── proguard-rules.pro              # ProGuard config
```

## Architecture

- **UI**: Jetpack Compose with Material Design 3
- **Architecture**: MVVM (Model-View-ViewModel)
- **Database**: Room for local persistence
- **Scheduling**: AlarmManager with exact alarms
- **Background**: BroadcastReceiver for alarm handling
- **Concurrency**: Kotlin Coroutines with Flow
- **Navigation**: Compose Navigation

## Technology Stack

| Component | Technology |
|-----------|------------|
| Language | Kotlin |
| UI Framework | Jetpack Compose |
| Design System | Material Design 3 |
| Database | Room |
| Async | Coroutines + Flow |
| DI | Manual (lightweight) |
| Build | Gradle Kotlin DSL |
| Min SDK | 29 (Android 10) |
| Target SDK | 34 (Android 14) |

## Future Enhancements

🚀 **Planned Features**:
- [ ] Per-contact notification flow
- [ ] Group message support
- [ ] Templates for common messages
- [ ] Message history and analytics
- [ ] Export/import tasks
- [ ] Cloud backup
- [ ] Multiple WhatsApp account support
- [ ] Rich text formatting preview

## Development

### Build Variants

```powershell
# Debug build (includes debugging symbols)
.\gradlew.bat assembleDebug

# Release build (optimized, requires signing)
.\gradlew.bat assembleRelease
```

### Clean Build

```powershell
# Clean previous builds
.\gradlew.bat clean

# Clean and rebuild
.\gradlew.bat clean assembleDebug
```

### View Build Errors

```powershell
# Run with stacktrace for detailed errors
.\gradlew.bat assembleDebug --stacktrace
```

## License

This project is provided as-is for personal use. WhatsApp is a trademark of Meta Platforms, Inc. This app is not affiliated with or endorsed by WhatsApp or Meta.

## Support

For issues or questions:
1. Check the Troubleshooting section above
2. Ensure all prerequisites are installed
3. Verify device compatibility (Android 10+)
4. Check that WhatsApp is installed and updated

---

**Built with ❤️ for automating your WhatsApp scheduling needs**
