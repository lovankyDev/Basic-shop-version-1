package com.lovankydev.basicshop.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lovankydev.basicshop.entity.ProductPhoto;
import com.lovankydev.basicshop.repository.ProductPhotoRepository;
import com.lovankydev.basicshop.service.ProductPhotoService;

@Service
public class ProductPhotoServiceImpl implements ProductPhotoService{
	
	@Autowired
	ProductPhotoRepository photoRepository; 

	@Override
	public void create(ProductPhoto photo) {
		photoRepository.create(photo);
		
	}

	@Override
	public void delete(int productId) {
		photoRepository.delete(productId);
		
	}

	@Override
	public List<String> getAllPhotosByProductId(int productId) {
		return photoRepository.getAllPhotosByProductId(productId); 
	}

	@Override
	public void delete(String photoName) {
		photoRepository.delete(photoName);
		
	}


}
