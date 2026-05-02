package com.klef.fsad.exam;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

public interface VehicleRepository extends JpaRepository<Vehicle, Integer> {

    @Transactional
    @Modifying
    @Query("update Vehicle v set v.name=:name, v.status=:status where v.id=:id")
    int updateVehicle(String name, String status, int id);
}