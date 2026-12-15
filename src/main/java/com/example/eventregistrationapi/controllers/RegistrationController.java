package com.example.eventregistrationapi.controllers;

import com.example.eventregistrationapi.model.Registration;
import com.example.eventregistrationapi.model.RegistrationCreateRequest;
import com.example.eventregistrationapi.service.RegistrationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class RegistrationController {
    private final RegistrationService service;

    public RegistrationController(RegistrationService service) {
        this.service = service;
    }

    @GetMapping("/registrations")
    public ResponseEntity<List<Registration>> registrations() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(service.getAllRegistrations());
    }

    @GetMapping("/registrations/event/{eventId}")
    public ResponseEntity<List<Registration>> eventRegistrations(@PathVariable int eventId) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(service.getAllRegistrationsByEvent(eventId));
    }

    @PostMapping("/registrations")
    public ResponseEntity<Registration> register(@RequestBody RegistrationCreateRequest r) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.register(r));
    }
}
