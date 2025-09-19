package com.askme.pakmanager.service;

import com.askme.pakmanager.dto.CreateUserRequest;
import com.askme.pakmanager.dto.UserResponse;
import com.askme.pakmanager.model.Role;
import com.askme.pakmanager.model.User;
import com.askme.pakmanager.repository.RoleRepository;
import com.askme.pakmanager.repository.UserRepository;
import lombok.Data;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public UserService(UserRepository userRepository, RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    public UserResponse createUser(CreateUserRequest createUserRequest) {
        if (userRepository.findByEmail(createUserRequest.getEmail()).isPresent()) {
            System.out.println("User with email already exists");
        }

        User user = new User();
        user.setName(createUserRequest.getName());
        user.setEmail(createUserRequest.getEmail());
        user.setPassword(passwordEncoder.encode(createUserRequest.getPassword()));

        Set<Role> roles = new HashSet<>();
        if (createUserRequest.getRoles() != null) {
            for (String rname : createUserRequest.getRoles()) {
                Role r = roleRepository.findByName(rname)
                        .orElseThrow(() -> new RuntimeException("Role not found: " + rname));
                roles.add(r);
            }
        }
        user.setRoles(roles);
        User savedUser = userRepository.save(user);
        return mapToDto(savedUser);
    }

    public List<UserResponse> listUsers() {
        return userRepository.findAll().stream().map(this::mapToDto).collect(Collectors.toList());
    }

    public UserResponse getUserById(Long id) {
        User u = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User with id " + id + " not found"));
        return mapToDto(u);
    }

    public void deleteById(long id) {
        userRepository.deleteById(id);
    }

    private UserResponse mapToDto(User u) {
        UserResponse r = new UserResponse();
        r.setId(u.getId());
        r.setName(u.getName());
        r.setEmail(u.getEmail());
        Set<String> roleNames = u.getRoles().stream().map(Role::getName).collect(Collectors.toSet());
        r.setRoles(roleNames);
        return r;
    }
}
