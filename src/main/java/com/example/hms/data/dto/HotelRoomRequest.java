package com.example.hms.data.dto;

import lombok.Data;
import java.util.List;

@Data
public class HotelRoomRequest {
    private List<RoomInfo> rooms;

    @Data
    public static class RoomInfo {
        private String roomType;
        private Integer maxGuestAllowed;
        private Integer maxAdultAllowed;
        private Integer maxChildrenAllowed;
        private Double roomRate;
    }
}
