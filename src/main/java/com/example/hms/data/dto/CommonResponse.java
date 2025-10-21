package com.example.hms.data.dto;


import lombok.Data;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;

@Data
public class CommonResponse {
    private String message;
    private HttpStatus httpStatus;
    private Object data;
}
