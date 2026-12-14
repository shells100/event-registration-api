package com.example.eventregistrationapi.repository;

import com.example.eventregistrationapi.model.Event;

import java.util.List;
import java.util.Optional;

public interface EventRepository {
    boolean save(Event e);
    List<Event> getVault();
    Optional<Event> getById(int id);
}
