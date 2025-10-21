package com.example.hms.data.Entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "hotel_contact_info")
@Data
public class HotelContact {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long contactId;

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

    @OneToOne
    @JoinColumn(name = "hotel_info",referencedColumnName = "hotelId")
    @JsonIgnore
    private HotelInfo hotelInfo;

}
