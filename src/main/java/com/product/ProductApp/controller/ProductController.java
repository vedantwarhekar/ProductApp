package com.product.ProductApp.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.product.ProductApp.model.Product;
import com.product.ProductApp.services.ProductService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

@RestController
@CrossOrigin(origins="http://localhost:6060")
@RequestMapping("/api")
public class ProductController {
	
	@Autowired
	private ProductService produtService;

	@RequestMapping("/")
	public String welcome() {
		return "Welcome to our E-commorce website";
	}
	
	@GetMapping("/products")
	public ResponseEntity<List<Product>> getListOfAllProduct(){
		return new ResponseEntity<>(produtService.getAllProducts(),HttpStatus.FOUND);
	}
	
	@GetMapping("/product/{id}")
	public ResponseEntity<Product> getProductById(@PathVariable int id) {
		 Product product = produtService.getProductById(id);
		 if(product != null)
			 return new ResponseEntity<>(product,HttpStatus.OK);
		 else
			 return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}
	
	@PostMapping("/product")
	public ResponseEntity<?> addProduct(@RequestPart("product") String productStrring,
			@RequestPart MultipartFile imageFile){
		try {
			ObjectMapper mapper = new ObjectMapper();
			Product product = mapper.readValue(productStrring, Product.class);
			Product product1 = produtService.addProduct(product,imageFile);
			return new ResponseEntity<>(product1,HttpStatus.CREATED);
		}catch(Exception e) {
			return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
		} 
	
	}
	
}
