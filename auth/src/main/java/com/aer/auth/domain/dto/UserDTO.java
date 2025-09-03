package com.aer.auth.domain.dto;

import lombok.Data;

@Data
public class UserDTO {
    private String name;
    private String password;
    private String phone;
    private String email;
}
