package com.kodnest.placement.model;

public class Candidate {

    private int candidateId;
    private String name;
    private String email;
    private String qualification;
    private double cgpa;
    private int backlogs;

    // Default Constructor
    public Candidate() {
    }

    // Parameterized Constructor
    public Candidate(int candidateId, String name, String email,
            String qualification, double cgpa, int backlogs) {

        this.candidateId = candidateId;
        this.name = name;
        this.email = email;
        this.qualification = qualification;
        this.cgpa = cgpa;
        this.backlogs = backlogs;
    }

    // Getters and Setters
    public int getCandidateId() {
        return candidateId;
    }

    public void setCandidateId(int candidateId) {
        this.candidateId = candidateId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getQualification() {
        return qualification;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }

    public double getCgpa() {
        return cgpa;
    }

    public void setCgpa(double cgpa) {
        this.cgpa = cgpa;
    }

    public int getBacklogs() {
        return backlogs;
    }

    public void setBacklogs(int backlogs) {
        this.backlogs = backlogs;
    }

    @Override
    public String toString() {
        return "Candidate{"
                + "candidateId=" + candidateId
                + ", name='" + name + '\''
                + ", email='" + email + '\''
                + ", qualification='" + qualification + '\''
                + ", cgpa=" + cgpa
                + ", backlogs=" + backlogs
                + '}';
    }
}
