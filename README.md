# Headset Page Controller

---

# Headset Page Controller

Headset Page Controller is an Android app that lets you control page navigation using a single-button headset. It is designed for e-book readers, PDF viewers, and other apps that support page navigation or scrolling.

## Features

- **Single headset-button press:** Move to the next page or scroll down.
- **Quick double press:** Move to the previous page or scroll up.
- **Horizontal page-turning mode:** Simulates a horizontal swipe to move between pages.
- **Vertical scrolling mode:** Scrolls the screen vertically.
- Displays the headset-button event and command execution status in the app.

## App screenshot

![Headset Page Controller app screenshot](docs/app-screenshot.webp)

## Installation and setup

1. Open the latest successful **Build Android APK** workflow run in the repository's **Actions** tab.
2. Download `Headset-Page-Controller-apk` from the **Artifacts** section.
3. Extract the downloaded ZIP file and install the APK on your Android device.
4. Open the app.
5. Enable the app's service in Android **Accessibility** settings.
6. Select either horizontal page-turning mode or vertical scrolling mode.
7. Press the headset button once or twice quickly.

> Only enable the Accessibility service if you trust the app and its source code. This permission can allow an app to observe and interact with on-screen content.

## Build APK

You do not need to install Android Studio on your computer to build the APK. This repository uses **GitHub Actions**.

- Pushing changes to the `main` branch triggers the build workflow.
- You can also run **Build Android APK** manually from the **Actions** tab.
- After a successful build, the APK is available in the **Artifacts** section.

## Notes

- App behavior depends on compatibility between the Android device, headset, target app, headset-button events, and the Android Accessibility service.
- Page-turning and scrolling behavior may vary between apps.
