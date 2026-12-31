package com.kodnest.placement.model;

import java.time.LocalDate;

public class PlacementApplication {

    private int applicationId;
    private int candidateId;
    private int driveId;
    private String status;
    private LocalDate appliedDate;

    public PlacementApplication() {
    }

    public PlacementApplication(int applicationId, int candidateId,
            int driveId, String status,
            LocalDate appliedDate) {

        this.applicationId = applicationId;
        this.candidateId = candidateId;
        this.driveId = driveId;
        this.status = status;
        this.appliedDate = appliedDate;
    }

    public int getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(int applicationId) {
        this.applicationId = applicationId;
    }

    public int getCandidateId() {
        return candidateId;
    }

    public void setCandidateId(int candidateId) {
        this.candidateId = candidateId;
    }

    public int getDriveId() {
        return driveId;
    }

    public void setDriveId(int driveId) {
        this.driveId = driveId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getAppliedDate() {
        return appliedDate;
    }

    public void setAppliedDate(LocalDate appliedDate) {
        this.appliedDate = appliedDate;
    }

    @Override
    public String toString() {
        return "PlacementApplication{"
                + "applicationId=" + applicationId
                + ", candidateId=" + candidateId
                + ", driveId=" + driveId
                + ", status='" + status + '\''
                + ", appliedDate=" + appliedDate
                + '}';
    }
}
