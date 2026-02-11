# MediSync - Comprehensive Feature Guide

This document outlines all features implemented in the MediSync Android application.

## 📋 Table of Contents

1. [Authentication](#authentication)
2. [Medicine Tracker](#medicine-tracker)
3. [QR Code Scanner](#qr-code-scanner)
4. [Pharmacy Locator](#pharmacy-locator)
5. [Health Content](#health-content)
6. [User Profile](#user-profile)
7. [Database & Storage](#database--storage)
8. [Notifications](#notifications)

---

## Authentication

### Overview
Complete authentication system with multiple login methods.

### Features
- ✅ **Email/Password Sign Up**
  - Create account with email and password
  - Password validation
  - Account creation confirmation

- ✅ **Email/Password Sign In**
  - Login with existing credentials
  - Remember access token
  - Session management

- ✅ **Password Reset**
  - Forgot password link
  - Email verification
  - Reset password via link

- ✅ **Social Login** (Framework ready)
  - Google Sign-In
  - Facebook Login
  - Apple Sign-In
  - Phone Number Authentication

### File Structure
- `com.medisync.viewmodel.AuthViewModel` - Authentication logic
- `com.medisync.data.remote.FirebaseService` - Firebase auth
- UI Screens - Authentication UI pages

### Implementation
```kotlin
// Sign up
viewModel.signUpWithEmail(email, password, name)

// Sign in
viewModel.signInWithEmail(email, password)

// Reset password
viewModel.resetPassword(email)

// Sign out
viewModel.signOut()
```

---

## Medicine Tracker

### Overview
Core feature for tracking medicines and dosages.

### Features
- ✅ **Add Medicine**
  - Manual medicine entry
  - Medicine name, dosage, frequency
  - Description and side effects
  - Custom schedules

- ✅ **Medicine List**
  - View all medicines
  - Sort by frequency
  - Quick access to details

- ✅ **Schedule Management**
  - Set medicine times
  - Set days of week
  - Recurring schedules

- ✅ **Mark as Taken**
  - One-tap confirmation
  - Add quantity notes
  - Add custom notes
  - Timestamp recorded

- ✅ **History Tracking**
  - View past doses taken
  - Statistics and trends
  - Adherence percentage

### File Structure
- `com.medisync.data.model.Medicine` - Medicine data model
- `com.medisync.data.database.MedicineDao` - Database access
- `com.medisync.viewmodel.MedicineViewModel` - Business logic
- `com.medisync.ui.screens.TrackerScreen` - UI

### Database
Uses Room database with these entities:
- `medicines` - Medicine information
- `medicine_schedule` - Dosage schedules
- `medicine_taken` - Dose history

---

## QR Code Scanner

### Overview
Specialized QR code scanning for medical prescriptions.

### Features
- ✅ **QR Code Scanning**
  - CameraX integration
  - Real-time detection
  - Auto-focus support

- ✅ **Prescription Parsing**
  - Decode custom MediSync format
  - Extract medicine information
  - Parse doctor and patient data

- ✅ **Auto-populate**
  - Automatically add medicines
  - Set schedules from prescription
  - Fill in medicine details

- ✅ **Validation**
  - Verify prescription expiry
  - Check data integrity
  - Handle invalid codes

### QR Code Format
```json
{
  "prescriptionId": "RX123456789",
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

### File Structure
- `com.medisync.util.QRCodeDecoder` - QR parsing logic
- `com.medisync.data.model.Prescription` - Prescription data
- Camera integration - CameraX library

---

## Pharmacy Locator

### Overview
Find nearby pharmacies with map integration.

### Features
- ✅ **Location Services**
  - GPS location tracking
  - Mock location support
  - Location permissions

- ✅ **Pharmacy Search**
  - Nearby pharmacy list
  - Distance calculation
  - Sort by distance/rating

- ✅ **Map Integration**
  - Google Maps display
  - Pin markers for pharmacies
  - Directions link

- ✅ **Pharmacy Details**
  - Address and distance
  - Operating hours
  - Phone number
  - Rating and reviews
  - Website link

- ✅ **Quick Actions**
  - Call pharmacy
  - Get directions
  - Open website

### File Structure
- `com.medisync.data.model.Pharmacy` - Pharmacy data
- `com.medisync.viewmodel.HealthViewModel` - Data fetching
- `com.medisync.ui.screens.PharmacyScreen` - Pharmacy UI
- API integration - Retrofit + Google Maps

### Map Types Supported
- Google Maps (Primary)
- Can integrate: Apple Maps, OpenStreetMap

---

## Health Content

### Overview
Personalized health tips and video recommendations.

### Features
- ✅ **Health Tips**
  - Articles and tips
  - Categorized by topic
  - Daily recommendations
  - Save favorites

- ✅ **Video Recommendations**
  - Algorithm-based suggestions
  - Based on prescriptions
  - Based on medical conditions
  - Multi-platform support

- ✅ **Video Platforms**
  - YouTube videos
  - TikTok shorts
  - Facebook Reels
  - Can add: Instagram, Pinterest, etc.

- ✅ **Content Categories**
  - Diabetes management
  - Heart health
  - Mental wellness
  - Nutrition
  - Exercise
  - Disease-specific

### Recommendation Algorithm
- Analyzes user's medicines
- Analyzes user's medical conditions
- Fetches relevant videos
- Ranked by relevance score

### File Structure
- `com.medisync.data.model.HealthVideo` - Video data
- `com.medisync.data.model.HealthTip` - Tip data
- `com.medisync.viewmodel.HealthViewModel` - Logic
- `com.medisync.ui.screens.HealthScreen` - UI

---

## User Profile

### Overview
User account and medical information management.

### Features
- ✅ **Personal Information**
  - Name
  - Email
  - Phone number
  - Profile photo

- ✅ **Medical History**
  - Medical conditions
  - Allergies
  - Previous surgeries
  - Current medications

- ✅ **Preferences**
  - Notification settings
  - App language
  - Theme preferences
  - Privacy settings

- ✅ **Account Settings**
  - Change password
  - Update email
  - Privacy policy
  - Terms of service
  - Help & support

### File Structure
- `com.medisync.data.model.User` - User data
- `com.medisync.viewmodel.AuthViewModel` - User management
- Firebase Firestore - User data storage

---

## Database & Storage

### Overview
Local and cloud data storage.

### Local Storage (Room Database)
```
Entities:
├── medicines
│   ├── id (PrimaryKey)
│   ├── name
│   ├── dosage
│   ├── frequency
│   ├── userId
│   └── createdAt
├── medicine_schedule
│   ├── id (PrimaryKey)
│   ├── medicineId (Foreign Key)
│   ├── time
│   ├── day
│   ├── isCompleted
│   └── completedAt
├── medicine_taken
│   ├── id (PrimaryKey)
│   ├── medicineId (Foreign Key)
│   ├── takenAt
│   ├── quantity
│   └── notes
└── prescriptions
    ├── id (PrimaryKey)
    ├── patientName
    ├── doctorName
    ├── medicines
    ├── issueDate
    ├── expiryDate
    └── userId
```

### Cloud Storage (Firebase)
- **Firestore**: User profiles, preferences
- **Realtime Database**: Sync data across devices
- **Storage**: Profile images, prescription documents

### File Structure
- `com.medisync.data.database/` - Room setup
- `com.medisync.data.repository/` - Data access layer
- `com.medisync.data.remote/` - Cloud services

---

## Notifications

### Overview
Push notifications for medicine reminders.

### Features
- ✅ **Medicine Reminders**
  - Scheduled notifications
  - Set reminder time
  - Daily or custom frequency

- ✅ **Notification Management**
  - Enable/disable notifications
  - Customize sound/vibration
  - Quiet hours

- ✅ **Delivery Methods**
  - FCM (Firebase Cloud Messaging)
  - Local notifications
  - Background service

- ✅ **Notification Content**
  - Medicine name
  - Dosage
  - Quick action buttons
  - Tap to confirm taken

### File Structure
- `com.medisync.services.NotificationService` - Notification handler
- WorkManager - Scheduled tasks
- FCM - Push notifications

---

## Architecture Overview

### MVVM Pattern
```
View (UI)
    ↓
ViewModel (Business Logic)
    ↓
Repository (Data Access)
    ↓
Data (Database/Network)
```

### Dependency Injection (Hilt)
- Automatic dependency resolution
- Scope management
- Lifecycle awareness

### Key Layers
1. **UI Layer**: Jetpack Compose screens
2. **ViewModel Layer**: Business logic
3. **Repository Layer**: Data abstraction
4. **Data Layer**: Database and network

### Key Technologies
- **Jetpack Compose**: Modern UI framework
- **Room**: Local database
- **Firebase**: Cloud services
- **Retrofit**: Network client
- **Hilt**: Dependency injection
- **Coroutines**: Async operations
- **Flow**: Reactive streams

---

## Permissions Required

```xml
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.CAMERA" />
<uses-permission android:name="android.permission.ACCESS_FINE_LOCATION" />
<uses-permission android:name="android.permission.ACCESS_COARSE_LOCATION" />
<uses-permission android:name="android.permission.POST_NOTIFICATIONS" />
<uses-permission android:name="android.permission.SCHEDULE_EXACT_ALARM" />
```

---

## Security Features

✅ **Firebase Security**
- Authentication tokens
- Firestore security rules
- User data isolation

✅ **Data Protection**
- Encrypted local storage
- HTTPS communication
- No sensitive data in logs

✅ **Permissions**
- Runtime permission requests
- Permission validation
- User consent management

---

## Testing Capabilities

✅ **Location Testing**
- Mock location in emulator
- GPS simulation
- Distance calculation

✅ **Camera Testing**
- Virtual camera input
- Image upload as test
- QR code scanning simulation

✅ **Network Testing**
- Offline mode support
- Network error handling
- Retry logic

---

## Future Enhancements

🔄 Features to implement:
- Real-time pharmacy ratings
- Medicine interaction checker
- Prescription upload via camera
- Telemedicine integration
- Wearable device sync
- Family sharing
- Doctor communication

---

For more details, see:
- [README.md](README.md) - Project overview
- [SETUP_GUIDE.md](SETUP_GUIDE.md) - Installation guide
- [API_INTEGRATION_GUIDE.md](API_INTEGRATION_GUIDE.md) - API setup
- [QUICK_REFERENCE.md](QUICK_REFERENCE.md) - Quick commands
