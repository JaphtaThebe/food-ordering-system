# Day 02 Research Questions

### Q1. What is a Java generic type? Why is <T> useful?
-A Java generic type allows classes, interfaces, and methods to be parameterized with different data types. Using `<T>` (Type parameter) is highly useful because it allows a single class—like our new Response wrapper—to safely hold a Category object, a User object, or a list of items without re-writing a separate wrapper class for every individual entity.

### Q2. What does Lombok @Builder generate behind the scenes?
-Behind the scenes, Lombok automatically generates an inner helper class with fluent methods that replicate your fields, alongside a build() method. It eliminates the boilerplate code needed to build objects manually, allowing developers to configure and instantiate fields cleanly in a single chain without tracking multi-parameter constructors.

### Q3. What is the Builder design pattern? When to use it?
-The Builder pattern is a creational design pattern that breaks down the construction of complex objects into simple, step-by-step method calls. You should use it when an object contains a large number of fields, when several fields are optional, or when you want to avoid confusing constructor method strings that have too many matching data types in a row.

### Q4. What is LocalDateTime? How is it different from Date?
- LocalDateTime is a modern Java date-time class introduced in Java 8 that tracks date and time values down to nanoseconds without adjusting for timezone offsets. It is superior to the old `java.util.Date` because it is immutable (thread-safe), does not suffer from bizarre baseline index quirks (like starting months at 0), and offers much cleaner date math methods.

### Q5. Why does a consistent response format matter to frontend developers?
-A consistent response format matters because frontend developers can build a single, universal data parsing model to handle all network communication. If every success or error always returns the exact same blueprint keys (`statusCode`, `message`, `data`, `timestamp`), they can write clean code once instead of guessing unique JSON fields for every individual page endpoint.

### Q6. What does @JsonInclude(JsonInclude.Include.NON_NULL) do?
-This annotation prevents fields that are `null` from being converted into text keys inside the final outgoing JSON object payload. For example, if a request fails, our wrapper won't have any `data` to return; this annotation prevents an empty `"data": null` line from cluttering the transmission, keeping network traffic light and clean.

### Q7. What is a static factory method? Why use Response.success(...) instead of new Response<>()?
-A static factory method is a static method belonging to a class that encapsulates object creation logic and returns a pre-configured instance of that class. Using `Response.success(...)` is preferred over the `new` keyword because it describes exactly what kind of object state is being manufactured, hides construction internal details, and provides a readable, expressive developer API workflow.
