package com.askme.pakmanager.dto;

import lombok.Data;

import java.util.Set;

@Data
public class UserResponse {
    private long id;
    private String name;
    private String email;
    private Set<String> roles;
}
