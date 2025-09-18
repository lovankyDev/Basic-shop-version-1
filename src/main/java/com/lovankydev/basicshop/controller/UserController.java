package com.lovankydev.basicshop.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.lovankydev.basicshop.dto.request.UserCreationRequest;
import com.lovankydev.basicshop.dto.request.UserUpdateRequest;
import com.lovankydev.basicshop.dto.response.UserResponse;
import com.lovankydev.basicshop.entity.User;
import com.lovankydev.basicshop.service.UserService;

@Controller
public class UserController {

	@Autowired
    UserService userService;


	@GetMapping("/users")
	public String getAllUser(Model model) {
		List<UserResponse> users = userService.getAllUser() ; 
		model.addAttribute("users", users); 
		return "user/userList";
	}

	@GetMapping("/user-sign-up")
	public String create(Model model) {
		UserCreationRequest user = new UserCreationRequest(); 
		user.setName("lovankydev");
		model.addAttribute("user", user); 
		return "user/createUser";
	}
	
	@PostMapping("/user-sign-up")
	public String create(@ModelAttribute("user") @Valid UserCreationRequest user, BindingResult bindingResult) {
		
		if(bindingResult.hasErrors()) {
			return "user/createUser";
		}
		
		userService.create(user);
		return "redirect: /BasicShop/users";
	}
	
	@GetMapping("/user-detail/{userId}")
	public String userDetail( Model model, @PathVariable("userId") int userId ) {
		
		 UserResponse user = userService.getUserById(userId);
		 model.addAttribute("user", user);
		
		return "user/userDetail";
	}
	
	@GetMapping("/user-delete/{userId}")
	public String delete(@PathVariable int userId) {
		userService.delete(userId);
		return "redirect: /BasicShop/users";
	}
	
	@GetMapping("/user-update/{userId}")
	public String update(@PathVariable int userId, Model model) {
		UserResponse userResponse = userService.getUserById(userId); 
		User user = User.builder()
				.id(userId)
				.name(userResponse.getName())
				.email(userResponse.getEmail())
				.avatar(userResponse.getAvatar())
				.uploadAvt(null)
				.build();
		model.addAttribute("user", user);
		return "user/updateUser";
	}
	
	@PostMapping("/user-update")
	public String update(@ModelAttribute("user") @Valid UserUpdateRequest user) {
		userService.update(user);
		return "redirect: /BasicShop/users";
	}
}
