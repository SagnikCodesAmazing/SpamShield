# 🛡️ SpamShield

A privacy-first Android application that detects spam SMS messages in real time using fully offline, on-device machine learning inference.

Built with Kotlin, Jetpack Compose, Material 3, and ONNX Runtime.

### Key Features

- Offline spam detection
- On-device AI inference
- Real-time threat alerts
- Modern Material 3 UI
- Privacy-focused architecture
- Privacy-focused design with no cloud dependency

## Tech Stack

### Android

* Kotlin
* Jetpack Compose
* Material 3

### Machine Learning

* ONNX Runtime
* Sentence Transformers
* Logistic Regression
* TF-IDF

### Backend & Tools

* FastAPI (used during development)
* Git
* Android Studio

## 🧠 How SpamShield Works

1. SpamShield monitors incoming SMS messages on the Android device.
2. The message text is preprocessed and converted into a model-compatible representation.
3. An optimized ONNX model runs inference directly on the device.
4. The classification result determines whether the message is suspicious or safe.
5. Suspicious messages trigger a real-time Android notification.
6. Detection results are stored locally and displayed in the Threat History dashboard.

### 🔐 Privacy-First Architecture

SpamShield performs inference directly on the user's device. SMS content does not need to be sent to an external prediction server, reducing network dependency and keeping sensitive message data local.

## Screenshots

<p align="center">
  <img src="ScreenShot/home.png" width="250"/>
  <img src="ScreenShot/history.png" width="250"/>
</p>

<p align="center">
  <img src="ScreenShot/detection.png" width="250"/>
</p>


## Future Improvements

* Explainable AI predictions
* Enhanced threat analytics dashboard
* Multi-language spam detection
* Improved model accuracy
* Play Store release

## Author

Sagnik Banerjee

B.Tech Computer Science and Engineering, KIIT

GitHub: https://github.com/SagnikCodesAmazing
