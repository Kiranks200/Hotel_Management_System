package com.example.hms.data.repositories;

import com.example.hms.data.Entities.HotelRooms;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HotelRoomsRepo extends JpaRepository<HotelRooms,Long> {
}
