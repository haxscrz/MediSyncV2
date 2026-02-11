# MediSync API Integration Guide

## Overview

This guide explains how to set up and integrate the backend APIs for the MediSync application.

## Backend Requirements

Your backend API should support the following endpoints:

### 1. Pharmacy Locator API

**Endpoint**: `GET /api/pharmacies/nearby`

**Parameters**:
- `lat` (Double): Latitude of user location
- `lon` (Double): Longitude of user location
- `radius` (Float, optional): Search radius in kilometers (default: 5)

**Response**:
```json
[
  {
    "id": "pharmacy_001",
    "name": "Mercury Drug",
    "address": "123 Main St, City",
    "latitude": 10.3156,
    "longitude": 123.8854,
    "distance": 0.5,
    "rating": 4.5,
    "openHours": "08:00-22:00",
    "phone": "+63-2-1234-5678",
    "website": "https://www.mercurydrug.com",
    "imageUrl": "https://example.com/image.jpg"
  }
]
```

### 2. Health Videos API

**Endpoint**: `GET /api/health/videos`

**Parameters**:
- `category` (String, optional): Video category (e.g., "diabetes", "heart-health")
- `limit` (Int, optional): Number of results (default: 20)

**Response**:
```json
[
  {
    "id": "video_001",
    "title": "How to Manage Diabetes",
    "description": "Learn effective ways to manage your diabetes",
    "videoUrl": "https://www.youtube.com/watch?v=dQw4w9WgXcQ",
    "platform": "YouTube",
    "category": "diabetes",
    "duration": 600,
    "thumbnail": "https://example.com/thumbnail.jpg",
    "relevanceScore": 0.95
  }
]
```

### 3. Health Tips API

**Endpoint**: `GET /api/health/tips`

**Parameters**:
- `category` (String, optional): Tip category
- `limit` (Int, optional): Number of results (default: 10)

**Response**:
```json
[
  {
    "id": "tip_001",
    "title": "Stay Hydrated",
    "content": "Drink at least 8 glasses of water daily...",
    "category": "wellness",
    "createdAt": 1707436800000
  }
]
```

### 4. Recommended Videos API

**Endpoint**: `GET /api/health/recommend-videos`

**Parameters**:
- `conditions` (String): Comma-separated medical conditions (e.g., "diabetes,hypertension")
- `medicines` (String): Comma-separated medicine names (e.g., "Aspirin,Metformin")
- `limit` (Int, optional): Number of results (default: 15)

**Response**: Same as Health Videos API

## Firebase Setup

### 1. Create Firebase Project

