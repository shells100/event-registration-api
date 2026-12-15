package com.example.eventregistrationapi.repository;

import com.example.eventregistrationapi.model.Registration;

import java.util.List;
import java.util.Optional;

public interface RegistrationRepository {
    boolean save(Registration r);
    List<Registration> getVault();
}
