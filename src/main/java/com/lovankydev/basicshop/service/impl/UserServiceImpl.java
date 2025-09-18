package com.lovankydev.basicshop.service.impl;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.lovankydev.basicshop.dto.request.UserCreationRequest;
import com.lovankydev.basicshop.dto.request.UserUpdateRequest;
import com.lovankydev.basicshop.dto.response.UserResponse;
import com.lovankydev.basicshop.repository.UserRepository;
import com.lovankydev.basicshop.service.UserService;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	UserRepository userRepository;

	@Value("${image.location}")
	String imageLocation;

	@Override
	public void create(UserCreationRequest request) {
		MultipartFile multipartFile = request.getUploadAvt();
		request.setAvatar("default-avatar.png");
		if (!multipartFile.isEmpty()) {
			request.setAvatar(multipartFile.getOriginalFilename());
			File newFile = new File(imageLocation + request.getAvatar());

			try {
				FileOutputStream fileOutputStream = new FileOutputStream(newFile);
				fileOutputStream.write(multipartFile.getBytes());
				fileOutputStream.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}

		userRepository.create(request);
	}

	@Override
	public void update(UserUpdateRequest request) {
		genderAvatar(request);
		userRepository.update(request);
	}

	@Override
	public void delete(int id) {
		UserResponse userResponse = userRepository.getUserById(id);
		File file = new File(imageLocation + userResponse.getAvatar());

		file.delete();
		userRepository.delete(id);

	}

	@Override
	public UserResponse getUserById(int id) {
		return userRepository.getUserById(id);
	}

	@Override
	public UserResponse getUserByUsername(String name) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<UserResponse> getAllUser() {
		return userRepository.getAllUser();
	}

	private void genderAvatar(UserUpdateRequest request) {

		if (!request.getUploadAvt().isEmpty()) {
			request.setAvatar(request.getUploadAvt().getOriginalFilename());
			request.setAvatar(request.getUploadAvt().getOriginalFilename());
			MultipartFile multipartFile = request.getUploadAvt();
			File file = new File(imageLocation + request.getAvatar());
			try {
				FileOutputStream fileOutputStream = new FileOutputStream(file);
				fileOutputStream.write(multipartFile.getBytes());
				fileOutputStream.close();
			} catch (FileNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}
