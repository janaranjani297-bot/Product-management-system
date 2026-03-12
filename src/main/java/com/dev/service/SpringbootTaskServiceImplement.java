package com.dev.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.dev.dao.SpringbootTaskDao;
import com.dev.model.Product;

@Service
public  class SpringbootTaskServiceImplement implements SpringbootTaskService{

	@Autowired
	private SpringbootTaskDao springbootTaskDao;

	@Override
	public List<Product> alldetails() {
		return springbootTaskDao.alldetails();
	}

	@Override
	public String insert(Product product) {
		return springbootTaskDao.insert(product);
	}

	@Override
	public List<Product> update(int productId, String productName, long productprice) {
		
		return springbootTaskDao.update(productId, productName, productprice);
	}

	@Override
	public String delete(int productId) {
		
		return springbootTaskDao.delete(productId);
	}
	
	}
