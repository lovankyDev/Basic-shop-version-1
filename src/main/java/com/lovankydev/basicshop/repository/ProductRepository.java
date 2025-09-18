package com.lovankydev.basicshop.repository;

import java.util.List;

import com.lovankydev.basicshop.dto.request.ProductCreationRequest;
import com.lovankydev.basicshop.dto.request.ProductUpdateRequest;
import com.lovankydev.basicshop.dto.response.ProductResponse;

public interface ProductRepository {
	
	public int getProductId(String name);
	
	public void create(ProductCreationRequest request);
	
	public void delete(int id); 
	
	public void update(ProductUpdateRequest request);
	
	public ProductResponse getProductById(int id); 
	
	public ProductResponse getProductByName(String name);
	
	public List<ProductResponse> getProductListByName(String name);
	
	public List<ProductResponse> getAllProduct();
	
	
}
