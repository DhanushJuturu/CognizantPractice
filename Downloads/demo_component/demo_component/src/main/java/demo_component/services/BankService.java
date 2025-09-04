package demo_component.services;

import org.springframework.stereotype.Service;
import demo_component.dao.*;
 
@Service
public class BankService {
	
	 BankRepository bankRepository;
	
	public BankService(BankRepository bankRepository) {
		this.bankRepository = bankRepository;
	}
	public void transferMoney(int fromAccount, int toAccount, double amount) {
		
		bankRepository.debitAccount(fromAccount, amount);
		
		if(amount >5000) {
			throw new RuntimeException("Transfer amount is too high!, Transaction rolled back.");
		}
		bankRepository.creditAccount(toAccount, amount);
	}
 
}
