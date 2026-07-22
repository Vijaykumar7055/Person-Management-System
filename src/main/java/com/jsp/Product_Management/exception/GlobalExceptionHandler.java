package com.jsp.Product_Management.exception;

import com.jsp.Product_Management.dto.ApiErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(RuntimeException.class)
    public ApiErrorResponse handleRuntimeException(RuntimeException ex){
        ApiErrorResponse errorResponse=new ApiErrorResponse();
        errorResponse.setStatusCode(HttpStatus.BAD_REQUEST.value());
        errorResponse.setTime(LocalDateTime.now());
        errorResponse.setMessage(ex.getMessage());
        return errorResponse;
    }


    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(NoResourceFoundException.class)
    public String handleRuntimeException(NoResourceFoundException ex){
        return ex.getMessage();
    }
    @ExceptionHandler(MissingServletRequestParameterException.class)
        public String handleMissingServlet(MissingServletRequestParameterException ex){
        return  ex.getMessage();
    }

    @ExceptionHandler(ProductNotFoundException.class)
    public ApiErrorResponse handleException(ProductNotFoundException ex){
        ApiErrorResponse errorResponse=new ApiErrorResponse();
        errorResponse.setStatusCode(HttpStatus.BAD_REQUEST.value());
        errorResponse.setTime(LocalDateTime.now());
        errorResponse.setMessage(ex.getMessage());
        return errorResponse;
    }

    @ExceptionHandler(UserNotFound.class)
    public ApiErrorResponse handleException1(UserNotFound ex){
        ApiErrorResponse errorResponse=new ApiErrorResponse();
        errorResponse.setStatusCode(HttpStatus.BAD_REQUEST.value());
        errorResponse.setTime(LocalDateTime.now());
        errorResponse.setMessage(ex.getMessage());
        return errorResponse;
    }
}
