package kz.bitlab.myproject.controller;

import kz.bitlab.myproject.entity.User;
import kz.bitlab.myproject.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("v1/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping("/by-username")
    public Optional<User> getUserByUsername(@RequestParam String username) {
        return userService.findByUsername(username);
    }

    @PostMapping
    public User createUser(@RequestBody User user) {
        return userService.createUser(user);
    }

    @GetMapping("/by-email")
    public Optional<User> getUserByEmail(@RequestParam String email) {
        return userService.findByEmail(email);
    }

    @GetMapping("/check-email") //проверка на имеющийся мэйл
    public boolean checkEmail(@RequestParam String email) {
        return userService.existsByEmail(email);
    }
}
