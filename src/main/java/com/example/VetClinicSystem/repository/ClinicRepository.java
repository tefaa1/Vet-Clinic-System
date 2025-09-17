package com.example.VetClinicSystem.repository;

import com.example.VetClinicSystem.entity.Clinic;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ClinicRepository extends JpaRepository<Clinic,Long> {

    @Query("select c from Clinic c " +
            "left join fetch c.workingSchedules " +
            "left join fetch c.socialNetworks " +
            "where c.id = :clinicId")
    Optional<Clinic> getClinicByIdWithWorkingSchedulesAndSocialNetwork(@Param("clinicId") Long id);

    @Query("SELECT c FROM Clinic c " +
            "WHERE (:phone IS NOT NULL AND LOWER(c.phone) LIKE LOWER(CONCAT('%', :phone, '%'))) " +
            "OR (:address IS NOT NULL AND LOWER(c.address) LIKE LOWER(CONCAT('%', :address, '%')))")
    List<Clinic> searchByPhoneOrAddress(@Param("phone") String phone,
                                        @Param("address") String address);
}
