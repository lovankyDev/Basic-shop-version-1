package com.lovankydev.basicshop.repository.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.lovankydev.basicshop.dto.request.ProductCreationRequest;
import com.lovankydev.basicshop.dto.request.ProductUpdateRequest;
import com.lovankydev.basicshop.dto.response.ProductResponse;
import com.lovankydev.basicshop.repository.ProductRepository;

@Repository
public class ProductRepositoryImpl implements ProductRepository {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public void create(ProductCreationRequest request) {
		String sql = "insert into products(name, price, description) values (?, ?, ?)";
		jdbcTemplate.update(sql, request.getName(), request.getPrice(), request.getDescription());

	}

	@Override
	public void delete(int id) {
		String sql = "delete products where id=?";
		jdbcTemplate.update(sql, id);

	}

	@Override
	public void update(ProductUpdateRequest request) {
		String sql = "update products set name=?, price=?, description=? where id=?";
		jdbcTemplate.update(sql, request.getName(), request.getPrice(), request.getDescription(), request.getId());

	}

	@Override
	public ProductResponse getProductById(int id) {
		String sql = "select * from products where id=?";
		return jdbcTemplate.queryForObject(sql, (rs, row) -> {
			ProductResponse product = ProductResponse.builder()
					.id(id)
					.name(rs.getString("name"))
					.price(rs.getInt("price"))
					.description(rs.getString("description"))
					.build();
			return product;
		}, id);
	}

	@Override
	public ProductResponse getProductByName(String name) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ProductResponse> getProductListByName(String name) {
		String sql = "select * from products where name like ?";
		return jdbcTemplate.query(sql, (rs, row) -> {
			ProductResponse product = ProductResponse.builder()
					.id(rs.getInt("id"))
					.name(rs.getString("name"))
					.price(rs.getInt("price"))
					.description(rs.getString("description"))
					.build();
			return product;
		}, name);
	}

	@Override
	public List<ProductResponse> getAllProduct() {
		String sql = "select * from products";
		
		return jdbcTemplate.query(sql, (rs, row) -> {
			ProductResponse product = ProductResponse.builder()
					.id(rs.getInt("id"))
					.name(rs.getString("name"))
					.price(rs.getInt("price"))
					.description(rs.getString("description"))
					.build();
			return product; 
		});
	}

	@Override
	public int getProductId(String name) {
		String sql= "select id from products where name=?";
		return jdbcTemplate.queryForObject(sql, (rs, row) ->{
			return rs.getInt("id");	
		}, name);
	}

}
