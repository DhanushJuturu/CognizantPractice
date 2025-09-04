package demo_component.model;

import org.springframework.stereotype.Component;

@Component
public class Balance {
	
	int createBalance = 1000;
	String AccountHolder = "Ram";
	
	public String checkBalance() {
		
		return "Account holder : "+AccountHolder+"\nAccount Balance : "+createBalance;
	}
}
