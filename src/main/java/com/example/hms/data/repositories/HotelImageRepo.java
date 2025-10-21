package com.example.hms.data.repositories;

import com.example.hms.data.Entities.HotelImages;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HotelImageRepo extends JpaRepository<HotelImages,Long> {
}
