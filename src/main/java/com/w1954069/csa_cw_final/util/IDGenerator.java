package com.w1954069.csa_cw_final.util;

import com.w1954069.csa_cw_final.model.*;

// Utility class to generate unique IDs with a specified prefix
public class IDGenerator {
    // Static counter to keep track of generated IDs
    private static int counter = 0;
    private String prefix; // Prefix for the generated IDs

    // Constructor to initialize the IDGenerator with a prefix
    public IDGenerator(String prefix) {
        this.prefix = prefix;
    }

    // Method to generate a unique ID
    public String generateId() {
        counter++; // Increment the counter for each generated ID
        // Format the ID with the prefix and a three-digit number padded with zeros if necessary
        return prefix + String.format("%03d", counter);
    }
}
