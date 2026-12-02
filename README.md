# Kotim JobConnect

An Android job platform application connecting job seekers and job providers in East Kotawaringin (Kotawaringin Timur), Central Kalimantan, Indonesia.

Built in 2025 by a team of 3 as a Programming Language final project, with equal contributions across planning, UI/UX design, implementation, and testing.

## Features

- User registration and login with Firebase Authentication
- Real-time job posting and job listings powered by Cloud Firestore
- Case-insensitive job search
- Job location display on Google Maps with Geocoder support
- Profile photo upload from camera or gallery via ImgBB API
- Light and dark theme support

## Tech Stack

- **Language & IDE:** Java, Android Studio
- **Backend & Database:** Firebase Authentication, Cloud Firestore
- **Maps & Location:** Google Maps SDK, Geocoder
- **Networking & Media:** ImgBB API, OkHttp, Glide
- **UI:** Material Components for Android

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
