package com.libraryseat.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

import jakarta.persistence.*;

@Entity
@Table(name = "seats", uniqueConstraints = @UniqueConstraint(columnNames = "seatno"))
public class Seat {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, unique = true)
	private Integer seatno;

	@Column(nullable = true)
	private String username;

	@Column(nullable = true)
	private String userid;

	@Column(nullable = false)
	private Boolean booked = false; // 🔥 default

	public Seat() {
	}

	public Seat(Integer seatno) {
		this.seatno = seatno;
		this.booked = false;
	}

	// Getters & Setters

	public Long getId() {
		return id;
	}

	public Integer getSeatno() {
		return seatno;
	}

	public void setSeatno(Integer seatno) {
		this.seatno = seatno;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getUserid() {
		return userid;
	}

	public void setUserid(String userid) {
		this.userid = userid;
	}

	public Boolean getBooked() {
		return booked;
	}

	public void setBooked(Boolean booked) {
		this.booked = booked;
	}

	public boolean isBooked() {
		return Boolean.TRUE.equals(booked);
	}
}
