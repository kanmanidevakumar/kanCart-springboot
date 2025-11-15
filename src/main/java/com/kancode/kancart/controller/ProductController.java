package com.kancode.kancart.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.kancode.kancart.entity.Product;
import com.kancode.kancart.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    @Autowired
	private ProductService productService;
    //FOR PAGINATION
	@GetMapping
    public Map<String,Object> getAllProducts(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue= "5")int size){
		
		return productService.getAllProducts(page,size);
	}
	
	
	@GetMapping("/{id}")
	public Product getProductById(@PathVariable Long id) {
		return productService.getProductById(id);
		
	}
	@GetMapping("/search")
	public List<Product> searchProduct(@RequestParam(required = false) String category, @RequestParam(required = false) Double minPrice,@RequestParam(required = false) Double maxPrice,@RequestParam(required = false) String Keyword,@RequestParam(required = false) Double ratings ){
		return productService.searchProducts(category, minPrice, maxPrice, Keyword,ratings);
	}
	
}
