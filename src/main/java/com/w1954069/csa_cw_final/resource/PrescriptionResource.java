package com.w1954069.csa_cw_final.resource;

import com.w1954069.csa_cw_final.dao.PrescriptionDAO;
import com.w1954069.csa_cw_final.model.Prescription;
import com.w1954069.csa_cw_final.dao.PatientDAO;
import com.w1954069.csa_cw_final.model.Patient;
import com.w1954069.csa_cw_final.dao.DoctorDAO;
import com.w1954069.csa_cw_final.model.Doctor;
import com.w1954069.csa_cw_final.exception.EntityNotFoundException;
import com.w1954069.csa_cw_final.exception.NoDataException;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Path("/prescriptions")
public class PrescriptionResource {

    private static final Logger LOGGER = LoggerFactory.getLogger(PrescriptionResource.class);
    private PrescriptionDAO prescriptionDAO = new PrescriptionDAO();

    // HTTP GET method to retrieve all prescriptions
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAllPrescriptions() {
        LOGGER.info("Getting all prescriptions");
        // Retrieve all prescriptions from the DAO
        List<Prescription> prescriptions = prescriptionDAO.getAllPrescriptions();
        // If no prescriptions are found, throw a NoDataException
        if (prescriptions.isEmpty()) {
            throw new NoDataException("No data available for Prescription");
        }
        // Return the list of prescriptions
        LOGGER.info("Returning all prescriptions");
        return Response.ok(prescriptions).build();
    }

    // HTTP GET method to retrieve a prescription by ID
    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getPrescription(@PathParam("id") String id) {
        try {
            LOGGER.info("Getting prescription by ID: {}", id);
            // Retrieve the prescription by ID from the DAO
            Prescription prescription = prescriptionDAO.getPrescriptionById(id);
            // Return the prescription
            LOGGER.info("Returning prescription with ID: {}", id);
            return Response.ok(prescription).build();
        } catch (IllegalArgumentException e) {
            // If the prescription is not found, throw an EntityNotFoundException
            throw new EntityNotFoundException("Prescription", "Prescription not found with id: " + id);
        }
    }

    // HTTP GET method to retrieve prescriptions by patient ID
    @GET
    @Path("/patient/{patientId}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getPrescriptionsByPatientId(@PathParam("patientId") String patientId) {
        LOGGER.info("Getting prescriptions for patient with ID: {}", patientId);
        // Retrieve prescriptions by patient ID from the DAO
        List<Prescription> prescriptions = prescriptionDAO.getPrescriptionsByPatientId(patientId);
        // If no prescriptions are found, throw a NoDataException
        if (prescriptions.isEmpty()) {
            throw new NoDataException("No prescriptions found for patient with id: " + patientId);
        }
        // Return the list of prescriptions
        LOGGER.info("Returning prescriptions for patient with ID: {}", patientId);
        return Response.ok(prescriptions).build();
    }

    // HTTP GET method to retrieve prescriptions by doctor ID
    @GET
    @Path("/doctor/{doctorId}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getPrescriptionsByDoctorId(@PathParam("doctorId") String doctorId) {
        LOGGER.info("Getting prescriptions for doctor with ID: {}", doctorId);
        // Retrieve prescriptions by doctor ID from the DAO
        List<Prescription> prescriptions = prescriptionDAO.getPrescriptionsByDoctorId(doctorId);
        // If no prescriptions are found, throw a NoDataException
        if (prescriptions.isEmpty()) {
            throw new NoDataException("No prescriptions found for doctor with id: " + doctorId);
        }
        // Return the list of prescriptions
        LOGGER.info("Returning prescriptions for doctor with ID: {}", doctorId);
        return Response.ok(prescriptions).build();
    }

    // HTTP POST method to add a new prescription
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response addPrescription(@QueryParam("patientId") String patientId, @QueryParam("doctorId") String doctorId, Prescription prescription) {
        // Validate the prescription data and retrieve the patient
        Patient patient = getPatient(patientId, doctorId, prescription);

        // Retrieve the doctor from the DAO
        DoctorDAO doctorDAO = new DoctorDAO();
        LOGGER.info("Getting doctor by ID: {}", doctorId);
        Doctor doctor = doctorDAO.getDoctorById(doctorId);
        // If the doctor is not found, throw an EntityNotFoundException
        if (doctor == null) {
            throw new EntityNotFoundException("Doctor", "Doctor not found with id: " + doctorId);
        }

        // Set the patient and doctor for the prescription
        prescription.setPatient(patient);
        prescription.setDoctor(doctor);
        LOGGER.info("Adding new prescription");
        // Add the prescription to the DAO
        prescriptionDAO.addPrescription(prescription);
        // Return a success response
        LOGGER.info("Prescription created successfully");
        return Response.status(Response.Status.CREATED)
                .entity("Prescription created successfully")
                .build();
    }

