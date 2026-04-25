# 🤖 ChatBot — Ollama AI Chat Android App

> 💬 A native Android application that lets you chat with a local AI model powered by Ollama, built with Jetpack Compose.

---

## 📌 Overview

ChatBot is a native Android application built with **Kotlin** and **Jetpack Compose** that connects to a local **Ollama** server to provide AI-powered conversations. It uses the **DeepSeek R1** model for intelligent responses and features a clean, modern chat interface with favorites support.

---

## ✨ Features

- 💬 Real-time AI chat powered by **Ollama**
- 🧠 Uses **DeepSeek R1 (8B)** language model
- ⭐ Save favorite messages
- 🧭 Bottom navigation with Home & Favorites screens
- ⚡ Async HTTP requests with **Ktor**
- 🎨 Modern UI built with **Jetpack Compose & Material 3**
- 🌙 Supports light/dark theme

---

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| 💻 Language | Kotlin |
| 🎨 UI | Jetpack Compose + Material 3 |
| 🏗️ Architecture | MVVM (ViewModel) |
| 🌐 HTTP Client | Ktor + OkHttp |
| 🤖 AI Backend | Ollama (local server) |
| 🧠 AI Model | DeepSeek R1 8B |
| ⚙️ Build System | Gradle (KTS) |
| 🛠️ IDE | Android Studio |

---

## 📁 Project Structure

```
app/
└── src/
    └── main/
        ├── java/
        │   └── com.bousmah.ollama_chatbot_zayd/
        │       ├── MainActivity.kt        # UI & Compose screens
        │       ├── ChatViewModel.kt       # MVVM ViewModel + Ktor API calls
        │       ├── ChatModels.kt          # Data models (Message, Request, Response)
        │       └── ui/theme/              # Colors, Typography, Theme
        └── res/
            └── drawable/                  # Icons & assets
```

---

## 🔑 Key Components

### `MainActivity.kt`
Contains all Jetpack Compose UI — chat screen, navigation, message bubbles, and favorites screen.

### `ChatViewModel.kt`
Handles business logic — sends messages to the Ollama API via Ktor HTTP client, manages message state, loading state, and favorites.

### `ChatModels.kt`
Defines data classes: `Message`, `ChatRequest`, `ChatResponse` used for API communication.

---

## 🚀 Getting Started

### Prerequisites
- Android Studio
- Android device or emulator (API 24+)
- **Ollama** installed on your PC with DeepSeek R1 model

### Install Ollama & Model
```bash
# Install Ollama from https://ollama.com
ollama pull deepseek-r1:8b
ollama serve
```

### Run the App
```bash
git clone https://github.com/zaydkassimi/ChatBot.git
```

1. Open in Android Studio
2. Make sure Ollama is running on your PC
3. Run on an **emulator** (uses `10.0.2.2` to reach localhost)
4. Click **Run ▶**

---

## 🌐 API Configuration

The app connects to Ollama at:
```
http://10.0.2.2:11434/api/chat
```
> `10.0.2.2` is the Android emulator's alias for your PC's localhost.

---

## 👨‍💻 Developer

**Zayd Kassimi**
GitHub: [@zaydkassimi](https://github.com/zaydkassimi)
