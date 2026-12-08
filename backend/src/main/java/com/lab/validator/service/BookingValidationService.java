package com.lab.validator.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.lab.validator.model.Booking;
import com.lab.validator.model.BookingResult;
import com.lab.validator.model.ValidationReport;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.*;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Service
public class BookingValidationService {
    private static final Pattern INDIAN_MOBILE = Pattern.compile("^[6-9][0-9]{9}$");
    private final ObjectMapper objectMapper;

    public BookingValidationService(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    public ValidationReport validateBookings() throws Exception {
        try (InputStream input = new ClassPathResource("bookings.json").getInputStream()) {
            List<Booking> bookings = objectMapper.readValue(
                input, new TypeReference<List<Booking>>() {}
            );

            Map<String, Long> idCounts = bookings.stream()
                .map(Booking::getBookingId)
                .filter(id -> id != null && !id.isBlank())
                .collect(Collectors.groupingBy(String::trim, Collectors.counting()));

            List<BookingResult> results = new ArrayList<>();
            int valid = 0;

            for (Booking booking : bookings) {
                List<String> errors = new ArrayList<>();

                if (isBlank(booking.getBookingId())) {
                    errors.add("Missing booking ID");
                } else if (idCounts.getOrDefault(booking.getBookingId().trim(), 0L) > 1) {
                    errors.add("Duplicate booking ID");
                }

                if (isBlank(booking.getPatientName())) errors.add("Missing patient name");
                if (isBlank(booking.getTestName())) errors.add("Missing test name");
                if (isBlank(booking.getBookingDate())) errors.add("Missing booking date");

                if (isBlank(booking.getPhoneNumber())) {
                    errors.add("Missing phone number");
                } else if (!INDIAN_MOBILE.matcher(booking.getPhoneNumber().trim()).matches()) {
                    errors.add("Invalid phone number");
                }

                String status = errors.isEmpty() ? "VALID" : "INVALID";
                if (errors.isEmpty()) valid++;
                results.add(new BookingResult(booking, status, errors));
            }

            return new ValidationReport(bookings.size(), valid, bookings.size() - valid, results);
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
