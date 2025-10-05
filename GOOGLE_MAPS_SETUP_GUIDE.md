# 🗺️ Google Maps API Setup Guide for SkyLens

## 🚀 **How to Get Google Maps API Key**

### **Step 1: Create Google Cloud Project**

1. **Go to:** https://console.cloud.google.com/
2. **Sign in** with your Google account
3. **Click "Select a project"** → **"New Project"**
4. **Enter project name:** "SkyLens Weather App"
5. **Click "Create"**

### **Step 2: Enable Google Maps APIs**

1. **Go to:** https://console.cloud.google.com/apis/library
2. **Search for and enable these APIs:**
   - ✅ **Maps SDK for Android**
   - ✅ **Places API**
   - ✅ **Geocoding API**
   - ✅ **Directions API**

### **Step 3: Create API Key**

1. **Go to:** https://console.cloud.google.com/apis/credentials
2. **Click "Create Credentials"** → **"API Key"**
3. **Copy the API key** (starts with "AIza...")
4. **Click "Restrict Key"** for security
5. **Set restrictions:**
   - **Application restrictions:** Android apps
   - **Add your app's package name:** `com.example.skylens`
   - **Add your SHA-1 fingerprint** (see below)

### **Step 4: Get SHA-1 Fingerprint**

**In Android Studio:**
1. **Open Terminal** (View → Tool Windows → Terminal)
2. **Run this command:**
   ```bash
   keytool -list -v -keystore ~/.android/debug.keystore -alias androiddebugkey -storepass android -keypass android
   ```
3. **Copy the SHA1 fingerprint** (40 characters)

### **Step 5: Add API Key to Your App**

**Replace in `AndroidManifest.xml`:**
```xml
<meta-data
    android:name="com.google.android.geo.API_KEY"
    android:value="YOUR_ACTUAL_API_KEY_HERE" />
```

## 🔧 **Alternative: Use Without API Key (For Testing)**

If you want to test without setting up the API key, I can create a fallback map component:

```kotlin
@Composable
fun MapSelector(
    selectedLocation: Location?,
    onLocationSelected: (Location) -> Unit,
    modifier: Modifier = Modifier
) {
    // Fallback map without Google Maps
    Card(
        modifier = modifier.fillMaxSize(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontically,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "🗺️",
                style = MaterialTheme.typography.displayLarge
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Map View",
                style = MaterialTheme.typography.headlineSmall
            )
            Text(
                text = "Add Google Maps API key to enable interactive map",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(16.dp))
            
            // Location input as fallback
            OutlinedTextField(
                value = selectedLocation?.getDisplayName() ?: "",
                onValueChange = { },
                label = { Text("Location") },
                readOnly = true,
                modifier = Modifier.fillMaxWidth()
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Button(
                onClick = {
                    // Mock location selection
                    onLocationSelected(
                        Location(
                            latitude = 40.7128,
                            longitude = -74.0060,
                            name = "New York",
                            country = "USA"
                        )
                    )
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Select New York (Demo)")
            }
        }
    }
}
```

## 💰 **Pricing Information**

**Google Maps API Pricing:**
- **Maps SDK for Android:** $7 per 1,000 requests
- **Places API:** $17 per 1,000 requests
- **Geocoding API:** $5 per 1,000 requests

**Free Tier:**
- **$200 credit per month** (covers most small app usage)
- **28,000+ map loads per month** for free

## 🚀 **Quick Setup (5 Minutes)**

1. **Go to:** https://console.cloud.google.com/
2. **Create project:** "SkyLens"
3. **Enable APIs:** Maps SDK for Android
4. **Create API key**
5. **Add to AndroidManifest.xml**
6. **Build and run!**

## 🔒 **Security Best Practices**

1. **Restrict API key** to your app package
2. **Add SHA-1 fingerprint** restriction
3. **Use different keys** for debug/release
4. **Monitor usage** in Google Cloud Console
5. **Set billing alerts** to avoid unexpected charges

## 🎯 **Expected Result**

After adding the API key, your SkyLens app will have:
- ✅ **Interactive Google Map**
- ✅ **Pin-drop location selection**
- ✅ **Real-time location search**
- ✅ **Professional map UI**
- ✅ **Smooth map interactions**

## 🆘 **Troubleshooting**

**If map doesn't show:**
1. **Check API key** is correct
2. **Verify package name** matches
3. **Check SHA-1 fingerprint**
4. **Ensure APIs are enabled**
5. **Check internet connection**

**If you get errors:**
1. **Clean and rebuild** project
2. **Check Google Play Services** is installed
3. **Verify API restrictions**
4. **Check billing** is enabled

---

**Your SkyLens app will have professional map functionality once you add the Google Maps API key!** 🗺️
