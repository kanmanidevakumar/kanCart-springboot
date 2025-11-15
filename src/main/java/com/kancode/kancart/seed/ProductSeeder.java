package com.kancode.kancart.seed;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.kancode.kancart.entity.Product;
import com.kancode.kancart.entity.ProductImage;
import com.kancode.kancart.repository.ProductRepository;


@Component
public class ProductSeeder implements CommandLineRunner{
    
	@Autowired
	private ProductRepository productRepository;
	@Override
	public void run(String... args) throws Exception{
		if(productRepository.count()==0) {
			List<Product> demoProducts = List.of(
					
			new Product(null,"Apple iPhone 15",799.0,"SmaertPhone witha16 chip","Phones",4.8,"Amazon",5, List.of("/products/1.jpeg")),
			new Product(null, "Samsung Galaxy S23", 749.0, "Flagship smartphone with Snapdragon 8 Gen 2", "Phones",4.7, "Flipkart", 8, List.of("/products/1.jpg")),
			new Product(null, "HP Pavilion Laptop", 659.0, "15.6-inch laptop with Intel i5 12th Gen processor","Laptop", 4.6, "Croma", 6, List.of("/products/3.jpg")),
			new Product(null, "Sony WH-1000XM5", 399.0, "Noise-cancelling wireless headphones","Head Phones", 4.9, "Amazon", 10,List.of("/products/4.jpeg")),
			new Product(null, "Apple Watch Series 9", 429.0, "Smartwatch with health tracking and GPS","Smart Watch", 4.8, "Apple Store", 7, List.of("/products/5.jpg")),
			new Product(null, "Dell Ultrasharp Monitor 27\"", 349.0, "27-inch QHD IPS display for professionals","Laptop", 4.7, "Reliance Digital", 9, List.of("/products/6.jpeg")),
			new Product(null, "Nike Air Zoom Pegasus 40", 129.0, "Running shoes with lightweight cushioning","Phone", 4.5, "Nike Store", 15,List.of("/products/7.jpeg")),
			new Product(null, "Boat Airdopes 141", 29.0, "True wireless earbuds with long battery life","Airpods", 4.3, "Flipkart", 25,List.of("/products/8.jpeg")),
			new Product(null, "Canon EOS 90D", 1199.0, "DSLR camera with 32.5 MP sensor and 4K video","Phones", 4.8, "Amazon", 4,List.of("/products/9.jpeg")),
			new Product(null, "Logitech MX Master 3S", 99.0, "Wireless mouse with ergonomic design", "Mouse",4.7, "Amazon", 12,List.of("/products/10.jpeg"))

		    );
		
		
		productRepository.saveAll(demoProducts);
		System.out.println("Seeded Demo Products!");
		
		
		
		
		}
		else {
			System.out.println("Products Already Exists! Skipping Seed");
		}
		
		
	}
}
