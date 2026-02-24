**Spring Boot Global Exception Handling with @ExceptionHandler**

This repository demonstrates a clean, centralized approach to error handling in Spring Boot applications. By decoupling error logic from business logic, we achieve higher maintainability and consistent API responses.

**🚀 Overview**
In a production-grade REST API, returning a raw stack trace is a security risk and a poor developer experience. This project uses:

@ExceptionHandler: To handle specific exceptions within a controller.

@ControllerAdvice: To intercept exceptions globally across all controllers.

ProblemDetail (RFC 7807): The standard format for HTTP error responses.

**🛠️ Key Components**
1. Global Exception Handler
Instead of try-catch blocks in every service, we use a global interceptor.

2. Standardized Error Response
We ensure every error follows a consistent JSON structure:

JSON
{
  "date": "02/24/2026",
  "message": "Product Not Found",
  "status": 404,
}
**🏗️ Architecture Benefits**
Separation of Concerns: Business logic remains "happy path" only.

DRY (Don't Repeat Yourself): One method handles EntityNotFoundException for the entire app.

Security: Prevents leaking internal class names or database schema details via stack traces.


📝 How to run
Clone the repo: git clone ...

Run ./mvnw spring-boot:run

Trigger a 404: curl -X GET http://localhost:8080/produc?productId=999
