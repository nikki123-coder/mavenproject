package com.example;

public class Product {
	
	@Override
	public String toString() {
		return "Product [name=" + name + ", type=" + type + ", place=" + place + ", warrenty=" + warrenty + "]";
	}

	private String name;
	private String type;
	private String place;
	private int warrenty;

	public Product(String name, String type, String place, int warrenty) {
		super();
		this.name = name;
		this.type = type;
		this.place = place;
		this.warrenty = warrenty;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getplace() {
		return place;
	}

	public void setplace(String place) {
		this.place = place;
	}

	public int getWarrenty() {
		return warrenty;
	}

	public void setWarrenty(int warrenty) {
		this.warrenty = warrenty;
	}

	public Product() {
		// TODO Auto-generated constructor stub
	}


}
