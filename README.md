# Personal Event Planner App (Java)

A simple yet functional Android application that allows users to manage upcoming events, trips, or appointments.  
Built with **Java**, **Room Database**, **Navigation Component**, and **MVVM** architecture.

![Android](https://img.shields.io/badge/Android-API%2021%2B-brightgreen)  
![Java](https://img.shields.io/badge/Java-17-blue)  
![Room](https://img.shields.io/badge/Room-2.6.1-green)  
![License](https://img.shields.io/badge/License-MIT-lightgrey)

---

## Features

- **Create** – Add a new event with:
  - Title
  - Category (Work / Social / Travel)
  - Location
  - Date & Time (via DatePicker + TimePicker)
- **Read** – Display all upcoming events in a list, automatically **sorted by date** (earliest first)
- **Update** – Edit any existing event (title, category, location, date/time)
- **Delete** – Remove unwanted events with a single tap
- **Validation**:
  - Title cannot be empty
  - Date/Time cannot be in the past
- **Persistence** – All events are stored locally using **Room** database (data survives app restart or device reboot)
- **Modern Navigation** – Bottom navigation bar to switch between **Event List** and **Add Event** screens (Fragment-based, using Jetpack Navigation Component)
- **User Feedback** – Toast messages for success (save/delete) and validation errors

---

## 🛠️ Tech Stack

| Component          | Technology                                      |
|--------------------|-------------------------------------------------|
| Language           | Java (JDK 17)                                   |
| UI                 | XML + Material Design Components                |
| Database           | Room (SQLite abstraction)                       |
| Architecture       | MVVM (ViewModel + LiveData + Repository)        |
| Navigation         | Jetpack Navigation Component + BottomNavView    |
| Asynchronous tasks | AsyncTask (for Room operations on background)   |
| Minimum SDK        | API 21 (Android 5.0 Lollipop)                   |
| Build tool         | Gradle (Groovy DSL)                             |

---

