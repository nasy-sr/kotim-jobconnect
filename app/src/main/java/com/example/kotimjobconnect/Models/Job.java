package com.example.kotimjobconnect.Models;

import java.util.Date;

public class Job {
    private String jobId;
    private String posterUid; // ID user yang memposting
    private String posterName; // Nama user yang memposting
    private String title;
    private String description;
    private String category; // Misal: "Tukang Bangunan", "Asisten Rumah Tangga", "Ojek"
    private String location; // Bisa juga pakai Lat/Lng nanti
    private double salary;
    private String salaryType; // Misal: "per hari", "per jam", "borongan"
    private Date postDate;
    private String status; // Misal: "Open", "In Progress", "Completed"

    public Job() {}

    public Job(String jobId, String posterUid, String posterName, String title, String description, String category, String location, double salary, String salaryType) {
        this.jobId = jobId;
        this.posterUid = posterUid;
        this.posterName = posterName;
        this.title = title;
        this.description = description;
        this.category = category;
        this.location = location;
        this.salary = salary;
        this.salaryType = salaryType;
        this.postDate = new Date(); // Set tanggal saat ini
        this.status = "Open"; // Status default
    }

    // --- Getters and Setters ---
    public String getJobId() { return jobId; }
    public void setJobId(String jobId) { this.jobId = jobId; }

    public String getPosterUid() { return posterUid; }
    public void setPosterUid(String posterUid) { this.posterUid = posterUid; }

    public String getPosterName() { return posterName; }
    public void setPosterName(String posterName) { this.posterName = posterName; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    public String getSalaryType() { return salaryType; }
    public void setSalaryType(String salaryType) { this.salaryType = salaryType; }

    public Date getPostDate() { return postDate; }
    public void setPostDate(Date postDate) { this.postDate = postDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
