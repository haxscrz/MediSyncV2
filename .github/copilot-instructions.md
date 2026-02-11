# MediSync Android App Development Guide

This project is a comprehensive Kotlin Native Android application for medicine tracking and health management.

## Project Overview

**MediSync** is a complete Android app featuring:
- Medicine tracker with reminders
- QR code prescription scanner
- Pharmacy locator with maps
- Health tips and video recommendations
- User authentication (Email, Google, Facebook, Apple, Phone)
- Local database with Firebase sync
- Push notifications for medicine reminders

## Technology Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose (Material Design 3)
- **Architecture**: MVVM + Clean Architecture
- **Database**: Room + Firebase Firestore
- **Networking**: Retrofit + OkHttp
- **Dependency Injection**: Hilt
- **Authentication**: Firebase Auth
- **Build System**: Gradle 8.5
- **Minimum SDK**: API 24 (Android 7.0)
- **Target SDK**: API 34 (Android 14)

## Quick Start

### Prerequisites
1. Android Studio (Latest version)
2. Java Development Kit (JDK 17+)
3. Firebase Account
4. Google Cloud Account (for Maps API)

### Setup Steps

1. **Clone/Open Project**
   ```bash
   git clone https://github.com/yourusername/MediSync.git
   cd MediSync
   ```

2. **Firebase Configuration** (REQUIRED)
   - Create project at firebase.google.com
   - Download google-services.json
   - Place in: `app/google-services.json`

3. **Open in Android Studio**
   - Android Studio → File → Open → Select MediSync folder
   - Wait for Gradle sync

4. **Create Virtual Device**
   - Tools → Device Manager → Create Device
   - Select Pixel 5, Android 14 (API 34)
   - Launch emulator

5. **Run the App**
   - Select emulator in device dropdown
   - Click Run (Shift + F10)
   - Wait 2-3 minutes for first installation

## Project Structure

```
MediSync/
├── app/
│   ├── src/main/
│   │   ├── kotlin/com/medisync/
│   │   │   ├── MainActivity.kt
│   │   │   ├── MediSyncApplication.kt
│   │   │   ├── ui/
│   │   │   │   ├── screens/         ← UI Screens (5 main tabs)
│   │   │   │   ├── components/      ← Reusable UI components
│   │   │   │   └── theme/           ← Material Design 3 theme
│   │   │   ├── data/
│   │   │   │   ├── model/           ← Data models (Medicine, Pharmacy, etc)
│   │   │   │   ├── database/        ← Room DAOs and database
│   │   │   │   ├── network/         ← Retrofit API service
│   │   │   │   ├── remote/          ← Firebase service
│   │   │   │   └── repository/      ← Data repository layer
│   │   │   ├── domain/              ← Business logic interfaces
│   │   │   ├── viewmodel/           ← MVVM ViewModels
│   │   │   ├── di/                  ← Hilt dependency injection
│   │   │   ├── services/            ← Background services (Notifications)
│   │   │   └── util/                ← Utility functions
│   │   ├── res/
│   │   │   ├── values/
│   │   │   │   ├── strings.xml      ← App text strings
│   │   │   │   ├── colors.xml       ← Color palette
│   │   │   │   └── themes.xml       ← Theme styles
│   │   │   └── drawable/            ← Images and icons
│   │   └── AndroidManifest.xml      ← App manifest
│   ├── build.gradle.kts             ← App dependencies
│   └── google-services.json         ← Firebase config (DOWNLOAD REQUIRED)
├── build.gradle.kts                 ← Project build config
├── settings.gradle.kts              ← Project modules
├── gradle.properties                ← Gradle settings
├── README.md                        ← Project documentation
├── SETUP_GUIDE.md                   ← Detailed setup instructions
├── QUICK_REFERENCE.md               ← Command reference
├── API_INTEGRATION_GUIDE.md          ← Backend API setup
├── FEATURES.md                      ← Complete feature list
├── .gitignore                       ← Git ignore rules
├── setup.bat                        ← Windows setup script
└── setup.sh                         ← Mac/Linux setup script
```

## Key Features

### 1. Authentication
- Email/Password signup and login
- Password reset via email
- Firebase authentication
- Social login ready (Google, Facebook, Apple, Phone)

### 2. Medicine Tracker
- Add medicines manually
- Set dosage and frequency
- Create custom schedules
- Mark medicines as taken
- View history and statistics

### 3. QR Code Prescriptions
- Scan prescription QR codes
- Decode custom MediSync format
- Auto-populate medicine information
- Store prescription data

### 4. Pharmacy Locator
- Find nearby pharmacies via GPS
- Display pharmacy details
- Show operating hours
- Integrated Google Maps
- Call and directions

### 5. Health Content
- Personalized health video recommendations
- Multi-platform support (YouTube, TikTok, Facebook)
- Health tips and articles
- Content based on prescriptions

### 6. User Profile
- Personal information management
- Medical history tracking
- Preferences and settings
- Account management

