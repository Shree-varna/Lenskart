# Lenskart Movies – Android Assignment 🎬

This project is developed as part of the **Lenskart Internship Program – Mobile App Development** coding assignment.

The application demonstrates the use of modern Android development practices using Kotlin, Fragments, and RecyclerView with a clean and modular project structure.

---

## 📱 Features
- Bottom Navigation with three sections:
    - Movies
    - Favourites
    - Watchlist
- Movies screen implemented using Fragment and RecyclerView
- Modular package structure for better readability and scalability
- Retrofit setup included for future API integration

---

## 🛠 Tech Stack
- Kotlin
- Android Studio
- Fragments
- RecyclerView
- Retrofit (network layer setup)
- XML Layouts
- Material Design Components

---

## 📂 Project Structure
com.example.lenskartmovies
│
├── adapter
│ └── MovieAdapter.kt
│
├── model
│ └── Movie.kt
│
├── network
│ ├── ApiService.kt
│ ├── RetrofitClient.kt
│ └── MovieResponse.kt
│
├── MoviesFragment.kt
├── FavouritesFragment.kt
├── WatchlistFragment.kt
└── MainActivity.kt


---

## ▶️ Setup Instructions
1. Clone the repository from GitHub
2. Open the project in **Android Studio**
3. Allow Gradle to sync completely
4. Ensure an emulator or physical device is available

---

## ▶️ Steps to Run Locally
1. Select an emulator or connect an Android device
2. Click **Run ▶️** in Android Studio
3. The app launches with bottom navigation
4. Navigate to the Movies tab to view the movies screen

---

## 📌 Assumptions & Notes
- Movie data is currently loaded using static sample data
- Network layer is prepared for API integration but not yet connected
- Focus was on clean architecture and correct Android component usage

---

## 👩‍💻 Author
**Shree Varna M**  
BMS College of Engineering

---

## ✅ Declaration
This submission is my **original work**, created specifically for the Lenskart internship assignment.
