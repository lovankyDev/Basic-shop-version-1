package com.lovankydev.basicshop.repository;

import java.util.List;

import com.lovankydev.basicshop.dto.request.UserCreationRequest;
import com.lovankydev.basicshop.dto.request.UserUpdateRequest;
import com.lovankydev.basicshop.dto.response.UserResponse;

public interface UserRepository {

	public void create(UserCreationRequest request); 
	
	public void update(UserUpdateRequest request); 
	
	public void delete(int id);
	
	public UserResponse getUserById(int id); 
	
	public UserResponse getUserByUsername(String name);
	
	public List<UserResponse> getAllUser() ;
	

}
