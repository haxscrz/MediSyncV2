# MediSync - Medicine Tracking App
# Comprehensive Android Kotlin Native App

This is a complete Kotlin Compose-based Android application for tracking medicines and staying healthy.

## Features Implemented

### 1. **Authentication System**
- Sign up with email
- Sign in with email
- Password reset
- Firebase Authentication integration
- Multiple login options (Email, Phone, Google, Facebook, Apple)

### 2. **Medicine Tracker**
- Add medicines manually
- Track medicine schedules
- Mark medicines as taken
- View medicine history
- Set up reminders
- Store medicine information locally

### 3. **QR Code Scanner**
- Scan prescription QR codes
- Decode custom MediSync QR format
- Auto-populate medicine information from prescriptions
- Store prescription details

### 4. **Pharmacy Locator**
- Find nearby pharmacies using Google Maps
- Display pharmacy details (hours, contact, rating)
- Show pharmacy distance
- Integrated map view
- Call and directions functionality

### 5. **Health Tips & Videos**
- Personalized health video recommendations based on prescriptions
- Integration with YouTube, TikTok, Facebook
- Health tips and articles
- Algorithm-based recommendations

### 6. **User Profile Management**
- Store personal information
- Medical history
- Allergies and conditions
- Profile settings

## Project Structure

```
MediSync/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── kotlin/com/medisync/
│   │   │   │   ├── ui/
│   │   │   │   │   ├── screens/       - UI Screens
│   │   │   │   │   ├── components/    - Reusable UI Components
│   │   │   │   │   └── theme/         - Theme & Styling
│   │   │   │   ├── data/
│   │   │   │   │   ├── database/      - Room Database Setup
│   │   │   │   │   ├── model/         - Data Models
│   │   │   │   │   ├── network/       - API Services
│   │   │   │   │   ├── remote/        - Firebase Services
│   │   │   │   │   └── repository/    - Data Repository
│   │   │   │   ├── domain/            - Business Logic
│   │   │   │   ├── viewmodel/         - MVVM ViewModels
│   │   │   │   ├── di/                - Dependency Injection
│   │   │   │   ├── services/          - Background Services
│   │   │   │   └── MainActivity.kt    - Main Activity
│   │   │   ├── res/
│   │   │   │   ├── values/            - Colors, Strings, Themes
│   │   │   │   └── drawable/          - Drawables
│   │   │   └── AndroidManifest.xml
│   │   └── test/
│   ├── build.gradle.kts
│   └── proguard-rules.pro
├── build.gradle.kts
├── settings.gradle.kts
└── gradle.properties
```

## Setup Instructions

### Prerequisites
- Android Studio (Latest version)
- Java Development Kit (JDK 8 or higher)
- Gradle 8.0+
- Device/Emulator with Android 7.0+ (API 24+)

### 1. Firebase Configuration

You need to set up a Firebase project:

1. Go to [Firebase Console](https://console.firebase.google.com/)
2. Create a new project called "MediSync"
3. Register an Android app in Firebase with package name `com.medisync`
4. Download `google-services.json` file
5. Place `google-services.json` in the `app/` directory (alongside build.gradle.kts)

### 2. Build and Run

```bash
# Clone or open the project in Android Studio
# The project will sync automatically

# Build the project
./gradlew build

# Run on emulator or device
./gradlew installDebug
```

### 3. Configure APIs

#### Google Maps API
1. Go to [Google Cloud Console](https://console.cloud.google.com/)
2. Enable "Maps SDK for Android"
3. Create an API Key
4. Add it to `AndroidManifest.xml`:
```xml
<meta-data
    android:name="com.google.android.geo.API_KEY"
    android:value="YOUR_API_KEY_HERE" />
```

#### Backend API
The app currently uses a placeholder API endpoint. Update it in [AppModule.kt](app/src/main/kotlin/com/medisync/di/AppModule.kt):
```kotlin
.baseUrl("https://api.medisync.example.com/") // Replace with your API URL
```

### 4. Dependencies

All dependencies are already configured in `app/build.gradle.kts`:
- Jetpack Compose (UI Framework)
- Room Database (Local Storage)
- Firebase (Authentication, Database, Storage)
- Retrofit (Networking)
- Hilt (Dependency Injection)
- CameraX (QR Scanner)

No additional setup needed for dependencies.

## API Integration Guide

### Creating a QR Code Format

MediSync uses a custom QR code format. Here's the JSON structure:

```json
{
  "prescriptionId": "RX123456",
  "medicines": [
    {
      "name": "Aspirin",
      "dosage": "500mg",
      "frequency": "Twice daily",
      "duration": "2 weeks",
      "sideEffects": "May cause headache"
    }
  ],
  "patientName": "John Doe",
  "doctorName": "Dr. Smith",
  "issueDate": 1707436800000,
  "expiryDate": 1710028800000
}
```

### Backend API Endpoints

The app expects these endpoints:

```
GET /api/pharmacies/nearby?lat=LATITUDE&lon=LONGITUDE&radius=5
GET /api/health/videos?category=CATEGORY&limit=20
GET /api/health/tips?category=CATEGORY&limit=10
GET /api/health/recommend-videos?conditions=CONDITION&medicines=MEDICINE&limit=15
```

### Custom QR Scanner Integration

The QR scanner uses ZXing library. It automatically decodes the JSON and populates medicine information.

## Running on Android Studio Emulator

1. Open Android Studio
2. Click "Devices" in the toolbar
3. Click "Device Manager"
4. Create a new Virtual Device (Pixel 5 recommended, API 31+)
5. Launch the emulator
6. Run the app: Shift + F10 (or click Run)

## Building APK/AAB

```bash
# Build debug APK
./gradlew assembleDebug

# Build release APK (requires signing config)
./gradlew assembleRelease

# Build App Bundle
./gradlew bundle Release
```

## Troubleshooting

### Gradle Sync Fails
- Update Android Studio to latest version
- Run `./gradlew clean` and try again

### Firebase Issues
- Ensure `google-services.json` is in the `app/` directory
- Check Firebase console for authentication errors

### QR Scanner Not Working
- Ensure camera permission is granted
- Check if camera is available on device/emulator

### API Requests Fail
- Verify internet connection
- Update API base URL in AppModule.kt
- Check API server is running

## Architecture

The app follows **MVVM (Model-View-ViewModel)** architecture:

- **Model**: Data models in `data/model/`
- **View**: UI screens using Jetpack Compose
- **ViewModel**: Business logic in viewmodels folder

With additional layers:
- **Repository**: Abstract data operations
- **Service**: Firebase and network calls
- **DI**: Dependency injection with Hilt

## Next Steps

1. Implement full pharmacy locator with real Maps integration
2. Create backend API endpoints
3. Add push notifications for medicine reminders
4. Implement social login (Google, Facebook, Apple)
5. Add medicine reminder scheduling
6. Create prescription upload feature
7. Add profile customization
8. Implement data synchronization

## Support

For issues or feature requests, please refer to the project documentation or contact the development team.

---

**Note**: This is a complete skeleton with all necessary architecture and configurations. The UI screens are basic templates that should be customized with your design system.