1. Go to [Firebase Console](https://console.firebase.google.com/)
2. Click "Create project"
3. Enter "MediSync" as the project name
4. Enable Google Analytics (optional)
5. Click "Create project"

### 2. Add Android App

1. In Firebase Console, click the Android icon
2. Enter package name: `com.medisync`
3. Enter app nickname (optional)
4. Download `google-services.json`
5. Place the file in `app/` directory

### 3. Enable Authentication Methods

In Firebase Console → Authentication → Sign-in method, enable:

- **Email/Password**: Basic authentication
- **Google**: For Google Sign-In
- **Facebook**: For Facebook Login
- **Apple**: For Apple Sign-In
- **Phone Number**: For phone authentication

## Google Maps Setup

### 1. Enable Maps API

1. Go to [Google Cloud Console](https://console.cloud.google.com/)
2. Create a new project or select existing one
3. Search for "Maps SDK for Android"
4. Click "Enable"

### 2. Create API Key

1. Go to Credentials in Google Cloud Console
2. Click "Create Credentials" → "API Key"
3. Copy the API key

### 3. Add to AndroidManifest.xml

In `app/src/main/AndroidManifest.xml`, add:

```xml
<application>
    ...
    <meta-data
        android:name="com.google.android.geo.API_KEY"
        android:value="YOUR_API_KEY_HERE" />
    ...
</application>
```

### 4. Restrict API Key (Recommended)

1. In Google Cloud Console, edit the API key
2. Under "Application restrictions", select "Android apps"
3. Add your app package name and SHA-1 certificate fingerprint

**To get SHA-1 fingerprint**:
```bash
./gradlew signingReport
```

## Backend Implementation Examples

### Node.js/Express Backend

```javascript
// Pharmacy API endpoint
app.get('/api/pharmacies/nearby', async (req, res) => {
  const { lat, lon, radius = 5 } = req.query;
  
  // Calculate nearby pharmacies using geolocation
  const pharmacies = await Pharmacy.find({
    location: {
      $near: {
        $geometry: {
          type: "Point",
          coordinates: [lon, lat]
        },
        $maxDistance: radius * 1000 // convert to meters
      }
    }
  });
  
  res.json(pharmacies);
});

// Health Videos endpoint
app.get('/api/health/videos', async (req, res) => {
  const { category, limit = 20 } = req.query;
  
  let query = {};
  if (category) query.category = category;
  
  const videos = await Video.find(query).limit(parseInt(limit));
  res.json(videos);
});
```

### Python/Flask Backend

```python
from flask import Flask, request
from geopy.distance import geodesic

app = Flask(__name__)

@app.route('/api/pharmacies/nearby')
def nearby_pharmacies():
    lat = request.args.get('lat', type=float)
    lon = request.args.get('lon', type=float)
    radius = request.args.get('radius', type=float, default=5)
    
    user_location = (lat, lon)
    
    # Get all pharmacies and filter by distance
    pharmacies = Pharmacy.query.all()
    nearby = []
    
    for pharmacy in pharmacies:
        distance = geodesic(
            user_location,
            (pharmacy.latitude, pharmacy.longitude)
        ).km
        
        if distance <= radius:
            pharmacy.distance = distance
            nearby.append(pharmacy)
    
    return jsonify(nearby)

@app.route('/api/health/recommend-videos')
def recommend_videos():
    conditions = request.args.get('conditions', '').split(',')
    medicines = request.args.get('medicines', '').split(',')
    limit = request.args.get('limit', type=int, default=15)
    
    # Find videos relevant to conditions and medicines
    videos = Video.query.filter(
        Video.category.in_(conditions)
    ).limit(limit).all()
    
    return jsonify(videos)
```

## QR Code Generation

To generate QR codes for prescriptions, use these libraries:

### JavaScript (node-qrcode)
```javascript
const QRCode = require('qrcode');

const prescriptionData = {
  prescriptionId: "RX123456",
  medicines: [
    {
      name: "Aspirin",
      dosage: "500mg",
      frequency: "Twice daily"
    }
  ],
  patientName: "John Doe",
  doctorName: "Dr. Smith",
  issueDate: Date.now(),
  expiryDate: Date.now() + (90 * 24 * 60 * 60 * 1000)
};

QRCode.toDataURL(JSON.stringify(prescriptionData))
  .then(url => console.log(url))
  .catch(err => console.error(err));
```

### Python (python-qrcode)
```python
import qrcode
import json

prescription_data = {
    "prescriptionId": "RX123456",
    "medicines": [
        {
            "name": "Aspirin",
            "dosage": "500mg",
            "frequency": "Twice daily"
        }
    ],
    "patientName": "John Doe",
    "doctorName": "Dr. Smith",
    "issueDate": int(time.time() * 1000),
    "expiryDate": int(time.time() * 1000) + (90 * 24 * 60 * 60 * 1000)
}

qr = qrcode.QRCode()
qr.add_data(json.dumps(prescription_data))
qr.make()
img = qr.make_image()
img.save("prescription_qr.png")
```

## Environment Variables

Create a `.env` file (or configure in Android):

```
FIREBASE_PROJECT_ID=medisync-xxxxx
FIREBASE_API_KEY=AIzaSy...
GOOGLE_MAPS_API_KEY=AIzaSy...
API_BASE_URL=https://api.medisync.example.com
```

## Testing

### Manual API Testing with Postman

1. Get nearby pharmacies:
   ```
   GET https://api.medisync.example.com/api/pharmacies/nearby?lat=10.3156&lon=123.8854&radius=5
   ```

2. Get health videos:
   ```
   GET https://api.medisync.example.com/api/health/videos?category=diabetes&limit=10
   ```

3. Get recommendations:
   ```
   GET https://api.medisync.example.com/api/health/recommend-videos?conditions=diabetes&medicines=Metformin&limit=15
   ```

## Security Best Practices

1. **API Keys**: Keep all API keys in `local.properties` (never commit)
2. **Firebase Rules**: Set up Firestore security rules:
   ```
   match /databases/{database}/documents {
     match /users/{userId} {
       allow read, write: if request.auth.uid == userId;
     }
     match /medicines/{medicineId} {
       allow read, write: if request.auth.uid == resource.data.userId;
     }
   }
   ```

3. **HTTPS Only**: Always use HTTPS for API calls
4. **Rate Limiting**: Implement on your backend to prevent abuse
5. **Authentication**: Protect endpoints with JWT or Firebase tokens

## Troubleshooting

### "API key not valid" error
- Ensure Google Maps API is enabled in Google Cloud Console
- Check SHA-1 fingerprint matches registered app

### Firebase authentication fails
- Verify `google-services.json` is in correct location
- Check Firebase project settings match app configuration

### QR Scanner not working
- Enable camera permission in app
- Test on physical device or emulator with camera support

### API requests timeout
- Check internet connectivity
- Verify API endpoint is correct and running
- Check network timeout in Retrofit configuration

---

For more help, refer to official documentation:
- [Firebase Console](https://console.firebase.google.com/)
- [Google Cloud Console](https://console.cloud.google.com/)
- [Android Developers](https://developer.android.com/)
