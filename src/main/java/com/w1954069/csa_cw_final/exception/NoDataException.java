package com.w1954069.csa_cw_final.exception;

// Exception for when there is no data
public class NoDataException extends RuntimeException {
    public NoDataException(String message) {
        super(message);
    }
}