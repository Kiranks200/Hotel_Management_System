package com.example.hms.data.Entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "hotel_facilities")
@Data
public class HotelFacilities {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String facilityName;
    private String facilityId;
    private String groupName;
    private String groupId;

    @ManyToOne
    @JoinColumn(name = "hotel_id")
    @JsonBackReference
    private HotelInfo hotelInfo;
}
