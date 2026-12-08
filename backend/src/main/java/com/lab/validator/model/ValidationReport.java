package com.lab.validator.model;

import java.util.List;

public class ValidationReport {
    private final int totalBookings;
    private final int validBookings;
    private final int invalidBookings;
    private final List<BookingResult> results;

    public ValidationReport(int totalBookings, int validBookings, int invalidBookings,
                            List<BookingResult> results) {
        this.totalBookings = totalBookings;
        this.validBookings = validBookings;
        this.invalidBookings = invalidBookings;
        this.results = results;
    }

    public int getTotalBookings() { return totalBookings; }
    public int getValidBookings() { return validBookings; }
    public int getInvalidBookings() { return invalidBookings; }
    public List<BookingResult> getResults() { return results; }
}
