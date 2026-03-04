package com.restaurant.restaurantsystem.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.BAD_REQUEST)
public class OTPExpiredException extends RuntimeException{
  public OTPExpiredException(String message){
    super(message);
  }
}
