package com.example.hms.data.repositories;

import com.example.hms.data.Entities.HotelContact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HotelContactRepo extends JpaRepository<HotelContact,Long> {
}
