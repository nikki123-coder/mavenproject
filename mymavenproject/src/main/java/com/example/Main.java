package com.example;

import java.util.List;

public class Main {
	public static void main(String [] args) {
		
		ProductService productservice = new ProductService();
		
//		productservice.addProduct(new Product("HP", "Laptop", "Desk", 2030));
//		productservice.addProduct(new Product("Samsung", "Monitor", "Office", 2025));
//		productservice.addProduct(new Product("Apple", "Phone", "Drawer", 2024));
//		productservice.addProduct(new Product("Dell", "Laptop", "Backpack", 2026));
//		productservice.addProduct(new Product("Canon", "Printer", "Shelf", 2027));
//		productservice.addProduct(new Product("Logitech", "Mouse", "Desk", 2023));
//		productservice.addProduct(new Product("Lenovo", "Tablet", "Bag", 2028));
//		productservice.addProduct(new Product("Sony", "Camera", "Cupboard", 2029));
//		productservice.addProduct(new Product("Asus", "Router", "Rack", 2025));
//        productservice.addProduct(new Product("SmartEdge Charger", "SMARTEDGE Power", "smartedge Drawer", 2023));
//        productservice.addProduct(new Product("smartedge Tablet", "SmartEdge Mobile", "SMARTEDGE Bag", 2027));
//        productservice.addProduct(new Product("SMARTEDGE Phone", "smartedge Communication", "SmartEdge Cabinet", 2024));
//		productservice.addProduct(new Product("Microsoft", "Keyboard", "Desk", 2026));
//		productservice.addProduct(new Product("Acer", "Monitor", "Table", 2024));
//		productservice.addProduct(new Product("JBL", "Speaker", "Shelf", 2027));
//		productservice.addProduct(new Product("OnePlus", "Phone", "Drawer", 2026));
//		productservice.addProduct(new Product("Epson", "Scanner", "Cabinet", 2028));
//		productservice.addProduct(new Product("Google", "Chromebook", "Desk", 2029));
//		productservice.addProduct(new Product("Nikon", "Camera", "Cupboard", 2025));
//		productservice.addProduct(new Product("TP-Link", "Modem", "Rack", 2023));
//		productservice.addProduct(new Product("Bose", "Headphones", "Drawer", 2026));
//		productservice.addProduct(new Product("Xiaomi", "Tablet", "Bag", 2027));
//		productservice.addProduct(new Product("Realme", "Phone", "Desk", 2024));
//        productservice.addProduct(new Product("SmartEdge Laptop", "SmartEdge Electronics", "SmartEdge Desk", 2030));
//        productservice.addProduct(new Product("smartedge Monitor", "smartedge Display", "smartedge Shelf", 2026));
//        productservice.addProduct(new Product("SMARTEDGE Printer", "SMARTEDGE Peripheral", "SMARTEDGE Cabinet", 2025));
//		System.out.println(productservice.products);
		List<Product> products = productservice.getAllProducts();
		for(Product p : products) {
			System.out.println(p);	
		}
//
//		System.out.println("==============================================");
//		System.out.println("A particular product by name");
//		
//		Product product1 = productservice.getProductByName("Realme");
//		System.out.println(product1);
//		
//		System.out.println("==============================================");
//		System.out.println("A particular product by place");
//		
//		List<Product> prdct = productservice.getProductByPlace("Drawer");
//		for(Product p: prdct) {
//			System.out.println(p);	
//		}
//
//		
//		System.out.println("================================================");
//		System.out.println("Retrieving a particular product based on a word");
//		
//		List<Product> product2 = productservice.getParticularProduct("Phone");
//		for(Product p: product2) {
//			System.out.println(p);
//		}
//		
//		System.out.println("================================================");
//		System.out.println("Retrieving a particular product based on a text");
//		
//		List<Product> product3 = productservice.getparticularProductwithText("smartedge");
//		for(Product pt: product3) {
//			System.out.println(pt);
//		}
//		
//		System.out.println("================================================");
//		System.out.println("Identifying a Product Which are out of warrenty");
//		
//		List<Product> product4 = productservice.getProductOutOfWarrenty(2025);
//		for(Product ppt : product4) {
//			System.out.println(ppt);
//		}
//
		
		
	}

	
}
