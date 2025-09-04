package demo_component.dao;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class BankRepository {
	private JdbcTemplate jdbcTemplate;
 
	public BankRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	
	public void debitAccount(int accountId, double amount) {
		jdbcTemplate.update("update account set balance = balance - ? where id = ?",amount,accountId);
	}
	
	public void creditAccount(int accountId, double amount) {
		jdbcTemplate.update("update account set balance = balance + ? where id = ?",amount,accountId);
	}
}