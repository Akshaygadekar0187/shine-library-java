package com.libraryseat.service;

import java.util.List;

import com.libraryseat.model.User;

public interface UserService {
	List<User> getAllUsers();

	User getUserById(Long id);

	User insertUser(User user);

	User updateUser(Long id, User updatedUser) throws Exception;

	void deleteUser(Long id);

	User findByUsername(String username);

	Long getUserIdByUsername(String username);

}
