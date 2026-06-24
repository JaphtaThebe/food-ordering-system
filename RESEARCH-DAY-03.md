# Day 03 Research Questions

### Q1. What is an Exception in Java?
-it is an error that happens during an execution of a program.

### Q2. What is the difference between Checked and Unchecked Exceptions?
* **Checked Exceptions**: These are strict errors that Java forces you to prepare for before you even run the code. The compiler checks them while you are typing, and you cannot build the project unless you wrap the code in a safety net
* **Unchecked Exceptions**: These are bugs that happen entirely at runtime, usually because of bad logic or human error, the compiler doesn't warn you about them beforehand. Common examples are a NullPointerException an IndexOutOfBoundsException.

### Q3. What is a Global Exception Handler in Spring Boot?
-A Global Exception Handler is like a central emergency response center for your entire web application, instead of putting messy error handling code inside every single controller file, you create one central class that watches the entire project. If any error happens anywhere, it automatically catches it and formats a clean reply for the user.

### Q4. What does the @ControllerAdvice (or @RestControllerAdvice) annotation do?
-This annotation is a marker placed on a class to turn it into that central emergency response center mentioned above. It tells Spring Boot: "Watch every controller in this project. If any of them crash, send the error straight to this class so we can handle it safely."

### Q5. What does @ExceptionHandler do?
-This annotation is placed above specific methods inside your global error handler class, it tells Spring Boot exactly which type of error that specific method is responsible for fixing.

### Q6. Why is a global exception handler better than using try-catch blocks everywhere?
-It keeps your code clean and organized, if you use try-catch blocks everywhere, your controller files become bloated, messy, and hard to read. A global handler lets you write your regular business logic peacefully in your controllers, keeping all error-handling rules in one single, neat place.

### Q7. What is a Custom Exception? Why create CategoryNotFoundException?
-A custom exception is a brand-new error type that you invent yourself to fit your specific business rules. We created `CategoryNotFoundException` because generic Java errors don't explain *why* a food ordering system failed. It makes the code highly readable for developers and lets us send back a precise "Hey, that food category doesn't exist" message.

### Q8. What is a Database Relationship?
-A database relationship is a link or connection created between two different tables in a database. It allows tables to share data and work together safely without duplicating information. For example, instead of typing category details into every single menu item row, we just link the menu table to the category table.

### Q9. Explain the difference between One-to-One, One-to-Many, and Many-to-One.
* **One-to-One**: Each record in Table A links to exactly one record in Table B. 
* **One-to-Many**: One record in Table A can link to multiple records in Table B. 
* **Many-to-One**: Multiple records in Table A link back to a single record in Table B.

### Q10. What is a Foreign Key?
-A foreign key is a special tracking column inside a database table that points directly to the primary key of another table.
-It acts like a digital bridge or a security tether that locks two tables together, ensuring that you cannot link a menu item to a category that does not exist.

### Q11. What does @ManyToOne do in Spring Boot?
-This is an annotation you place on a field inside an entity class to tell Hibernate that a relationship exists. In our project, placing it on the `category` field inside the `Menu` class tells Spring Boot that multiple menu rows will map back to one single category row in the database.

### Q12. What does @JoinColumn do?
-This annotation works alongside `@ManyToOne` to specify the exact name of the physical foreign key column created inside your MySQL table.

### Q13. Why use a safe "if" check when mapping entity data to a DTO?
-You use an "if" check to prevent the application from crashing with a `NullPointerException`. If a menu item doesn't have a category linked to it in the database, trying to pull the category's name or ID will cause Java to break. Checking `if (menu.getCategory() != null)` first acts like a shield that keeps the application stable.
