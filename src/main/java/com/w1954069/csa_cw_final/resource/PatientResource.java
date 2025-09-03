package com.w1954069.csa_cw_final.resource;

import com.w1954069.csa_cw_final.dao.PatientDAO;
import com.w1954069.csa_cw_final.model.Patient;
import com.w1954069.csa_cw_final.exception.EntityNotFoundException;
import com.w1954069.csa_cw_final.exception.NoDataException;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Path("/patients")
public class PatientResource {

    // Logger for logging
    private static final Logger LOGGER = LoggerFactory.getLogger(PatientResource.class);
    // PatientDAO object to interact with the database
    private PatientDAO patientDAO = new PatientDAO();

    // HTTP GET method to get all patients
    @GET
    // Set response type to JSON
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAllPatients() {
        LOGGER.info("Getting all patients");
        // Get all patients from the database
        List<Patient> patients = patientDAO.getAllPatients();
        // If no patients are found, throw NoDataException
        if (patients.isEmpty()) {
            throw new NoDataException("No data available for Patient");
        }
        // Return all patients
        LOGGER.info("Returning all patients");
        return Response.ok(patients).build();
    }

    // HTTP GET method to get patient by ID
    @GET
    // Path to get patient by ID
    @Path("/{id}")
    // Set response type to JSON
    @Produces(MediaType.APPLICATION_JSON)
    public Response getPatient(@PathParam("id") String id) {
        LOGGER.info("Getting patient by ID: {}", id);
        // Get patient by ID from the database
        Patient patient = patientDAO.getPatientById(id);
        // If patient not found, throw EntityNotFoundException
        if (patient == null) {
            throw new EntityNotFoundException("Patient", "Patient not found with id: " + id);
        }
        // Return patient
        LOGGER.info("Returning patient with ID: {}", id);
        return Response.ok(patient).build();
    }

    // HTTP GET method to get patients by health status
    @GET
    // Path to get patients by health status
    @Path("/status/{healthStatus}")
    // Set response type to JSON
    @Produces(MediaType.APPLICATION_JSON)
    public Response getPatientsByHealthStatus(@PathParam("healthStatus") String healthStatus) {
        LOGGER.info("Getting patients with health status: {}", healthStatus);
        // Get patients by health status from the database
        List<Patient> patients = patientDAO.getPatientsByHealthStatus(healthStatus);
        // If no patients are found, throw NoDataException
        if (patients.isEmpty()) {
            throw new NoDataException("No patients found with health status: " + healthStatus);
        }
        // Return patients
        LOGGER.info("Returning patients with health status: {}", healthStatus);
        return Response.ok(patients).build();
    }

    // HTTP POST method to add a new patient
    @POST
    // Set request type to JSON
    @Consumes(MediaType.APPLICATION_JSON)
    public Response addPatient(Patient patient) {
        // If patient data is invalid, throw BadRequestException
        if (patient == null ||
                patient.getName() == null || patient.getName().trim().isEmpty() ||
                patient.getContactInformation() == null || patient.getContactInformation().trim().isEmpty() ||
                patient.getAddress() == null || patient.getAddress().trim().isEmpty()) {
            throw new BadRequestException("Invalid patient data");
        }
        LOGGER.info("Adding new patient");
        // Add new patient
        patientDAO.addPatient(patient);
        LOGGER.info("Patient added successfully");
        // Return success message
        return Response.status(Response.Status.CREATED)
                .entity("Patient created successfully")
                .build();
    }

    // HTTP PUT method to update a patient
    @PUT
    // Path to update a patient
    @Path("/{id}")
    public Response updatePatient(@PathParam("id") String id,
                                  @QueryParam("name") String name,
                                  @QueryParam("contactInformation") String contactInformation,
                                  @QueryParam("address") String address,
                                  @QueryParam("medicalHistory") String medicalHistory,
                                  @QueryParam("currentHealthStatus") String currentHealthStatus) {
        try {
            LOGGER.info("Updating patient with ID: {}", id);
            // Get patient by ID from the database
            Patient patient = patientDAO.getPatientById(id);
            // If patient not found, throw EntityNotFoundException
            if (patient == null) {
                throw new EntityNotFoundException("Patient", "Patient not found with id: " + id);
            }

            // Update patient data if provided
            if (name != null) {
                patient.setName(name);
            }

            if (contactInformation != null) {
                patient.setContactInformation(contactInformation);
            }

            if (address != null) {
                patient.setAddress(address);
            }

            if (medicalHistory != null) {
                patient.setMedicalHistory(medicalHistory);
            }

            if (currentHealthStatus != null) {
                patient.setCurrentHealthStatus(currentHealthStatus);
            }

            // Update the patient
            patientDAO.updatePatient(id, patient);
            LOGGER.info("Patient updated successfully");
            // Return success message
            return Response.status(Response.Status.OK)
                    .entity("Patient updated successfully")
                    .build();
        } catch (IllegalArgumentException e) {
            // If ID is invalid, throw EntityNotFoundException
            throw new EntityNotFoundException("Patient", "Patient not found with id: " + id);
        }
    }

    // HTTP DELETE method to delete a patient
    @DELETE
    // Path to delete a patient
    @Path("/{id}")
    public Response deletePatient(@PathParam("id") String id) {
        try {
            LOGGER.info("Deleting patient with ID: {}", id);
            // Delete patient by ID from the database
            patientDAO.deletePatient(id);
            LOGGER.info("Patient deleted successfully");
            // Return success message
            return Response.status(Response.Status.NO_CONTENT)
                    .entity("Patient deleted successfully")
                    .build();
        } catch (IllegalArgumentException e) {
            // If ID is invalid, throw EntityNotFoundException
            throw new EntityNotFoundException("Patient","Patient not found with id: " + id);
        }
    }
}
