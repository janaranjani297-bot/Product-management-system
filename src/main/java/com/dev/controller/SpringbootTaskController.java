package com.dev.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dev.model.Product;

import com.dev.service.SpringbootTaskService;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;




@RestController
public class SpringbootTaskController {
	
	@Autowired
	private SpringbootTaskService springbootTaskService;
	
	@GetMapping("/path")
	private List<Product> alldetails() {
		return springbootTaskService.alldetails();
		

	}
	
	@PostMapping("/insert")
	private String insert() {
		Product product=new Product(7,"Mobile",10000);
	
		return springbootTaskService.insert(product);
		
	}
	@PutMapping("/update")
	private List<Product> update() {
		int productID=4;
		String productName="Laptop";
		return springbootTaskService.update(productID, productName, productID);

	}
	@DeleteMapping("/delete")
	private String delete() {
		int productID=1;
		return springbootTaskService.delete(productID);

	}
		}


	
	
	


