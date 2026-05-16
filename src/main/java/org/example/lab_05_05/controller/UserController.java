package org.example.lab_05_05.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class UserController {
    @GetMapping("/api/user/info")
    public Map<String, String> userInfo() {
        return Map.of(
                "message", "Masz dostęp jako zwykły uytkownik"
        );
    }
}
