# Unity integration

Unity is integrated into the native Android application
using Unity as a Library.

## Requirements

- Unity 6000.6.12f1
- Android Build Support
- Android SDK, NDK and OpenJDK
- ARM64 Android device with API 26 or higher

## Directory structure

DSA/
EETAC_Life_DSA/
EETAC_Life_Android/
EETAC_Life_Unity/
UnityExport/

## Setup

1. Open EETAC_Life_Unity in Unity.
2. Select the Android build profile.
3. Enable Export Project.
4. Use the GameActivity application entry point.
5. Export the project into UnityExport.
6. Build the Android application.
7. Log in and select Play game.

The generated UnityExport directory must not be
committed to the Android repository.

Without UnityExport, the native Android application
can still be compiled and used without the game.

## Validation

- Check that only one application icon appears.
- Open Unity using the Play game button.
- Check Android Back and reopening the game.
- Verify that native Android features still work.

## Testing

The integrated Unity runtime has been successfully tested on:

- Physical Redmi 12 (ARM64).
- Pixel 8 Android emulator (Android 16, API 36).

### Recommended Android emulator

| Setting | Value |
|---|---|
| Device | Pixel 8 |
| Android version | Android 16 |
| API Level | 36 |
| System Image | Google APIs x86_64 |
| Translated ABI | arm64-v8a |
| CPU cores | 4 |
| RAM | 4 GB |
| Graphics acceleration | Hardware |

The Pixel 7 emulator running Android 14 (API 34)
failed to load the native Unity libraries.

Android emulators are not officially supported by Unity,
but the Pixel 8 configuration has been validated through
a direct launch of the integrated Unity runtime.

### Build

From the android directory:

```powershell
.\gradlew.bat :app:assembleDebug --no-configuration-cache
```

### Emulator installation

Install the APK using the ARM64 ABI:

```powershell
adb -e install -r --abi arm64-v8a app/build/outputs/apk/debug/app-debug.apk
```

### Validation status

- Android and Unity compilation: successful.
- Unity runtime on physical device: successful.
- Unity runtime on Pixel 8 emulator: successful.
- Full login-to-game navigation: pending backend availability.