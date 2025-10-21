package com.example.hms.services;

import com.example.hms.data.Entities.*;
import com.example.hms.data.dto.*;
import com.example.hms.data.repositories.*;
import com.example.hms.utils.ResponseUtils;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.w3c.dom.html.HTMLObjectElement;


import java.util.Comparator;
import java.util.List;


@Service
@RequiredArgsConstructor
public class HotelServices {

    private final HotelInfoRepo hotelInfoRepo;
    private final HotelContactRepo hotelContactRepo;
    private final HotelRoomsRepo hotelRoomsRepo;
    private final HotelFacilitiesRepo hotelFacilitiesRepo;
    private final HotelImageRepo hotelImageRepo;
    private final ObjectMapper objectMapper;

    public ResponseEntity<CommonResponse> createHotelEntity(HotelInfo hotelInfo) {
        hotelInfoRepo.save(hotelInfo);
        return ResponseUtils.getOkResponse("new hotel record created",hotelInfo);
    }

    public ResponseEntity<CommonResponse> createHotelContactEntity(HotelContactRequest hotelContactRequest) {

        HotelContact hotelContactInfo=objectMapper.convertValue(hotelContactRequest, HotelContact.class);
        hotelContactInfo.setHotelInfo(hotelInfoRepo.findById(hotelContactRequest.getHotelId()).orElseThrow());

        hotelContactRepo.save(hotelContactInfo);

        return ResponseUtils.getOkResponse("contact created",hotelContactRequest);

    }

    @Transactional
    public ResponseEntity<CommonResponse> createHotelRooms(Long hotelId, HotelRoomRequest request) {

        HotelInfo hotel = hotelInfoRepo.findById(hotelId)
                .orElseThrow(() -> new EntityNotFoundException("Hotel not found with ID " + hotelId));

        for (HotelRoomRequest.RoomInfo roomRequest : request.getRooms()) {
            HotelRooms room = new HotelRooms();
            room.setRoomType(roomRequest.getRoomType());
            room.setMaxGuestAllowed(roomRequest.getMaxGuestAllowed());
            room.setMaxAdultAllowed(roomRequest.getMaxAdultAllowed());
            room.setMaxChildrenAllowed(roomRequest.getMaxChildrenAllowed());
            room.setRoomRate(roomRequest.getRoomRate());
            room.setHotelInfo(hotel);

            hotel.getHotelRooms().add(room);
        }

        hotelInfoRepo.save(hotel);

        CommonResponse response = new CommonResponse();
        response.setMessage("Rooms added successfully");
        response.setHttpStatus(HttpStatus.ACCEPTED);
        response.setData(hotel);
        return ResponseEntity.ok(response);
    }

    public List<HotelRoomsResponse> getAllHotelsRooms() {
        List<HotelInfo> hotelInfos=hotelInfoRepo.findAll();

        return hotelInfos.stream()
                .map(
                s->{
                    HotelRoomsResponse hotelRoomsResponse=new HotelRoomsResponse();
                    hotelRoomsResponse.setHotelId(s.getHotelId());
                    hotelRoomsResponse.setHotelName(s.getHotelName());

                    List<HotelRooms> rooms=s.getHotelRooms()
                            .stream()
                            .sorted(Comparator.comparing(HotelRooms::getRoomRate))
                            .toList();

                    hotelRoomsResponse.setRooms(rooms);
                    return hotelRoomsResponse;
                }
        ).toList();
    }

    public HotelContact getContactOfHotel(Long HotelId) {
        return hotelInfoRepo.findById(HotelId).orElseThrow().getHotelContactInfo();
    }

    public ResponseEntity<CommonResponse> setImagesforHotels(Long hotelId, HotelImages hotelImages) {

        HotelInfo hotel = hotelInfoRepo.findById(hotelId)
                .orElseThrow(() -> new EntityNotFoundException("Hotel not found with ID " + hotelId));

        hotelImages.setHotelInfo(hotel);
        hotelImageRepo.save(hotelImages);

        CommonResponse response = new CommonResponse();
        response.setMessage("Image added successfully");
        response.setHttpStatus(HttpStatus.CREATED);
        response.setData(hotelImages); // return saved image info

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    public HotelImagesResponse getImages(Long hotelId) {

        HotelInfo hotel=hotelInfoRepo.findById(hotelId).orElseThrow();

        HotelImagesResponse hotelImagesResponse=new HotelImagesResponse();
        hotelImagesResponse.setHotelId(hotel.getHotelId());
        hotelImagesResponse.setHotelName(hotel.getHotelName());
        hotelImagesResponse.setImagesList(hotel.getImages());
        return hotelImagesResponse;
    }

    public ResponseEntity<CommonResponse> addFacility(Long hotelId, HotelFacilities hotelFacility) {
        HotelInfo hotel = hotelInfoRepo.findById(hotelId)
                .orElseThrow(() -> new EntityNotFoundException("Hotel not found"));

        hotelFacility.setHotelInfo(hotel);
        hotelFacilitiesRepo.save(hotelFacility);

        CommonResponse response = new CommonResponse();
        response.setMessage("Facility added successfully");
        response.setHttpStatus(HttpStatus.CREATED);
        response.setData(hotelFacility);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    public HotelFacilitiesResponse getFacilitiesofHotel(Long hotelId) {
        HotelInfo hotel=hotelInfoRepo.findById(hotelId).orElseThrow();

        HotelFacilitiesResponse response=new HotelFacilitiesResponse();

        response.setHotelId(hotel.getHotelId());
        response.setHotelName(hotel.getHotelName());
        response.setFacilitiesList(hotel.getFacilities());
        return response;
    }
}

