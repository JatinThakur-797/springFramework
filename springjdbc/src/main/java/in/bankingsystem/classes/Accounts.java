package in.bankingsystem.classes;

import java.util.Scanner;

import in.bankingsystem.services.BankDaoInterface;

public class Accounts {
	private double balance;

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	void changePassword(User user, BankDaoInterface dao, Scanner sc) {
		System.out.print("Enter current password: ");
		String currentPassword = sc.nextLine();

		if (currentPassword.equals(user.getPassword())) {
			System.out.print("Enter new password: ");
			String newPassword = sc.nextLine();

			System.out.print("Confirm new password: ");
			String confirmPassword = sc.nextLine();

			if (newPassword.equals(confirmPassword)) {

				boolean success = dao.changePassword(user.getUsername(), newPassword);
				if (success) {
					user.setPassword(newPassword);
					System.out.println("✅ Password changed successfully.");
				} else {
					System.out.println("❌ Password change failed. Please try again.");
				}
			} else {
				System.out.println(
						"❌ Password is not strong enough. It must be at least 8 characters long and include uppercase, lowercase, numbers, and special characters.");
			}
		} else {
			System.out.println("❌ Passwords do not match.");
		}

	}

	void transferMoney(User user, BankDaoInterface dao, Scanner sc) {
		System.out.print("Enter recipient's account number: ");
		long recipientAccNo = Long.parseLong(sc.nextLine());

		System.out.print("Enter amount to transfer: ₹");
		double amount = Double.parseDouble(sc.nextLine());

		System.out.print("Enter Security PIN: ");
		int pin = Integer.parseInt(sc.nextLine());

		if (pin == user.getSecurityPin()) {
			double currentBalance = dao.getBalance(user.getAccountNo());

			if (amount > 0 && amount <= currentBalance) {
				boolean success = dao.transfer(user.getAccountNo(), recipientAccNo, amount, "Fund Transfer");
				if (success) {
					System.out.println("✅ Transfer successful. New balance: ₹" + dao.getBalance(user.getAccountNo()));
				} else {
					System.out.println("❌ Transfer failed. Recipient account may not exist.");
				}
			} else if (amount > currentBalance) {
				System.out.println("❌ Insufficient funds. Your balance is ₹" + currentBalance);
			} else {
				System.out.println("❌ Invalid amount. Please enter a positive value.");
			}
		} else {
			System.out.println("❌ Invalid Security PIN.");
		}

	}

	void withdrawMoney(User user, BankDaoInterface dao, Scanner sc) {
		System.out.print("Enter amount to withdraw: ₹");
		double amount = Double.parseDouble(sc.nextLine());

		System.out.print("Enter Security PIN: ");
		int pin = Integer.parseInt(sc.nextLine());

		if (pin == user.getSecurityPin()) {
			double currentBalance = dao.getBalance(user.getAccountNo());

			if (amount > 0 && amount <= currentBalance) {
				boolean success = dao.withdraw(user.getAccountNo(), amount, "Cash Withdrawal");
				if (success) {
					System.out.println("✅ Withdrawal successful. New balance: ₹" + dao.getBalance(user.getAccountNo()));
				} else {
					System.out.println("❌ Withdrawal failed. Please try again.");
				}
			} else if (amount > currentBalance) {
				System.out.println("❌ Insufficient funds. Your balance is ₹" + currentBalance);
			} else {
				System.out.println("❌ Invalid amount. Please enter a positive value.");
			}
		} else {
			System.out.println("❌ Invalid Security PIN.");
		}
	}

	void depositMoney(User user, BankDaoInterface dao, Scanner sc) {
		System.out.print("Enter amount to deposit: ₹");
		double amount = Double.parseDouble(sc.nextLine());

		System.out.print("Enter Security PIN: ");
		int pin = Integer.parseInt(sc.nextLine());

		if (pin == user.getSecurityPin()) {
			if (amount > 0) {
				boolean success = dao.deposit(user.getAccountNo(), amount, "Cash Deposit");
				if (success) {
					System.out.println("✅ Deposit successful. New balance: ₹" + dao.getBalance(user.getAccountNo()));
				} else {
					System.out.println("❌ Deposit failed. Please try again.");
				}
			} else {
				System.out.println("❌ Invalid amount. Please enter a positive value.");
			}
		} else {
			System.out.println("❌ Invalid Security PIN.");
		}
	}

	void checkBalance(User user, BankDaoInterface dao, Scanner sc) {
		System.out.print("Enter Security PIN: ");
		int pin = Integer.parseInt(sc.nextLine());

		if (pin == user.getSecurityPin()) {
			double balance = dao.getBalance(user.getAccountNo());
			System.out.println("Your current balance: ₹" + balance);
		} else {
			System.out.println("❌ Invalid Security PIN.");
		}
	}

}
