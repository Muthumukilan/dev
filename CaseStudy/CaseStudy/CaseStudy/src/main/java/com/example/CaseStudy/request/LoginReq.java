package com.example.CaseStudy.request;


public class LoginReq {
	private String userName;
	private String password;
	
	
	private LoginReq(String userName, String password) {
		super();
		this.userName = userName;
		this.password = password;
	}


	public String getUserName() {
		return userName;
	}
	
	
	public void setUserName(String userName) {
		userName = userName;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		password = password;
	}
	
	
}
