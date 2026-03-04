package com.restaurant.restaurantsystem.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.UNAUTHORIZED)
public class AccountNotVerifiedException extends RuntimeException {
  private static final long serialVersionUID = 1L;
  public AccountNotVerifiedException(String message) {
    super(message);
  }
}
