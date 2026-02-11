# MediSync - Quick Reference Guide

## Essential Commands

### Building
```bash
# Full clean build
./gradlew clean build

# Debug build
./gradlew assembleDebug

# Release build (requires signing)
./gradlew assembleRelease

# Check for errors
./gradlew lint
```

### Running
```bash
# Install and run (requires connected device/emulator)
./gradlew installDebug
adb shell am start -n com.medisync/com.medisync.MainActivity

# Debug mode
./gradlew installDebug
adb shell am start -D -n com.medisync/com.medisync.MainActivity
```

### Important Paths

| File | Purpose |
|------|---------|
| `app/build.gradle.kts` | App dependencies and build config |
| `build.gradle.kts` | Project-wide build config |
| `settings.gradle.kts` | Project structure |
| `app/src/main/AndroidManifest.xml` | App permissions and activities |
| `app/src/main/res/values/strings.xml` | App strings (text) |
| `app/src/main/res/values/colors.xml` | App colors |
| `gradle.properties` | Gradle settings |

### Key File Locations

```
MediSync/
├── app/
│   ├── src/main/
│   │   ├── kotlin/com/medisync/
│   │   │   ├── MainActivity.kt          ← App entry point
│   │   │   ├── ui/screens/              ← UI screens
│   │   │   ├── data/model/              ← Data models
│   │   │   ├── data/database/           ← Room database
│   │   │   ├── data/repository/         ← Data access
│   │   │   ├── viewmodel/               ← Business logic
│   │   │   └── di/                      ← Dependency injection
│   │   ├── res/
│   │   │   ├── values/strings.xml       ← Text strings
│   │   │   ├── values/colors.xml        ← Colors
│   │   │   └── drawable/                ← Images/Icons
│   │   └── AndroidManifest.xml          ← Permissions
│   ├── build.gradle.kts                 ← Dependencies
│   └── google-services.json             ← Firebase config (download from Firebase)
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── README.md                            ← Project overview
├── SETUP_GUIDE.md                       ← Detailed setup
├── API_INTEGRATION_GUIDE.md             ← API setup
└── QUICK_REFERENCE.md                   ← This file
```

## Common Changes

### Add a String Resource
Edit: `app/src/main/res/values/strings.xml`
```xml
<string name="my_string">My Text</string>
```
Use in code: `stringResource(R.string.my_string)`

### Add a Color
Edit: `app/src/main/res/values/colors.xml`
```xml
<color name="my_color">#FF6B6B</color>
```
Use in code: `colorResource(R.color.my_color)`

### Add a Dependency
Edit: `app/build.gradle.kts`
```kotlin
dependencies {
    implementation("group:artifact:version")
}
```

### Add a Permission
Edit: `app/src/main/AndroidManifest.xml`
```xml
<uses-permission android:name="android.permission.PERMISSION_NAME" />
```

## Debugging

### View Logs
```bash
# All logs from app
adb logcat | grep medisync

# Clear logs
adb logcat -c

# Save logs to file
adb logcat > logs.txt
```

### Emulator Commands
```bash
# List devices
adb devices

# Connect to emulator
adb connect emulator name

# Set GPS location
adb emu geo fix 10.3156 123.8854

# Take screenshot
adb shell screencap -p /sdcard/screenshot.png
adb pull /sdcard/screenshot.png

# Record video
adb shell screenrecord /sdcard/video.mp4
```

## Version Info

| Component | Version |
|-----------|---------|
| Android SDK | 34 |
| Kotlin | 1.9.20 |
| Compose | 1.6.0 |
| Firebase BOM | 32.7.0 |
| Gradle | 8.5 |
| JDK | 8+ |

## Keyboard Shortcuts (Android Studio)

| Shortcut | Action |
|----------|--------|
| Shift + F10 | Run app |
| Shift + F9 | Debug app |
| Ctrl + K | Commit to Git |
| Ctrl + Shift + K | Push to Git |
| Ctrl + Alt + O | Optimize imports |
| Ctrl + Shift + F | Format code |
| Alt + Enter | Show intentions |

## Firebase Console Links

- [Projects](https://console.firebase.google.com/)
- [Authentication Rules](https://console.firebase.google.com/project/_/authentication/rules)
- [Firestore Rules](https://console.firebase.google.com/project/_/firestore/rules)
- [Realtime Database](https://console.firebase.google.com/project/_/database)

Replace `_` with your Firebase project ID.

## Mobile Testing Tips

### Test on Real Device
1. Enable Developer Mode: Settings → About Phone → Build number (tap 7 times)
2. Enable USB Debugging: Settings → Developer options → USB Debugging
3. Connect via USB
4. Run: `./gradlew installDebug`

### Test Different Screen Sizes
1. Device Manager → Create Device
2. Choose different Pixel models
3. Or run on physical devices of different sizes

### Performance Testing
```bash
# Monitor battery usage
adb shell dumpsys battery

# Check memory usage
adb shell dumpsys meminfo com.medisync

# Monitor CPU usage
adb shell top
```

## Useful Links

- [Android Developers](https://developer.android.com/)
- [Firebase Documentation](https://firebase.google.com/docs)
- [Jetpack Compose](https://developer.android.com/jetpack/compose)
- [Kotlin Documentation](https://kotlinlang.org/docs)
- [Material Design 3](https://m3.material.io/)

## Troubleshooting Quick Fixes

| Issue | Fix |
|-------|-----|
| Gradle sync fails | `./gradlew clean` then retry |
| APK won't install | Clear app: `adb shell pm clear com.medisync` |
| Emulator too slow | Use x86_64 ABI, allocate more RAM |
| App crashes on start | Check logcat for Firebase errors |
| Camera not working | Grant permission in Settings |
| Location not working | Mock location in Emulator settings |

## Important Notes

⚠️ **Before Release**
- [ ] Update version in `build.gradle.kts`
- [ ] Set `minifyEnabled = true` for release
- [ ] Test on multiple devices/APIs
- [ ] Update README with release notes
- [ ] Create signed APK/AAB for Play Store

🔐 **Security Checklist**
- [ ] Never commit API keys to Git
- [ ] Use `.gitignore` to exclude sensitive files
- [ ] Rotate Firebase API keys regularly
- [ ] Enable SHA-1 fingerprinting verification
- [ ] Follow Firebase security rules

📱 **Testing Checklist**
- [ ] Test on Android 7.0+ (API 24+)
- [ ] Test on different screen sizes
- [ ] Test with poor network conditions
- [ ] Test with location disabled
- [ ] Test with camera disabled
- [ ] Check battery consumption
- [ ] Check memory leaks

---

For more information, see [README.md](README.md), [SETUP_GUIDE.md](SETUP_GUIDE.md), or [API_INTEGRATION_GUIDE.md](API_INTEGRATION_GUIDE.md).
