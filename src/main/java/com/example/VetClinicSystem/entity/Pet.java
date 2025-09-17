package com.example.VetClinicSystem.entity;

import com.example.VetClinicSystem.entity.Enum.Gender;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "pets")
@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(exclude = {"photos","visits","owner"})
@ToString(exclude = {"photos","visits","owner"})
public class Pet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Gender gender;

    @Column(nullable = false)
    private LocalDate dateOfBirth;

    @Column(nullable = false)
    private String animalKind;

    @Column(nullable = false)
    private Double weight;

    @OneToMany(cascade = CascadeType.ALL,orphanRemoval = true)
    @JoinColumn(name = "pet_id",nullable = false)
    private Set<Photo> photos = new HashSet<>();

    @OneToMany(mappedBy = "pet",cascade = CascadeType.ALL,orphanRemoval = true)
    private Set<Visit>visits = new HashSet<>();

    @ManyToOne
    @JoinColumn(name = "owner_id",nullable = false)
    private Owner owner;
}
