package com.lovankydev.basicshop.dto.request;

import javax.validation.constraints.NotEmpty;

import org.hibernate.validator.constraints.Length;
import org.springframework.web.multipart.MultipartFile;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@Data
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Builder
public class UserUpdateRequest {
	
	int id;
	@NotEmpty
	@Length(min = 8)
	String password; 
	@NotEmpty
	String email; 
	String avatar; 
	MultipartFile uploadAvt; 
}
