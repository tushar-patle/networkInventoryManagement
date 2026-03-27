package com.tushar.networkInventoryManagement.user.dto;

import com.tushar.networkInventoryManagement.user.entity.Role;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserResponseDTO {
    private Long id;
    private String username;
    private String email;
    private Role role;
    private boolean enabled;
}
