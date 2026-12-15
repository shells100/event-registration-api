package com.example.eventregistrationapi.model;

public class Event {
    private final int id;
    private final String title;
    private final String location;
    private int capacity;

    private Event(Builder builder) {
        this.id = builder.id;
        this.title = builder.title;
        this.location = builder.location;
        this.capacity = builder.capacity;
    }

    public static class Builder {
        private int id;
        private String title;
        private String location;
        private int capacity;

        public static Builder initialize() {
            return new Builder();
        }

        public Builder id(int id) {
            this.id = id;
            return this;
        }

        public Builder title(String title) {
            this.title = title;
            return this;
        }

        public Builder location(String location) {
            this.location = location;
            return this;
        }

        public Builder capacity(int capacity) {
            this.capacity = capacity;
            return this;
        }

        public Event build() {
            return new Event(this);
        }
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getLocation() {
        return location;
    }

    public int getCapacity() {
        return capacity;
    }

    public void decrementCapacity() {
        if (capacity > 0) {
            capacity--;
        }
    }
}
