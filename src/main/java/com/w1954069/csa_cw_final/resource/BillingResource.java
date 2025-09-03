package com.w1954069.csa_cw_final.resource;

import com.w1954069.csa_cw_final.dao.BillingDAO;
import com.w1954069.csa_cw_final.dao.PatientDAO;
import com.w1954069.csa_cw_final.dao.DoctorDAO;
import com.w1954069.csa_cw_final.model.Billing;
import com.w1954069.csa_cw_final.model.Patient;
import com.w1954069.csa_cw_final.model.Doctor;
import com.w1954069.csa_cw_final.exception.EntityNotFoundException;
import com.w1954069.csa_cw_final.exception.NoDataException;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Path("/billings")
public class BillingResource {

    // Logger for logging
    private static final Logger LOGGER = LoggerFactory.getLogger(BillingResource.class);
    // Instance of BillingDAO
    private BillingDAO billingDAO = new BillingDAO();

    // HTTP GET method to get all billings
    @GET
    // Set response type to JSON
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAllBillings() {
        LOGGER.info("Getting all billings");
        // Get all billings from the database and throw an exception if no data is found
        List<Billing> billings = billingDAO.getAllBillings();
        if (billings.isEmpty()) {
            throw new NoDataException("No data available for Billing");
        }
        LOGGER.info("Returning all billings");
        return Response.ok(billings).build();
    }

    // HTTP GET method to get billing by ID
    @GET
    // Set path to /{id}
    @Path("/{id}")
    // Set response type to JSON
    @Produces(MediaType.APPLICATION_JSON)
    public Response getBilling(@PathParam("id") String id) {
        try {
            LOGGER.info("Getting billing by ID: {}", id);
            // Get billing by ID from the database and throw an exception if no data is found
            Billing billing = billingDAO.getBillingById(id);
            LOGGER.info("Returning billing with ID: {}", id);
            return Response.ok(billing).build();
        } catch (IllegalArgumentException e) {
            throw new EntityNotFoundException("Billing", "Billing not found with id: " + id);
        }
    }

    // HTTP GET method to get billings by patient ID
    @GET
    // Set path to /patient/{patientId}
    @Path("/patient/{patientId}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getBillingsByPatientId(@PathParam("patientId") String patientId) {
        LOGGER.info("Getting billings for patient with ID: {}", patientId);
        // Get billings by patient ID from the database and throw an exception if no data is found
        List<Billing> billings = billingDAO.getBillingsByPatientId(patientId);
        if (billings.isEmpty()) {
            throw new NoDataException("No billings found for patient with id: " + patientId);
        }
        LOGGER.info("Returning billings for patient with ID: {}", patientId);
        return Response.ok(billings).build();
    }

    // HTTP GET method to get total bill by patient ID
    @GET
    // Set path to /total/{patientId}
    @Path("/total/{patientId}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getTotalBill(@PathParam("patientId") String patientId) {
        LOGGER.info("Getting total bill for patient with ID: {}", patientId);
        // Get total bill by patient ID from the database and throw an exception if no data is found
        double totalBill = billingDAO.getTotalBillByPatientId(patientId);
        if (totalBill < 0) {
            throw new EntityNotFoundException("Billing", "No billing found for patient with id: " + patientId);
        }
        LOGGER.info("Returning total bill for patient with ID: {}", patientId);
        return Response.ok(totalBill).build();
    }

    // HTTP POST method to add billing
    @POST
    // Set content type to JSON
    @Consumes(MediaType.APPLICATION_JSON)
    // Query parameters for patient ID and doctor ID
    public Response addBilling(@QueryParam("patientId") String patientId, @QueryParam("doctorId") String doctorId, Billing billing) {
        LOGGER.info("Getting patient by ID: {}", patientId);
        Patient patient = getPatient(patientId, doctorId, billing);

        // Get doctor by ID from the database and throw an exception if no data is found
        DoctorDAO doctorDAO = new DoctorDAO();
        LOGGER.info("Getting doctor by ID: {}", doctorId);
        Doctor doctor = doctorDAO.getDoctorById(doctorId);
        if (doctor == null) {
            throw new EntityNotFoundException("Doctor", "Doctor not found with id: " + doctorId);
        }

        // Set patient and doctor for the billing
        billing.setPatient(patient);
        billing.setDoctor(doctor);
        LOGGER.info("Adding billing");
        billingDAO.addBilling(billing);
        LOGGER.info("Billing added successfully");
        return Response.status(Response.Status.CREATED)
                .entity("Billing created successfully")
                .build();
    }

