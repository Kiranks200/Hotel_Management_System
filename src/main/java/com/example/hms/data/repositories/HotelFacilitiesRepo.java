package com.example.hms.data.repositories;

import com.example.hms.data.Entities.HotelFacilities;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HotelFacilitiesRepo extends JpaRepository<HotelFacilities,Long> {
}
