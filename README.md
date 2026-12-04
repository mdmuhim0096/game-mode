<div align="center">
<img width="1200" height="475" alt="GHBanner" src="https://ai.google.dev/static/site-assets/images/share-ais-513315318.png" />
</div>

# Run and deploy your AI Studio app

This contains everything you need to run your app locally.

View your app in AI Studio: https://ai.studio/apps/51cecba5-f211-48f7-b42d-24ebcf2da63e

## Run Locally

**Prerequisites:**  [Android Studio](https://developer.android.com/studio)


1. Open Android Studio
2. Select **Open** and choose the directory containing this project
3. Allow Android Studio to fix any incompatibilities as it imports the project.
4. Create a file named `.env` in the project directory and set `GEMINI_API_KEY` in that file to your Gemini API key (see `.env.example` for an example)
5. Remove this line from the app's `build.gradle.kts` file: `signingConfig = signingConfigs.getByName("debugConfig")`
6. Run the app on an emulator or physical device
7. If you have already published your app in AI Studio, please [request upload key reset](https://support.google.com/googleplay/android-developer/answer/9842756#zippy=%2Crequest-an-upload-key-reset) in Google Play Console.


## System UI restrictions added for GameShield

GameShield now attempts to disable the Android status bar while a Game Mode session is active,
but **only when the app has been provisioned as the Android Device Owner**. This blocks access
to the notification shade and Quick Settings on supported fully managed devices. When Game Mode
ends, GameShield re-enables the status bar. If Android restarts the app process, the controller
also attempts to restore the status bar to its normal state.

### Important Android platform limitation

A normally installed third-party app cannot permanently hide or block the system navigation bar
or Quick Settings while a *different app* (the game) is in the foreground. Immersive mode only
hides system bars in GameShield's own Activity. The existing Back-key accessibility filter and
edge-gesture overlay guards remain available, but they are not equivalent to disabling Android
navigation. Home-button interception and reliable hiding of another app's navigation bar are
not supported for an ordinary app.

### Device Owner test setup

Device Owner provisioning is intended for a dedicated, fully managed test device. It commonly
requires a freshly reset device before normal account setup. Install the debug APK, then provision
the app as Device Owner from a connected computer (replace the package/component if your
application ID changes):

```bash
adb shell dpm set-device-owner com.aistudio.gameshield.kxvrpm/com.example.service.GameShieldDeviceAdminReceiver
```

The receiver is declared in the manifest and has the `disable-status-bar` admin policy. Merely
installing the app or enabling its Accessibility Service does not make it Device Owner. Do not
provision a personal daily-use phone unless you understand the device-management implications.
