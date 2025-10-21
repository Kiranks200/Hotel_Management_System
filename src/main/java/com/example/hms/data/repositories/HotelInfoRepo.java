package com.example.hms.data.repositories;

import com.example.hms.data.Entities.HotelInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HotelInfoRepo extends JpaRepository<HotelInfo,Long> {
}
