package com.libraryManagementApp.service;

public interface OTPService {

    void sendOtp(String email);

    String otpVerification(String email, String enteredOtp);
}