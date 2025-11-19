package com.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ProductService {

//	List<Product> products = new ArrayList<>();

	List<Product> products = Arrays.asList();
	ProductDB db = new ProductDB();
	
	public void addProduct(Product P) {
//		products.add(P);
		
		db.save(P);
		
	}

	public List<Product> getAllProducts() {
		return db.getAll();	
	}

	public Product getProductByName(String name) {
		
		for(Product p : products) {
			if(p.getName().equals(name)) {
				return p;
			}
		}
		return null;
	
		
	}
	
	public List<Product> getProductByPlace(String place) {
		List<Product> pp = new ArrayList<>();
		for(Product p : products) {
			if(p.getplace().equals(place)) {
				pp.add(p);
			}
		}
		return pp;
	}


	public List<Product> getParticularProduct(String str) {
		
		List<Product> prods = new ArrayList<>();
		
		for(Product p : products) {
			if(p.getName().contains(str) || p.getplace().contains(str) || p.getType().contains(str)) {
				prods.add(p);
			}
		}
		
		return prods;
		
	}

	public List<Product> getparticularProductwithText(String str) {
		
		String string = str.toLowerCase();
		
		List<Product> prodcs = new ArrayList<>();
		for(Product p: products) {
			if(p.getName().toLowerCase().contains(string) || p.getplace().toLowerCase().contains(string) || p.getType().toLowerCase().contains(string)) {
				prodcs.add(p);
			}
		}
		return prodcs;
	}

	public List<Product> getProductOutOfWarrenty(int n) {
		
		List<Product> pro = new ArrayList<>();
		for(Product prods: products) {
			if(prods.getWarrenty() < n) {
				pro.add(prods);
				
			}
		}
		return pro;
	}
	
	
	
	

}
