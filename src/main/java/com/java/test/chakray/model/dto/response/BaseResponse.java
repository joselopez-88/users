package com.java.test.chakray.model.dto.response;

import lombok.Builder;
import lombok.Data;
@Builder
@Data
public class BaseResponse {
    private String status;
    private Integer code;
    private String message;
}

