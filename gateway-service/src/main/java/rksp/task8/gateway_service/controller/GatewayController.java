package rksp.task8.gateway_service.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class GatewayController {
    @GetMapping("/")
    public String home() {
        return "Hello, Home";
    }

    @GetMapping("/secured")
    public String secured() {
        return "Hello, Secured";
    }
}