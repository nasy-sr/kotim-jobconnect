package com.example.kotimjobconnect.Models;

public class User {
    private String uid;
    private String name;
    private String email;
    private String phoneNumber;
    private String profileImageUrl;
    private double rating;
    private int jobsCompleted;

    // Diperlukan constructor kosong untuk beberapa library seperti Firebase
    public User() {}

    public User(String uid, String name, String email, String phoneNumber) {
        this.uid = uid;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.profileImageUrl = null; // Default
        this.rating = 0.0; // Default
        this.jobsCompleted = 0; // Default
    }

    // --- Getters and Setters ---
    public String getUid() { return uid; }
    public void setUid(String uid) { this.uid = uid; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getProfileImageUrl() { return profileImageUrl; }
    public void setProfileImageUrl(String profileImageUrl) { this.profileImageUrl = profileImageUrl; }

    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }

    public int getJobsCompleted() { return jobsCompleted; }
    public void setJobsCompleted(int jobsCompleted) { this.jobsCompleted = jobsCompleted; }
}
