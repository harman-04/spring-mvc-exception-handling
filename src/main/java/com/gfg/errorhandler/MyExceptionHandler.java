// This package contains error-handling classes.
package com.gfg.errorhandler;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;   // Allows global error handling across all controllers.
import org.springframework.web.bind.annotation.ExceptionHandler; // Used to catch exceptions.

// @ControllerAdvice means this class will handle exceptions for ALL controllers in the project.
@ControllerAdvice
public class MyExceptionHandler {

    // This method handles NullPointerException (when something is "null" but we try to use it).
    @ExceptionHandler(value = NullPointerException.class)
    public String nullPointerHandler(Model theModel) {
        // Add an error message to the Model.
        theModel.addAttribute("err", "NullPointerException");

        // Show the "error" page.
        return "error";
    }

    // This method handles ANY other exception that is not specifically handled above.
    @ExceptionHandler(value = Exception.class)
    public String anyOtherHandler() {
        // Simply return the "error" page.
        return "error";
    }
}