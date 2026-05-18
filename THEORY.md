## Transforming collections via Stream.

### 1. List → Set and Back Conversion

Let's remember why collection conversions are needed. In real-world situations, we often need to:

- Get unique elements from a list (e.g., a list of email addresses → a set of unique addresses).
- Build a Map, for example, from a list of names, get a map "name → name length."
- Combine elements into a single string (e.g., for a nicer output).

Previously, this required a lot of code with loops, conditions, and temporary collections. With the Stream API, everything has become simpler and... more stylish!

#### Example: Get a set of unique names from a list

Let's say we have a list of names (just in case someone in your program entered themselves twice—it happens!):

```java
List<String> names = List.of("Anna", "Sergey", "Anna", "Maria", "Ivan", "Sergey");
```

Our goal is to get a collection where each name appears only once, that is, a Set. Using the Stream API, this can be done in literally one line:

```java
Set<String> uniqueNames = names.stream()
    .collect(Collectors.toSet());
    System.out.println(uniqueNames);
```

**Output:**

```
[Maria, Ivan, Anna, Sergey]
```

(The order in a Set is not guaranteed—don't be surprised if yours is different.)

#### What if you need the reverse: Set → List?

Sometimes you need the opposite—to turn a Set into a List (for example, to sort or access it by index):

```java
List<String> namesList = uniqueNames.stream()
    .collect(Collectors.toList());
    System.out.println(namesList);
```

### 2. Converting to Map: Collectors.toMap()

#### Example: Get a Map "name → name length" from a list of names

Sometimes you want to be more than just a programmer, but a real cartographer – building maps! Let's try:

```java
List<String> names = List.of("Anna", "Sergey", "Maria", "Ivan");

Map<String, Integer> nameToLength = names.stream()
    .collect(Collectors.toMap(
        name -> name, // key is the name itself
        name -> name.length() // value is the length of the name
        ));
    
    System.out.println(nameToLength);
```

**Output:**

```
{Maria=5, Ivan=4, Anna=4, Sergey=6}
```

#### Important: duplicate keys

If the original list contains duplicate names, attempting to combine them into a Map will result in an IllegalStateException: Duplicate key error. Java doesn't like it when you try to add two values ​​to the same key.

**How ​​to handle duplicates?**

You can specify what to do if the keys are the same—for example, keep the first value or the last:

```java
List<String> names = List.of("Anna", "Sergey", "Anna", "Maria", "Ivan", "Sergey");

Map<String, Integer> nameToLength = names.stream()
    .collect(Collectors.toMap(
        name -> name,
        name -> name.length(),
        (oldValue, newValue) -> oldValue // keep the first value
        ));
    
    System.out.println(nameToLength);
```

Now the program won't crash, and only the first occurrence of each name will be included in the Map.

#### Example: Map with objects

Let's make it a little more complicated: we have a list of users, and we want to build a Map "name → user":

```java
class User {
    String name;
    int age;
    
    User(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    public String toString() {
        return name + " (" + age + ")";
    }
}

// Example user list
List<User> users = List.of(
    new User("Anna", 25),
    new User("Sergey", 30),
    new User("Maria", 22)
    );

Map<String, User> nameToUser = users.stream()
    .collect(Collectors.toMap(
        user -> user.name,
        user -> user
        ));

    System.out.println(nameToUser);
```

**Output:**

```
{Maria=Maria (22), Anna=Anna (25), Sergey=Sergey (30)}
```

### 3. Assembling into a string: Collectors.joining()

Sometimes you don't just want to assemble a collection, but also create a nice string for display to the user or in a log. For example, collecting all names separated by commas:

```java
List<String> names = List.of("Anna", "Sergey", "Maria", "Ivan");

String result = names.stream()
    .collect(Collectors.joining(", "));
    
    System.out.println(result);
```

**Output:**

```
Anna, Sergey, Maria, Ivan
```

#### You can add a prefix and suffix.

```java
String result = names.stream()
    .collect(Collectors.joining(", ", "List: [", "]"));
    
    System.out.println(result);
```

**Output:**

```
List: [Anna, Sergey, Maria, Ivan]
```

### 4. Terminal Operations: forEach, collect, count, anyMatch, allMatch, noneMatch

#### The forEach Method

We're already familiar with forEach: this operation performs an action on each element of the stream.

```java
names.stream().forEach(name -> System.out.println("Hello, " + name + "!"));
```

#### The collect Method

Collects elements into a collection, string, or other structure. The most common operation is collecting them into a List or Set using Collectors.toList() and Collectors.toSet().

#### The count Method

Counts the number of elements in a stream.

```java
long count = names.stream()
    .filter(name -> name.length() > 4)
    .count();

    System.out.println("Names longer than 4 letters: " + count);
```

#### anyMatch, allMatch, noneMatch Methods

Check whether the condition is met for at least one element (anyMatch - "Is there at least one?"), for all elements (allMatch - "All match?"), or for none (noneMatch - "None match?").

```java
boolean hasShortName = names.stream()
    .anyMatch(name -> name.length() < 4);
    System.out.println("Is there a short name? " + hasShortName);

boolean allLong = names.stream()
    .allMatch(name -> name.length() > 3);
    System.out.println("Are all names longer than 3 letters? " + allLong);

boolean noneIvan = names.stream()
    .noneMatch(name -> name.equals("Ivan")); //Ivan missing?
    System.out.println("Is Ivan missing? " + noneIvan);
```

**Output:**

```
Is there a short name? false
Are all names longer than 3 letters? true
Is Ivan missing? false
```

#### Reduce Methods

`reduce` is one of the most important and, at the same time, most misunderstood methods of the Stream API.

But the idea is very simple:

**reduce = “reduce many elements into a single result”**

---

Was:

```
[1,2,3,4]
```

Now:

```
10
```

---

Or:

```
["A","B","C"]
```

Now:

```
"ABC"
```

---

**What reduce does**

It takes the elements of a stream and:

- concatenates
- accumulates
- collapses

into a single final value.

---

**🔷 The simplest example is a sum**

```java
int sum = numbers.stream()
    .reduce(0, (a, b) -> a + b);
```

---

`a` is: the accumulated result

`b` is: the current element of the stream

- **🧠 How it works internally**

Let's say:

```
[1,2,3,4]
```

---

**Step 1**

```
a = 0
b = 1

0 + 1 = 1
```

---

**Step 2**

```
a = 1
b = 2

1 + 2 = 3
```

---

**Step 3**

```
a = 3
b = 3

3 + 3 = 6
```

---

**Step 4**

```
a = 6
b = 4

6 + 4 = 10
```

---

**🔥 Summary**

```
10
```

---

**🔷 What is 0**

```
.reduce(0, ...)
```

This is: **👉 the starting value (identity).** Where accumulation begins.

### 5. Terminal and Intermediate Operations: Let's Reinforce the Concepts

**Intermediate operations** (filter, map, distinct, sorted, limit, skip, peek) — return a new Stream, allowing chaining.

**Terminal operations** (forEach, collect, count, anyMatch, allMatch, noneMatch, reduce, findFirst, findAny) — terminate the stream, no more results will be returned!

**Chain example:**

```java
List<String> result = users.stream()
    .filter(user -> user.age > 20)
    .map(user -> user.name.toUpperCase())
    .distinct()
    .sorted()
    .collect(Collectors.toList());
    
    System.out.println(result);
```

**Output:**

```
[ANNA, IVAN, MARIA, SERGEY]
```

### 6. Common Errors When Converting Collections via Stream

**Error №1: Failure to Handle Duplicate Keys in toMap**

If the source collection contains duplicate keys and you use Collectors.toMap() without an explicit handler, the program will throw an exception. For such cases, always specify a merge function:

```java
    // Keep the last value
    .toMap(keyMapper, valueMapper, (oldVal, newVal) -> newVal)
```

**Error №2: Using forEach Instead of collect**

Sometimes beginners try to "assemble" a collection using forEach, for example:

```java
List<String> list = new ArrayList<>();
    names.stream().forEach(name -> list.add(name)); // Works, but it's not the Stream way!
```

It's better to use collect(Collectors.toList()) — it's safer and cleaner.

**Error №3: Attempting to reuse a stream**

A stream can only be used once. After a terminal operation (e.g., collect, forEach), attempting to continue working with the same Stream will result in an IllegalStateException.

**Error №4: Violation of the "no side effects" principle**

Intermediate operations should be "pure" (without modifying external variables). Don't modify anything outside the stream inside map or filter.

**Error №5: Not taking order into account in Set and Map**

If the order of elements is important, use appropriate collections — for example, LinkedHashSet, TreeMap — and specify the correct collector.

---

## Tasks:

### Task #1 — Electronics Store

You have a product list for an online store. Some products are duplicated because the data comes from different warehouses.

```java
class Product {
    String name;
    int price;
    
    Product(String name, int price) {
        this.name = name;
        this.price = price;
    }
    
    @Override
    public String toString() {
        return name + " - " + price;
    }
}
```

Data:

```java
List<Product> products = List.of(
    new Product("Laptop", 5000),
    new Product("Mouse", 150),
    new Product("Laptop", 5000),
    new Product("Keyboard", 300),
    new Product("Mouse", 150),
    new Product("Monitor", 1200)
    );
```

#### Needed:

1. Remove duplicates by name and price.
2. Keep items over 500.
3. Sort by price in descending order.
4. Collect into a list.

---

### Task #2 — Calculate the total cost

You have a list of orders.

```java
class Order {
    String product;
    int price;
    
    Order(String product, int price) {
        this.product = product;
        this.price = price;
    }
}
```

Data:

```java
List<Order> orders = List.of(
    new Order("Phone", 3000),
    new Order("Mouse", 200),
    new Order("Keyboard", 500),
    new Order("Monitor", 2500)
    );
```

#### Required:

1. Leave items over 400.
2. Calculate their total price.

---

### Task #3 — The Oldest User

```java
class User {
    String name;
    int age;
    
    User(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    @Override
    public String toString() {
        return name + " (" + age + ")";
    }
}
```

Data:

```java
List<User> users = List.of(
    new User("Anna", 22),
    new User("Boris", 31),
    new User("Alex", 27),
    new User("Ivan", 19)
    );
```

#### Needed:

1. Find the oldest user.
2. Display it.

---

### Task #4 — Grouping by First Letter

Given a list of names:

```java
List<String> names = List.of(
    "Anna", "Alex", "Boris", "Bob", "Charlie"
    );
```

#### Needed:

Create a `Map<Character, List<String>>`

Result:

```
{
A=[Anna, Alex],
B=[Boris,Bob],
C=[Charlie]
}
```

---

## Answers:

### Task #1

```java
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    
    static class Product {
        String name;
        int price;
        
        Product(String name, int price) {
            this.name = name;
            this.price = price;
        }
        
        @Override
        public String toString() {
            return name + " - " + price;
        }
        
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Product)) return false;
            
            Product product = (Product) o;
            
            return price == product.price &&
            Objects.equals(name, product.name);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(name, price);
        }
    }
    
    public static void main(String[] args) {
        
        List<Product> products = List.of(
            new Product("Laptop", 5000),
            new Product("Mouse", 150),
            new Product("Laptop", 5000),
            new Product("Keyboard", 300),
            new Product("Mouse", 150),
            new Product("Monitor", 1200)
            );
        
        List<Product> result = products.stream()
            .distinct()
            .filter(p -> p.price > 500)
            .sorted((a, b) -> Integer.compare(b.price, a.price))
            .collect(Collectors.toList());
        
        System.out.println(result);
    }
}
``` 

---

### Task #2 

```java 
import java.util.List; 

public class Main { 
    
    static class Order { 
        String product; 
        int price; 
        
        Order(String product, int price) { 
            this.product = product; 
            this.price = price; 
        } 
    } 
    
    public static void main(String[] args) { 
        
        List<Order> orders = List.of( 
            new Order("Phone", 3000), 
            new Order("Mouse", 200), 
            new Order("Keyboard", 500), 
            new Order("Monitor", 2500) 
            ); 
        
        int total = orders.stream() 
            .filter(o -> o.price > 400) 
            .map(o -> o.price) 
            .reduce(0, Integer::sum); 
        
        System.out.println(total); 
    } 
} 
``` 

---

### Task #3

```java 
import java.util.Comparator; 
import java.util.List; 

public class Main { 
    
    static class User { 
        String name; 
        int age; 
        
        User(String name, int age) { 
            this.name = name; 
            this.age = age; 
        } 
        
        @Override 
        public String toString() { 
            return name + " (" + age + ")"; 
        } 
    } 
    
    public static void main(String[] args) { 
        
        List<User> users = List.of( 
            new User("Anna", 22), 
            new User("Boris", 31), 
            new User("Alex", 27), 
            new User("Ivan", 19) 
            ); 
        
        User oldest = users.stream() 
            .max(Comparator.comparingInt(u -> u.age)) 
            .orElse(null); 
        
        System.out.println(oldest); 
    } 
} 
``` 

---

### Task #4

```java 
import java.util.*; 
import java.util.stream.Collectors; 

public class Main { 
    
    public static void main(String[] args) { 
        
        List<String> names = List.of( 
            "Anna", "Alex", "Boris", "Bob", "Charlie" 
            ); 
        
        Map<Character, List<String>> result = names.stream() 
            .collect(Collectors.groupingBy(name -> name.charAt(0))); 
        
        System.out.println(result); 
    } 
} 
```

---
