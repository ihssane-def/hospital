package com.example.adherencebackend;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TestController {

    @GetMapping("/test/patient-test.html")
    public String patientTestPage() {
        return "forward:/test/patient-test.html";
    }

    @GetMapping("/test/doctor-test.html")
    public String doctorTestPage() {
        return "forward:/test/doctor-test.html";
    }

    @GetMapping("/test/appointment-test.html")
    public String appointmentTestPage() {
        return "forward:/test/appointment-test.html";
    }

    @GetMapping("/test/auth-test.html")
    public String authTestPage() {
        return "forward:/test/auth-test.html";
    }
}