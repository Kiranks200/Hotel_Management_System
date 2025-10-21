package com.example.hms.data.Entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import lombok.Data;

import java.util.List;

@Entity
@Table(name = "hotel_info")
@Data
public class HotelInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long hotelId;

    private String hotelName;

    private String thumbNail;

    private String providerFamily;

    private String propertyType;

    @Max(value = 5, message = "rate out of 5")
    private Double rating;

    @OneToOne(mappedBy = "hotelInfo",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY)
    private HotelContact hotelContactInfo;

    @OneToMany(mappedBy = "hotelInfo", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<HotelRooms> hotelRooms;

    @OneToMany(mappedBy = "hotelInfo", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<HotelImages> images;

    @OneToMany(mappedBy = "hotelInfo", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<HotelFacilities> facilities;


}
