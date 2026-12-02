# Kotim JobConnect

An Android job platform application designed to help residents of East Kotawaringin (Kotawaringin Timur), Central Kalimantan, Indonesia find local and informal workers (such as daily laborers, handymen, and local service providers) quickly and affordably.

Built in 2025 by Group 3 as the final project for the Programming Language practicum (Even Semester 2024/2025), Information Systems Study Program, Faculty of Computer Science, Universitas Darwan Ali.

## Features

- Splash screen with automatic login session check
- User registration, login, and logout using Firebase Authentication
- Real-time job creation and job listings powered by Cloud Firestore (`addSnapshotListener`)
- Option to hide salary details when posting a job
- Case-insensitive job search by title
- Job detail screen with interactive Google Maps location marker and Geocoder support
- Poster profile view, user profile screen, and profile editing with camera or gallery photo upload via ImgBB API
- Light and dark theme support

## Download

Download the latest Android APK from [GitHub Releases (v1.0.0)](https://github.com/nasy-sr/kotim-jobconnect/releases) (`Kotim.JobConnect.apk`, 8.86 MB).

## Screenshots

| Splash | Login | Register | Home |
| :---: | :---: | :---: | :---: |
| <img src="screenshots/splash.jpg" width="180" alt="Splash Screen" /> | <img src="screenshots/login.jpg" width="180" alt="Login Screen" /> | <img src="screenshots/register.jpg" width="180" alt="Register Screen" /> | <img src="screenshots/home.jpg" width="180" alt="Home Screen" /> |

| Job Detail & Map | Add Job | Profile | Edit Profile |
| :---: | :---: | :---: | :---: |
| <img src="screenshots/detail-map.jpg" width="180" alt="Job Detail and Map Screen" /> | <img src="screenshots/add-job.jpg" width="180" alt="Add Job Screen" /> | <img src="screenshots/profile.jpg" width="180" alt="Profile Screen" /> | <img src="screenshots/edit-profile.jpg" width="180" alt="Edit Profile Screen" /> |

## Tech Stack

- **Language & IDE:** Java, Android Studio
- **Backend & Database:** Firebase Authentication, Cloud Firestore
- **Maps & Location:** Google Maps SDK, Android Geocoder
- **Networking & Media:** ImgBB API, OkHttp, Glide
- **UI:** Material Components for Android, RecyclerView, CardView

## Project Structure

```text
app/src/main/java/com/example/kotimjobconnect/
|-- activities/
|   |-- AddJobActivity.java
|   |-- DetailActivity.java
|   |-- EditProfileActivity.java
|   |-- LoginActivity.java
|   |-- MainActivity.java
|   |-- ProfileActivity.java
|   |-- RegisterActivity.java
|   |-- SplashActivity.java
|   `-- UserProfileActivity.java
|-- Adapter/
|   `-- JobAdapter.java
`-- Models/
    |-- Job.java
    `-- User.java
```

## Setup Notes

To run this project locally in Android Studio:

1. Clone this repository.
2. Create a Firebase project, enable **Firebase Authentication** and **Cloud Firestore**, and place your `google-services.json` file inside the `app/` directory.
3. Configure your Google Maps API key and ImgBB API key locally before building.
4. Sync Gradle and run the app on an Android device or emulator.

## Team

Developed collaboratively by Group 3 (Information Systems, Universitas Darwan Ali, 2025) with equal contributions across planning, UI/UX design, implementation, and testing:

- Nasywa Salsabiila Romadhona
- Setiandi Dwi Nugroho
- M. Nurraditya
