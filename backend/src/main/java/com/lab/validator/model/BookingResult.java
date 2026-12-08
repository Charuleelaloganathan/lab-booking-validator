package com.lab.validator.model;

import java.util.List;

public class BookingResult {
    private final Booking booking;
    private final String status;
    private final List<String> errors;

    public BookingResult(Booking booking, String status, List<String> errors) {
        this.booking = booking;
        this.status = status;
        this.errors = errors;
    }

    public Booking getBooking() { return booking; }
    public String getStatus() { return status; }
    public List<String> getErrors() { return errors; }
}
