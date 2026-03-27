package com.tushar.networkInventoryManagement.user.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "userId")
    private Long id;

    @Column(name = "user_name", nullable = false, length = 100)
    @NotBlank(message = "Username is required")
    private String username;

    @Column(name = "user_pwd", nullable = false, length = 100)//BCrypt has ~ 60 chars
    @NotBlank
    @Size(min=8, message = "Password must be at least 8 characters")
    private String password;

    @Column(name = "user_email", length = 200, unique = true)
    @NotBlank
    @Email
    private String email;

    @Column(name = "user_role)")
    @Enumerated(EnumType.STRING)
    private Role role;

    @Column(name = "enabled_status")
    private boolean enabled = true;

    @CreationTimestamp
    @Column(name = "creation_date")
    private LocalDateTime createdAt;
}
