package com.w1954069.csa_cw_final.dao;

import com.w1954069.csa_cw_final.exception.EntityNotFoundException;
import com.w1954069.csa_cw_final.model.Billing;
import com.w1954069.csa_cw_final.util.IDGenerator;

import java.util.ArrayList;
import java.util.List;

public class BillingDAO {
    // List to store all billings
    private static List<Billing> billings = new ArrayList<>();
    // ID generator for billings
    private IDGenerator billingIdGenerator = new IDGenerator("B");

    // Add some sample data
    static {
        billings.add(new Billing("B000", null, null, "79, Chatham Str, Surrey", "776890890 - Union Bank", 1000));
    }

    // Get all billings
    public List<Billing> getAllBillings() {
        return new ArrayList<>(billings); // Return a copy to prevent direct modification of the internal list
    }

    // Get billing by ID
    public Billing getBillingById(String id) {
        // Loop through the list of billings and return the billing with the matching ID
        for (Billing billing : billings) {
            if (billing.getId().equalsIgnoreCase(id)) {
                return billing;
            }
        }
        // Throw EntityNotFoundException if billing not found
        throw new EntityNotFoundException("Billing", "Billing not found with id: " + id);
    }

    // Get billings by patient ID
    public List<Billing> getBillingsByPatientId(String patientId) {
        // Initialize a new list to store billings for the given patient
        List<Billing> billingsForPatient = new ArrayList<>();
        // Loop through the list of billings and add billings with the matching patient ID to the new list
        for (Billing billing : billings) {
            if (billing.getPatient().getId().equalsIgnoreCase(patientId)) {
                billingsForPatient.add(billing);
            }
        }
        return billingsForPatient;
    }

    // Add a new billing
    public void addBilling(Billing billing) {
        // Generate a new ID for the billing
        billing.setId(billingIdGenerator.generateId());
        billings.add(billing);
    }

    // Update billing
    public void updateBilling(String id, Billing updatedBilling) {
        int index = findBillingIndexById(id);
        validateIndex(index);
        billings.set(index, updatedBilling);
    }

    // Delete billing
    public void deleteBilling(String id) {
        int index = findBillingIndexById(id);
        validateIndex(index);
        billings.remove(index);
    }

    // Helper method to find billing index by ID
    private int findBillingIndexById(String id) {
        for (int i = 0; i < billings.size(); i++) {
            if (billings.get(i).getId().equals(id)) {
                return i;
            }
        }
        throw new IllegalArgumentException("Billing not found");
    }

    // Helper method to validate index
    private void validateIndex(int index) {
        if (index < 0 || index >= billings.size()) {
            throw new IllegalArgumentException("Invalid index");
        }
    }

    // Get total bill by patient ID
    public double getTotalBillByPatientId(String patientId) {
        // Initialize total bill
        double totalBill = 0;
        // Initialize a flag to check if any billings are found for the given patient
        boolean billingFound = false;
        // Loop through the list of billings and calculate the total bill for the given patient
        for (Billing billing : billings) {
            if (billing.getPatient().getId().equalsIgnoreCase(patientId)) {
                totalBill += billing.getOutstandingBalance();
                billingFound = true;
            }
        }
        // If no billings are found for the given patient, throw an EntityNotFoundException
        if (!billingFound) {
            throw new EntityNotFoundException("Billing", "No billing found for patient with id: " + patientId);
        }
        return totalBill;
    }
}
