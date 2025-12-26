package com.product.ProductApp.services;

import org.springframework.stereotype.Service;
import com.product.ProductApp.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import com.product.ProductApp.model.Product;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
@Service
public class ProductService {

	@Autowired
	private ProductRepository produtRepo;	
	
	public List<Product> getAllProducts(){
		return produtRepo.findAll();
	}
	
	public Product getProductById(int id)
	{
		return produtRepo.findById(id).orElse(null);
	}
	
	public Product addProduct(Product product,MultipartFile imageFile) throws IOException {
		product.setImageName(imageFile.getOriginalFilename());
		product.setImageType(imageFile.getContentType());
		product.setImageData(imageFile.getBytes());
		return produtRepo.save(product);
	}
}
