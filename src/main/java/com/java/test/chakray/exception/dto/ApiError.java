package com.java.test.chakray.exception.dto;

import java.util.Map;

import org.springframework.http.HttpStatus;

import com.fasterxml.jackson.annotation.JsonUnwrapped;
import com.java.test.chakray.util.DateTimeUtils;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ApiError {

    private String apiPath;
    private String status;
    private Integer code;
    private String errorTime;

    @JsonUnwrapped
    private ErrorBody body;

    public static ApiError createWithMessage(String apiPath, HttpStatus status, String message) {
       return ApiError.builder()
               .apiPath(apiPath)
               .status(status.name())
               .code(status.value())
               .errorTime(DateTimeUtils.getFormattedDate(DateTimeUtils.getNowInMadagascarZonedDateTime()))
               .body(new MessageBody(message)) 
               .build(); 
    }
    
       public static ApiError createWithDetails(String apiPath, HttpStatus status, Map<String, String> details) {
        return ApiError.builder()
                .apiPath(apiPath)
                .status(status.name())
                .code(status.value())
                .errorTime(DateTimeUtils.getFormattedDate(DateTimeUtils.getNowInMadagascarZonedDateTime()))
                .body(new DetailsBody(details)) 
                .build();
    }

}
