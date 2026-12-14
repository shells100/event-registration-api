package com.example.eventregistrationapi.controllers;

import com.example.eventregistrationapi.model.Event;
import com.example.eventregistrationapi.model.EventCreateRequest;
import com.example.eventregistrationapi.service.EventService;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.HttpURLConnection;
import java.util.List;

@RestController
public class EventController {
    private final EventService service;

    public EventController(EventService service) {
        this.service = service;
    }

    @GetMapping("/events")
    public ResponseEntity<List<Event>> events() {
        List<Event> list = service.getAllEvents();

        return ResponseEntity.status(HttpURLConnection.HTTP_OK)
                .header("X-Total-Count", String.valueOf(list.size()))
                .body(list);
    }

    @GetMapping("/events/{id}")
    public ResponseEntity<Event> eventById(@PathVariable int id) {
        Event event = service.getEventById(id);

        return ResponseEntity.status(HttpURLConnection.HTTP_OK)
                .body(event);
    }

    @GetMapping("/events/count")
    public ResponseEntity<Integer> eventCount() {
        Integer size = service.getAllEvents().size();

        return ResponseEntity.status(HttpURLConnection.HTTP_OK)
                .body(size);
    }

    @PostMapping("/events")
    public ResponseEntity<Event> createEvent(@RequestBody EventCreateRequest e) {
        Event event = service.addEventWithDTO(e);

        return ResponseEntity.status(HttpURLConnection.HTTP_CREATED)
                .header("Location", "/events/" + event.getId())
                .body(event);
    }
}
