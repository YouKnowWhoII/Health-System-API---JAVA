package com.w1954069.csa_cw_final.resource;

import com.w1954069.csa_cw_final.dao.MedicalRecordDAO;
import com.w1954069.csa_cw_final.dao.PatientDAO;
import com.w1954069.csa_cw_final.model.MedicalRecord;
import com.w1954069.csa_cw_final.exception.EntityNotFoundException;
import com.w1954069.csa_cw_final.exception.NoDataException;
import com.w1954069.csa_cw_final.model.Patient;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Path("/medicalRecords")
public class MedicalRecordResource {

    // Logger for logging
    private static final Logger LOGGER = LoggerFactory.getLogger(MedicalRecordResource.class);
    // MedicalRecordDAO object to interact with the database
    private MedicalRecordDAO medicalRecordDAO = new MedicalRecordDAO();

    // HTTP GET method to get all medical records
    @GET
    // Set response type to JSON
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAllMedicalRecords() {
        LOGGER.info("Getting all medical records");
        // Get all medical records from the database
        List<MedicalRecord> medicalRecords = medicalRecordDAO.getAllMedicalRecords();
        // If no medical records are found, throw NoDataException
        if (medicalRecords.isEmpty()) {
            throw new NoDataException("No data available for MedicalRecord");
        }
        // Return all medical records
        LOGGER.info("Returning all medical records");
        return Response.ok(medicalRecords).build();
    }

    // HTTP GET method to get medical record by ID
    @GET
    // Path to get medical record by ID
    @Path("/{id}")
    // Set response type to JSON
    @Produces(MediaType.APPLICATION_JSON)
    public Response getMedicalRecord(@PathParam("id") String id) {
        try {
            LOGGER.info("Getting medical record by ID: {}", id);
            // Get medical record by ID from the database
            MedicalRecord medicalRecord = medicalRecordDAO.getMedicalRecordById(id);
            // Return medical record
            LOGGER.info("Returning medical record with ID: {}", id);
            return Response.ok(medicalRecord).build();
        } catch (IllegalArgumentException e) {
            // If ID is invalid, throw EntityNotFoundException
            throw new EntityNotFoundException("MedicalRecord", "MedicalRecord not found with id: " + id);
        }
    }

    // HTTP GET method to get medical records by patient ID
    @GET
    // Path to get medical records by patient ID
    @Path("/patient/{patientId}")
    // Set response type to JSON
    @Produces(MediaType.APPLICATION_JSON)
    public Response getMedicalRecordsByPatientId(@PathParam("patientId") String patientId) {
        LOGGER.info("Getting medical records for patient with ID: {}", patientId);
        // Get medical records by patient ID from the database
        List<MedicalRecord> medicalRecords = medicalRecordDAO.getMedicalRecordsByPatientId(patientId);
        // If no medical records are found, throw NoDataException
        if (medicalRecords.isEmpty()) {
            throw new NoDataException("No medical records found for patient with id: " + patientId);
        }
        // Return medical records
        LOGGER.info("Returning medical records for patient with ID: {}", patientId);
        return Response.ok(medicalRecords).build();
    }

    // HTTP POST method to add a new medical record
    @POST
    // Set request type to JSON
    @Consumes(MediaType.APPLICATION_JSON)
    public Response addMedicalRecord(@QueryParam("patientId") String patientId, MedicalRecord medicalRecord) {
        // If medical record data is invalid, throw BadRequestException
        if (medicalRecord == null || medicalRecord.getDiagnoses() == null || medicalRecord.getTreatments() == null || patientId == null) {
            throw new BadRequestException("Invalid medical record data");
        }

        // Get patient by ID from the database and throw EntityNotFoundException if not found
        PatientDAO patientDAO = new PatientDAO();
        LOGGER.info("Getting patient by ID: {}", patientId);
        Patient patient = patientDAO.getPatientById(patientId);
        if (patient == null) {
            throw new EntityNotFoundException("Patient", "Patient not found with id: " + patientId);
        }

        // Set patient for the medical record
        medicalRecord.setPatient(patient);
        LOGGER.info("Adding new medical record");
        // Add new medical record
        medicalRecordDAO.addMedicalRecord(medicalRecord);
        LOGGER.info("Medical record created successfully");
        // Return success message
        return Response.status(Response.Status.CREATED)
                .entity("Medical record created successfully")
                .build();
    }

    // HTTP PUT method to update a medical record
    @PUT
    // Path to update a medical record
    @Path("/{id}")
    public Response updateMedicalRecord(@PathParam("id") String id,
                                        @QueryParam("diagnoses") String diagnoses,
                                        @QueryParam("treatments") String treatments,
                                        @QueryParam("patientId") String patientId) {
        try {
            LOGGER.info("Updating medical record with ID: {}", id);
            // Get medical record by ID from the database
            MedicalRecord medicalRecord = medicalRecordDAO.getMedicalRecordById(id);
            // If medical record not found, throw EntityNotFoundException
            if (medicalRecord == null) {
                throw new EntityNotFoundException("MedicalRecord", "Medical record not found with id: " + id);
            }

            // Update medical record data if provided
            if (diagnoses != null) {
                medicalRecord.setDiagnoses(diagnoses);
            }

            if (treatments != null) {
                medicalRecord.setTreatments(treatments);
            }

            if (patientId != null) {
                // Get patient by ID from the database and throw EntityNotFoundException if not found
                PatientDAO patientDAO = new PatientDAO();
                Patient patient = patientDAO.getPatientById(patientId);
                if (patient == null) {
                    throw new EntityNotFoundException("Patient", "Patient not found with id: " + patientId);
                }
                // Set patient for the medical record
                medicalRecord.setPatient(patient);
            }

            // Update the medical record
            medicalRecordDAO.updateMedicalRecord(id, medicalRecord);
            LOGGER.info("Medical record updated successfully");
            // Return success message
            return Response.status(Response.Status.OK)
                    .entity("Medical record updated successfully")
                    .build();
        } catch (IllegalArgumentException e) {
            // If ID is invalid, throw EntityNotFoundException
            throw new EntityNotFoundException("MedicalRecord", "Medical record not found with id: " + id);
        }
    }

    // HTTP DELETE method to delete a medical record
    @DELETE
    // Path to delete a medical record
    @Path("/{id}")
    public Response deleteMedicalRecord(@PathParam("id") String id) {
        try {
            LOGGER.info("Deleting medical record with ID: {}", id);
            // Delete medical record by ID from the database
            medicalRecordDAO.deleteMedicalRecord(id);
            LOGGER.info("Medical record deleted successfully");
            // Return success message
            return Response.status(Response.Status.NO_CONTENT)
                    .entity("Medical record deleted successfully")
                    .build();
        } catch (IllegalArgumentException e) {
            // If ID is invalid, throw EntityNotFoundException
            throw new EntityNotFoundException("MedicalRecord","MedicalRecord not found with id: " + id);
        }
    }
}
