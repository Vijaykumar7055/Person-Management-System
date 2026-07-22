package com.jsp.Product_Management.dto;

import lombok.Data;

import java.time.LocalDateTime;
@Data
public class ApiErrorResponse {

    private int statusCode;
    private LocalDateTime time;
    private String message;
}
