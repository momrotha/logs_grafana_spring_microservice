package rotha.istad.logs_grafana.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import rotha.istad.logs_grafana.domain.User;
import rotha.istad.logs_grafana.dto.UserResponse;
import rotha.istad.logs_grafana.repository.UserRepository;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    //  GET ALL USERS
    public List<UserResponse> getAllUsers() {
        log.info("Service: fetching all users");
        return userRepository.findAll()
                .stream()
                .map(user -> new UserResponse(
                        user.getId(),
                        user.getName(),
                        user.getEmail()
                ))
                .collect(Collectors.toList());
    }

    //  GET USER BY ID
    public UserResponse getUserById(Long id) {
        log.info("Service: fetching user id={}", id);

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail()
        );
    }

    //  CREATE USER
    public User createUser(User user) {
        log.info("Service: creating user {}", user.getEmail());
        return userRepository.save(user);
    }
}
