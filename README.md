# Spring MVC: Robust Exception Handling (Controller & Global Levels)

## Project Overview
This project is an advanced demonstration of **Spring MVC 7.x (2025)** exception handling mechanisms. It showcases how to gracefully intercept errors during data processing—specifically converting user input—and redirect users to custom error pages. This ensures the application remains user-friendly even when backend failures occur.

---

## Technical Specifications & Concepts

### 1. The Strategy: Local vs. Global Handling
Exception handling in Spring MVC is managed through two primary levels of intercepting:

* **Local Level (`@ExceptionHandler`)**: Defined inside a specific `@Controller`. It handles exceptions thrown *only* by methods within that specific controller.
* **Global Level (`@ControllerAdvice`)**: An interceptor that surrounds all controllers. It provides a centralized way to handle exceptions across the entire application, promoting the **DRY (Don't Repeat Yourself)** principle.



### 2. Handling Mechanisms
* **`NumberFormatException`**: Intercepted at the Controller level. If a user enters non-numeric text into the "Roll No" field, the `Integer.parseInt()` call fails, and the local handler redirects to the error view.
* **`NullPointerException` & Generic `Exception`**: Managed globally via `MyExceptionHandler`. This acts as a safety net for any unexpected logic failures or null references anywhere in the `com.gfg` package.

---
## ️  Core Architecture & Logic Flow

Spring MVC handles exceptions using the **DispatcherServlet** interception chain. When a controller throws an exception, the DispatcherServlet delegates the resolution to a chain of `HandlerExceptionResolvers`.



### The Interception Hierarchy:
1.  **Controller Local**: Spring first checks if the specific `@Controller` that threw the error has a method marked with `@ExceptionHandler`.
2.  **Global Advice**: If not found locally, Spring searches all classes marked with `@ControllerAdvice`.
3.  **Default Handler**: If neither exists, the request falls back to the server's default "Whitelabel" error page.

---
##  Annotations Reference

| Annotation | Level | Purpose |
| :--- | :--- | :--- |
| **`@Controller`** | Class | Marks the class as a web request handler. |
| **`@RequestMapping`** | Method/Class | Maps web URLs to specific Java methods. |
| **`@ModelAttribute`** | Parameter | Binds form data (from JSP) to a Java POJO (Student model). |
| **`@ExceptionHandler`** | Method | Specifies the exact Exception type (e.g., `NumberFormatException.class`) to intercept. |
| **`@ControllerAdvice`** | Class | **Global Interceptor**: Allows handling exceptions across the *entire* application in one place. |

---

## File & Class Reference

### `LoginController.java` (Local Handler)
* **`processForm`**: Attempts to parse the Student's `rollNo`. This is a "risky" operation that can trigger a `NumberFormatException`.
* **`@ExceptionHandler(NumberFormatException.class)`**: Specifically listens for parsing errors. It adds an "err" attribute to the model and returns the `"error"` JSP view.

### `MyExceptionHandler.java` (Global Handler)
* **`@ControllerAdvice`**: Marks this class as a global error interceptor.
* **`@ExceptionHandler(Exception.class)`**: A "catch-all" handler that ensures the user never sees a raw browser stack trace (the "Whitelabel Error Page").

### `gfg-servlet.xml` & `web.xml`
* **Front Controller**: The `DispatcherServlet` is named `gfg` and configured to look for `gfg-servlet.xml`.
* **MVC Driven**: `<mvc:annotation-driven/>` is essential for enabling the `@ExceptionHandler` and `@ControllerAdvice` infrastructure.

### `portal.jsp` (Spring Form Tags)
* **`<form:form>`**: Uses Spring’s tag library to bind the `Student` model object directly to the UI inputs, simplifying data transfer.

---

## Class-by-Class Breakdown

### A. The Model (`Student.java`)
* **Role**: A Plain Old Java Object (POJO).
* **Significance**: Acts as a "Data Carrier" between the form and the controller. Notice that `rollNo` is a `String` here, but is converted to an `int` in the controller—this is where the error risk lies.

### B. The Controller (`LoginController.java`)
* **Logic**: Uses `Integer.parseInt()` which is sensitive to non-numeric input.
* **Local Strategy**: Uses `@ExceptionHandler` inside the class. This is best for errors that are **unique** to this controller's specific logic.

### C. The Global Handler (`MyExceptionHandler.java`)
* **Logic**: Uses `@ControllerAdvice`.
* **Generic Handling**: Contains a "Catch-All" handler (`value = Exception.class`).
* **Benefit**: This prevents the application from crashing or showing ugly code stacks to the user for any unhandled error.

---

##  Configuration & Deployment (Modern Stack)

### web.xml (The Deployment Descriptor)
* **`contextConfigLocation`**: Specifically points to your XML configuration.
* **`<load-on-startup>1</load-on-startup>`**: Ensures the Spring container starts as soon as Tomcat boots.

### gfg-servlet.xml (The Bean Container)
* **`InternalResourceViewResolver`**: Converts logical names (like `"portal"`) into `/WEB-INF/views/portal.jsp`.
* **`<mvc:annotation-driven/>`**: **Essential.** This registers the `ExceptionHandlerExceptionResolver` bean behind the scenes
## Execution Lifecycle

1.  **Request**: User visits `/login` and fills out the student form.
2.  **Submission**: User enters "ABC" in the Roll No field and clicks Submit.
3.  **Exception**: `Integer.parseInt("ABC")` throws a `NumberFormatException`.
4.  **Interception**: Spring checks `LoginController` for a matching `@ExceptionHandler`.
5.  **Resolution**: The `numberFormatHandler` executes, providing a custom error message.
6.  **Response**: The user sees a clean "Oops.... NumberFormatException caused" page instead of a 500 server error.



---

## Dependencies & Environment (2025 Stack)
* **Java 25**: Leveraging the latest LTS compiler features.
* **Spring WebMVC 7.0.2**: The cutting-edge framework version for 2025.
* **Tomcat 11.0.15**: Optimized for Jakarta EE 11.
* **Jakarta JSTL 3.0.0**: Used for rendering dynamic content in JSPs.

---

## How to Test

1.  **Run Application**: Deploy to Tomcat 11 via SmartTomcat.
2.  **Success Path**:
    * Visit `http://localhost:8080/[Context]/login`.
    * Enter "John", "Doe", and "101".
    * Result: Shows the Welcome page with Roll No 101.
3.  **Local Exception Path**:
    * Enter "John", "Doe", and "text_instead_of_number".
    * Result: Redirects to the error page displaying "NumberFormatException".
4.  **Global Exception Path**:
    * Trigger any other logic that causes a `NullPointerException`.
    * Result: Redirects to the error page via the `@ControllerAdvice` class.
