package com.dev.service;

import java.util.List;

import com.dev.model.Product;

public interface SpringbootTaskService {
	 List<Product> alldetails() ;
	
	String insert(Product product);
	
	List<Product> update(int productId,String productName,long productprice);
	
	String delete(int productId);

}
