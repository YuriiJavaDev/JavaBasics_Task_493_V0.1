### You're organizing a large conference and have a list of registered attendees. However, it may contain duplicates if someone registered multiple times or there was an input error.
#### It's crucial to know the exact number of unique attendees to accurately calculate the number of badges and materials.

#### - Take the original list of registered attendees: "Anna", "Sergey", "Anna", "Maria", "Ivan", "Sergey".

#### - Your task is to instantly transform this list so that each name appears only once, and then display the final list of unique attendees.

```java
import java.util.List;

public class ConferenceRegistryApp {
    public static void main(String[] args) {
        // Initial list of registered participants with duplicates
        List<String> registered = List.of("Hana", "Greg", "Hana", "Maria", "Ivan", "Greg");
        
        // Use the Stream API to remove duplicates:
        // distinct() retains only unique elements in first-appearance order
        
        // Output the final list of unique participants
        uniqueParticipants.forEach(System.out::println);
    }
}
```
