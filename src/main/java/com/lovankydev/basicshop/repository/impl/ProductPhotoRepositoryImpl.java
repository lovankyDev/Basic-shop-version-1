package com.lovankydev.basicshop.repository.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.lovankydev.basicshop.entity.ProductPhoto;
import com.lovankydev.basicshop.repository.ProductPhotoRepository;

@Repository
public class ProductPhotoRepositoryImpl implements ProductPhotoRepository{

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Override
	public void create(ProductPhoto photo) {
		String sql= "insert into product_photos(product_id, link) values(?, ?)";
		
		jdbcTemplate.update(sql, photo.getProductId(), photo.getLink());
	}

	@Override
	public void delete(int productId) {
		String sql= "delete product_photos where product_id=?";
		jdbcTemplate.update(sql, productId);
		
	}
	public void delete(String photoName) {
		String sql= "delete product_photos where link=?";
		jdbcTemplate.update(sql, photoName);
		
	}

	@Override
	public List<String> getAllPhotosByProductId(int productId) {
		String sql = "select link from product_photos where product_id=?";
		return jdbcTemplate.query(sql, (rs, row ) -> {
			return rs.getString("link");
		}, productId);
	}

}
