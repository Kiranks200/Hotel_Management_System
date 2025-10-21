package com.example.hms.controllers;

import com.example.hms.data.Entities.HotelContact;
import com.example.hms.data.Entities.HotelFacilities;
import com.example.hms.data.Entities.HotelImages;
import com.example.hms.data.Entities.HotelInfo;
import com.example.hms.data.dto.*;
import com.example.hms.services.HotelServices;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Validated
public class HotelController {

    private final HotelServices services;

    @PostMapping("/hotel")
    public ResponseEntity<CommonResponse> createHotel(@RequestBody HotelInfo hotelInfo){
        return services.createHotelEntity(hotelInfo);
    }

    @PostMapping("/hotelContact")
    public ResponseEntity<CommonResponse> createHotelContact(@RequestBody HotelContactRequest hotelContactRequest){
        return services.createHotelContactEntity(hotelContactRequest);
    }


    @PostMapping("/hotel/{hotelId}/rooms")
    public ResponseEntity<CommonResponse> CreateHotelRooms(@PathVariable Long hotelId,
                                                           @RequestBody HotelRoomRequest hotelRoomRequest){
        return services.createHotelRooms(hotelId,hotelRoomRequest);
    }

    @PostMapping("/{hotelId}/image")
    public ResponseEntity<CommonResponse> createImages(@PathVariable Long hotelId, @RequestBody HotelImages hotelImages) {
        return services.setImagesforHotels(hotelId, hotelImages);
    }

    @PostMapping("/{hotelId}/facilities")
    public ResponseEntity<CommonResponse> addFacility(
            @PathVariable Long hotelId,
            @RequestBody HotelFacilities hotelFacility) {

        return services.addFacility(hotelId, hotelFacility);
    }


    @GetMapping("/hotels/rooms/sorted")
    public List<HotelRoomsResponse> getAllHotelsAndRooms(){
        return services.getAllHotelsRooms();
    }

    @GetMapping("/hotels/{hotelId}/contact")
    public HotelContact getContactByHotelId(@PathVariable Long hotelId){
        return services.getContactOfHotel(hotelId);
    }

    @GetMapping("/hotels/{hotelId}/images")
    public HotelImagesResponse getImagesOfHotel(@PathVariable Long hotelId){
        return services.getImages(hotelId);
    }

    @GetMapping("/hotels/{hotelId}/facilities")
    public HotelFacilitiesResponse getFacilitiesOfHotel(@PathVariable Long hotelId){
        return services.getFacilitiesofHotel(hotelId);
    }





}
