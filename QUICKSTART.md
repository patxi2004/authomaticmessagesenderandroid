# Quick Start Guide - WhatsApp Scheduler

## 🚀 Get Started in 5 Minutes

### Step 1: Check Prerequisites ✅

Open PowerShell in VS Code (Terminal → New Terminal) and verify:

```powershell
# Check Java 17
java -version
# Expected: openjdk version "17.x.x"

# Check Android SDK
echo $env:ANDROID_HOME
# Should show path like: C:\Users\YourName\AppData\Local\Android\sdk

# Check ADB
adb version
# Should show Android Debug Bridge version
```

**If any command fails:**
- Java 17: Download from https://adoptium.net/
- Android SDK: Install Android Studio or command-line tools
- Set environment variables (see README.md)

### Step 2: Connect Your Galaxy S24 FE 📱

```powershell
# Enable USB debugging on your phone:
# Settings → About phone → Tap "Build number" 7 times
# Settings → Developer options → Enable USB debugging

# Connect via USB and check
adb devices
# You should see your device listed
```

### Step 3: Build the App 🔨

```powershell
# Navigate to project (if not already there)
cd "d:\VScodeProjects\automate sender"

# Build debug APK
.\gradlew.bat assembleDebug

# This will take 2-5 minutes on first run (downloads dependencies)
```

**Common build issues:**
- "JAVA_HOME not set" → Set environment variable to JDK 17 path
- "SDK not found" → Set ANDROID_HOME environment variable
- Permission denied → Run PowerShell as Administrator

### Step 4: Install on Device 📲

```powershell
# Install the APK
adb install -r app\build\outputs\apk\debug\app-debug.apk

# Success message: "Success"
```

### Step 5: Grant Permissions 🔐

1. Open **WhatsApp Scheduler** on your phone
2. Tap **Allow** for:
   - ✅ Notifications
   - ✅ Contacts
   - ✅ Storage/Media

3. Enable exact alarms:
   - Tap the yellow banner in the app
   - OR: Settings → Apps → WhatsApp Scheduler → Schedule exact alarms → ON

### Step 6: Create Your First Task 🎉

1. Tap the **+** button (bottom right)
2. Enter a test message: "Hello from WhatsApp Scheduler!"
3. Tap **Add Contact** and select yourself or a friend
4. Choose **Custom Times**
5. Tap **Add Time** and pick a time 2 minutes from now
6. Tap **Save Task**

### Step 7: Wait for Notification ⏰

- At the scheduled time, you'll get a notification
- Tap it to open WhatsApp with your message ready
- Tap **Send** in WhatsApp

## 🎨 What You've Built

✨ **Features:**
- Modern Material Design 3 UI with WhatsApp theme
- Contact picker with search
- File attachments support
- Two scheduling modes (Custom Times & Repeat Interval)
- Room database for persistent storage
- Exact alarm scheduling
- Beautiful animations

🏗️ **Architecture:**
- MVVM pattern
- Jetpack Compose for UI
- Room for database
- Kotlin Coroutines for async
- AlarmManager for scheduling

## 📝 Next Steps

### For Development:
- Open any `.kt` file in VS Code to explore the code
- Modify colors in `Theme.kt` for custom branding
- Add features in `TaskEditorScreen.kt`

### For Testing:
```powershell
# View device logs
adb logcat | Select-String "WhatsApp"

# Uninstall app
adb uninstall com.whatsappscheduler.app

# Reinstall
adb install -r app\build\outputs\apk\debug\app-debug.apk
```

### Rebuild After Changes:
```powershell
# Clean and rebuild
.\gradlew.bat clean assembleDebug

# Then reinstall
adb install -r app\build\outputs\apk\debug\app-debug.apk
```

## 🔧 Troubleshooting

### Build fails with "Execution failed for task ':app:compileDebugKotlin'"
```powershell
# Clean the project
.\gradlew.bat clean

# Delete build folders
Remove-Item -Recurse -Force app\build
Remove-Item -Recurse -Force build

# Rebuild
.\gradlew.bat assembleDebug
```

### "Gradle wrapper not found"
The wrapper files are already created. If missing:
```powershell
gradle wrapper --gradle-version 8.2
```

### Device not detected
```powershell
# Restart ADB
adb kill-server
adb start-server
adb devices

# Check USB connection mode (should be "File transfer" or "PTP")
```

### App crashes on launch
```powershell
# Check logs
adb logcat -d | Select-String "AndroidRuntime"

# Common fixes:
# 1. Ensure WhatsApp is installed
# 2. Grant all permissions
# 3. Reinstall app
```

## 📱 Building Release APK (Optional)

For a production-ready APK:

1. Generate signing key:
```powershell
keytool -genkey -v -keystore my-release-key.jks -keyalg RSA -keysize 2048 -validity 10000 -alias my-key-alias
```

2. Update `app/build.gradle.kts` with signing config
3. Build:
```powershell
.\gradlew.bat assembleRelease
```

## 🎓 Learning Resources

- **Jetpack Compose**: https://developer.android.com/jetpack/compose
- **Room Database**: https://developer.android.com/training/data-storage/room
- **AlarmManager**: https://developer.android.com/training/scheduling/alarms
- **Material Design 3**: https://m3.material.io/

---

**Enjoy your WhatsApp Scheduler! 🎊**

Need help? Check the full README.md for detailed documentation.
