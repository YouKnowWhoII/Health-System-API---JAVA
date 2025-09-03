package com.w1954069.csa_cw_final.dao;

import com.w1954069.csa_cw_final.model.Appointment;
import com.w1954069.csa_cw_final.util.IDGenerator;

import java.util.ArrayList;
import java.util.List;

public class AppointmentDAO {
    // List of appointments for the system
    private static List<Appointment> appointments = new ArrayList<>();
    // ID generator for appointments
    private IDGenerator appointmentIdGenerator = new IDGenerator("A");

    // Add some sample data
    static {
        appointments.add(new Appointment("A000", "2021-12-01", "10:00", null, null));
    }

    // Get all appointments
    public List<Appointment> getAllAppointments() {
        return new ArrayList<>(appointments); // Return a copy to prevent direct modification of the internal list
    }

    // Get appointment by ID
    public Appointment getAppointmentById(String id) {
        // Loop through the list of appointments and return the appointment with the matching ID
        for (Appointment appointment : appointments) {
            if (appointment.getId().equalsIgnoreCase(id)) {
                return appointment;
            }
        }
        return null; // Return null if not found
    }

    // Get appointments by date
    public List<Appointment> getAppointmentsByDate(String date) {
        // Initialize a new list to store appointments on the given date
        List<Appointment> appointmentsOnDate = new ArrayList<>();
        // Loop through the list of appointments and add appointments with the matching date to the new list
        for (Appointment appointment : appointments) {
            if (appointment.getDate().equals(date)) {
                appointmentsOnDate.add(appointment);
            }
        }
        return appointmentsOnDate;
    }

    // Get appointments by patient ID
    public List<Appointment> getAppointmentsByPatientId(String patientId) {
        // Initialize a new list to store appointments for the given patient
        List<Appointment> appointmentsForPatient = new ArrayList<>();
        // Loop through the list of appointments and add appointments with the matching patient ID to the new list
        for (Appointment appointment : appointments) {
            if (appointment.getPatient() != null && appointment.getPatient().getId().equalsIgnoreCase(patientId)) {
                appointmentsForPatient.add(appointment);
            }
        }
        return appointmentsForPatient;
    }

    // Get appointments by doctor ID
    public List<Appointment> getAppointmentsByDoctorId(String doctorId) {
        // Initialize a new list to store appointments for the given doctor
        List<Appointment> appointmentsForDoctor = new ArrayList<>();
        // Loop through the list of appointments and add appointments with the matching doctor ID to the new list
        for (Appointment appointment : appointments) {
            if (appointment.getDoctor() != null && appointment.getDoctor().getId().equalsIgnoreCase(doctorId)) {
                appointmentsForDoctor.add(appointment);
            }
        }
        return appointmentsForDoctor;
    }

    // Add an appointment
    public void addAppointment(Appointment appointment) {
        // Generate a new ID for the appointment
        appointment.setId(appointmentIdGenerator.generateId());
        // Add the appointment to the list
        appointments.add(appointment);
    }

    // Update an appointment
    public void updateAppointment(String id, Appointment updatedAppointment) {
        int index = findAppointmentIndexById(id);
        validateIndex(index);
        appointments.set(index, updatedAppointment);
    }

    // Delete an appointment
    public void deleteAppointment(String id) {
        int index = findAppointmentIndexById(id);
        validateIndex(index);
        appointments.remove(index);
    }

    // Helper method to find the index of an appointment by ID
    private int findAppointmentIndexById(String id) {
        // Loop through the list of appointments and return the index of the appointment with the matching ID
        for (int i = 0; i < appointments.size(); i++) {
            if (appointments.get(i).getId().equals(id)) {
                return i;
            }
        }
        throw new IllegalArgumentException("Appointment not found");
    }

    // Helper method to validate the index
    private void validateIndex(int index) {
        if (index < 0 || index >= appointments.size()) {
            throw new IllegalArgumentException("Invalid index");
        }
    }
}
