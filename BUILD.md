# SmartPark Android App — Build Instructions

## Prerequisites

- Java 17 (required for Kotlin compatibility)
- Android SDK (API 34)
- Gradle 8.10.2 (included via wrapper)

## Java Version Issue

The project requires Java 17 due to Kotlin compiler compatibility. If you have Java 25 installed, use the provided build script:

```bash
./build.sh assembleDebug
```

This script automatically selects Java 17 on macOS systems.

## Manual Build (with correct Java version)

### macOS
```bash
export JAVA_HOME=$(/usr/libexec/java_home -v 17)
./gradlew assembleDebug
```

### Linux
```bash
export JAVA_HOME=/usr/lib/jvm/java-17-openjdk
./gradlew assembleDebug
```

### Windows
```cmd
set JAVA_HOME=C:\Program Files\Java\jdk-17
gradlew.bat assembleDebug
```

## Output

APK location: `app/build/outputs/apk/debug/app-debug.apk`

## Install on Device

```bash
adb install app/build/outputs/apk/debug/app-debug.apk
```

## Configuration

Edit `app/build.gradle.kts` to change the backend URL:

```kotlin
buildConfigField("String", "API_BASE_URL", "\"http://YOUR_BACKEND_IP:8000/\"")
```

For Android emulator, use `http://10.0.2.2:8000/` to access host machine's localhost.

## Troubleshooting

### "25.0.2" error
This means Gradle is using Java 25, which is not compatible with the Kotlin compiler version. Use the `build.sh` script or manually set `JAVA_HOME` to Java 17.

### Missing Java 17
Install Java 17:
- macOS: `brew install openjdk@17`
- Ubuntu: `sudo apt install openjdk-17-jdk`
- Windows: Download from [Adoptium](https://adoptium.net/)
