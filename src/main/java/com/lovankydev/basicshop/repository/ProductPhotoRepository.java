package com.lovankydev.basicshop.repository;

import java.util.List;

import com.lovankydev.basicshop.entity.ProductPhoto;

public interface ProductPhotoRepository {
	public void create(ProductPhoto photo);
	
	public void delete(int productId);
	
	public void delete(String photoName);
	
	public List<String> getAllPhotosByProductId(int productId);
}
