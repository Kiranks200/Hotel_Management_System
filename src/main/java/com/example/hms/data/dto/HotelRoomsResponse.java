package com.example.hms.data.dto;

import com.example.hms.data.Entities.HotelRooms;
import lombok.Data;

import java.util.List;

@Data
public class HotelRoomsResponse {
    private Long hotelId;
    private String hotelName;
    private List<HotelRooms> rooms;
}
