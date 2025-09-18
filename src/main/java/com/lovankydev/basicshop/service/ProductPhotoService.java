package com.lovankydev.basicshop.service;

import java.util.List;

import com.lovankydev.basicshop.entity.ProductPhoto;

public interface ProductPhotoService {

	public void create(ProductPhoto photo);

	public void delete(int productId);
	
	public void delete(String  photoName);
	
	public List<String> getAllPhotosByProductId(int productId);
}
