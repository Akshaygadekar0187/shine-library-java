package com.libraryseat.repository;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.libraryseat.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
	Optional<User> findByUsername(String username);

	Optional<User> findByEmail(String userEmail);

	Optional<User> findById(Long userid);
}