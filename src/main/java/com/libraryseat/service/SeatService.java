package com.libraryseat.service;

import java.util.List;

import com.libraryseat.dto.SeatResponseDTO;
import com.libraryseat.model.Seat;

public interface SeatService {
	List<SeatResponseDTO> getAllSeats();

    List<Seat> getBookedSeatsByUserId(Long userId);

    void cancelBooking(int seatNo);

	void bookSeat(int seatNo, String name);

	//void deleteSeat(int seatNo);

	Seat insertNextSeat();

	void deleteSeat();
}
