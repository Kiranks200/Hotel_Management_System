package com.example.hms.data.Entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "hotel_images")
@Data
public class HotelImages {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String category;
    private String size;
    private String providerhref;

    @ManyToOne
    @JoinColumn(name="hotel_id")
    @JsonIgnore
    private HotelInfo hotelInfo;
}
