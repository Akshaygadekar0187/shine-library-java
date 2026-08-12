package com.libraryseat.service;

import java.util.List;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import com.libraryseat.dto.SeatResponseDTO;
import com.libraryseat.model.Seat;
import com.libraryseat.model.User;
import com.libraryseat.repository.SeatRepository;
import com.libraryseat.repository.UserRepository;

@Service
public class SeatServiceImpl implements SeatService {

	private final SeatRepository seatRepository;
	private final UserRepository userRepository;
	private final AuthService authService;

	public SeatServiceImpl(SeatRepository seatRepository, UserRepository userRepository, AuthService authService) {
		this.seatRepository = seatRepository;
		this.userRepository = userRepository;
		this.authService = authService;
	}

	@Override
	public List<SeatResponseDTO> getAllSeats() {
		return seatRepository.findAll().stream().map(
				seat -> new SeatResponseDTO(seat.getSeatno(), seat.isBooked(), seat.getUsername(), seat.getUserid()))
				.toList();
	}

	public Seat insertNextSeat() {
		Integer maxSeatNo = seatRepository.findMaxSeatNo();
		int nextSeatNo = (maxSeatNo == null) ? 1 : maxSeatNo + 1;
		Seat seat = new Seat(nextSeatNo);
		seat.setBooked(false);
		seat.setUsername(null);
		seat.setUserid(null);
		return seatRepository.save(seat);
	}

	public void bookSeat(int seatNo, String username) {
		Seat seat = seatRepository.findBySeatno(seatNo).orElseThrow(() -> new RuntimeException("Seat not found"));

		if (seat.isBooked()) {
			throw new RuntimeException("Seat already booked");
		}

		User user = userRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found"));
		seat.setBooked(true);
		seat.setUserid(String.valueOf(user.getId()));
		seat.setUsername(user.getUsername());
		seatRepository.save(seat);
	}

	@Override
	public List<Seat> getBookedSeatsByUserId(Long userId) {
		User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
		return seatRepository.findByUsername(user.getUsername());
	}

	@Override
	public void cancelBooking(int seatNo) {

		Seat seat = seatRepository.findBySeatno(seatNo).orElseThrow(() -> new RuntimeException("Seat not found"));
		User currentUser = authService.getCurrentUser();
		if (!seat.isBooked()) {
			throw new RuntimeException("Seat is not booked");
		}
		boolean isAdmin = "ADMIN".equals(currentUser.getRole());
		boolean isOwner = String.valueOf(currentUser.getId()).equals(seat.getUserid());
		if (!isAdmin && !isOwner) {
			throw new AccessDeniedException("Not allowed to cancel this booking");
		}
		seat.setBooked(false);
		seat.setUserid(null);
		seat.setUsername(null);
		seatRepository.save(seat);
	}

	@Override
	public void deleteSeat() {

		Integer maxSeatNo = seatRepository.findMaxSeatNo();
		if (maxSeatNo == null) {
			throw new RuntimeException("No seats available to delete");
		}
		Seat seat = seatRepository.findBySeatno(maxSeatNo).orElseThrow(() -> new RuntimeException("Seat not found"));
		if (seat.isBooked()) {
			throw new RuntimeException("Cannot delete a booked seat");
		}
		seatRepository.delete(seat);
	}
}
