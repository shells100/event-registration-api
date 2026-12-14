package com.example.eventregistrationapi.repository;

import com.example.eventregistrationapi.model.Event;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class LocalEventRepository implements EventRepository {
    private final List<Event> vault = new ArrayList<>();

    public LocalEventRepository() {
        var list = List.of(
                Event.Builder.initialize()
                        .id(1)
                        .title("Java Conference")
                        .location("Moscow")
                        .capacity(100)
                        .build(),

                Event.Builder.initialize()
                        .id(2)
                        .title("Spring Workshop")
                        .location("Kazan")
                        .capacity(30)
                        .build(),

                Event.Builder.initialize()
                        .id(3)
                        .title("Backend Meetup")
                        .location("Saint Petersburg")
                        .capacity(50)
                        .build()
        );
        vault.addAll(list);
    }

    @Override
    public Optional<Event> getById(int id) {
        for (Event e : vault) {
            if (e.getId() == id) {
                return Optional.of(e);
            }
        }

        return Optional.empty();
    }

    @Override
    public boolean save(Event e) {
        return vault.add(e);
    }

    @Override
    public List<Event> getVault() {
        return List.copyOf(vault);
    }
}
