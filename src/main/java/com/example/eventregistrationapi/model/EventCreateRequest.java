package com.example.eventregistrationapi.model;

public record EventCreateRequest(String title, String location, int capacity) {
}
