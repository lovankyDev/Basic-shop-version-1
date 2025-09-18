package com.lovankydev.basicshop.service;

import java.util.List;

import com.lovankydev.basicshop.dto.request.ProductCreationRequest;
import com.lovankydev.basicshop.dto.request.ProductPhotoRequest;
import com.lovankydev.basicshop.dto.request.ProductUpdateRequest;
import com.lovankydev.basicshop.dto.response.ProductResponse;

public interface ProductService {

	public void create(ProductCreationRequest request);

	public void delete(int id);

	public void update(ProductUpdateRequest request);

	public ProductResponse getProductById(int id);

	public ProductResponse getProductByName(String name);

	public List<ProductResponse> getProductListByName(String name);

	public List<ProductResponse> getAllProduct();
	
	public void addProductPhotos(ProductPhotoRequest request);
	
	public void deleteProductPhotos(String photoName); 

}
