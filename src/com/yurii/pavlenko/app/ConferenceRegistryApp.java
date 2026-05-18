package com.yurii.pavlenko.app;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Application for removing duplicate attendee names from a conference registration list using Streams.
 */
public class ConferenceRegistryApp {

    public static void main(String[] args) {
        List<String> registered = List.of("Hana", "Greg", "Hana", "Maria", "Ivan", "Greg");

        System.out.println("=== Unique Registered Attendees ===");

        // The stream filters out duplicate names while maintaining the order of their first occurrence
        List<String> uniqueParticipants = registered.stream()
                .distinct()
                .collect(Collectors.toList());

        uniqueParticipants.forEach(System.out::println);
    }
}