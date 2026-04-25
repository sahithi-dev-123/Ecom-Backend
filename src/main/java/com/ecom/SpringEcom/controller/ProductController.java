package com.ecom.SpringEcom.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.ecom.SpringEcom.model.Product;
import com.ecom.SpringEcom.service.ProductService;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class ProductController {
	
	@Autowired
	private ProductService productService;
	
	@GetMapping("products")
	public ResponseEntity<List<Product>> getProducts() {
		return new ResponseEntity<> (productService.getAllProducts(), HttpStatus.ACCEPTED);
	}
	
	@GetMapping("product/{id}")
	public ResponseEntity<Product> getProductByID(@PathVariable int id) {
		Product product = productService.getProductById(id);
		
		if(product!=null && product.getId()>0) 
			return new ResponseEntity<> (product, HttpStatus.OK);
		else 
			return new ResponseEntity<> (HttpStatus.NOT_FOUND);
	}
	
	@PostMapping(value = "product", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<?> addProduct(@RequestPart("product") Product product, @RequestPart("imageFile") MultipartFile imageFile) {
		Product saveProduct;
		try {
			saveProduct = productService.addProduct(product,imageFile);
			return new ResponseEntity<> (saveProduct, HttpStatus.CREATED);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new ResponseEntity<> (e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@GetMapping("product/{productId}/image")
	public ResponseEntity<byte[]> getImageByProductId(@PathVariable int productId) {
		Product product = productService.getProductById(productId);
		
		if(product!=null && product.getId()>0) 
			return new ResponseEntity(product.getImageData(), HttpStatus.OK);
		else 
			return new ResponseEntity<> (HttpStatus.NOT_FOUND);
	}
	
	@PutMapping("product/{id}")
	public ResponseEntity<String> updateProduct(@PathVariable int id, @RequestPart("product") Product product, @RequestPart("imageFile") MultipartFile imageFile) {
		
		Product updatedProduct = null;
		
		try {
			updatedProduct = productService.updateProduct(product, imageFile);
			return new ResponseEntity<> ("Updated", HttpStatus.OK);
		}
		catch(IOException e) {
			return new ResponseEntity<> (e.getMessage(), HttpStatus.BAD_REQUEST);
		}
	}
	
	@DeleteMapping("product/{id}")
	public ResponseEntity<String> deleteProduct(@PathVariable int id) {
		
		Product product = productService.getProductById(id);
		if(product != null) {
			productService.deleteProduct(id);
			return new ResponseEntity<> ("Deleted", HttpStatus.OK);
		}
		else {
			return new ResponseEntity<> (HttpStatus.NOT_FOUND);
		}
	}
	
	@GetMapping("products/search")
	public ResponseEntity<List<Product>> searchProducts(@RequestParam String keyword) {
		List<Product> products = productService.searchProducts(keyword);
		System.out.println("Searching with "+keyword);
		return new ResponseEntity<> (products, HttpStatus.OK);
	}
	
}
