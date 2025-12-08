package com.abazure.library.entity;

import com.abazure.library.dto.UserResponse;
import jakarta.persistence.*;
import lombok.*;


@Builder
@Data
@Entity
@Table(name = "users")
@AllArgsConstructor
@NoArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
}
