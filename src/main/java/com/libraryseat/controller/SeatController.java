package com.libraryseat.controller;

import java.util.List;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.libraryseat.dto.SeatResponseDTO;
import com.libraryseat.model.Seat;
import com.libraryseat.model.User;
import com.libraryseat.service.SeatService;
import com.libraryseat.service.UserService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;

@RestController
@RequestMapping("/api")
public class SeatController {

	private final SeatService seatService;
	private final UserService userService;

	public SeatController(SeatService seatService, UserService userService) {
		this.seatService = seatService;
		this.userService = userService;
	}

	@PreAuthorize("isAuthenticated()")
	@GetMapping("/seats")
	public ResponseEntity<List<SeatResponseDTO>> getSeats() {
	    return ResponseEntity.ok(seatService.getAllSeats());
	}

	@PostMapping("/seats/{seatNo}/book")
	public ResponseEntity<?> bookSeat(@PathVariable int seatNo, Authentication authentication) {

		seatService.bookSeat(seatNo, authentication.getName());
		return ResponseEntity.ok(Map.of("message", "Seat booked successfully"));
	}

	@GetMapping("/seats/booked")
	public ResponseEntity<List<Seat>> getMyBookedSeats(Authentication authentication) {
		User user = userService.findByUsername(authentication.getName());
		return ResponseEntity.ok(seatService.getBookedSeatsByUserId(user.getId()));
	}

	@PutMapping("/seats/{seatId}/cancel")
	public ResponseEntity<?> cancelSeat(@PathVariable int seatId) {
		seatService.cancelBooking(seatId);
		return ResponseEntity.ok("Booking cancelled");
	}

	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping("/seats")
	public ResponseEntity<?> insertSeat() {
	    return ResponseEntity.ok(seatService.insertNextSeat());
	}

	@PreAuthorize("hasRole('ADMIN')")
	@DeleteMapping("/seats")
	public ResponseEntity<?> deleteSeat() {
	    seatService.deleteSeat();
	    return ResponseEntity.ok(Map.of("message", "seat deleted successfully"));
	}
}
