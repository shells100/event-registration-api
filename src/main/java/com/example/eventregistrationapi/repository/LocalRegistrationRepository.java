package com.example.eventregistrationapi.repository;

import com.example.eventregistrationapi.model.Registration;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class LocalRegistrationRepository implements RegistrationRepository{
    private final List<Registration> vault = new ArrayList<>();


    @Override
    public boolean save(Registration r) {
        return vault.add(r);
    }

    @Override
    public List<Registration> getVault() {
        return List.copyOf(vault);
    }
}
