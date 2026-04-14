package com.example.CaseStudy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.CaseStudy.model.UserDetail;
import com.example.CaseStudy.repo.UserDetailRepo;
import com.example.CaseStudy.request.LoginReq;
import com.example.CaseStudy.responce.LoginRes;

@CrossOrigin
@RestController
public class Login {
	
	@Autowired
	private UserDetailRepo userRepo;
	
	
	@PostMapping("/login")
	public LoginRes login(@RequestBody LoginReq loginReq) {
		System.out.println(loginReq.getPassword()+" : "+loginReq.getUserName() );
		LoginRes log = new LoginRes();
		if(userRepo.findUser(loginReq.getUserName(), loginReq.getPassword())!=null) {
			log.setUserName(loginReq.getUserName());
			log.setPassword(loginReq.getPassword());
			System.out.println(log.getUserName());
			return log;
		}
		return log;

	}
	
}
