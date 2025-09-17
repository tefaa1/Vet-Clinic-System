package com.example.VetClinicSystem.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "clinics")
@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(exclude = {"workingSchedules","socialNetworks","visits","doctors"})
@ToString(exclude = {"workingSchedules","socialNetworks","visits","doctors"})
public class Clinic {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String address;

    @Column(nullable = false,unique = true)
    private String phone;

    @Column(nullable = false,unique = true)
    private String email;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "clinic_id",nullable = false)
    private Set<WorkingSchedule> workingSchedules = new HashSet<>();

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "clinic_id",nullable = false)
    private Set<SocialNetwork>socialNetworks = new HashSet<>();

    @OneToMany(mappedBy = "clinic",cascade = CascadeType.ALL,orphanRemoval = true)
    private Set<Visit>visits = new HashSet<>();

    @OneToMany(mappedBy = "clinic",cascade = CascadeType.ALL,orphanRemoval = true)
    private Set<Doctor>doctors = new HashSet<>();
}
