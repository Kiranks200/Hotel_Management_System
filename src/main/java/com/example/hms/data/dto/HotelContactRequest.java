package com.example.hms.data.dto;


import lombok.Data;

@Data
public class HotelContactRequest {
    private String address;
    private String city;
    private String cityCode;
    private String country;
    private String countryCode;
    private String postalCode;
    private String stateCode;
    private String phones;
    private String email;
    private String fax;
    private Long hotelId;

}
