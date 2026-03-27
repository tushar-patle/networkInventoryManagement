package com.tushar.networkInventoryManagement.user.dto;

import lombok.*;

import java.util.Date;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserRequestDTO {

    private String username;
    private String password;
    private String email;
}