    // Helper method to retrieve the patient and validate prescription data
    private static Patient getPatient(String patientId, String doctorId, Prescription prescription) {
        if (prescription == null || prescription.getMedication() == null || prescription.getDosage() == null || prescription.getInstructions() == null || prescription.getDuration() == null || patientId == null || doctorId == null) {
            // If any required data is missing, throw a BadRequestException
            throw new BadRequestException("Invalid prescription data");
        }

        // Retrieve the patient from the DAO
        PatientDAO patientDAO = new PatientDAO();
        Patient patient = patientDAO.getPatientById(patientId);
        // If the patient is not found, throw an EntityNotFoundException
        if (patient == null) {
            throw new EntityNotFoundException("Patient", "Patient not found with id: " + patientId);
        }
        return patient;
    }

    // HTTP PUT method to update an existing prescription
    @PUT
    @Path("/{id}")
    public Response updatePrescription(@PathParam("id") String id,
                                       @QueryParam("medication") String medication,
                                       @QueryParam("dosage") String dosage,
                                       @QueryParam("instructions") String instructions,
                                       @QueryParam("duration") String duration,
                                       @QueryParam("patientId") String patientId,
                                       @QueryParam("doctorId") String doctorId) {
        try {
            LOGGER.info("Updating prescription with ID: {}", id);
            // Retrieve the prescription by ID from the DAO
            Prescription prescription = prescriptionDAO.getPrescriptionById(id);
            // If the prescription is not found, throw an EntityNotFoundException
            if (prescription == null) {
                throw new EntityNotFoundException("Prescription", "Prescription not found with id: " + id);
            }

            // Update prescription properties if provided
            if (medication != null) {
                prescription.setMedication(medication);
            }

            if (dosage != null) {
                prescription.setDosage(dosage);
            }

            if (instructions != null) {
                prescription.setInstructions(instructions);
            }

            if (duration != null) {
                prescription.setDuration(duration);
            }

            // Update patient if provided
            if (patientId != null) {
                // Retrieve the patient from the DAO
                PatientDAO patientDAO = new PatientDAO();
                Patient patient = patientDAO.getPatientById(patientId);
                // If the patient is not found, throw an EntityNotFoundException
                if (patient == null) {
                    throw new EntityNotFoundException("Patient", "Patient not found with id: " + patientId);
                }
                prescription.setPatient(patient);
            }

            // Update doctor if provided
            if (doctorId != null) {
                // Retrieve the doctor from the DAO
                DoctorDAO doctorDAO = new DoctorDAO();
                Doctor doctor = doctorDAO.getDoctorById(doctorId);
                // If the doctor is not found, throw an EntityNotFoundException
                if (doctor == null) {
                    throw new EntityNotFoundException("Doctor", "Doctor not found with id: " + doctorId);
                }
                prescription.setDoctor(doctor);
            }

            // Update the prescription in the DAO
            prescriptionDAO.updatePrescription(id, prescription);
            // Return a success response
            LOGGER.info("Prescription updated successfully");
            return Response.status(Response.Status.OK)
                    .entity("Prescription updated successfully")
                    .build();
        } catch (IllegalArgumentException e) {
            // If the prescription is not found, throw an EntityNotFoundException
            throw new EntityNotFoundException("Prescription", "Prescription not found with id: " + id);
        }
    }

    // HTTP DELETE method to delete a prescription by ID
    @DELETE
    @Path("/{id}")
    public Response deletePrescription(@PathParam("id") String id) {
        try {
            LOGGER.info("Deleting prescription with ID: {}", id);
            // Delete the prescription by ID from the DAO
            prescriptionDAO.deletePrescription(id);
            // Return a success response
            LOGGER.info("Prescription deleted successfully");
            return Response.status(Response.Status.NO_CONTENT)
                    .entity("Prescription deleted successfully")
                    .build();
        } catch (IllegalArgumentException e) {
            // If the prescription is not found, throw an EntityNotFoundException
            throw new EntityNotFoundException("Prescription","Prescription not found with id: " + id);
        }
    }
}
