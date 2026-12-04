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

The integrated Unity runtime was successfully tested
on a physical Redmi 12 (ARM64).

Android emulators are not officially supported by Unity.
A physical Android device is recommended for testing.

Build command from the android directory:

./gradlew.bat :app:assembleDebug --no-configuration-cache

Full login-to-game navigation on the physical device
remains pending until the backend is available.
