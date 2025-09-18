package com.lovankydev.basicshop.service.impl;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.lovankydev.basicshop.dto.request.ProductCreationRequest;
import com.lovankydev.basicshop.dto.request.ProductPhotoRequest;
import com.lovankydev.basicshop.dto.request.ProductUpdateRequest;
import com.lovankydev.basicshop.dto.response.ProductResponse;
import com.lovankydev.basicshop.entity.ProductPhoto;
import com.lovankydev.basicshop.repository.ProductRepository;
import com.lovankydev.basicshop.service.ProductPhotoService;
import com.lovankydev.basicshop.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService {

	@Autowired
	ProductRepository productRepository;

	@Autowired
	ProductPhotoService photoService;

	@Value("${product.image.location}")
	String imageLocation;

	@Override
	public void create(ProductCreationRequest request) {

		List<MultipartFile> multipartFiles = request.getUploadPhotos();

		insertProductInfo(request);
		int productId = getProductId(request.getName());

		if (!multipartFiles.isEmpty()) {
			multipartFiles.stream().forEach(multipartfile -> {
				saveProductPhotoIntoResource(multipartfile);
				ProductPhoto photo = ProductPhoto.builder().productId(productId)
						.link(multipartfile.getOriginalFilename()).build();
				photoService.create(photo);
			});
		}
	}

	private void insertProductInfo(ProductCreationRequest request) {
		productRepository.create(request);
	}

	private int getProductId(String name) {
		return productRepository.getProductId(name);
	}

	@Override
	public void delete(int id) {
		
		List<String> photos = photoService.getAllPhotosByProductId(id);
		
		photos.stream().forEach(photo -> {
			deleteProductPhotoInResource(photo);
		});
		photoService.delete(id);
		productRepository.delete(id);
		
	}

	@Override
	public void update(ProductUpdateRequest request) {
		productRepository.update(request);

	}

	@Override
	public ProductResponse getProductById(int id) {
		ProductResponse product = processingProduct(productRepository.getProductById(id));
		return product;
	}

	@Override
	public ProductResponse getProductByName(String name) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ProductResponse> getProductListByName(String name) {

		List<ProductResponse> products = productRepository.getProductListByName("%" + name + "%");
		products.stream().forEach(product -> {
			processingProduct(product);
		});
		return products;
	}

	@Override
	public List<ProductResponse> getAllProduct() {

		List<ProductResponse> products = productRepository.getAllProduct();
		products.stream().forEach(product -> {
			processingProduct(product);
		});
		return products;
	}

	private ProductResponse processingProduct(ProductResponse product) {
		product.setPhotos(photoService.getAllPhotosByProductId(product.getId()));
		product.setAvatar(product.getPhotos().get(0));
		return product;
	}
	
	
	public void addProductPhotos(ProductPhotoRequest request) {
		
		request.getPhotos().stream().forEach(file -> {
			saveProductPhotoIntoResource(file);
			ProductPhoto photo = ProductPhoto.builder()
					.productId(request.getId())
					.link(file.getOriginalFilename())
					.build();
			photoService.create(photo);
		});
		
	}

//	Saving and processing the product's photos 
	private void saveProductPhotoIntoResource(MultipartFile multipartfile) {

		File newFile = new File(imageLocation + multipartfile.getOriginalFilename());
		try {
			FileOutputStream fileOutputStream = new FileOutputStream(newFile);
			fileOutputStream.write(multipartfile.getBytes());
			fileOutputStream.close();
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
//	delete the photo in folder
	private void deleteProductPhotoInResource(String photoName) {
		File file = new File(imageLocation + photoName);
		file.delete();
	}

	@Override
	public void deleteProductPhotos(String photoName) {
		deleteProductPhotoInResource(photoName);
		photoService.delete(photoName);
		
	}
}
