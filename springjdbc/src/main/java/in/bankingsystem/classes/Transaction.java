package in.bankingsystem.classes;

import java.time.LocalDateTime;

public class Transaction {
	private String transactionId;
	private long accountNo;
	private String type; // Deposit, Withdrawal, Transfer
	private double amount;
	private LocalDateTime timestamp;
	private String description;
	private double balanceAfter;
	private Long relatedAccount; // For transfers

	public Transaction() {
		this.timestamp = LocalDateTime.now();
	}

	public Transaction(String transactionId, long accountNo, String type, double amount, String description,
			double balanceAfter, Long relatedAccount) {
		this();
		this.transactionId = transactionId;
		this.accountNo = accountNo;
		this.type = type;
		this.amount = amount;
		this.description = description;
		this.balanceAfter = balanceAfter;
		this.relatedAccount = relatedAccount;
	}

	// Getters and Setters
	public String getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}

	public long getAccountNo() {
		return accountNo;
	}

	public void setAccountNo(long accountNo) {
		this.accountNo = accountNo;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public double getBalanceAfter() {
		return balanceAfter;
	}

	public void setBalanceAfter(double balanceAfter) {
		this.balanceAfter = balanceAfter;
	}

	public Long getRelatedAccount() {
		return relatedAccount;
	}

	public void setRelatedAccount(Long relatedAccount) {
		this.relatedAccount = relatedAccount;
	}

	@Override
	public String toString() {
		String formatted = String.format("%s | %s | %s | ₹%.2f | Balance: ₹%.2f", timestamp.toString(), transactionId,
				type, amount, balanceAfter);

		if (description != null && !description.isEmpty()) {
			formatted += " | " + description;
		}

		if (relatedAccount != null) {
			formatted += " | To/From: " + relatedAccount;
		}

		return formatted;
	}

}
