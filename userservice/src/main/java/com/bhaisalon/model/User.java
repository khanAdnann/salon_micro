package com.bhaisalon.model;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;



@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Entity
public class User {

@Id
@GeneratedValue(strategy = GenerationType.AUTO)
private Long id;

@Column(nullable = false)
@NotBlank(message = "Name is required")
private String name;

@Column(nullable = false, unique = true)
@NotBlank(message = "Email is required")
private String email;

@Column(nullable = false, unique = true)
@NotBlank(message = "Phone is required")
    private String phone;

@Column(nullable = false, columnDefinition = "VARCHAR(255) DEFAULT 'customer'")
private String role;

@Column(nullable = false)
@NotBlank(message = "Password is required")
private String password;

@CreationTimestamp
@Column(updatable = false)
private LocalDateTime createdAt;

@Column
private LocalDateTime updatedAt;


}
