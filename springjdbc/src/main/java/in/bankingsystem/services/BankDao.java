package in.bankingsystem.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import in.bankingsystem.classes.Accounts;
import in.bankingsystem.classes.User;

@Component("bankDao")
public class BankDao implements BankDaoInterface {

	@Autowired
	private JdbcTemplate template;

	public JdbcTemplate getTemplate() {
		return template;
	}

	public void setTemplate(JdbcTemplate template) {
		this.template = template;
	}

	@Override
	public User selectForLogin(String username, String password) {
		java.util.List<User> users = null;
		try {
			String sql = "SELECT u.*, a.* FROM users u " + "LEFT JOIN address a ON u.account_no = a.account_no "
					+ "WHERE u.username = ? AND u.password = ?";
			users = this.template.query(sql, new UserRowMapper(), username, password);
		} catch (Exception e) {
			System.out.println("Error during login query: " + e.getMessage());
		}

		if (users == null || users.isEmpty()) {
			return null;
		}
		return users.get(0);
	}

	@Override
	public boolean checkUserName(String username) {
		String query = "SELECT COUNT(*) FROM users WHERE username = ?";
		Integer count = 0;
		try {
			count = this.template.queryForObject(query, Integer.class, username);
		} catch (Exception e) {
			System.out.println("Error checking username: " + e.getMessage());
		}
		return count != null && count > 0;
	}

	@Override
	@Transactional
	public void insertUser(User user) {
		try {
			String insertUserSql = "INSERT INTO users(username, password, account_no, security_pin, first_name, last_name, email, phone_number, date_of_birth, age, account_type) VALUES(?,?,?,?,?,?,?,?,?,?,?)";
			this.template.update(insertUserSql, user.getUsername(), user.getPassword(), user.getAccountNo(),
					user.getSecurityPin(), user.getFirstName(), user.getLastName(), user.getEmail(), user.getPhone(),
					user.getDateOfBirth(), user.getAge(), user.getAccountType());
			String insertAddressSql = "INSERT INTO address(account_no, street, village, district, state, pin_code) VALUES(?,?,?,?,?,?)";
			this.template.update(insertAddressSql, user.getAccountNo(), user.getAddress().getStreet(),
					user.getAddress().getVillage(), user.getAddress().getDistrict(), user.getAddress().getState(),
					user.getAddress().getPincode());
		} catch (Exception e) {
			System.out.println("Error creating user: " + e.getMessage());
			throw new RuntimeException("Failed to create user account.", e);
		}
	}

	@Override
	public double getBalance(long accountNo) {
		try {
			String sql = "SELECT balance FROM accounts WHERE account_no = ?";
			return this.template.queryForObject(sql, Double.class, accountNo);
		} catch (EmptyResultDataAccessException e) {
			return 0.0;
		}
	}

	@Override
	@Transactional
	public boolean deposit(long accountNo, double amount, String description) {
		String update = "UPDATE accounts SET balance = balance + ? WHERE account_no = ?";
		int rows = this.template.update(update, amount, accountNo);
		return rows > 0;
	}

	@Override
	@Transactional
	public boolean withdraw(long accountNo, double amount, String description) {
		String updateQuery = "UPDATE accounts SET balance = balance - ? WHERE account_no = ? AND balance >= ?";
		int rowsUpdated = template.update(updateQuery, amount, accountNo, amount);
		return rowsUpdated > 0;
	}

	@Override
	@Transactional
	public boolean transfer(long senderAccNo, long recipientAccNo, double amount, String description) {
		try {
			if (!withdraw(senderAccNo, amount, "Transfer to " + recipientAccNo)) {
				System.out.println("❌ Error: Insufficient funds or sender account not found.");
				return false;
			}

			if (!deposit(recipientAccNo, amount, "Transfer from " + senderAccNo)) {
				System.out.println("❌ Error: Recipient account does not exist.");
				throw new RuntimeException("Recipient account not found, rolling back transfer.");
			}
			return true;
		} catch (Exception e) {
			throw new RuntimeException("Transfer failed unexpectedly, rolling back.", e);
		}
	}

	@Override
	public boolean changePassword(String username, String newPassword) {
		try {
			String sql = "UPDATE users SET password = ? WHERE username = ?";
			int rows = this.template.update(sql, newPassword, username);
			return rows > 0;
		} catch (Exception e) {
			System.out.println("Error changing password: " + e.getMessage());
			return false;
		}
	}

	@Override
	public void insertAccount(Accounts accounts, User user) {
		try {
			String sql = "INSERT INTO accounts(account_no, balance) VALUES(?,?)";
			this.template.update(sql, user.getAccountNo(), accounts.getBalance());
		} catch (Exception e) {
			System.out.println("Error inserting account details: " + e.getMessage());
		}
	}
}