# Conference Registry: Attendee Deduplication (JavaBasics_Task_493_V0.1)

## 📖 Description
Data entry errors, such as duplicate form submissions, frequently pollute raw registration rosters. This project demonstrates how to sanitize a dataset using the **Java Stream API**. We process a conference guest list containing redundant entries. By applying the intermediate `.distinct()` operation, the pipeline dynamically filters out duplicate string tokens based on their hash codes and equality contracts. The resulting stream preserves the original order of first appearance while ensuring a precise, unique headcount for logistics planning.

## 📋 Requirements Compliance
- **Data De-duplication**: Integrated `.distinct()` to discard repetitive elements seamlessly.
- **Order Preservation**: Maintained the original chronological sequence of unique registrations.
- **Functional Iteration**: Used terminal `forEach()` and method references for memory-efficient output.

## 🚀 Architectural Stack
- Java 17+ (Stream API, Collections Framework)

## 🏗️ Implementation Details
- **ConferenceRegistryApp**: The main execution script handling the data cleaning and badge estimation logic.

## 📋 Expected result
```text
=== Unique Registered Attendees ===
Hana
Greg
Maria
Ivan
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_493/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 └── app/
    │                     └── ConferenceRegistryApp.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import java.util.List;
import java.util.stream.Collectors;

public class ConferenceRegistryApp {

    public static void main(String[] args) {
        List<String> registered = List.of("Hana", "Greg", "Hana", "Maria", "Ivan", "Greg");

        System.out.println("=== Unique Registered Attendees ===");
        List<String> uniqueParticipants = registered.stream()
                .distinct()
                .collect(Collectors.toList());
        
        uniqueParticipants.forEach(System.out::println);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
