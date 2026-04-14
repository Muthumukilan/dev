package com.example.demoEmail.controller;

import com.example.demoEmail.Request.OtpRequest;
import com.example.demoEmail.Request.ResetPasswordRequest;
import com.example.demoEmail.Request.ResetRequest;
import com.example.demoEmail.service.EmailService;
import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class Controller {

    @Autowired
    private EmailService emailService;

    @PostMapping("ResetRequest")
    public ResponseEntity resetRequest(@RequestBody ResetRequest resetRequest) throws MessagingException {
        return emailService.resetRequest(resetRequest);
    }

//    @PostMapping("resetPassword")
//    public ResponseEntity resetPassword(@RequestBody ResetPasswordRequest resetPasswordRequest){
//        return emailService.resetPassword(resetPasswordRequest);
//    }

//    @GetMapping("/genTokenTest/{username}")
//    public ResponseEntity genTokenTest(@PathVariable String username){
//        return emailService.getJwtToken(username);
//    }

    @PostMapping("/otp/sendMail")
    public ResponseEntity sendOtp(@RequestBody OtpRequest otpRequest) throws MessagingException {
        return emailService.OtpRequest(otpRequest);
    }
}
