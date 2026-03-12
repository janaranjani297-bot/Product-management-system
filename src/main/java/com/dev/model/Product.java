package com.dev.model;

public class Product {

	private int productID;
	
	private String productName;

	private long productprice;
	
	

	public Product(int productID, String productName, long productprice) {
		this.productID = productID;
		this.productName = productName;
		this.productprice = productprice;
	}

	public int getProductID() {
		return productID;
	}

	public void setProductID(int productID) {
		this.productID = productID;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public long getProductprice() {
		return productprice;
	}

	public void setProductprice(long productprice) {
		this.productprice = productprice;
	}

	
	

	
	

	
	
	
	
	
	
	
}
