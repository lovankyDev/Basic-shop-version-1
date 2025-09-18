package com.lovankydev.basicshop.repository.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.lovankydev.basicshop.dto.request.UserCreationRequest;
import com.lovankydev.basicshop.dto.request.UserUpdateRequest;
import com.lovankydev.basicshop.dto.response.UserResponse;
import com.lovankydev.basicshop.repository.UserRepository;

@Repository
public class UserRepositoryImpl implements UserRepository {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public void create(UserCreationRequest request) {

		String sql = "insert into users(name, password, email, avatar) values (?, ?, ?, ?)";
		jdbcTemplate.update(sql, request.getName(), request.getPassword(), request.getEmail(), request.getAvatar());

	}

	@Override
	public void update(UserUpdateRequest request) {
		String sql = "update users set password=?, email=?, avatar=? where id=?";
		jdbcTemplate.update(sql, request.getPassword(), request.getEmail(), request.getAvatar(), request.getId());
	}

	@Override
	public void delete(int id) {
		String sql= "delete users where id=?";
		jdbcTemplate.update(sql, id);
	}

	@Override
	public UserResponse getUserById(int id) {
		String sql = "SELECT * FROM users WHERE id=?";
		
		return jdbcTemplate.queryForObject(sql, (rs, row) -> {
			UserResponse userResponse = UserResponse.builder()
					.id(rs.getInt("id"))
					.name(rs.getString("name"))
					.email(rs.getString("email"))
					.avatar(rs.getString("avatar"))
					.build(); 
			return userResponse;
		}, id);
		}

	@Override
	public UserResponse getUserByUsername(String name) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<UserResponse> getAllUser() {
		String sql = "SELECT * FROM users";
		return jdbcTemplate.query(sql, (rs, row) -> {
			UserResponse userResponse = UserResponse.builder()
					.id(rs.getInt("id"))
					.name(rs.getString("name"))
					.email(rs.getString("email"))
					.avatar(rs.getString("avatar"))
					.build();
			return userResponse;
		});
	}

}
