# AGM voting check (kiosk mode)

A full-screen kiosk for the registration table that resets itself after every member and has an operator fallback.

## When to use this

- Checks that a member voting in person at a meeting is on the roll, once.
- You want everything on the phone, with no server round trip
- You are happy to read and change about a dozen small Kotlin files

## When not to

- You need to check ID documents as well. Use https://github.com/faceonlive/idv-agent instead.
- You need central matching across many sites. This keeps its data on one device.
- You need a security-certified product. This is example code.

## Setup

1. Download the Android SDK from the FaceOnLive repo (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and copy the aar files into `app/libs/`.
2. Request a licence with your device's machine code (`FaceSdk.machineCode(context)`), then add `face.license=...` to `local.properties`.
3. Open the folder in Android Studio (Hedgehog or newer, JDK 17) and let Gradle sync.
4. Plug in an arm64 phone and run the `app` configuration.
5. Tap the screen to start a check. Long-press anywhere to open the operator PIN prompt.

## Under the hood

`KioskController` is a small state machine (attract, capturing, result, back to attract) driven by timers. The activity takes a still with CameraX `ImageCapture`, runs identify on the engine worker, and a long press opens an operator PIN prompt for the manual path.

The biometric part is the FaceOnLive on-device SDK (https://github.com/FaceOnLive/Face-Recognition-SDK-Android); this repo is the app around it.
