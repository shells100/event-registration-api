package com.example.eventregistrationapi.service;

import com.example.eventregistrationapi.model.EventCreateRequest;
import com.example.eventregistrationapi.repository.EventRepository;
import org.springframework.stereotype.Service;
import com.example.eventregistrationapi.model.Event;

import java.util.List;
import java.util.Optional;

@Service
public class EventService {
    private final EventRepository repository;
    private static int idCounter = 3;

    public EventService(EventRepository repository) {
        this.repository = repository;
    }

    public boolean addEvent(Event e) {
        return repository.save(e);
    }

    public Event addEventWithDTO(EventCreateRequest e) {
        idCounter++;
        Event event = Event.Builder.initialize()
                .id(idCounter)
                .title(e.title())
                .location(e.location())
                .capacity(e.capacity())
                .build();
        repository.save(event);

        return event;
    }

    public List<Event> getAllEvents() {
        return repository.getVault();
    }

    public Event getEventById(int id) {
        return repository.getById(id).orElseThrow();
    }
}
