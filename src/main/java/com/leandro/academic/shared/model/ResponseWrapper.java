package com.leandro.academic.shared.model;

import lombok.Data;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@Data
public class ResponseWrapper<T> {
    private T data;
    private boolean success;
    private String message;

    public ResponseWrapper(T data, boolean success, String message){
        this.data = data;
        this.success = success;
        this.message = message;
    }

    public ResponseEntity<ResponseWrapper<T>> createResponse(){
        return new ResponseEntity<>(this, HttpStatus.OK);
    }

    public ResponseEntity<ResponseWrapper<T>> createResponse(HttpStatus status){
        return new ResponseEntity<>(this, status);
    }

}
