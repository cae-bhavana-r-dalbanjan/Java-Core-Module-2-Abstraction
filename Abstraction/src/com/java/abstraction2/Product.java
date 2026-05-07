package com.java.abstraction2;

public class Product {
	
	private double price;

	public Product(double price) {
		super();
		this.price = price;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = this.price + price;
	}
	

}
