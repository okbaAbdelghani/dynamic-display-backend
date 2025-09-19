package com.askme.pakmanager.dto;

import lombok.Data;

import java.util.Set;

@Data
public class CreateUserRequest {
    private String name;
    private String email;
    private String password;
    private Set<String> roles;
}
