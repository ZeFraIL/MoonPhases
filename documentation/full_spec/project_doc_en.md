# 📱 Android Application Documentation: MoonPhases

________________________________________
## 🧾 General Information
**Project Name:** MoonPhases  
**Author(s):** Zeev Fraiman  
**Date:** August 1, 2026  
**Language:** Java  
**Environment:** Android Studio  
**Android Version:** minSdk 28 / targetSdk 36  
________________________________________
## 🎯 Project Goal
• The application is designed to visualize the current moon phase, view a lunar calendar, and maintain an astronomical observation diary.  
• **Importance:** Allows users to track lunar cycles without internet access using offline calculation algorithms.  
• **Target Audience:** Astronomy enthusiasts, night sky photographers, and students.  
________________________________________
## 📌 Application Requirements
**Functional Requirements**
• Display current phase with custom animation on startup.  
• Calculate illumination and moon age for any date.  
• Observation diary with text and photo attachment capabilities.  
• Monthly lunar calendar view.  

**Non-Functional Requirements**
• **Performance:** All calculations and DB operations are moved to background threads.  
• **Usability:** Intuitive navigation via BottomNavigationView.  
• **Reliability:** Fully autonomous operation without external APIs.  
________________________________________
## 🧠 General Architecture
• **Approach:** MVVM (Model-View-ViewModel).  
• **Reasoning:** Separates business logic (calculations and DB) from the UI, ensuring data persistence during configuration changes.  
• **Key Components:** 
  – `MoonCalculator`: Algorithmic engine.
  – `MoonDatabaseManager`: Data layer (SQLite).
  – `MoonViewModel`: State management and bridge.
  – `MoonView`: Custom drawing UI component.
________________________________________
## 🧩 UML Diagram
`[SplashActivity/MainActivity] -> [MoonViewModel]`  
`[MoonViewModel] -> [MoonDatabaseManager] & [MoonCalculator]`  
`[MoonDatabaseManager] -> [SQLite Database]`  
`[TodayFragment] -> [MoonView]`  
________________________________________
## 🧩 Detailed Class Description
📌 **Class: MainActivity**  
**Role:** Main entry point after Splash.  
**Responsibility:** Fragment navigation management.  
**Methods:** `onCreate()` — BottomNav initialization.  

📌 **Class: MoonViewModel**  
**Role:** UI State holder.  
**Usage:** Provides asynchronous data loading and transfers it to fragments via LiveData.  

📌 **Class: MoonView**  
**Role:** Custom graphic component.  
**Responsibility:** Renders the moon on Canvas using a terminator mathematical model.  
________________________________________
## 🔄 Application Workflow
1. `SplashActivity` (Cycle animation) -> 2. `MainActivity` -> 3. `TodayFragment` (Loading via ViewModel) -> 4. Phase calculation in `MoonCalculator` -> 5. Rendering in `MoonView`.  
________________________________________
## 🎨 UI/UX Analysis
• **Interface:** "Space Blue" theme minimizes eye strain during night observations.  
• **Principles:** Simplicity (1-tap access to core features) and logical flow.  
________________________________________
## ⚙️ Thread Management
• **Used:** `ExecutorService` (SingleThreadExecutor).  
• **Reason:** Avoids UI thread blocking (ANR) during heavy calculations and disk I/O.  
• **Leak Prevention:** Task shutdown in ViewModel's `onCleared()`.  
________________________________________
## 💾 Data Management
• **Storage:** Direct SQLite (`SQLiteOpenHelper`) and internal app storage for photos.  
• **Persistence:** Database migration (Version 2 for photo support).  
________________________________________
## 🔐 Security
• No sensitive user data. Camera and file access implemented via secure `FileProvider`.  
________________________________________
## 🧪 Testing
• `MoonCalculator` algorithm verification against 2026 real-world phases.  
• Database migration verification.  
________________________________________
## 🚀 Expansion Opportunities
• Push notifications for Full Moon events.  
• GPS integration for precise moonrise/moonset calculations based on location.  
