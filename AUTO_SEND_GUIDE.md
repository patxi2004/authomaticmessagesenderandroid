# WhatsApp Scheduler - Auto-Send Setup Guide

## ✅ Updates Applied

Your app has been updated with two major improvements:

### 1. ✨ Attachment Support
- Images, videos, and documents now work!
- The app uses Android's Share Intent to properly send attachments with your message
- Multiple attachments are supported

### 2. 🤖 Automatic Sending
- Messages are sent **automatically** without your interaction
- Uses Android's Accessibility Service to tap the Send button for you
- Works completely in the background

---

## 📱 Setup Instructions

### Step 1: Enable Auto-Send Service

1. **Open the app** on your phone
2. You'll see a **blue banner** that says "Auto-Send"
3. Tap **"Enable"** on the banner
4. This opens **Settings → Accessibility**
5. Scroll down and find **"WhatsApp Scheduler"**
6. Tap it and toggle **ON**
7. Confirm any prompts

**Or manually:**
- Settings → Accessibility → Downloaded apps
- Find "WhatsApp Scheduler"
- Toggle it ON

### Step 2: Test It!

1. **Create a task** in the app:
   - Tap the **+** button
   - Enter a message: "Testing auto-send!"
   - Tap the 📎 icon to **attach an image**
   - Select a contact (yourself for testing)
   - Set time for **2 minutes from now**
   - Tap **Save Task**

2. **Wait for the scheduled time**:
   - You'll get a notification
   - Tap it → WhatsApp opens
   - **Watch the magic!** 🎉
   - The app will automatically:
     - Fill in your message
     - Attach your image
     - Tap the Send button
     - Close WhatsApp

---

## 🎯 How It Works

### Attachments
- When you attach files in the app, they're saved with the task
- At the scheduled time, the app opens WhatsApp with ACTION_SEND intent
- WhatsApp receives both the message AND the attachments
- The accessibility service then taps Send

### Auto-Send Accessibility Service
The service:
- Only activates when WhatsApp is open
- Looks for the "Send" button
- Taps it automatically
- Returns home after sending
- **Privacy:** Only monitors WhatsApp, nothing else

---

## ⚙️ Settings & Permissions

You need **three permissions** for full functionality:

1. ✅ **Exact Alarms** (yellow banner)
   - For precise minute scheduling
   - Settings → Apps → WhatsApp Scheduler → Schedule exact alarms

2. ✅ **Accessibility Service** (blue banner)
   - For auto-sending
   - Settings → Accessibility → WhatsApp Scheduler

3. ✅ **Standard Permissions** (at first launch)
   - Notifications
   - Contacts
   - Storage/Media

---

## 🔍 Troubleshooting

### Auto-Send Not Working?

1. **Check accessibility is ON:**
   - Settings → Accessibility → WhatsApp Scheduler
   - Should show "On"

2. **Battery optimization:**
   - Settings → Apps → WhatsApp Scheduler → Battery
   - Set to "Unrestricted"

3. **Refresh the app:**
   - Tap the refresh icon (top right)
   - Blue banner should disappear if enabled

### Attachments Not Sending?

1. **Check file permissions:**
   - Settings → Apps → WhatsApp Scheduler → Permissions
   - Storage should be allowed

2. **Try different file types:**
   - Images: .jpg, .png
   - Videos: .mp4
   - Documents: .pdf

3. **File size:**
   - WhatsApp has limits (16MB for videos, 100MB for documents)
   - Try smaller files first

### Message Not Auto-Sending?

1. **Test manually first:**
   - Disable accessibility
   - Tap notification → WhatsApp opens
   - Verify message and attachment are there
   - If not, the alarm isn't passing data correctly

2. **WhatsApp UI changed?**
   - The accessibility service looks for the Send button
   - If WhatsApp updates their UI, it might break
   - Check for app updates

---

## 🎨 Features Summary

✅ **Automatic Message Sending**
- No manual tapping required
- Works in background
- Closes WhatsApp after sending

✅ **Full Attachment Support**
- Images from gallery
- Videos
- Documents
- Multiple attachments per message

✅ **Smart Notifications**
- Shows "(Auto-send enabled)" in notification
- Tap to send if you want to review first
- Auto-dismiss after sending

✅ **Reliable Scheduling**
- Exact alarm support
- Survives phone restarts
- Battery-optimized

---

## ⚠️ Important Notes

### Privacy & Security
- The accessibility service **only interacts with WhatsApp**
- It's triggered only when you have a scheduled message
- No data is collected or transmitted
- Open source - check the code yourself!

### WhatsApp Terms
- WhatsApp officially doesn't support third-party automation
- This app uses accessibility services (intended for disabled users)
- Use responsibly and don't spam
- For personal use only

### Limitations
- **Single recipient at a time** (opens first contact)
- **Requires accessibility permission** (some users may be uncomfortable)
- **May break with WhatsApp updates** (if UI changes)
- **WhatsApp must be installed and logged in**

---

## 🔄 What Changed from Previous Version

### Before (Manual Send):
1. Notification appears
2. You tap notification
3. WhatsApp opens with message
4. **You tap Send**
5. Done

### Now (Auto-Send):
1. Notification appears
2. You tap notification (or wait, it auto-opens)
3. WhatsApp opens with message + attachments
4. **App automatically taps Send for you!**
5. WhatsApp closes, returns to home
6. Done! ✨

---

## 🎉 You're All Set!

Your WhatsApp Scheduler now:
- ✅ Sends messages automatically
- ✅ Includes attachments
- ✅ Works completely hands-free
- ✅ Returns control after sending

**Enjoy your fully automated WhatsApp messaging!** 🚀

---

## 📞 Quick Reference

| Action | Location |
|--------|----------|
| Enable Auto-Send | Settings → Accessibility → WhatsApp Scheduler |
| Add Attachments | Task Editor → 📎 icon (top right) |
| Check Status | Home Screen → Tap refresh icon |
| Battery Settings | Settings → Apps → WhatsApp Scheduler → Battery → Unrestricted |
| View Logs | Terminal: `adb logcat \| Select-String "Accessibility"` |

**Need help? Check the blue/yellow banners in the app - they guide you!**
