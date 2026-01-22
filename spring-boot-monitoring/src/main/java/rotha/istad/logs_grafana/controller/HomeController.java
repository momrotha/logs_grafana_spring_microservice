package rotha.istad.logs_grafana.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HomeController {

    @GetMapping("/")
    public Map<String, String> home() {
        return Map.of(
                "app", "Spring Boot Logs + Grafana + Loki",
                "status", "RUNNING"
        );
    }
}

