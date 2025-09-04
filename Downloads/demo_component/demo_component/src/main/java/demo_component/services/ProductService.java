package demo_component.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import demo_component.dao.ProductRepository;

@Service
public class ProductService {
	
	private ProductRepository productRepository;
	
	@Autowired
	public void setProductRepository(ProductRepository productRepository) {
		this.productRepository = productRepository;
	}
	
	public String fetchProductDetails(int id, String pname, double price) {
		return productRepository.getproductName(id, pname, price);
	}
	
	public String fetchProductVisibleDetails(int numUsers) {
		return productRepository.getProductVisible(numUsers);
	}
	
	public String fetchProductSold(int Scount) {
		return productRepository.getProductSold(Scount);
	}
}
