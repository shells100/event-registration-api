package com.example.eventregistrationapi.service;

import com.example.eventregistrationapi.exception.EventNotFoundException;
import com.example.eventregistrationapi.exception.InvalidEventException;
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

    public Event addEvent(EventCreateRequest e) {
        if (e.title() == null
                || e.location() == null
                || e.title().isBlank()
                || e.location().isBlank()
                || e.capacity() <= 0) {
            throw new InvalidEventException("Переданы некорректные данные мероприятия");
        }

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
        if (repository.getById(id).isEmpty()) {
            throw new EventNotFoundException("Мероприятие с указанным ID отсутствует");
        }

        return repository.getById(id).get();
    }
}
