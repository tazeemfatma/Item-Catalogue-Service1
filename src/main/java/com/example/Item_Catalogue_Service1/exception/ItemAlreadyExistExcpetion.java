package com.example.Item_Catalogue_Service1.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class ItemAlreadyExistExcpetion extends RuntimeException{
    public ItemAlreadyExistExcpetion(String message){

        super(message);
    }

}
