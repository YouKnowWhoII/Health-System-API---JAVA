package com.w1954069.csa_cw_final.model;

public class Doctor extends Person {
    private String specialization;

    // Empty Constructor for Jackson
    public Doctor() {
        super();
    }

    // Constructor
    public Doctor(String id, String name, String contactInformation, String address,
                  String specialization) {
        super(id, name, contactInformation, address);
        this.specialization = specialization;
    }

    // Getters and Setters
    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }
}
