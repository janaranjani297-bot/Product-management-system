package com.dev.dao;
import java.util.LinkedList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import com.dev.model.Product;

@Repository
public  class SpringbootTaskDaoImplement implements SpringbootTaskDao {
	
	static List<Product> p=new LinkedList<>();
	static {
		p.add(new Product(1, "Desktop",30000));
		p.add(new Product(2, "Computer",40000));
      	p.add(new Product(3,"Furniture",80000));
	    p.add(new Product(4, "Kitchen items",70000));
	    p.add(new Product(5, "Home appliances",200000));
	    p.add(new Product(6, "Wood",100000));
	
	}
	
	@Override
	
	public List<Product> alldetails() {
		
		return p;
	}
	@Override
	public String insert(Product product) {
		boolean b = p.add(product);
		return b?"inserted":"failed to insert";
	}
	@Override
	public List<Product> update(int productID, String productName, long productprice) {
		Product product = p.get(productID);
		product.setProductName(productName);
		p.set(productID, product);
		return p;
	}
	@Override
	public String delete(int productID) {
		p.remove(productID);
		return "deleted";
	}


}
