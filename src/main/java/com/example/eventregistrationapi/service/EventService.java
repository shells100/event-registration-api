package com.example.eventregistrationapi.service;

import com.example.eventregistrationapi.repository.EventRepository;
import org.springframework.stereotype.Service;
import com.example.eventregistrationapi.model.Event;

import java.util.List;
import java.util.Optional;

@Service
public class EventService {
    private final EventRepository repository;

    public EventService(EventRepository repository) {
        this.repository = repository;
    }

    public boolean addEvent(Event e) {
        return repository.save(e);
    }

    public List<Event> getAllEvents() {
        return repository.getVault();
    }

    public Event getEventById(int id) {
        if (repository.getById(id).isEmpty()) {
            throw new IllegalStateException("Задача отсутствует в хранилище");
        }

        return repository.getById(id).get();
    }
}
