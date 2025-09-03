package com.w1954069.csa_cw_final.model;

public class MedicalRecord {
    private String id;
    private Patient patient;
    private String diagnoses;
    private String treatments;

    // Empty Constructor for Jackson
    public MedicalRecord() {}

    // Constructor
    public MedicalRecord(String id, Patient patient, String diagnoses, String treatments) {
        this.id = id;
        this.patient = patient;
        this.diagnoses = diagnoses;
        this.treatments = treatments;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public String getDiagnoses() {
        return diagnoses;
    }

    public void setDiagnoses(String diagnoses) {
        this.diagnoses = diagnoses;
    }

    public String getTreatments() {
        return treatments;
    }

    public void setTreatments(String treatments) {
        this.treatments = treatments;
    }
}
