package com.example.CaseStudy.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Cards {
	
	private String customer_name;
	@Id
	private long card_number;
	private long zip_code;
	private String card_type;
	public String getCustomer_name() {
		return customer_name;
	}
	public void setCustomer_name(String customer_name) {
		this.customer_name = customer_name;
	}
	public long getCard_number() {
		return card_number;
	}
	public void setCard_number(long card_number) {
		this.card_number = card_number;
	}
	public long getZip_code() {
		return zip_code;
	}
	public void setZip_code(long zip_code) {
		this.zip_code = zip_code;
	}
	public String getCard_type() {
		return card_type;
	}
	public void setCard_type(String card_type) {
		this.card_type = card_type;
	}
	public Cards() {
			
	}
	private Cards(String customer_name, long card_number, long zip_code, String card_type) {
		super();
		this.customer_name = customer_name;
		this.card_number = card_number;
		this.zip_code = zip_code;
		this.card_type = card_type;
	}
	
	
	
}
