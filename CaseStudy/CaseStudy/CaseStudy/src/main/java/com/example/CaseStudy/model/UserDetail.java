package com.example.CaseStudy.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;

@Entity
public class UserDetail {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "userID")
    @SequenceGenerator(name = "userID", initialValue = 10000, allocationSize = 1)
	private int ID;
	private String userName;
	private String password;
	public UserDetail() {
    }
	private UserDetail(int iD, String userName, String password) {
		super();
		ID = iD;
		this.userName = userName;
		this.password = password;
	}
	public int getID() {
		return ID;
	}
	public void setID(int iD) {
		ID = iD;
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
