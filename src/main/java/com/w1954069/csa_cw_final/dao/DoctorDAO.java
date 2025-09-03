package com.w1954069.csa_cw_final.dao;

import com.w1954069.csa_cw_final.model.Doctor;
import com.w1954069.csa_cw_final.util.IDGenerator;

import java.util.ArrayList;
import java.util.List;

public class DoctorDAO {
    // List of doctors
    private static List<Doctor> doctors = new ArrayList<>();
    // ID generator for doctors
    private IDGenerator doctorIdGenerator = new IDGenerator("D");

    // Add some sample data
    static {
        doctors.add(new Doctor("D000", "Dr. Amantha Perera", "0743569870", "123, Main St, Colombo", "Physician"));
    }

    // Get all doctors
    public List<Doctor> getAllDoctors() {
        return new ArrayList<>(doctors); // Return a copy to prevent direct modification of the internal list
    }

    // Get doctor by ID
    public Doctor getDoctorById(String id) {
        // Loop through the list of doctors and return the doctor with the matching ID
        for (Doctor doctor : doctors) {
            if (doctor.getId().equalsIgnoreCase(id)) {
                return doctor;
            }
        }
        return null; // Return null if not found
    }

    // Get doctors by specialization
    public List<Doctor> getDoctorsBySpecialization(String specialization) {
        // Initialize a new list to store doctors with the given specialization
        List<Doctor> doctorsWithSpecialization = new ArrayList<>();
        // Loop through the list of doctors and add doctors with the matching specialization to the new list
        for (Doctor doctor : doctors) {
            if (doctor.getSpecialization().equalsIgnoreCase(specialization)) {
                doctorsWithSpecialization.add(doctor);
            }
        }
        return doctorsWithSpecialization;
    }

    // Add a new doctor
    public void addDoctor(Doctor doctor) {
        // Generate a new ID for the doctor
        doctor.setId(doctorIdGenerator.generateId());
        doctors.add(doctor);
    }

    // Update doctor
    public void updateDoctor(String id, Doctor updatedDoctor) {
        int index = findDoctorIndexById(id);
        validateIndex(index);
        doctors.set(index, updatedDoctor);
    }

    // Delete doctor
    public void deleteDoctor(String id) {
        int index = findDoctorIndexById(id);
        validateIndex(index);
        doctors.remove(index);
    }

    // Helper method to find the index of a doctor by ID
    private int findDoctorIndexById(String id) {
        for (int i = 0; i < doctors.size(); i++) {
            if (doctors.get(i).getId().equals(id)) {
                return i;
            }
        }
        throw new IllegalArgumentException("Doctor not found");
    }

    // Helper method to validate the index
    private void validateIndex(int index) {
        if (index < 0 || index >= doctors.size()) {
            throw new IllegalArgumentException("Invalid index");
        }
    }
}
