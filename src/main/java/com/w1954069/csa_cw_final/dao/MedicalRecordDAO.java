package com.w1954069.csa_cw_final.dao;

import com.w1954069.csa_cw_final.exception.EntityNotFoundException;
import com.w1954069.csa_cw_final.model.MedicalRecord;
import com.w1954069.csa_cw_final.util.IDGenerator;

import java.util.ArrayList;
import java.util.List;

public class MedicalRecordDAO {
    // List of medical records
    private static List<MedicalRecord> medicalRecords = new ArrayList<>();
    // ID generator for medical records
    private IDGenerator medicalRecordIdGenerator = new IDGenerator("MR");

    // Add some sample data
    static {
        medicalRecords.add(new MedicalRecord("MR000", null, "Dengue", "Jeewani"));
    }

    // Get all medical records
    public List<MedicalRecord> getAllMedicalRecords() {
        return new ArrayList<>(medicalRecords); // Return a copy to prevent direct modification of the internal list
    }

    // Get medical record by ID
    public MedicalRecord getMedicalRecordById(String id) {
        // Loop through the list of medical records and return the medical record with the matching ID
        for (MedicalRecord medicalRecord : medicalRecords) {
            if (medicalRecord.getId().equalsIgnoreCase(id)) {
                return medicalRecord;
            }
        }
        // Throw EntityNotFoundException if medical record not found
        throw new EntityNotFoundException("MedicalRecord", "Medical record not found with id: " + id);
    }

    // Get medical records by patient ID
    public List<MedicalRecord> getMedicalRecordsByPatientId(String patientId) {
        // Initialize a new list to store medical records for the given patient
        List<MedicalRecord> recordsForPatient = new ArrayList<>();
        // Loop through the list of medical records and add records with the matching patient ID to the new list
        for (MedicalRecord record : medicalRecords) {
            if (record.getPatient().getId().equalsIgnoreCase(patientId)) {
                recordsForPatient.add(record);
            }
        }
        return recordsForPatient;
    }

    // Add a new medical record
    public void addMedicalRecord(MedicalRecord medicalRecord) {
        // Generate a new ID for the medical record
        medicalRecord.setId(medicalRecordIdGenerator.generateId());
        medicalRecords.add(medicalRecord);
    }

    // Update medical record
    public void updateMedicalRecord(String id, MedicalRecord updatedMedicalRecord) {
        int index = findMedicalRecordIndexById(id);
        validateIndex(index);
        medicalRecords.set(index, updatedMedicalRecord);
    }

    // Delete medical record
    public void deleteMedicalRecord(String id) {
        int index = findMedicalRecordIndexById(id);
        validateIndex(index);
        medicalRecords.remove(index);
    }

    // Helper method to find the index of a medical record by ID
    private int findMedicalRecordIndexById(String id) {
        for (int i = 0; i < medicalRecords.size(); i++) {
            if (medicalRecords.get(i).getId().equals(id)) {
                return i;
            }
        }
        throw new IllegalArgumentException("Medical record not found");
    }

    // Helper method to validate the index
    private void validateIndex(int index) {
        if (index < 0 || index >= medicalRecords.size()) {
            throw new IllegalArgumentException("Invalid index");
        }
    }
}
