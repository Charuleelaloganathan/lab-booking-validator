package com.lab.validator.controller;

import com.lab.validator.model.ValidationReport;
import com.lab.validator.service.BookingValidationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "http://localhost:5173")
public class BookingController {
    private final BookingValidationService validationService;

    public BookingController(BookingValidationService validationService) {
        this.validationService = validationService;
    }

    @GetMapping("/validate")
    public ResponseEntity<?> validateBookings() {
        try {
            ValidationReport report = validationService.validateBookings();
            return ResponseEntity.ok(report);
        } catch (Exception exception) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("message", "Unable to read or validate bookings.json"));
        }
    }
}
