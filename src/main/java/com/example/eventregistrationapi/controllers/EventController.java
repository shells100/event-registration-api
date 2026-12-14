package com.example.eventregistrationapi.controllers;

import com.example.eventregistrationapi.model.Event;
import com.example.eventregistrationapi.service.EventService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class EventController {
    private final EventService service;

    public EventController(EventService service) {
        this.service = service;
    }

    @GetMapping("/events")
    public List<Event> events() {
        return service.getAllEvents();
    }

    @GetMapping("/events/{id}")
    public Event eventById(@PathVariable int id) {
        return service.getEventById(id);
    }

    @GetMapping("/events/count")
    public int eventCount() {
        return service.getAllEvents().size();
    }
}
