# SpamShield

SpamShield is an AI-powered Android application that detects spam messages and alerts users in real time. The application performs on-device machine learning inference using ONNX Runtime, allowing spam detection to work completely offline without sending user data to external servers.

## Features

* Offline spam detection using Machine Learning
* ONNX Runtime integration for on-device inference
* Real-time spam alerts and notifications
* Modern Android UI built with Jetpack Compose
* Local threat history tracking
* Privacy-focused design with no cloud dependency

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

### Home Screen
![Home](ScreenShot/home.png)

### Threat History
![History](ScreenShot/history.png)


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
