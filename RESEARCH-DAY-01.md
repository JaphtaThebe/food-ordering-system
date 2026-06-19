# RESEARCH DAY 01
---
## Q1. What does CRUD stand for?
-stands for Create, Read, Update and Delete. These are the four basic operations that applications use to manage data in a database.
---
## Q2. Difference between HTTP methods POST, PUT, PATCH and DELETE

-POST creates a new resource.
-PUT updates or replaces an existing resource.
-PATCH updates only specific fields of an existing resource.
-DELETE removes a resource from the database
---
## Q3. Correct HTTP status codes

a. A new category was created

201 Created

b. A category was deleted successfully

204 No Content

c. The id requested does not exist

404 Not Found

d. The request body is missing a required field

400 Bad Request

e. The user is logged in but not allowed

403 Forbidden

---

## Q4. Difference between @RequestBody, @RequestParam and @PathVariable

@RequestBody reads data from the request body.

Eg:

POST /api/category
{
"name":"Pizza"
}

@RequestParam reads values from the URL query.

Eg:
GET /api/category?id=1

@PathVariable reads values that are part of the URL.

Eg:
GET /api/category/1

---

## Q5. What is Jakarta Bean Validation?
-is used to validate data before it is processed.

-@Valid tells Spring Boot to validate an object.

-@NotBlank makes sure a field is not empty or only spaces.

-@Size checks that the value has a minimum and maximum length.

---

## Q6. Why return a DTO instead of an Entity?

-it is because A DTO hides unnecessary database information.

-A DTO allows us to control exactly what data is sent to the client.

---

## Q7. What is Optional<T>?
-is a container that may contain a value or may be empty.

findById() returns Optional because the requested record might not exist.

---

# SELF QUIZ

## Q1. Why ResponseEntity instead of returning the object?
-ResponseEntity allows us to return both the object and the correct HTTP status code.

## Q2. What status should a successful DELETE return?
-204 No Content.

## Q3. Update only one field - PUT or PATCH?
-PATCH is better because it updates only the fields that changed.

## Q4. What happens if you forget @Valid?
-The validation annotations will not run and invalid data can be saved.

## Q5. Why must update/delete have {id} in the URL but create does not?
-Update and delete need to know which resource to modify, while create generates a new resource automatically.