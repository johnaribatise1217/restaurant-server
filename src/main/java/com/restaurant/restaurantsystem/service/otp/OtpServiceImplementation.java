package com.restaurant.restaurantsystem.service.otp;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.restaurant.restaurantsystem.Exception.AlreadyExistsException;
import com.restaurant.restaurantsystem.Exception.OTPExpiredException;
import com.restaurant.restaurantsystem.Exception.ResourceNotFoundException;
import com.restaurant.restaurantsystem.model.OTP;
import com.restaurant.restaurantsystem.model.User;
import com.restaurant.restaurantsystem.repository.OTPRepository;
import com.restaurant.restaurantsystem.repository.UserRepository;
import com.restaurant.restaurantsystem.service.user.IUservice;

@Service
public class OtpServiceImplementation implements OTPInterfaceService{
  @Autowired
  private OTPRepository otpRepository;
  @Autowired
  private IUservice userService;
  @Autowired
  private UserRepository userRepository;

  private int generateUniqueCode(){
    int code;
    boolean exists;
    do { 
      code = (int) (Math.random() * 9000) + 1000;
      exists = otpRepository.existsByCode(code);
    } while (exists);
    return code;
  }

  @Override
  public void saveOtpCodeForUser(String email) {
    User user = userService.getUserByEmail(email);
    int code = this.generateUniqueCode();
    OTP newOtp = new OTP();
    newOtp.setCode(code);
    newOtp.setUser(user);
    otpRepository.save(newOtp);
  }

  @Override
  public void sendOtpMail(User user) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'sendOtpMail'");
  }

  @Override
  public void resendOtpMail(String email) {
    User user = userService.getUserByEmail(email);
    if(user.isVerified()){
      throw new AlreadyExistsException("This account is verified");
    }

    OTP existingOtp = otpRepository.findByUserId(user.getId());
    LocalDateTime now = LocalDateTime.now();
    LocalDateTime expiryDateTime = existingOtp.getCreatedAt().plusMinutes(existingOtp.getExpiryTime());

    boolean isExpired = now.isAfter(expiryDateTime);
    if(!isExpired){
      otpRepository.delete(existingOtp);
      this.saveOtpCodeForUser(email);
    }
  }

  @Override
  public boolean verifyOtp(int code){
    OTP existingOtp = Optional.ofNullable(
      otpRepository.findByCode(code)
    ).orElseThrow(
      () -> new ResourceNotFoundException("OTP not found with code")
    );

    LocalDateTime now = LocalDateTime.now();
    LocalDateTime expiryDateTime = existingOtp.getCreatedAt().plusMinutes(existingOtp.getExpiryTime());

    boolean isExpired = now.isAfter(expiryDateTime);

    if(!isExpired){
      User user = existingOtp.getUser();
      user.setVerified(true);
      user.setUpdatedAt(LocalDateTime.now());
      userRepository.save(user);
      otpRepository.delete(existingOtp);
    } else {
      throw new OTPExpiredException("OTP code is expired");
    }

    return !isExpired;
  }

}
