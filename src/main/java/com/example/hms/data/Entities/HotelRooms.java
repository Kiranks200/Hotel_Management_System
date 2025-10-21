package com.example.hms.data.Entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "hotel_rooms_info")
@Data
public class HotelRooms {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long roomId;

    private String roomType;

    private Integer maxGuestAllowed;

    private Integer maxAdultAllowed;

    private Integer maxChildrenAllowed;

    private Double roomRate;

    @ManyToOne
    @JoinColumn(name = "hotel_id")
    @JsonIgnore
    private HotelInfo hotelInfo;

}
