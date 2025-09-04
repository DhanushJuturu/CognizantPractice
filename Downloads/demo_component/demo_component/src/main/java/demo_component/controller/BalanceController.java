package demo_component.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import demo_component.model.Balance;

@RestController
public class BalanceController {
	
	@Autowired
	public Balance balance;
	
	@GetMapping("/getbalance")
	public String home() {
		
		return	balance.checkBalance();
		
	}

}
