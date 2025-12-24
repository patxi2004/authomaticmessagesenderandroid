# WhatsApp Scheduler - Setup Verification Script
# Run this to check if your environment is ready to build

Write-Host "==================================" -ForegroundColor Cyan
Write-Host "WhatsApp Scheduler Setup Checker" -ForegroundColor Cyan
Write-Host "==================================" -ForegroundColor Cyan
Write-Host ""

$allGood = $true

# Check Java
Write-Host "Checking Java 17..." -NoNewline
try {
    $javaVersion = java -version 2>&1 | Select-String "version" | Select-Object -First 1
    if ($javaVersion -match "17\.") {
        Write-Host " ✓ Found" -ForegroundColor Green
        Write-Host "  $javaVersion" -ForegroundColor Gray
    } else {
        Write-Host " ✗ Wrong version" -ForegroundColor Red
        Write-Host "  Expected: Java 17, Found: $javaVersion" -ForegroundColor Yellow
        $allGood = $false
    }
} catch {
    Write-Host " ✗ Not found" -ForegroundColor Red
    Write-Host "  Install Java 17 from https://adoptium.net/" -ForegroundColor Yellow
    $allGood = $false
}

# Check JAVA_HOME
Write-Host "Checking JAVA_HOME..." -NoNewline
if ($env:JAVA_HOME) {
    Write-Host " ✓ Set" -ForegroundColor Green
    Write-Host "  $env:JAVA_HOME" -ForegroundColor Gray
} else {
    Write-Host " ✗ Not set" -ForegroundColor Red
    Write-Host "  Set JAVA_HOME to your JDK 17 installation path" -ForegroundColor Yellow
    $allGood = $false
}

# Check Android SDK
Write-Host "Checking ANDROID_HOME..." -NoNewline
if ($env:ANDROID_HOME) {
    Write-Host " ✓ Set" -ForegroundColor Green
    Write-Host "  $env:ANDROID_HOME" -ForegroundColor Gray
    
    # Check if SDK exists
    if (Test-Path $env:ANDROID_HOME) {
        Write-Host "  Android SDK directory exists ✓" -ForegroundColor Green
    } else {
        Write-Host "  ✗ Directory doesn't exist!" -ForegroundColor Red
        $allGood = $false
    }
} else {
    Write-Host " ✗ Not set" -ForegroundColor Red
    Write-Host "  Set ANDROID_HOME to your Android SDK path" -ForegroundColor Yellow
    $allGood = $false
}

# Check ADB
Write-Host "Checking ADB..." -NoNewline
try {
    $adbVersion = adb version 2>&1 | Select-String "Android Debug Bridge" | Select-Object -First 1
    if ($adbVersion) {
        Write-Host " ✓ Found" -ForegroundColor Green
        Write-Host "  $adbVersion" -ForegroundColor Gray
    }
} catch {
    Write-Host " ✗ Not found" -ForegroundColor Red
    Write-Host "  Add Android SDK platform-tools to PATH" -ForegroundColor Yellow
    $allGood = $false
}

# Check connected devices
Write-Host "Checking connected devices..." -NoNewline
try {
    $devices = adb devices | Select-String -Pattern "device$" | Measure-Object
    if ($devices.Count -gt 0) {
        Write-Host " ✓ $($devices.Count) device(s) connected" -ForegroundColor Green
        adb devices | Select-String -Pattern "device$" | ForEach-Object {
            Write-Host "  $_" -ForegroundColor Gray
        }
    } else {
        Write-Host " ⚠ No devices connected" -ForegroundColor Yellow
        Write-Host "  Connect your Galaxy S24 FE via USB and enable USB debugging" -ForegroundColor Yellow
    }
} catch {
    Write-Host " ✗ Cannot check" -ForegroundColor Red
}

# Check project files
Write-Host "Checking project files..." -NoNewline
$requiredFiles = @(
    "build.gradle.kts",
    "settings.gradle.kts",
    "gradlew.bat",
    "app\build.gradle.kts",
    "app\src\main\AndroidManifest.xml",
    "app\src\main\java\com\whatsappscheduler\app\MainActivity.kt"
)

$missingFiles = @()
foreach ($file in $requiredFiles) {
    if (-not (Test-Path $file)) {
        $missingFiles += $file
    }
}

if ($missingFiles.Count -eq 0) {
    Write-Host " ✓ All files present" -ForegroundColor Green
} else {
    Write-Host " ✗ Missing files" -ForegroundColor Red
    foreach ($file in $missingFiles) {
        Write-Host "  - $file" -ForegroundColor Yellow
    }
    $allGood = $false
}

# Summary
Write-Host ""
Write-Host "==================================" -ForegroundColor Cyan
if ($allGood) {
    Write-Host "✓ Setup Complete!" -ForegroundColor Green
    Write-Host ""
    Write-Host "You're ready to build! Run:" -ForegroundColor Cyan
    Write-Host "  .\gradlew.bat assembleDebug" -ForegroundColor White
    Write-Host ""
    Write-Host "Then install:" -ForegroundColor Cyan
    Write-Host "  adb install -r app\build\outputs\apk\debug\app-debug.apk" -ForegroundColor White
} else {
    Write-Host "✗ Setup Incomplete" -ForegroundColor Red
    Write-Host ""
    Write-Host "Please fix the issues above and run this script again." -ForegroundColor Yellow
    Write-Host "See README.md or QUICKSTART.md for detailed instructions." -ForegroundColor Yellow
}
Write-Host "==================================" -ForegroundColor Cyan
Write-Host ""

# Offer to set environment variables
if (-not $allGood) {
    Write-Host "Need help setting up? Common paths:" -ForegroundColor Cyan
    Write-Host "  JAVA_HOME: C:\Program Files\Eclipse Adoptium\jdk-17.0.x-hotspot" -ForegroundColor Gray
    Write-Host "  ANDROID_HOME: $env:LOCALAPPDATA\Android\sdk" -ForegroundColor Gray
    Write-Host ""
    Write-Host "To set for current session:" -ForegroundColor Cyan
    Write-Host '  $env:JAVA_HOME = "C:\Path\To\JDK17"' -ForegroundColor Gray
    Write-Host '  $env:ANDROID_HOME = "$env:LOCALAPPDATA\Android\sdk"' -ForegroundColor Gray
    Write-Host '  $env:PATH += ";$env:ANDROID_HOME\platform-tools"' -ForegroundColor Gray
}
