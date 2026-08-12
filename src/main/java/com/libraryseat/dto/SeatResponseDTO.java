package com.libraryseat.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class SeatResponseDTO {

	private int seatno;
	private boolean booked;
	private String username;
	private String userid;

	// Getters (VERY IMPORTANT for Jackson)
	public int getSeatno() {
		return seatno;
	}

	public boolean isBooked() {
		return booked;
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
	
}