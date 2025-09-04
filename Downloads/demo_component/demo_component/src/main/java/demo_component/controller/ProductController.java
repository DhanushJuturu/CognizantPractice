package demo_component.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import demo_component.services.ProductService;

@RestController
public class ProductController {
	
	private ProductService productService;
	
//	public ProductController(ProductService productService) {
//		this.productService = productService;
//	}
	
	@Autowired
	public void setProductService(ProductService productService) {
		this.productService = productService;
	}
	
	
	@GetMapping("/productDetails/{id}/{pname}/{price}")
	public String getproductDetails(@PathVariable int id,@PathVariable String pname,@PathVariable double price) {
		
		return productService.fetchProductDetails(id, pname, price);
	}
	
	
	@GetMapping("/productVisible/{numUsers}")
	public String getProductVisible(@PathVariable int numUsers) {
		
		return productService.fetchProductVisibleDetails(numUsers);
	}
	
	@GetMapping("/productSold/{Scount}")
	public String getProductSold(@PathVariable int Scount) {
			
			return productService.fetchProductSold(Scount);
	}
}
