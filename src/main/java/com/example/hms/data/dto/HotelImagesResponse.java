package com.example.hms.data.dto;

import com.example.hms.data.Entities.HotelImages;
import lombok.Data;

import java.util.List;

@Data
public class HotelImagesResponse {
    private Long hotelId;
    private String hotelName;
    private List<HotelImages> imagesList;
}
