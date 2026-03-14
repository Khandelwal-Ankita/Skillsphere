package com.skillsphere.skillexchange.controller;

import com.skillsphere.skillexchange.Entity.Users;
import com.skillsphere.skillexchange.dto.UserDTO;
import com.skillsphere.skillexchange.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/test")
    public String testApi() {
        return "User API Working ";
    }

    @PostMapping("/add")
    public Users createUser(@RequestBody Users user) {
        return userService.saveUser(user);
    }

    @GetMapping("/all")
    public List<UserDTO> getAllUsers() {
        return userService.getAllUsers().stream()
                .map(u -> new UserDTO(u.getUserId(), u.getName()))
                .collect(Collectors.toList());
    }


    @GetMapping("/{id}")
    public Users getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return "User deleted successfully";
    }

    @GetMapping("/me")
    public UserDTO getCurrentUser(@RequestHeader("Authorization") String token) {
        Users user = userService.getUserFromToken(token);
        return new UserDTO(user.getUserId(), user.getName());
    }



    @GetMapping("/providers")
    public List<UserDTO> getProviders() {
        return userService.getAllProviders();
    }
}
