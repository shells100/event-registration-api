package com.example.eventregistrationapi.service;

import com.example.eventregistrationapi.exception.EventCapacityException;
import com.example.eventregistrationapi.exception.EventNotFoundException;
import com.example.eventregistrationapi.exception.InvalidRegistrationException;
import com.example.eventregistrationapi.model.Event;
import com.example.eventregistrationapi.model.Registration;
import com.example.eventregistrationapi.model.RegistrationCreateRequest;
import com.example.eventregistrationapi.repository.RegistrationRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class RegistrationService {
    private final RegistrationRepository repository;
    private final EventService eventService;
    private static int idCounter = 0;

    public RegistrationService(RegistrationRepository repository,
                               EventService eventService) {
        this.repository = repository;
        this.eventService = eventService;
    }

    public Registration register(RegistrationCreateRequest r) {
        if (r.participantName() == null || r.participantName().isBlank()) {
            throw new InvalidRegistrationException("Некорректные параметры регистрации");
        }

        Event e = eventService.getEventById(r.eventId());

        if (e.getCapacity() > 0) {
            e.decrementCapacity();
            idCounter++;

            Registration reg = Registration.Builder.initialize()
                    .id(idCounter)
                    .eventId(r.eventId())
                    .participantName(r.participantName())
                    .build();
            repository.save(reg);

            return reg;
        } else {
            throw new EventCapacityException("Недостаточно мест");
        }
    }

    public List<Registration> getAllRegistrations() {
        return repository.getVault();
    }

    public List<Registration> getAllRegistrationsByEvent(int id) {
        eventService.getEventById(id);

        List<Registration> list = new ArrayList<>();

        for (Registration r : repository.getVault()) {
            if (r.getEventId() == id) {
                list.add(r);
            }
        }

        return list;
    }
}
