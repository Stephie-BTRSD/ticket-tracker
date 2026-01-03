package com.agriculture.cooperative_platform.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "cooperatives")
@Data

public class Cooperative {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    private String name;
    private String region;
    private String address;
    private String phoneNumber;

    @Column(unique = true)
    private String registrationNumber;
}