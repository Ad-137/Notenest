package com.notenest.controller;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class HealthController {
    @GetMapping("/Health")
    public Map<String, String> health(){
        return Map.of("App", "Notenest", "Status", "UP");
    }
}
