package com.libraryseat.controller;

import java.util.List;
import java.util.Map;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;
import com.libraryseat.dto.LoginRequest;
import com.libraryseat.model.User;
import com.libraryseat.service.AuthService;
import com.libraryseat.service.UserService;

@RestController
@RequestMapping("/api")
public class UserController {

	private final UserService userService;
	private final AuthService authService;

	public UserController(UserService userService, AuthService authService) {
		this.userService = userService;
		this.authService = authService;
	}

	@GetMapping("/users")
	public ResponseEntity<List<User>> getUsers() {
		return ResponseEntity.ok(userService.getAllUsers());
	}

	@GetMapping("/users/{id}")
	public ResponseEntity<User> getUserById(@PathVariable Long id) {
		return ResponseEntity.ok(userService.getUserById(id));
	}

	@PostMapping("/users")
	public ResponseEntity<?> insertUser(@RequestBody User user) {
		try {
			return ResponseEntity.ok(userService.insertUser(user));
		} catch (DataIntegrityViolationException e) {
			return ResponseEntity.badRequest().body("Duplicate email or username");
		}
	}

	@PutMapping("/users/{id}")
	public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User updatedUser) throws Exception {
		return ResponseEntity.ok(userService.updateUser(id, updatedUser));
	}

	@DeleteMapping("/users/{id}")
	public ResponseEntity<String> deleteUser(@PathVariable Long id) {
		userService.deleteUser(id);
		return ResponseEntity.ok("User deleted successfully");
	}

	@PostMapping("/auth/login")
	public ResponseEntity<Map<String, Object>> login(@RequestBody LoginRequest loginRequest) {

		String token = authService.login(loginRequest.getUsername(), loginRequest.getPassword());

		return ResponseEntity.ok(Map.of("token", token));
	}

	@GetMapping("/secure/profile")
	public ResponseEntity<String> secureEndpoint() {
		return ResponseEntity.ok("Welcome to the secure zone!");
	}

	@GetMapping("/me")
	public ResponseEntity<User> getMyProfile(Authentication authentication) {
		String username = authentication.getName();
		return ResponseEntity.ok(userService.findByUsername(username));
	}
}
