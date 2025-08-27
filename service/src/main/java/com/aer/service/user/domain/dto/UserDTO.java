package com.aer.service.user.domain.dto;

import lombok.Data;

@Data
public class UserDTO {
    private String name;
    private String password;
    private String phone;
    private String email;
}
