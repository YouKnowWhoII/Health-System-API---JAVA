package com.w1954069.csa_cw_final.model;

public class Billing {
    private String id;
    private Patient patient;
    private Doctor doctor;
    private String invoiceDetails;
    private String paymentDetails;
    private double outstandingBalance;

    // Empty Constructor for Jackson
    public Billing() {}

    // Constructor
    public Billing(String id, Patient patient, Doctor doctor,
                   String invoiceDetails, String paymentDetails, double outstandingBalance) {
        this.id = id;
        this.patient = patient;
        this.doctor = doctor;
        this.invoiceDetails = invoiceDetails;
        this.paymentDetails = paymentDetails;
        this.outstandingBalance = outstandingBalance;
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

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    public String getInvoiceDetails() {
        return invoiceDetails;
    }

    public void setInvoiceDetails(String invoiceDetails) {
        this.invoiceDetails = invoiceDetails;
    }

    public String getPaymentDetails() {
        return paymentDetails;
    }

    public void setPaymentDetails(String paymentDetails) {
        this.paymentDetails = paymentDetails;
    }

    public double getOutstandingBalance() {
        return outstandingBalance;
    }

    public void setOutstandingBalance(double outstandingBalance) {
        this.outstandingBalance = outstandingBalance;
    }
}
