package com.lovankydev.basicshop.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.lovankydev.basicshop.dto.request.ProductCreationRequest;
import com.lovankydev.basicshop.dto.request.ProductPhotoRequest;
import com.lovankydev.basicshop.dto.request.ProductUpdateRequest;
import com.lovankydev.basicshop.dto.response.ProductResponse;
import com.lovankydev.basicshop.service.ProductPhotoService;
import com.lovankydev.basicshop.service.ProductService;

@Controller
public class ProductController {
	
	@Autowired
	ProductService productService; 
	
	@Autowired
	ProductPhotoService photoService; 
	
	@GetMapping("/products-management")
	public String productManagement(Model model) {
		
		List<ProductResponse> products = productService.getAllProduct() ; 
		model.addAttribute("products", products); 
		
		return "product/productManagement";
	}

	@GetMapping("/upload-product")
	public String uploadProduct(Model model) {
		
		ProductCreationRequest product = new ProductCreationRequest(); 
		product.setName("Audi R8 2024"); 
		model.addAttribute("product", product);
		
		return "product/createProduct";
	}
	
	@PostMapping("/upload-product")
	public String uploadProduct(@ModelAttribute("product") ProductCreationRequest product) {
		
		productService.create(product);
		
		return "redirect: /BasicShop/products-management";
	}
	
	@GetMapping("/product-detail/{productId}")
	public String productDetail(@PathVariable int productId, Model model) {
		ProductResponse product = productService.getProductById(productId);
		model.addAttribute("product",product);
		return "product/productDetail";
	}
	
	@GetMapping("/product-delete/{productId}")
	public String delteProduct(@PathVariable int productId) {
		productService.delete(productId);
		return "redirect: /BasicShop/products-management";
	}
	
	@GetMapping("/product-update/{productId}")
	public String updateProduct(@PathVariable int productId , Model model) {
		ProductResponse product = productService.getProductById(productId); 
		model.addAttribute("product", product);
		return "product/updateProduct";
	}
	@PostMapping("/product-update")
	public String updateProduct(@ModelAttribute("product") ProductUpdateRequest product) {
		
		productService.update(product);
		return "redirect: /BasicShop/product-detail/" + product.getId();
	}
	
	@GetMapping("/product-photo-add/{productId}/{productName}")
	public String addProductPhoto(@PathVariable("productId") int id, @PathVariable("productName") String name, Model model) {
		
		List<String> photos = photoService.getAllPhotosByProductId(id);
		ProductPhotoRequest request = new ProductPhotoRequest();
		request.setId(id); 
		model.addAttribute("photos", photos); 
		model.addAttribute("name", name); 
		model.addAttribute("request", request); 
		return "product/editPhotoStorage";
	}
	
	
	@GetMapping("/search-products")
	public String searchProducts( @RequestParam("value") String searchValue, Model model) {
		
		List<ProductResponse> products = productService.getProductListByName(searchValue); 
		model.addAttribute("products", products);
		
		return "product/searchProducts";
	}
	
	@PostMapping("/product-photo-add")
	public String addProductPhoto(@ModelAttribute("photos")ProductPhotoRequest request) {
		productService.addProductPhotos(request);
		return "redirect: /BasicShop/product-detail/" + request.getId();

	}
	
	@GetMapping("/product-photo-delete")
	public String deleteProductPhoto(@RequestParam("productId") int productId,
			@RequestParam("photoName") String productName) {
			
			productService.deleteProductPhotos(productName);
		return "redirect: /BasicShop/product-detail/" + productId;
	}
	
}
