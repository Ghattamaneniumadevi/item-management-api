# Item Management REST API

## Project Description

This is a simple Java Spring Boot backend application that provides RESTful APIs to manage items.  
The application allows users to add a new item and retrieve an item by its ID using in-memory storage (ArrayList).

This project is created as part of a Java test task to demonstrate basic REST API development, input validation, and clean project structure.

---

## Technologies Used

- Java 17  
- Spring Boot  
- Spring Web  
- Spring Validation  
- Maven  

---

## How to Run the Application

1. Clone the GitHub repository to your local system.
2. Open the project in Eclipse or IntelliJ IDE.
3. Ensure Java 17 is installed and configured.
4. Run the main class `ItemapiApplication.java`.
5. The application will start on port `8080`.

---

## API Endpoints

### Add a New Item

- **URL:** `/items`
- **Method:** `POST`
- **Description:** Adds a new item to the in-memory list.
- **Request Body:**

```json
{
  "name": "Mobile",
  "description": "Samsung phone"
}
