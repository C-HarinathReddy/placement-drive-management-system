package com.kodnest.placement.model;

public class Drive {

    private int driveId;
    private String companyName;
    private String role;
    private double minCgpa;
    private int maxBacklogs;

    // Default Constructor
    public Drive() {
    }

    // Parameterized Constructor
    public Drive(int driveId, String companyName, String role,
            double minCgpa, int maxBacklogs) {

        this.driveId = driveId;
        this.companyName = companyName;
        this.role = role;
        this.minCgpa = minCgpa;
        this.maxBacklogs = maxBacklogs;
    }

    // Getters and Setters
    public int getDriveId() {
        return driveId;
    }

    public void setDriveId(int driveId) {
        this.driveId = driveId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public double getMinCgpa() {
        return minCgpa;
    }

    public void setMinCgpa(double minCgpa) {
        this.minCgpa = minCgpa;
    }

    public int getMaxBacklogs() {
        return maxBacklogs;
    }

    public void setMaxBacklogs(int maxBacklogs) {
        this.maxBacklogs = maxBacklogs;
    }

    @Override
    public String toString() {
        return "Drive{"
                + "driveId=" + driveId
                + ", companyName='" + companyName + '\''
                + ", role='" + role + '\''
                + ", minCgpa=" + minCgpa
                + ", maxBacklogs=" + maxBacklogs
                + '}';
    }
}
