package com.example.shop.service;

import com.example.shop.config.JwtUtils;
import com.example.shop.dto.response.UserResponse;
import com.example.shop.model.Role;
import com.example.shop.model.RoleName;
import com.example.shop.model.User;
import com.example.shop.repository.RoleRepository;
import com.example.shop.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class AuthService {
    @Autowired private UserRepository userRepo;
    @Autowired private PasswordEncoder passwordEncoder;
    @Autowired private JwtUtils jwtUtils;
    @Autowired private RoleRepository roleRepo;
    public User register(User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        Role userRole = roleRepo.findByName(RoleName.ROLE_USER)
                .orElseThrow(() -> new RuntimeException("Error: Role is not found."));
        Set<Role> roles = new HashSet<>();
        roles.add(userRole);
        user.setRoles(roles);
        return userRepo.save(user);
    }

    public String login(String email, String password){
        User user = userRepo.findByEmail(email).orElseThrow(()->new RuntimeException("User not found"));
        if(passwordEncoder.matches(password, user.getPassword())){
            return jwtUtils.generateToken(email);
        }
        throw new RuntimeException("Invalid Credentials");
    }

    public UserResponse getMyDetails(String email) {
        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Set<String> roles = user.getRoles().stream()
                .map(role -> role.getName().name())
                .collect(Collectors.toSet());

        return new UserResponse(user.getId(), user.getEmail(), roles);
    }
}
