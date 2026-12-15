package com.example.eventregistrationapi.model;

public class Registration {
    private final int id;
    private final int eventId;
    private final String participantName;

    private Registration(Builder builder) {
        this.id = builder.id;
        this.eventId = builder.eventId;
        this.participantName = builder.participantName;
    }

    public static class Builder {
        private int id;
        private int eventId;
        private String participantName;

        public static Builder initialize() {
            return new Builder();
        }

        public Builder id(int id) {
            this.id = id;
            return this;
        }

        public Builder eventId(int eventId) {
            this.eventId = eventId;
            return this;
        }

        public Builder participantName(String participantName) {
            this.participantName = participantName;
            return this;
        }

        public Registration build() {
            return new Registration(this);
        }
    }

    public int getId() {
        return id;
    }

    public int getEventId() {
        return eventId;
    }

    public String getParticipantName() {
        return participantName;
    }
}
