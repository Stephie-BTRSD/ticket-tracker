package com.agriculture.cooperative_platform.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "farmers")
@Data
public class Farmer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "cooperative_id")
    private Cooperative cooperative;

    private String fullName;
    private String phoneNumber;

    @Column(unique = true)
    private String qrCode; // For farmer's identification

    private String location;
    private String language; // For Local language preference
}
