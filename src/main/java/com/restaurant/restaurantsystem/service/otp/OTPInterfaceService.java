package com.restaurant.restaurantsystem.service.otp;

import com.restaurant.restaurantsystem.model.User;

public interface OTPInterfaceService {
  void saveOtpCodeForUser(String email);
  void resendOtpMail(String email);
  boolean verifyOtp(int code);
  void sendOtpMail(User user);
}
