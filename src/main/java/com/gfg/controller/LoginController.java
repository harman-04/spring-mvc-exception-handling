// This is the package name where this class belongs.
// Think of a package as a folder that organizes related classes together.
package com.gfg.controller;

// Importing the Student class from the "model" package.
// This allows us to use the Student object inside this controller.
import com.gfg.model.Student;

// Importing Spring Framework annotations and classes.
// These are tools provided by Spring to build web applications.
import org.springframework.stereotype.Controller;       // Marks this class as a Controller (handles web requests).
import org.springframework.ui.Model;                 // Model is used to pass data between Java code and HTML pages.
import org.springframework.web.bind.annotation.ExceptionHandler; // Handles errors/exceptions in this controller.
import org.springframework.web.bind.annotation.ModelAttribute;   // Binds form data to Java objects.
import org.springframework.web.bind.annotation.RequestMapping;   // Maps URLs (like /login) to specific methods.

// @Controller tells Spring that this class will handle web requests (like login, welcome).
@Controller
public class LoginController {

    // @RequestMapping("/login") means:
    // When the user goes to "http://localhost:8080/login", this method will run.
    @RequestMapping("/login")
    public String showForm(Model theModel) {
        // We create a new empty Student object and add it to the Model.
        // The Model is like a "bag" that carries data to the HTML page.
        theModel.addAttribute("student", new Student());

        // "portal" is the name of the HTML/JSP page that will be shown.
        // Spring will look for a file named "portal.jsp" or "portal.html".
        return "portal";
    }

    // @RequestMapping("/welcome") means:
    // When the user submits the login form, this method will run.
    @RequestMapping("/welcome")
    public String processForm(@ModelAttribute("student") Student student, Model model) {
        // @ModelAttribute("student") automatically fills the Student object
        // with the data entered by the user in the form (like firstName, lastName, rollNo).

        // Add the student's first name to the Model so it can be shown on the HTML page.
        model.addAttribute("firstName", student.getFirstName());

        // Add the student's last name to the Model.
        model.addAttribute("lastName", student.getLastName());

        // Convert the roll number (entered as text) into an integer.
        // If the user enters something that is not a number, this will throw NumberFormatException.
        int n = Integer.parseInt(student.getRollNo());

        // Add the roll number to the Model.
        model.addAttribute("rollNo", n);

        // Show the "welcome" page (welcome.jsp or welcome.html).
        return "welcome";
    }

    // @ExceptionHandler catches errors that happen inside this controller.
    // Here we handle NumberFormatException (when user enters non-numeric roll number).
    @ExceptionHandler(value = NumberFormatException.class)
    public String numberFormatHandler(Model theModel) {
        // Add an error message to the Model.
        theModel.addAttribute("err", "NumberFormatException");

        // Show the "error" page (error.jsp or error.html).
        return "error";
    }
}