    // Helper method to get patient by ID
    private static Patient getPatient(String patientId, String doctorId, Billing billing) {
        // Throw an exception if billing data is invalid
        if (billing == null || billing.getInvoiceDetails() == null || billing.getPaymentDetails() == null || billing.getOutstandingBalance() < 0 || patientId == null || doctorId == null) {
            throw new BadRequestException("Invalid billing data");
        }

        // Get patient by ID from the database and throw an exception if no data is found
        PatientDAO patientDAO = new PatientDAO();
        Patient patient = patientDAO.getPatientById(patientId);
        if (patient == null) {
            throw new EntityNotFoundException("Patient", "Patient not found with id: " + patientId);
        }
        return patient;
    }

    // HTTP PUT method to update billing
    @PUT
    // Set path to /{id}
    @Path("/{id}")
    // Query parameters for invoice details, payment details, outstanding balance, patient ID and doctor ID
    public Response updateBilling(@PathParam("id") String id,
                                  @QueryParam("invoiceDetails") String invoiceDetails,
                                  @QueryParam("paymentDetails") String paymentDetails,
                                  @QueryParam("outstandingBalance") Double outstandingBalance,
                                  @QueryParam("patientId") String patientId,
                                  @QueryParam("doctorId") String doctorId) {
        try {
            LOGGER.info("Updating billing with ID: {}", id);
            // Get billing by ID from the database and throw an exception if no data is found
            Billing billing = billingDAO.getBillingById(id);
            if (billing == null) {
                throw new EntityNotFoundException("Billing", "Billing not found with id: " + id);
            }

            // Update billing with the new data if provided
            if (invoiceDetails != null) {
                billing.setInvoiceDetails(invoiceDetails);
            }

            if (paymentDetails != null) {
                billing.setPaymentDetails(paymentDetails);
            }

            if (outstandingBalance != null) {
                billing.setOutstandingBalance(outstandingBalance);
            }

            if (patientId != null) {
                PatientDAO patientDAO = new PatientDAO();
                Patient patient = patientDAO.getPatientById(patientId);
                if (patient == null) {
                    throw new EntityNotFoundException("Patient", "Patient not found with id: " + patientId);
                }
                billing.setPatient(patient);
            }

            if (doctorId != null) {
                DoctorDAO doctorDAO = new DoctorDAO();
                Doctor doctor = doctorDAO.getDoctorById(doctorId);
                if (doctor == null) {
                    throw new EntityNotFoundException("Doctor", "Doctor not found with id: " + doctorId);
                }
                billing.setDoctor(doctor);
            }

            // Update billing in the database
            billingDAO.updateBilling(id, billing);
            LOGGER.info("Billing updated successfully");
            return Response.status(Response.Status.OK)
                    .entity("Billing updated successfully")
                    .build();
        } catch (IllegalArgumentException e) {
            throw new EntityNotFoundException("Billing", "Billing not found with id: " + id);
        }
    }

    // HTTP DELETE method to delete billing
    @DELETE
    // Set path to /{id}
    @Path("/{id}")
    public Response deleteBilling(@PathParam("id") String id) {
        try {
            LOGGER.info("Deleting billing with ID: {}", id);
            // Delete billing by ID from the database and throw an exception if no data is found
            billingDAO.deleteBilling(id);
            LOGGER.info("Billing deleted successfully");
            return Response.status(Response.Status.NO_CONTENT)
                    .entity("Billing deleted successfully")
                    .build();
        } catch (IllegalArgumentException e) {
            throw new EntityNotFoundException("Billing","Billing not found with id: " + id);
        }
    }
}