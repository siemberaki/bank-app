package com.bank.banking_app.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
public class HomeController implements ErrorController {

    @GetMapping("/")
    public Map<String, String> home() {
        Map<String, String> response = new LinkedHashMap<>();
        response.put("status", "ok");
        response.put("message", "Banking app is running. Use /api/accounts to access the account API.");
        return response;
    }

    @RequestMapping("/error")
    public ResponseEntity<Map<String, Object>> handleError(HttpServletRequest request) {
        Object statusObj = request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE);
        int status = HttpStatus.INTERNAL_SERVER_ERROR.value();
        if (statusObj instanceof Integer) {
            status = (Integer) statusObj;
        }

        Object messageObj = request.getAttribute(RequestDispatcher.ERROR_MESSAGE);
        String message = messageObj != null ? messageObj.toString() : "Resource not found";

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("status", status);
        response.put("error", HttpStatus.valueOf(status).getReasonPhrase());
        response.put("message", message);
        response.put("path", request.getAttribute(RequestDispatcher.ERROR_REQUEST_URI));

        return ResponseEntity.status(status).body(response);
    }
}
