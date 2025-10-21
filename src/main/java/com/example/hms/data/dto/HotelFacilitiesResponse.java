package com.example.hms.data.dto;

import com.example.hms.data.Entities.HotelFacilities;
import lombok.Data;

import java.util.List;

@Data
public class HotelFacilitiesResponse {
    private Long hotelId;
    private String hotelName;
    private List<HotelFacilities> facilitiesList;
}
