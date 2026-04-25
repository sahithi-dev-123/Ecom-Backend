package com.ecom.SpringEcom.service;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.ecom.SpringEcom.model.Product;
import com.ecom.SpringEcom.repo.ProductRepo;

@Service
public class ProductService {
	
	@Autowired
	private ProductRepo productRepo;

	public List<Product> getAllProducts() {
		// TODO Auto-generated method stub
		return productRepo.findAll();
	}

	public Product getProductById(int id) {
		// TODO Auto-generated method stub
		return productRepo.findById(id).orElse(new Product());
	}

	public Product addProduct(Product pro, MultipartFile image) throws IOException {
		// TODO Auto-generated method stub
		pro.setImageName(image.getOriginalFilename());
		pro.setImageType(image.getContentType());
		pro.setImageData(image.getBytes());
		return productRepo.save(pro);
	}

	public Product updateProduct(Product pro, MultipartFile image) throws IOException {
		// TODO Auto-generated method stub
		pro.setImageName(image.getOriginalFilename());
		pro.setImageType(image.getContentType());
		pro.setImageData(image.getBytes());
		return productRepo.save(pro);
	}

	public void deleteProduct(int id) {
		// TODO Auto-generated method stub
		productRepo.deleteById(id);
	}

	public List<Product> searchProducts(String keyword) {
		// TODO Auto-generated method stub
		return productRepo.searchProducts(keyword);
	}

}
