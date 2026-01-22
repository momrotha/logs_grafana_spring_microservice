package rotha.istad.logs_grafana.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rotha.istad.logs_grafana.domain.User;
import rotha.istad.logs_grafana.dto.UserResponse;
import rotha.istad.logs_grafana.service.UserService;

import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    //  GET ALL USERS
    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        log.info("Controller: get all users");
        return ResponseEntity.ok(userService.getAllUsers());
    }

    //  GET USER BY ID
    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUser(@PathVariable Long id) {
        log.info("Controller: get user id={}", id);
        return ResponseEntity.ok(userService.getUserById(id));
    }

    //  CREATE USER
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        log.info("Controller: create user {}", user.getEmail());
        return ResponseEntity.ok(userService.createUser(user));
    }

    //  HEALTH CHECK
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        return ResponseEntity.ok(
                Map.of(
                        "status", "UP",
                        "service", "spring-boot-logs"
                )
        );
    }
}