## Development Guidelines

### Code Style
- Follow Kotlin conventions
- Use MVVM architecture
- Keep functions small and focused
- Comment complex logic

### Testing
- Test on multiple API levels (24+)
- Test on various screen sizes
- Test with poor network conditions
- Check battery consumption

### Before Committing
- Run `./gradlew build`
- Run `./gradlew lint`
- Format code: Ctrl + Shift + F
- Remove unused imports: Ctrl + Alt + O

## Important Files to Customize

| File | Purpose |
|------|---------|
| `api/build.gradle.kts` | Add/update dependencies |
| `app/src/main/res/values/colors.xml` | Change color scheme |
| `app/src/main/res/values/strings.xml` | Update app strings |
| `app/src/main/kotlin/com/medisync/di/AppModule.kt` | Update API endpoints |
| `app/src/main/AndroidManifest.xml` | Update permissions |

## Common Tasks

### Adding a New Screen
1. Create file in `ui/screens/`
2. Create corresponding ViewModel
3. Add route to navigation
4. Add navigation item

### Adding a New Database Entity
1. Create entity class in `data/model/`
2. Create DAO interface in `data/database/`
3. Add to Database class
4. Run migration

### Adding a New API Endpoint
1. Add method to `MediSyncApiService`
2. Create ViewModel for data
3. Create UI screen for display

## Debugging Tips

### View Logs
```bash
./gradlew tasks app | grep build
adb logcat | grep medisync
```

### Common Issues
- **Gradle fails**: Run `./gradlew clean` first
- **App crashes**: Check logcat for Firebase errors
- **No emulator**: Create new device in Device Manager
- **Slow build**: Increase Gradle heap in gradle.properties

## API Configuration

### Update Backend URL
File: `app/src/main/kotlin/com/medisync/di/AppModule.kt`

Change this line:
```kotlin
.baseUrl("https://your-api-server.com/")
```

### Firebase Setup
- [Firebase Console](https://console.firebase.google.com/)
- Enable Authentication methods
- Set up Firestore database
- Configure security rules

### Google Maps API
- [Google Cloud Console](https://console.cloud.google.com/)
- Enable Maps SDK for Android
- Create API key
- Add SHA-1 fingerprint

## Build Variants

### Debug Build
- Full logging enabled
- Debuggable
- Longer build time
```bash
./gradlew assembleDebug
```

### Release Build
- Optimized
- Minified
- Requires signing
```bash
./gradlew assembleRelease
```

## Documentation Resources

- **README.md**: Project overview
- **SETUP_GUIDE.md**: Complete setup instructions (10 parts)
- **QUICK_REFERENCE.md**: Commands and keyboard shortcuts
- **API_INTEGRATION_GUIDE.md**: Backend API setup (Python/Node examples)
- **FEATURES.md**: Detailed feature documentation

## Support & Help

1. Check the appropriate documentation file
2. Search in Android Studio: Help → Find Action (Ctrl + Shift + A)
3. Check logcat for error messages
4. Review test code for usage examples

## Performance Considerations

- Use x86_64 emulator for faster testing
- Allocate 2-4GB RAM to emulator
- Use hardware graphics acceleration
- Minimize logs in production build
- Implement pagination for large lists
- Cache frequently accessed data

## Security Checklist

- [ ] Never commit `google-services.json` carelessly
- [ ] Store API keys in `local.properties`
- [ ] Use HTTPS for all network calls
- [ ] Implement Firestore security rules
- [ ] Validate user input
- [ ] Don't log sensitive data
- [ ] Review permissions carefully

## Git Workflow

```bash
# Create feature branch
git checkout -b feature/medicine-reminder

# Make changes and commit
git add .
git commit -m "Add medicine reminder feature"

# Push to GitHub
git push origin feature/medicine-reminder

# Create Pull Request on GitHub
```

## Next Steps

1. ✅ Project created and configured
2. ⏳ Download google-services.json from Firebase
3. ⏳ Add Google Maps API key to AndroidManifest.xml
4. ⏳ Set up backend API endpoints
5. ⏳ Implement advanced features
6. ⏳ Test on physical devices
7. ⏳ Prepare for Play Store release

## Useful Commands

```bash
# Clean and build
./gradlew clean build

# Run tests
./gradlew test

# Check for errors
./gradlew lint

# Install on device
./gradlew installDebug

# Create release APK
./gradlew assembleRelease

# Generate report
./gradlew build --profile
```

## Additional Resources

- [Kotlin Language](https://kotlinlang.org/docs/home.html)
- [Android Developers](https://developer.android.com/)
- [Jetpack Compose](https://developer.android.com/jetpack/compose)
- [Firebase Docs](https://firebase.google.com/docs)
- [Material Design 3](https://m3.material.io/)

---

**Status**: ✅ Complete and ready for development

**Last Updated**: February 11, 2026

**Maintained by**: Development Team
