package com.example.demoEmail.service;

import com.example.demoEmail.Request.OtpRequest;
import com.example.demoEmail.Request.ResetPasswordRequest;
import com.example.demoEmail.Request.ResetRequest;
import com.example.demoEmail.Request.UserRequest;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.*;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.awt.geom.RectangularShape;
import java.util.List;
import java.util.Map;

@Service
public class EmailService {


    final String url = "http://localhost:8080/";

    private final RestTemplate restTemplate;

    public EmailService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Autowired
    private JavaMailSender mailSender;

    @Autowired
    private TemplateEngine templateEngine;

    public ResponseEntity getJwtToken(String user){
        UserRequest userRequest = new UserRequest();
        userRequest.setUsername(user);
        userRequest.setPassword("");
        String jwtGenUrl=url+"TokenGen";
        ResponseEntity<String> response = restTemplate.postForEntity(jwtGenUrl,userRequest, String.class);
        HttpHeaders responseHeader = response.getHeaders();
        List<String> jwts = responseHeader.get("Jwt_Token");
        String jwt="";
        if(jwts.size()==1){
            jwt=jwts.get(0);
        }
        return ResponseEntity.ok(jwt);
    }

    public ResponseEntity resetRequest(ResetRequest resetRequest) throws MessagingException {
        Context context = new Context();
        context.setVariable("name", resetRequest.getUsername());
        context.setVariable("resetLink", resetRequest.getUrlForReset());
        String htmlContent = templateEngine.process("quizzPasswordChangeReq", context);

        // 2. Create MIME message
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true); // multipart = true

        helper.setTo(resetRequest.getUsername());
        helper.setSubject("Password Reset");
        helper.setText(htmlContent, true);

        // 3. Add inline logo (CID)
        ClassPathResource logo = new ClassPathResource("/static/logo1.png");
        helper.addInline("logoImage", logo);
        mailSender.send(message);
        return ResponseEntity.ok().build();
    }


    public ResponseEntity OtpRequest(OtpRequest resetRequest) throws MessagingException {
        Context context = new Context();
        context.setVariable("name", resetRequest.getUsername());
        context.setVariable("otp", resetRequest.getOtp());
        String htmlContent = templateEngine.process("OTPmail", context);

        // 2. Create MIME message
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true); // multipart = true

        helper.setTo(resetRequest.getUsername());
        helper.setSubject("Otp request for unlocking your account");
        helper.setText(htmlContent, true);

        // 3. Add inline logo (CID)
        ClassPathResource logo = new ClassPathResource("/static/logo1.png");
        helper.addInline("logoImage", logo);
        mailSender.send(message);
        return ResponseEntity.ok().build();
    }



//    public ResponseEntity resetPassword(ResetPasswordRequest resetPasswordRequest){
//        ResponseEntity jetRes = getJwtToken(resetPasswordRequest.getUsername());
//        HttpHeaders responseHeader = jetRes.getHeaders();
//        String jwt = "";
//        List<String> jwts = responseHeader.get("Jwt_Token");
//        if(jwts.size()==1){
//            jwt=jwts.get(0);
//        }
//        String pwdReset = url+"passwordChange";
//        HttpHeaders headers = new HttpHeaders();
//        headers.setContentType(MediaType.APPLICATION_JSON);
//        headers.set("Jwt_Token", jwt);
//        HttpEntity<ResetPasswordRequest> requestEntity = new HttpEntity<>(resetPasswordRequest, headers);
//        ResponseEntity response = restTemplate.postForEntity(url, requestEntity, String.class);
//        return response;
//    }
}
