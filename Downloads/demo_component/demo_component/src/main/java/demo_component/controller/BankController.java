package demo_component.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import demo_component.services.BankService;

@RestController
@RequestMapping("/bank")
public class BankController {
	
	BankService bankService;

	public BankController(BankService bankService) {
		this.bankService = bankService;
	}
	
	@GetMapping("/transfer")
	public String transferMoney(@RequestParam int from,@RequestParam int to, @RequestParam double amount) {
		
		try {
			
			bankService.transferMoney(from, to, amount);
			return "Transfer Successful";
			
		}catch(Exception e) {
			
			return "Transfer Failed : "+e.getMessage();
		}
		
		
	}
	
}
