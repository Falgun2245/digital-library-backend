package com.libraryManagementApp.controller;

import com.libraryManagementApp.service.OTPService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v9/otp")
public class OTPController {

    private OTPService otpService;

    @Autowired
    public OTPController(OTPService otpService) {

        this.otpService=otpService;
    }

    @PostMapping("/public/generate/otp")
    public ResponseEntity<String> sendOtp(@RequestBody Map<String,String> value) {

         String email = value.get("email");
         otpService.sendOtp(email);
         return new ResponseEntity<>("OTP has sent successfully", HttpStatus.CREATED);
    }

    @GetMapping("/public/otp/verify")
    public ResponseEntity<String> otpVerify(@RequestParam String email,
                                            @RequestParam String enteredOtp) {

        String otpVerificationMessage = otpService.otpVerification(email,enteredOtp);
        return ResponseEntity.status(HttpStatus.OK).body(otpVerificationMessage);
    }
}