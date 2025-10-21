package com.example.hms.errors;

import com.example.hms.data.dto.CommonResponse;
import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.NoSuchElementException;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<CommonResponse> Exception(Exception e){
        CommonResponse commonResponse=new CommonResponse();
        commonResponse.setMessage("Exception");
        commonResponse.setHttpStatus(HttpStatus.EXPECTATION_FAILED);
        commonResponse.setData(e.getMessage());
        return ResponseEntity.ok(commonResponse);
    }

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<CommonResponse> NoSuchElementException(NoSuchElementException e){
        CommonResponse commonResponse=new CommonResponse();
        commonResponse.setMessage("no such element exception");
        commonResponse.setHttpStatus(HttpStatus.NOT_FOUND);
        commonResponse.setData(e.getMessage());
        return ResponseEntity.ok(commonResponse);
    }

    @ExceptionHandler(EntityExistsException.class)
    public ResponseEntity<CommonResponse> EntityExistsException(EntityExistsException e){
        CommonResponse commonResponse=new CommonResponse();
        commonResponse.setMessage("Record already exits");
        commonResponse.setHttpStatus(HttpStatus.NOT_FOUND);
        commonResponse.setData(e.getMessage());
        return ResponseEntity.ok(commonResponse);
    }


    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<CommonResponse> EntityNotFoundException(EntityNotFoundException e){
        CommonResponse commonResponse=new CommonResponse();
        commonResponse.setMessage("Record already exits");
        commonResponse.setHttpStatus(HttpStatus.NOT_FOUND);
        commonResponse.setData(e.getMessage());
        return ResponseEntity.ok(commonResponse);
    }

}
