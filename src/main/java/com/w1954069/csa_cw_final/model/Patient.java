package com.w1954069.csa_cw_final.model;

public class Patient extends Person {
    private String medicalHistory;
    private String currentHealthStatus;

    // Empty Constructor for Jackson
    public Patient() {
        super();
    }

    // Constructor
    public Patient(String id, String name, String contactInformation, String address,
                   String medicalHistory, String currentHealthStatus) {
        super(id, name, contactInformation, address);
        this.medicalHistory = medicalHistory;
        this.currentHealthStatus = currentHealthStatus;
    }

    // Getters and Setters
    public String getMedicalHistory() {
        return medicalHistory;
    }

    public void setMedicalHistory(String medicalHistory) {
        this.medicalHistory = medicalHistory;
    }

    public String getCurrentHealthStatus() {
        return currentHealthStatus;
    }

    public void setCurrentHealthStatus(String currentHealthStatus) {
        this.currentHealthStatus = currentHealthStatus;
    }
}
