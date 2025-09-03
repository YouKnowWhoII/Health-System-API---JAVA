package com.w1954069.csa_cw_final.resource;

import com.w1954069.csa_cw_final.dao.DoctorDAO;
import com.w1954069.csa_cw_final.model.Doctor;
import com.w1954069.csa_cw_final.exception.EntityNotFoundException;
import com.w1954069.csa_cw_final.exception.NoDataException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;

@Path("/doctors")
public class DoctorResource {

    // Logger for logging
    private static final Logger LOGGER = LoggerFactory.getLogger(DoctorResource.class);
    // DoctorDAO object to interact with the database
    private DoctorDAO doctorDAO = new DoctorDAO();

    // HTTP GET method to get all doctors
    @GET
    // Set response type to JSON
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAllDoctors() {
        LOGGER.info("Getting all doctors");
        // Get all doctors from the database
        List<Doctor> doctors = doctorDAO.getAllDoctors();
        // If no doctors are found, throw NoDataException
        if (doctors.isEmpty()) {
            throw new NoDataException("No data available for Doctor");
        }
        // Return all doctors
        LOGGER.info("Returning all doctors");
        return Response.ok(doctors).build();
    }

    // HTTP GET method to get doctor by ID
    @GET
    // Path to get doctor by ID
    @Path("/{id}")
    // Set response type to JSON
    @Produces(MediaType.APPLICATION_JSON)
    public Response getDoctor(@PathParam("id") String id) {
        LOGGER.info("Getting doctor by ID: {}", id);
        // Get doctor by ID from the database
        Doctor doctor = doctorDAO.getDoctorById(id);
        // If doctor not found, throw EntityNotFoundException
        if (doctor == null) {
            throw new EntityNotFoundException("Doctor", "Doctor not found with id: " + id);
        }
        // Return doctor
        LOGGER.info("Returning doctor with ID: {}", id);
        return Response.ok(doctor).build();
    }

    // HTTP GET method to get doctors by specialization
    @GET
    // Path to get doctors by specialization
    @Path("/specialization/{specialization}")
    // Set response type to JSON
    @Produces(MediaType.APPLICATION_JSON)
    public Response getDoctorsBySpecialization(@PathParam("specialization") String specialization) {
        LOGGER.info("Getting doctors with specialization: {}", specialization);
        // Get doctors by specialization from the database
        List<Doctor> doctors = doctorDAO.getDoctorsBySpecialization(specialization);
        // If no doctors are found, throw NoDataException
        if (doctors.isEmpty()) {
            throw new NoDataException("No doctors found with specialization: " + specialization);
        }
        // Return doctors
        LOGGER.info("Returning doctors with specialization: {}", specialization);
        return Response.ok(doctors).build();
    }

    // HTTP POST method to add a new doctor
    @POST
    // Set request type to JSON
    @Consumes(MediaType.APPLICATION_JSON)
    public Response addDoctor(Doctor doctor) {
        // If doctor data is invalid, throw BadRequestException
        if (doctor == null || doctor.getName() == null || doctor.getContactInformation() == null || doctor.getAddress() == null || doctor.getSpecialization() == null) {
            throw new BadRequestException("Invalid doctor data");
        }
        // Add new doctor
        LOGGER.info("Adding new doctor");
        doctorDAO.addDoctor(doctor);
        LOGGER.info("Doctor created successfully");
        // Return success message
        return Response.status(Response.Status.CREATED)
                .entity("Doctor created successfully")
                .build();
    }

    // HTTP PUT method to update a doctor
    @PUT
    // Path to update a doctor
    @Path("/{id}")
    public Response updateDoctor(@PathParam("id") String id,
                                 @QueryParam("name") String name,
                                 @QueryParam("contactInformation") String contactInformation,
                                 @QueryParam("address") String address,
                                 @QueryParam("specialization") String specialization) {
        try {
            LOGGER.info("Updating doctor with ID: {}", id);
            // Get doctor by ID from the database
            Doctor doctor = doctorDAO.getDoctorById(id);
            // If doctor not found, throw EntityNotFoundException
            if (doctor == null) {
                throw new EntityNotFoundException("Doctor", "Doctor not found with id: " + id);
            }

            // Update doctor data if provided
            if (name != null) {
                doctor.setName(name);
            }

            if (contactInformation != null) {
                doctor.setContactInformation(contactInformation);
            }

            if (address != null) {
                doctor.setAddress(address);
            }

            if (specialization != null) {
                doctor.setSpecialization(specialization);
            }

            // Update the doctor
            doctorDAO.updateDoctor(id, doctor);
            LOGGER.info("Doctor updated successfully");
            // Return success message
            return Response.status(Response.Status.OK)
                    .entity("Doctor updated successfully")
                    .build();
        } catch (IllegalArgumentException e) {
            // If ID is invalid, throw EntityNotFoundException
            throw new EntityNotFoundException("Doctor", "Doctor not found with id: " + id);
        }
    }

    // HTTP DELETE method to delete a doctor
    @DELETE
    // Path to delete a doctor
    @Path("/{id}")
    public Response deleteDoctor(@PathParam("id") String id) {
        try {
            LOGGER.info("Deleting doctor with ID: {}", id);
            // Delete doctor by ID from the database
            doctorDAO.deleteDoctor(id);
            LOGGER.info("Doctor deleted successfully");
            // Return success message
            return Response.status(Response.Status.NO_CONTENT)
                    .entity("Doctor deleted successfully")
                    .build();
        } catch (IllegalArgumentException e) {
            // If ID is invalid, throw EntityNotFoundException
            throw new EntityNotFoundException("Doctor","Doctor not found with id: " + id);
        }
    }
}
