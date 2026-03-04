package com.restaurant.restaurantsystem.Exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.server.MethodNotAllowedException;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.restaurant.restaurantsystem.Response.ErrorResponse;

import io.jsonwebtoken.ExpiredJwtException;

@ControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler{
  
  @ExceptionHandler(AlreadyExistsException.class)
  public ResponseEntity<ErrorResponse> 
  handleAlreadyExistsException(AlreadyExistsException ex, WebRequest request){
    ErrorResponse errorResponse = new ErrorResponse(
      false, 
      request.getDescription(false), 
      HttpStatus.CONFLICT, 
      ex.getMessage(), 
      LocalDateTime.now()
    );

    return new ResponseEntity<>(errorResponse, HttpStatus.CONFLICT);
  }

  @ExceptionHandler(BadCredentialsException.class)
  public ResponseEntity<ErrorResponse>
  handleBadCredentials(BadCredentialsException ex, WebRequest request){
    ErrorResponse errorResponse = new ErrorResponse(
      false, 
      request.getDescription(false),
      HttpStatus.BAD_REQUEST, 
      ex.getMessage(), 
      LocalDateTime.now()
    );

    return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
  }

  @ExceptionHandler(ResourceNotFoundException.class)
  public ResponseEntity<ErrorResponse>
  handleResourceNotFoundException(ResourceNotFoundException ex, WebRequest request){
    ErrorResponse errorResponse = new ErrorResponse(
      false, 
      request.getDescription(false),
      HttpStatus.NOT_FOUND, 
      ex.getMessage(), 
      LocalDateTime.now()
    );

    return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
  }

  @ExceptionHandler(MethodNotAllowedException.class)
  public ResponseEntity<ErrorResponse>
  handleMethodNotAllowed(MethodNotAllowedException ex, WebRequest request){
    ErrorResponse errorResponse = new ErrorResponse(
      false, 
      request.getDescription(false),
      HttpStatus.METHOD_NOT_ALLOWED, 
      ex.getMessage(), 
      LocalDateTime.now()
    );

    return new ResponseEntity<>(errorResponse, HttpStatus.METHOD_NOT_ALLOWED);
  }

  @ExceptionHandler(AccountNotVerifiedException.class)
  public ResponseEntity<ErrorResponse>
  handleAccountNotVerifiedException(AccountNotVerifiedException ex, WebRequest request){
    ErrorResponse errorResponse = new ErrorResponse(
      false, 
      request.getDescription(false), 
      HttpStatus.UNAUTHORIZED, 
      ex.getMessage(), 
      LocalDateTime.now()
    );

    return new ResponseEntity<>(errorResponse, HttpStatus.UNAUTHORIZED);
  }

  @ExceptionHandler(IllegalArgumentException.class)
  public ResponseEntity<ErrorResponse>
  handleIllegalArgumentException(IllegalArgumentException ex, WebRequest request){
    ErrorResponse errorResponse = new ErrorResponse(
      false,
      request.getDescription(false),
      HttpStatus.BAD_REQUEST,
      ex.getMessage(),
      LocalDateTime.now()
    );

    return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
  }

  @ExceptionHandler(ExpiredJwtException.class)
  public ResponseEntity<ErrorResponse>
  handleExpiredJwtException(
    ExpiredJwtException exception, WebRequest request
  ){
    ErrorResponse error = new ErrorResponse(
      false,
      request.getDescription(false),
      HttpStatus.UNAUTHORIZED,
      exception.getMessage(),
      LocalDateTime.now()
    );

    return new ResponseEntity<>(error, HttpStatus.UNAUTHORIZED);
  }

  @ExceptionHandler(Exception.class)
  public ResponseEntity<ErrorResponse>
  handleGenericInternalServerError(Exception ex, WebRequest request){
    ErrorResponse errorResponse = new ErrorResponse(
      false,
      request.getDescription(false),
      HttpStatus.INTERNAL_SERVER_ERROR,
      ex.getMessage(),
      LocalDateTime.now()
    );

    return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
  }
}
