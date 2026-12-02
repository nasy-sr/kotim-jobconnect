# Kotim JobConnect

An Android job platform application designed to help residents of East Kotawaringin (Kotawaringin Timur), Central Kalimantan, Indonesia find local and informal workers (such as daily laborers, handymen, and local service providers) quickly and affordably.

Built in 2025 as a Programming Language final project at the Information Systems Study Program, Faculty of Computer Science, Universitas Darwan Ali.

## Features

- Splash screen with automatic login session check
- User registration, login, and logout using Firebase Authentication
- Real-time job posting and job listings powered by Cloud Firestore
- Job detail page displaying category, description, location, poster info, and formatted posting date
- Prefix-based job search by title
- User profile screen with camera integration and Firebase Storage photo upload

## Download

Download the latest Android APK from [GitHub Releases (v1.0.0)](https://github.com/nasy-sr/kotim-jobconnect/releases/tag/v1.0.0) (`Kotim.JobConnect.apk`, 8.86 MB).

## Screenshots

| Splash | Login | Register | Home |
| :---: | :---: | :---: | :---: |
| <img src="screenshots/splash.jpg" width="180" alt="Splash Screen" /> | <img src="screenshots/login.jpg" width="180" alt="Login Screen" /> | <img src="screenshots/register.jpg" width="180" alt="Register Screen" /> | <img src="screenshots/home.jpg" width="180" alt="Home Screen" /> |

| Job Detail & Map | Add Job | Profile | Edit Profile |
| :---: | :---: | :---: | :---: |
| <img src="screenshots/detail-map.jpg" width="180" alt="Job Detail and Map Screen" /> | <img src="screenshots/add-job.jpg" width="180" alt="Add Job Screen" /> | <img src="screenshots/profile.jpg" width="180" alt="Profile Screen" /> | <img src="screenshots/edit-profile.jpg" width="180" alt="Edit Profile Screen" /> |

## Tech Stack

- **Language & IDE:** Java, Android Studio
- **Backend & Database:** Firebase Authentication, Cloud Firestore, Firebase Storage
- **Media & UI:** Glide, Material Components for Android, RecyclerView

## Project Structure

```text
app/src/main/java/com/example/kotimjobconnect/
|-- MainActivity.java
|-- LoginActivity.java
|-- RegisterActivity.java
|-- AddJobActivity.java
|-- Adapter/
|   `-- JobAdapter.java
`-- Models/
    |-- Job.java
    `-- User.java
```

*Note: Additional screens documented in the final project report (`SplashActivity`, `DetailActivity`, and `ProfileActivity`) reflect the extended course submission build; `MapActivity` was deferred to prioritize core functionality.*

## Setup Notes

To run this project locally in Android Studio:

1. Clone this repository.
2. Create a Firebase project, enable **Firebase Authentication**, **Cloud Firestore**, and **Firebase Storage**, then place your `google-services.json` file inside the `app/` directory.
3. Sync Gradle and run the app on an Android device or emulator.

## Team

Developed collaboratively by Group 3 (Information Systems, Universitas Darwan Ali) with equal contributions across planning, UI/UX design, implementation, and testing:

- Nasywa Salsabiila Romadhona
- Setiandi Dwi Nugroho
- M. Nurraditya
