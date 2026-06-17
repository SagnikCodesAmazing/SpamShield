# 🛡️ SpamShield

AI-powered Android spam detection application built using Kotlin, Jetpack Compose and ONNX Runtime.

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

## How It Works

1. Incoming messages are analyzed by the application.
2. The text is converted into machine-learning compatible representations.
3. The ONNX model performs inference directly on the device.
4. The prediction result determines whether the message is likely spam or safe.
5. Users receive alerts and can review message history inside the app.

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
