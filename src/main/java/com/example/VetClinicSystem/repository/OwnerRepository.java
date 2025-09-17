package com.example.VetClinicSystem.repository;

import com.example.VetClinicSystem.entity.Owner;
import com.example.VetClinicSystem.entity.Pet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OwnerRepository extends JpaRepository<Owner,Long> {

    @Query("select o from Owner o left join fetch o.pets where o.id = :petId")
    Optional<Owner>findByIdWithPets(@Param("petId") Long id);
}
