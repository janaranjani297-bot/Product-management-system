package com.dev.dao;

import java.util.List;

import com.dev.model.Product;

public interface SpringbootTaskDao {
	
	List<Product> alldetails();
	
	String insert(Product product);

	List<Product> update(int productID,String productName,long productprice);
	
	String delete(int productID);
}
