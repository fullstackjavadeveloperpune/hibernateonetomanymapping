package com.fullstack.jpa;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "ADDRESS")
public class Address {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int addressId;

	private String addressStreet;

	private String addressCity;

	private String addressState;

	private String addressCountry;

	private long addressPinCode;

	public Address() {
		// TODO Auto-generated constructor stub
	}

	public Address(String addressStreet, String addressCity, String addressState, String addressCountry,
			long addressPinCode) {
		super();
		this.addressStreet = addressStreet;
		this.addressCity = addressCity;
		this.addressState = addressState;
		this.addressCountry = addressCountry;
		this.addressPinCode = addressPinCode;
	}

}
