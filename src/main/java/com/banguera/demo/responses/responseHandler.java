package com.banguera.demo.responses;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class responseHandler {
    public static ResponseEntity<Object> responseBuilder(
        String message, HttpStatus httpStatus, Object resposeObject){

            Map<String, Object> response = new HashMap<>();

            response.put("message", message);
            response.put("httpStatus", httpStatus);
            response.put("dayta", resposeObject);

            return new ResponseEntity<>(response, httpStatus );
        }
}
