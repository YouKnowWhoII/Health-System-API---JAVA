package com.w1954069.csa_cw_final.dao;

import com.w1954069.csa_cw_final.exception.EntityNotFoundException;
import com.w1954069.csa_cw_final.model.Doctor;
import com.w1954069.csa_cw_final.model.Patient;
import com.w1954069.csa_cw_final.model.Prescription;
import com.w1954069.csa_cw_final.util.IDGenerator;

import java.util.ArrayList;
import java.util.List;

public class PrescriptionDAO {
    // List of prescriptions for the system
    private static List<Prescription> prescriptions = new ArrayList<>();
    // ID generator for prescriptions
    private IDGenerator prescriptionIdGenerator = new IDGenerator("PR");

    // Add some sample data
    static {
        prescriptions.add(new Prescription("PR000", null, null, "Paracetamol, Piriton", "2, 2", "Twice a day, after food", "10 days"));
    }

    // Get all prescriptions
    public List<Prescription> getAllPrescriptions() {
        return new ArrayList<>(prescriptions); // Return a copy to prevent direct modification of the internal list
    }

    // Get prescription by ID
    public Prescription getPrescriptionById(String id) {
        // Loop through the list of prescriptions and return the prescription with the matching ID
        for (Prescription prescription : prescriptions) {
            if (prescription.getId().equalsIgnoreCase(id)) {
                return prescription;
            }
        }
        // Throw EntityNotFoundException if prescription not found
        throw new EntityNotFoundException("Prescription", "Prescription not found with id: " + id);
    }

    // Get prescriptions by patient ID
    public List<Prescription> getPrescriptionsByPatientId(String patientId) {
        // Initialize a new list to store prescriptions for the given patient
        List<Prescription> prescriptionsForPatient = new ArrayList<>();
        // Loop through the list of prescriptions and add prescriptions with the matching patient ID to the new list
        for (Prescription prescription : prescriptions) {
            Patient patient = prescription.getPatient();
            if (patient != null && patient.getId().equalsIgnoreCase(patientId)) {
                prescriptionsForPatient.add(prescription);
            }
        }
        return prescriptionsForPatient;
    }

    // Get prescriptions by doctor ID
    public List<Prescription> getPrescriptionsByDoctorId(String doctorId) {
        // Initialize a new list to store prescriptions for the given doctor
        List<Prescription> prescriptionsForDoctor = new ArrayList<>();
        // Loop through the list of prescriptions and add prescriptions with the matching doctor ID to the new list
        for (Prescription prescription : prescriptions) {
            Doctor doctor = prescription.getDoctor();
            if (doctor != null && doctor.getId().equalsIgnoreCase(doctorId)) {
                prescriptionsForDoctor.add(prescription);
            }
        }
        return prescriptionsForDoctor;
    }

    // Add a new prescription
    public void addPrescription(Prescription prescription) {
        // Generate a new ID for the prescription
        prescription.setId(prescriptionIdGenerator.generateId());
        prescriptions.add(prescription);
    }

    // Update prescription
    public void updatePrescription(String id, Prescription updatedPrescription) {
        int index = findPrescriptionIndexById(id);
        validateIndex(index);
        prescriptions.set(index, updatedPrescription);
    }

    // Delete prescription
    public void deletePrescription(String id) {
        int index = findPrescriptionIndexById(id);
        validateIndex(index);
        prescriptions.remove(index);
    }

    // Helper method to find the index of a prescription by ID
    private int findPrescriptionIndexById(String id) {
        for (int i = 0; i < prescriptions.size(); i++) {
            if (prescriptions.get(i).getId().equals(id)) {
                return i;
            }
        }
        throw new IllegalArgumentException("Prescription not found");
    }

    // Helper method to validate the index
    private void validateIndex(int index) {
        if (index < 0 || index >= prescriptions.size()) {
            throw new IllegalArgumentException("Invalid index");
        }
    }
}
