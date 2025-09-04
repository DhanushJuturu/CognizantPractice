package demo_component.dao;

import org.springframework.stereotype.Repository;

@Repository
public class ProductRepository {
	
	public String getproductName(int id, String pname, double price) {
		
		return "Product id : "+id+"<br> product name : "+pname+"<br> price : "+price;
	}
	
	public String getProductVisible(int numUsers) {
		
		return "Number od users : "+numUsers;
	}
	
	public String getProductSold(int Scount) {
			
			return "Count of sales : "+Scount;
	}
}
