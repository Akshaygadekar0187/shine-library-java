package com.libraryseat.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.libraryseat.model.Seat;

import java.util.Optional;
import java.util.List;

public interface SeatRepository extends JpaRepository<Seat, Long> {
	Optional<Seat> findBySeatno(int seatno);

	List<Seat> findByUsername(String username);
	@Query("SELECT MAX(s.seatno) FROM Seat s")
	Integer findMaxSeatNo();

}
