package com.skillsphere.skillexchange.service;

import com.skillsphere.skillexchange.Entity.Users;
import com.skillsphere.skillexchange.dto.UserDTO;
import com.skillsphere.skillexchange.repository.UsersRepository;
import com.skillsphere.skillexchange.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UsersRepository usersRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public UserService(UsersRepository usersRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.usersRepository = usersRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public Users saveUser(Users user) {
        user.setPasswordHash(passwordEncoder.encode(user.getPasswordHash()));
        user.setRegistrationTs(LocalDateTime.now());
        return usersRepository.save(user);
    }

    public List<Users> getAllUsers() {
        return usersRepository.findAll();
    }

    public Users getUserById(Long id) {
        return usersRepository.findById(id).orElse(null);
    }

    public void deleteUser(Long id) {
        usersRepository.deleteById(id);
    }

    public Users login(String email, String rawPassword) {
        Users user = usersRepository.findByEmail(email);
        if (user == null || !passwordEncoder.matches(rawPassword, user.getPasswordHash())) {
            throw new RuntimeException("Invalid credentials");
        }
        return user;
    }

    public Users getUserFromToken(String token) {
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        String email = jwtUtil.extractUsername(token);
        return usersRepository.findByEmail(email);
    }


    public List<UserDTO> getAllProviders() {
        return usersRepository.findAll().stream()
                .map(u -> new UserDTO(u.getUserId(), u.getName()))
                .collect(Collectors.toList());
    }
}
