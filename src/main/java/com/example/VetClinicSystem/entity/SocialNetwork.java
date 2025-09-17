package com.example.VetClinicSystem.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "social_networks")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SocialNetwork {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String platform;

    @Column(nullable = false)
    private String url;
}
