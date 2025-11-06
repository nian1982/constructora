package com.softlond.constructora.controller;

import java.util.Set;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.softlond.constructora.model.Role;
import com.softlond.constructora.model.User;
import com.softlond.constructora.model.enums.RoleName;
import com.softlond.constructora.repository.IUserRepository;
import com.softlond.constructora.repository.RoleRepository;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final IUserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(IUserRepository userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/register")
    public User register(@RequestParam String username, @RequestParam String password, @RequestParam RoleName role) {
        Role userRole = roleRepository.findByName(role)
                .orElseThrow(() -> new RuntimeException("Rol no encontrado"));

        User user = new User(username, passwordEncoder.encode(password), Set.of(userRole));
        return userRepository.save(user);
    }

    @PostMapping("/update-password")
    public String updatePassword(@RequestParam String username, @RequestParam String newPassword) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
        return "Contraseña actualizada para: " + username;
    }
}
