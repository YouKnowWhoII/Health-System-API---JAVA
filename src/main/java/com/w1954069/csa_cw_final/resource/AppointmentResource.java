package com.w1954069.csa_cw_final.resource;

import com.w1954069.csa_cw_final.dao.AppointmentDAO;
import com.w1954069.csa_cw_final.dao.DoctorDAO;
import com.w1954069.csa_cw_final.dao.PatientDAO;
import com.w1954069.csa_cw_final.model.Doctor;
import com.w1954069.csa_cw_final.model.Patient;
import com.w1954069.csa_cw_final.model.Appointment;
import com.w1954069.csa_cw_final.exception.EntityNotFoundException;
import com.w1954069.csa_cw_final.exception.NoDataException;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Path("/appointments")
public class AppointmentResource {

    // Logger for logging
    private static final Logger LOGGER = LoggerFactory.getLogger(AppointmentResource.class);
    // AppointmentDAO object to interact with the database
    private AppointmentDAO appointmentDAO = new AppointmentDAO();

    // HTTP GET method to get all appointments
    @GET
    // Set response type to JSON
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAllAppointments() {
        LOGGER.info("Getting all appointments");
        // Get all appointments from the database
        List<Appointment> appointments = appointmentDAO.getAllAppointments();
        // If no appointments are found, throw NoDataException
        if (appointments.isEmpty()) {
            throw new NoDataException("No data available for Appointment");
        }
        // Return all appointments
        LOGGER.info("Returning all appointments");
        return Response.ok(appointments).build();
    }

    // HTTP GET method to get appointment by ID
    @GET
    // Path to get appointment by ID
    @Path("/{id}")
    // Set response type to JSON
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAppointment(@PathParam("id") String id) {
        try {
            LOGGER.info("Getting appointment by ID: {}", id);
            // Get appointment by ID from the database
            Appointment appointment = appointmentDAO.getAppointmentById(id);
            // If no appointment is found, throw EntityNotFoundException
            if (appointment == null) {
                LOGGER.info("No appointment found with ID: {}", id);
                throw new EntityNotFoundException("Appointment", "Appointment not found with id: " + id);
            }
            // Return appointment
            LOGGER.info("Returning appointment with ID: {}", id);
            return Response.ok(appointment).build();
        } catch (IllegalArgumentException e) {
            // If ID is invalid, throw EntityNotFoundException
            throw new EntityNotFoundException("Appointment", "Appointment not found with id: " + id);
        }
    }

    // HTTP GET method to get appointments by date
    @GET
    // Path to get appointments by date
    @Path("/date/{date}")
    // Set response type to JSON
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAppointmentsByDate(@PathParam("date") String date) {
        LOGGER.info("Getting appointments on date: {}", date);
        // Get appointments by date from the database
        List<Appointment> appointments = appointmentDAO.getAppointmentsByDate(date);
        // If no appointments are found, throw NoDataException
        if (appointments.isEmpty()) {
            throw new NoDataException("No appointments found on date: " + date);
        }
        // Return appointments
        LOGGER.info("Returning appointments on date: {}", date);
        return Response.ok(appointments).build();
    }

    // HTTP GET method to get appointments by patient ID
    @GET
    // Path to get appointments by patient ID
    @Path("/patient/{patientId}")
    // Set response type to JSON
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAppointmentsByPatientId(@PathParam("patientId") String patientId) {
        // Get appointments by patient ID from the database
        LOGGER.info("Getting appointments for patient with id: {}", patientId);
        List<Appointment> appointments = appointmentDAO.getAppointmentsByPatientId(patientId);
        // If no appointments are found, throw NoDataException
        if (appointments.isEmpty()) {
            throw new NoDataException("No appointments found for patient with id: " + patientId);
        }
        // Return appointments
        LOGGER.info("Returning appointments for patient with id: {}", patientId);
        return Response.ok(appointments).build();
    }

    // HTTP GET method to get appointments by doctor ID
    @GET
    // Path to get appointments by doctor ID
    @Path("/doctor/{doctorId}")
    // Set response type to JSON
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAppointmentsByDoctorId(@PathParam("doctorId") String doctorId) {
        // Get appointments by doctor ID from the database
        LOGGER.info("Getting appointments for doctor with id: {}", doctorId);
        // Get appointments by doctor ID from the database
        List<Appointment> appointments = appointmentDAO.getAppointmentsByDoctorId(doctorId);
        // If no appointments are found, throw NoDataException
        if (appointments.isEmpty()) {
            throw new NoDataException("No appointments found for doctor with id: " + doctorId);
        }
        // Return appointments
        LOGGER.info("Returning appointments for doctor with id: {}", doctorId);
        return Response.ok(appointments).build();
    }

