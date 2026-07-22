package com.jsp.Product_Management.exception;

public class UserNotFound  extends RuntimeException{
    public UserNotFound(String massage){
        super(massage);

    }
}
