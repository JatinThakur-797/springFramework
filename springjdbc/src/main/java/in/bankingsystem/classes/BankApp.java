package in.bankingsystem.classes;

import java.util.Scanner;

import in.bankingsystem.services.BankDaoInterface;

public class BankApp {
	private String bankName = "State Bank of India";
	private String bankBranch = "Dhar";
	private static String branchCode = "9810010";
	private String ifscCode = "SBIN0009810";

	public String getBankName() {
		return bankName;
	}

	public String getBankBranch() {
		return bankBranch;
	}

	public static String getBranchCode() {
		return branchCode;
	}

	public String getIfscCode() {
		return ifscCode;
	}

	public User login(BankDaoInterface dao, Scanner sc) {
		System.out.println("\n========== LOGIN ==========");
		System.out.print("Enter your username: ");
		String username = sc.nextLine();
		System.out.print("Enter your Password: ");
		String password = sc.nextLine();

		try {
			User user = dao.selectForLogin(username, password);
			if (user != null && user.getUsername() != null) {
				System.out.println("\n✅ Login Successful! Welcome " + user.getUsername());
				return user;
			} else {

				System.out.println("\n❌ Username and password are invalid. Please try again.");
				return null;
			}
		} catch (Exception e) {
			System.out.println("\n❌ Login failed. Invalid credentials.");
			return null;
		}
	}

	public boolean signUp(User user, AccountsMannager accountsMannager, BankDaoInterface dao, Scanner sc) {
		sc.nextLine();
		System.out.println("\n========== SIGN UP ==========");
		System.out.print("Enter your username: ");
		String username = sc.nextLine();
		if (dao.checkUserName(username)) {
			System.out.println("username is already exist Please try again");
			return signUp(user, accountsMannager, dao, sc);
		}
		System.out.print("Create Password: ");
		String createPassword = sc.nextLine();
		System.out.print("Confirm Password: ");
		String confirmPassword = sc.nextLine();
		if (!createPassword.equals(confirmPassword) || username == null) {
			System.out.println("Create Password and Confirm Password are not same\nPlease try again");
		} else {
			user.setUsername(username);
			user.setPassword(confirmPassword);
			System.out.println("Sign Up Successfull");
			accountsMannager.createAccount(user, sc, dao);
			return true;
		}
		return false;
	}

	public void displayBankDetails() {
		System.out.println("\n========== BANK DETAILS ==========");
		System.out.println("Bank Name: " + bankName);
		System.out.println("Branch: " + bankBranch);
		System.out.println("Branch Code: " + branchCode);
		System.out.println("IFSC Code: " + ifscCode);
	}

	public int choice(Scanner sc, int limit) {
		while (limit != 0) {
			try {
				return Integer.parseInt(sc.nextLine());
			} catch (Exception e) {
				System.out.printf("Please Enter a number (limit = %d): ", limit);
				limit--;
			}
		}
		return 0;
	}

}
