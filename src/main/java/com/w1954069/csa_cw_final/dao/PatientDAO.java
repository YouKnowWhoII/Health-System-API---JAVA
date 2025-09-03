package com.w1954069.csa_cw_final.dao;

import com.w1954069.csa_cw_final.model.Patient;
import com.w1954069.csa_cw_final.util.IDGenerator;

import java.util.ArrayList;
import java.util.List;

public class PatientDAO {
    // List to store patients
    private static List<Patient> patients = new ArrayList<>();
    // ID generator for patients
    private IDGenerator patientIdGenerator = new IDGenerator("P");

    // Get all patients
    static {
        patients.add(new Patient("P000","John Cena", "johncena@cme.com", "435, Summervile Rd, Atlanta","Dengue" ,"CRITICAL"));
    }

    // Get all patients
    public List<Patient> getAllPatients() {
        return new ArrayList<>(patients); // Return a copy to prevent direct modification of the internal list
    }

    // Get patient by ID
    public Patient getPatientById(String id) {
        // Loop through the list of patients and return the patient with the matching ID
        for (Patient patient : patients) {
            if (patient.getId().equalsIgnoreCase(id)) {
                return patient;
            }
        }
        return null; // Return null if not found
    }

    // Get patients by health status
    public List<Patient> getPatientsByHealthStatus(String healthStatus) {
        // Initialize a new list to store patients with the given health status
        List<Patient> patientsWithHealthStatus = new ArrayList<>();
        // Loop through the list of patients and add patients with the matching health status to the new list
        for (Patient patient : patients) {
            if (patient.getCurrentHealthStatus().equalsIgnoreCase(healthStatus)) {
                patientsWithHealthStatus.add(patient);
            }
        }
        return patientsWithHealthStatus;
    }

    // Add a new patient
    public void addPatient(Patient patient) {
        // Generate a new ID for the patient
        patient.setId(patientIdGenerator.generateId());
        patients.add(patient);
    }

    // Update patient
    public void updatePatient(String id, Patient updatedPatient) {
        int index = findPatientIndexById(id);
        validateIndex(index);
        patients.set(index, updatedPatient);
    }

    // Delete patient
    public void deletePatient(String id) {
        int index = findPatientIndexById(id);
        validateIndex(index);
        patients.remove(index);
    }

    //Helper method to find the index of a patient by ID
    private int findPatientIndexById(String id) {
        for (int i = 0; i < patients.size(); i++) {
            if (patients.get(i).getId().equals(id)) {
                return i;
            }
        }
        throw new IllegalArgumentException("Patient not found");
    }

    // Helper method to validate the index
    private void validateIndex(int index) {
        if (index < 0 || index >= patients.size()) {
            throw new IllegalArgumentException("Invalid index");
        }
    }
}
