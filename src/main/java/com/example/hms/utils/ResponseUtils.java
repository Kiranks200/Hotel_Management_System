package com.example.hms.utils;

import com.example.hms.data.dto.CommonResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class ResponseUtils {

    public static ResponseEntity<CommonResponse> getOkResponse(String message, Object data)
    {
        CommonResponse commonResponse = new CommonResponse();
        commonResponse.setHttpStatus(HttpStatus.OK);
        commonResponse.setMessage(message);
        commonResponse.setData(data);
        return ResponseEntity.ok(commonResponse);
    }
}