    // HTTP POST method to schedule an appointment
    @POST
    // Set request type to JSON
    @Consumes(MediaType.APPLICATION_JSON)
    // Query parameters to get doctor ID and patient ID
    public Response scheduleAppointment(Appointment appointment, @QueryParam("doctorId") String doctorId, @QueryParam("patientId") String patientId) {
        // If appointment data is invalid, throw BadRequestException
        if (appointment == null || appointment.getDate() == null || appointment.getTime() == null || doctorId == null || patientId == null) {
            throw new BadRequestException("Invalid appointment data");
        }

        // Get doctor by ID from the database and throw EntityNotFoundException if not found
        DoctorDAO doctorDAO = new DoctorDAO();
        LOGGER.info("Getting doctor by ID: {}", doctorId);
        Doctor doctor = doctorDAO.getDoctorById(doctorId);
        if (doctor == null) {
            throw new EntityNotFoundException("Doctor", "Doctor not found with id: " + doctorId);
        }

        // Get patient by ID from the database and throw EntityNotFoundException if not found
        PatientDAO patientDAO = new PatientDAO();
        LOGGER.info("Getting patient by ID: {}", patientId);
        Patient patient = patientDAO.getPatientById(patientId);
        if (patient == null) {
            throw new EntityNotFoundException("Patient", "Patient not found with id: " + patientId);
        }

        // Set doctor and patient for the appointment
        appointment.setDoctor(doctor);
        appointment.setPatient(patient);

        // Schedule the appointment
        LOGGER.info("Scheduling appointment");
        appointmentDAO.addAppointment(appointment);
        LOGGER.info("Appointment scheduled successfully");
        // Return success message
        return Response.status(Response.Status.CREATED)
                .entity("Appointment scheduled successfully")
                .build();
    }

    // HTTP PUT method to update an appointment
    @PUT
    // Path to update an appointment
    @Path("/{id}")
    // Query parameters to update date, time, patient ID, and doctor ID
    public Response updateAppointment(@PathParam("id") String id,
                                      @QueryParam("date") String date,
                                      @QueryParam("time") String time,
                                      @QueryParam("patientId") String patientId,
                                      @QueryParam("doctorId") String doctorId) {
        try {
            // Get appointment by ID from the database and throw EntityNotFoundException if not found
            LOGGER.info("Updating appointment with ID: {}", id);
            Appointment appointment = appointmentDAO.getAppointmentById(id);
            if (appointment == null) {
                throw new EntityNotFoundException("Appointment", "Appointment not found with id: " + id);
            }

            // Update appointment data if provided
            if (date != null) {
                appointment.setDate(date);
            }

            if (time != null) {
                appointment.setTime(time);
            }

            if (patientId != null) {
                PatientDAO patientDAO = new PatientDAO();
                Patient patient = patientDAO.getPatientById(patientId);
                if (patient == null) {
                    throw new EntityNotFoundException("Patient", "Patient not found with id: " + patientId);
                }
                appointment.setPatient(patient);
            }

            if (doctorId != null) {
                DoctorDAO doctorDAO = new DoctorDAO();
                Doctor doctor = doctorDAO.getDoctorById(doctorId);
                if (doctor == null) {
                    throw new EntityNotFoundException("Doctor", "Doctor not found with id: " + doctorId);
                }
                appointment.setDoctor(doctor);
            }

            // Update the appointment
            appointmentDAO.updateAppointment(id, appointment);
            LOGGER.info("Appointment updated successfully");
            // Return success message
            return Response.status(Response.Status.OK)
                    .entity("Appointment updated successfully")
                    .build();
        } catch (IllegalArgumentException e) {
            // If ID is invalid, throw EntityNotFoundException
            throw new EntityNotFoundException("Appointment", "Appointment not found with id: " + id);
        }
    }

    // HTTP DELETE method to cancel an appointment
    @DELETE
    // Path to cancel an appointment
    @Path("/{id}")
    public Response deleteAppointment(@PathParam("id")  String id) {
        try {
            // Delete appointment by ID from the database
            LOGGER.info("Deleting appointment with ID: {}", id);
            appointmentDAO.deleteAppointment(id);
            LOGGER.info("Appointment cancelled successfully");
            // Return success message
            return Response.status(Response.Status.NO_CONTENT)
                    .entity("Appointment cancelled successfully")
                    .build();
        } catch (IllegalArgumentException e) {
            // If ID is invalid, throw EntityNotFoundException
            throw new EntityNotFoundException("Appointment","Appointment not found with id: " + id);
        }
    }
}