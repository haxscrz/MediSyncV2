# MediSync - Step-by-Step Setup Guide for Android Studio

This guide will walk you through setting up MediSync from scratch and running it on an Android emulator.

## Part 1: Prerequisites Installation

### Step 1: Install Java Development Kit (JDK)

**Windows:**
1. Download JDK 17 from [Oracle](https://www.oracle.com/java/technologies/downloads/)
2. Run the installer
3. Follow the installation wizard
4. Note the installation path (usually `C:\Program Files\Java\jdk-17`)

**Mac/Linux:**
```bash
# Using Homebrew (Mac)
brew install openjdk@17

# Using apt (Linux)
sudo apt-get install openjdk-17-jdk
```

### Step 2: Install Android Studio

1. Download [Android Studio](https://developer.android.com/studio)
2. Run the installer
3. Complete the setup wizard
4. When asked to install Android SDK, accept the defaults

### Step 3: Configure Android Studio

1. Open Android Studio
2. Go to **File** → **Settings** (Windows) / **Preferences** (Mac)
3. Navigate to **SDK Manager**
4. Install the following:
   - **SDK Platforms**: Android 14 (API 34) - **REQUIRED**
   - **Android 13 (API 33)** onwards for better compatibility
   - **Build Tools**: 34.0.0
   - **System Images**: Select `x86_64` for emulator (or `arm64-v8a`)

This may take 5-10 minutes to download.

## Part 2: Project Setup

### Step 1: Clone/Open Project

```bash
# If you cloned from git
git clone https://github.com/yourusername/MediSync.git
cd MediSync

# Open in Android Studio
# File → Open → Select the MediSync folder
```

### Step 2: Gradle Sync

1. Android Studio will automatically start syncing Gradle dependencies
2. Wait for the sync to complete (may take 2-3 minutes on first run)
3. Check bottom right for "Gradle sync completed successfully"

If sync fails:
```bash
# In terminal/PowerShell
cd MediSync
./gradlew clean
./gradlew build
```

### Step 3: Firebase Configuration

**IMPORTANT**: Without this step, the app won't work!

1. Go to [Firebase Console](https://console.firebase.google.com/)
2. Click "Create project"
   - Enter "MediSync"
   - Enable Google Analytics (optional)
   - Click "Create"
3. In project dashboard, click the Android icon
4. Register Android app:
   - Package name: `com.medisync`
   - App nickname: `MediSync` (optional)
   - Debug SHA-1: [Get this from Step 4 below]
5. Download `google-services.json`
6. Drag and drop it into the `app/` folder (or paste at `MediSync/app/google-services.json`)

**To get Debug SHA-1:**
```bash
./gradlew signingReport
```
Look for the line showing `SHA1: XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX`

## Part 3: Android Emulator Setup

### Step 1: Create a Virtual Device

1. Open Android Studio
2. Click **Tools** → **Device Manager** (or AVD Manager icon)
3. Click **Create Device**
4. Select **Pixel 5** (recommended - balances performance and features)
5. Click **Next**
6. Choose **Android 14 (API 34)** or higher
   - Recommended: `x86_64` (faster emulation on most computers)
   - Alternative: `arm64-v8a` (more realistic but slower)
7. Click **Next**
8. Name it **"Pixel_5_API_34"**
9. Configure:
   - **RAM**: 2048 MB (2 GB) minimum
   - **VM Heap**: 512 MB
   - **Internal Storage**: 40 GB
10. Click **Finish**

### Step 2: Launch Emulator

1. In Device Manager, find your created device
2. Click the **Play** button to launch it
3. Wait for the emulator to fully boot (1-2 minutes)

**The home screen will appear when ready.**

## Part 4: Running the App

### Step 1: Select Device

1. In Android Studio, at the top, you'll see a device selector dropdown
2. Make sure your emulator is shown and selected
3. If not visible, check that the emulator is running

### Step 2: Run the App

**Using Android Studio UI:**
1. Click **Run** → **Run 'app'** (or press Shift + F10)
2. Android Studio will:
   - Build the app (1-2 minutes first time)
   - Install on emulator
   - Launch the app

**Using Terminal:**
```bash
./gradlew installDebug
adb shell am start -n com.medisync/com.medisync.MainActivity
```

### Step 3: Wait for Installation

First run may take 3-5 minutes. You'll see:
1. Build output in console
2. "Installing APK..." message
3. App launch on emulator

## Part 5: Testing on Emulator

### Available Emulator Features

- ✅ **Camera**: You can test QR code scanner
- ✅ **GPS**: Mock location available
- ✅ **Storage**: Full file system access
- ✅ **Keyboard**: Physical keyboard input
- ✅ **Sensors**: Accelerometer, gyroscope

### Test GPS/Location (for Pharmacy Locator)

1. In emulator, open **Settings** → **Apps** → **Permissions**
2. Grant location permission to MediSync
3. From Android Studio, click **Extended Controls** (⋯ button)
4. Select **Location** tab
5. Enter test coordinates:
   - **Latitude**: 10.3156 (Manila)
   - **Longitude**: 123.8854
6. Click **Set Location**

### Test Camera (for QR Scanner)

1. The emulator simulates a front camera
2. Grant camera permission to the app
3. When app opens QR scanner, it will open the emulator "camera"
4. You can upload an image through the emulator's virtual camera

## Part 6: Logs and Debugging

### View App Logs

1. In Android Studio, go to **Logcat** (bottom window)
2. Filter by package: search for "medisync" or "MediSync"
3. You'll see all app logs

### Debug Mode

1. Set a breakpoint by clicking left margin next to code
2. Run in debug mode: **Run** → **Debug 'app'** (Shift + F9)
3. Execution will pause at breakpoint
4. Step through code with buttons or F10 (Step Over), F11 (Step Into)

## Part 7: API Configuration (Important!)

### Update API Endpoint

Edit [app/src/main/kotlin/com/medisync/di/AppModule.kt](app/src/main/kotlin/com/medisync/di/AppModule.kt):

Find this line:
```kotlin
.baseUrl("https://api.medisync.example.com/")
```

Replace with your actual API server URL:
```kotlin
.baseUrl("https://your-api-server.com/")
```

**For Development**: You can use a local server:
```kotlin
.baseUrl("http://192.168.1.100:3000/") // Local machine IP
```

### Firebase Database Setup

1. In [Firebase Console](https://console.firebase.google.com/), select your MediSync project
2. Go to **Firestore Database**
3. Click **Create Database**
4. Choose **Start in test mode** (for development)
5. Select region (closest to you)
6. Done!

The app can now store data in Firebase.

## Part 8: Troubleshooting Common Issues

### Issue: "Gradle sync failed"
**Solution:**
```bash
./gradlew clean
./gradlew build
# If still fails, invalidate and restart Android Studio:
# File → Invalidate Caches → Invalidate and Restart
```

### Issue: "google-services.json not found"
**Solution:**
1. Download from Firebase Console again
2. Place in: `MediSync/app/google-services.json`
3. Sync Gradle

### Issue: "Emulator won't start"
**Solution:**
- Close all emulators first: `adb emu kill all`
- Try creating a new device with 2GB RAM minimum
- Check if CPU virtualization is enabled in BIOS

### Issue: "App crashes on launch"
**Solution:**
1. Check logs: **Logcat** → search "MediSync"
2. Most common: Missing `google-services.json`
3. Grant app permissions in Settings → Apps

### Issue: "No emulator devices found"
**Solution:**
1. Go to **Tools** → **Device Manager**
2. Click **Create Device**
3. Follow emulator setup above

### Issue: "Network not working in emulator"
**Solution:**
- Emulator uses host network
- Make sure your dev machine has internet
- Restart emulator
- Restart Android Studio

## Part 9: Build & Run Commands Reference

```bash
# Build the project
./gradlew build

# Run on emulator
./gradlew installDebug
adb shell am start -n com.medisync/com.medisync.MainActivity

# Build debug APK (you can install manually)
./gradlew assembleDebug
# APK location: app/build/outputs/apk/debug/app-debug.apk

# Build release APK
./gradlew assembleRelease

# Clean build
./gradlew clean build

# Run tests
./gradlew test

# Check lint errors
./gradlew lint
```

## Part 10: Sample Test Credentials

Use these for testing (Firebase Auth required):

**Email Account:**
- Email: `test@medisync.com`
- Password: `TestPassword123!`

**Test Medical Condition:**
- Condition: `Hypertension`
- Medicines: `Aspirin, Metoprolol`

**Test QR Code Data:**
```json
{
  "prescriptionId": "RX123456789",
  "medicines": [
    {
      "name": "Aspirin",
      "dosage": "500mg",
      "frequency": "Twice daily",
      "duration": "2 weeks"
    }
  ],
  "patientName": "Test Patient",
  "doctorName": "Dr. Test",
  "issueDate": 1707436800000,
  "expiryDate": 1710028800000
}
```

## Part 11: Next Steps

After successful setup:

1. **Customize UI**: Edit screens in `app/src/main/kotlin/com/medisync/ui/screens/`
2. **Add Features**: Create new screens and ViewModels
3. **Set up Backend**: Implement APIs as per [API_INTEGRATION_GUIDE.md](API_INTEGRATION_GUIDE.md)
4. **Test Thoroughly**: Run on different API levels and devices
5. **Prepare for Release**: Follow [Android Publish Guide](https://developer.android.com/studio/publish)

## Part 12: Performance Tips

- **Faster Emulator**: Use `x86_64` ABI instead of `arm64-v8a`
- **More RAM**: Allocate 4GB+ if you have it
- **Graphics**: Use "Hardware" graphics (not "Software")
- **Snapshots**: Use emulator snapshots to save boot time

## Support & Resources

- **Android Studio Help**: Help → Android Studio Help (in app)
- **Firebase Docs**: https://firebase.google.com/docs
- **Android Developer Docs**: https://developer.android.com/docs
- **Project README**: Check [README.md](README.md)

---

**Congratulations!** Your MediSync app is now running on Android Studio emulator. 🎉

Feel free to explore the app, test features, and make customizations!
