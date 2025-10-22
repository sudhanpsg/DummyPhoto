# DummyPhoto Android App

This Android app displays 4-5 photos in a grid layout and can be opened by other Android apps via intents.

## Features

- Displays 5 colorful placeholder photos in a 2x3 grid layout
- Can be launched by other apps using intents
- Supports multiple intent filters for maximum compatibility

## Intent Filters

The app supports the following ways to be called by other apps:

### 1. Custom Action
```java
Intent intent = new Intent("com.example.dummyphoto.VIEW_PHOTOS");
intent.setPackage("com.example.dummyphoto");
startActivity(intent);
```

### 2. Generic VIEW Action with Image MIME Type
```java
Intent intent = new Intent(Intent.ACTION_VIEW);
intent.setType("image/*");
intent.setPackage("com.example.dummyphoto");
startActivity(intent);
```

## Project Structure

```
DummyPhoto/
├── AndroidManifest.xml          # App manifest with intent filters
├── app/
│   ├── build.gradle           # App-level build configuration
│   └── src/main/
│       ├── java/com/example/dummyphoto/
│       │   └── MainActivity.java    # Main activity with photo display
│       └── res/
│           ├── layout/
│           │   └── activity_main.xml    # Main layout
│           ├── drawable/               # Sample photo resources
│           │   ├── photo1.xml
│           │   ├── photo2.xml
│           │   ├── photo3.xml
│           │   ├── photo4.xml
│           │   └── photo5.xml
│           └── values/
│               ├── strings.xml
│               ├── colors.xml
│               └── themes.xml
├── build.gradle               # Project-level build configuration
├── settings.gradle
├── gradle.properties
└── ExampleCaller.java         # Example of how to call this app
```

## Building and Running

1. Open the project in Android Studio
2. Build the project (Build → Make Project)
3. Run on an Android device or emulator

## Usage

### As a Standalone App
- Launch the app directly from the app drawer
- View the 5 photos in a grid layout

### Called by Other Apps
- Use the intent examples above in your calling app
- The photo app will open and display the photos
- A toast message will confirm the app was opened by an external app

## Customization

- Replace the drawable resources in `app/src/main/res/drawable/` with your own images
- Modify the grid layout in `MainActivity.java` if you want different photo arrangements
- Add more intent filters in `AndroidManifest.xml` for additional calling methods

## Requirements

- Android API level 21 (Android 5.0) or higher
- Android Studio for development
