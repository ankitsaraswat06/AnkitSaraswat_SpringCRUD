package com.test.ankit.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return """
    <html>
    <body>
        <h2>Spring Boot CRUD Application</h2>

        <p>This is a Spring Boot CRUD application using JDBC and PostgreSQL.</p>

        <p>You need to connect the application to your PostgreSQL database 
        by configuring the correct values in application.properties (URL, username, password) 
        to get proper results from the APIs.</p>

        <h3>Available API Routes:</h3>
        <ul>
            <li>GET /students → returns all students</li>
            <li>GET /students/{id} → returns student by id</li>
            <li>POST /students → create student (requires JSON body)</li>
            <li>PUT /students/{id} → update student</li>
            <li>DELETE /students/{id} → delete student</li>
        </ul>

        <p>You can test these APIs using Postman or any HTTP client.</p>
    </body>
    </html>
    """;
    }
}