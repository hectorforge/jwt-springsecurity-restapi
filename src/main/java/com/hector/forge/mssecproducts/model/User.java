package com.hector.forge.mssecproducts.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String surname;
    private String dni;
    private String phone;
    private String email;
    private String password;
    @Column(name = "is_active")
    private boolean isActive;

    @ManyToOne
    private Rol rol;
}