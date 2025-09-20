package in.bankingsystem.classes;

import java.util.Scanner;

import in.bankingsystem.services.BankDaoInterface;

public class AccountsMannager extends BankApp {
	private String accNo;
	Accounts accounts = new Accounts();

	public void createAccount(User user, Scanner sc, BankDaoInterface dao) {
		System.out.println("\n========== CREATE ACCOUNT ==========");

		// Get personal details
		System.out.print("Enter First Name: ");
		user.setFirstName(sc.nextLine());

		System.out.print("Enter Last Name: ");
		user.setLastName(sc.nextLine());

		System.out.print("Enter Email: ");
		user.setEmail(sc.nextLine());

		System.out.print("Enter Phone Number: ");
		user.setPhone(sc.nextLine());

		System.out.print("Enter Date of Birth (YYYY-MM-DD): ");
		user.setDateOfBirth(java.time.LocalDate.parse(sc.nextLine()));

		System.out.print("Enter Age: ");
		user.setAge(Integer.parseInt(sc.nextLine()));

		// Get address details
		Address address = new Address();
		System.out.print("Enter Street: ");
		address.setStreet(sc.nextLine());

		System.out.print("Enter Village/City: ");
		address.setVillage(sc.nextLine());

		System.out.print("Enter District: ");
		address.setDistrict(sc.nextLine());

		System.out.print("Enter State: ");
		address.setState(sc.nextLine());

		System.out.print("Enter PIN Code: ");
		address.setPincode(sc.nextLine());

		user.setAddress(address);

		// Account type selection
		System.out.println("\nSelect Account Type:");
		System.out.println("1. Savings Account");
		System.out.println("2. Current Account");
		System.out.println("3. Salary Account");
		System.out.print("Enter choice: ");
		int accTypeChoice = Integer.parseInt(sc.nextLine());

		switch (accTypeChoice) {
		case 1:
			user.setAccountType("Savings");
			break;
		case 2:
			user.setAccountType("Current");
			break;
		case 3:
			user.setAccountType("Salary");
			break;
		default:
			user.setAccountType("Savings");
		}

		// Generate security PIN
		System.out.print("Create 4-digit Security PIN: ");
		int pin = Integer.parseInt(sc.nextLine());
		user.setSecurityPin(pin);
		int initialBalance = accTypeChoice == 1 ? 500 : 1000;
		int limit = 3;
		double initialDeposite = 0;
		while (limit != 0) {
			System.out.print("Enter the initial Deposite minimum " + initialBalance + " : ");
			initialDeposite = Double.parseDouble(sc.next());

			if (initialDeposite < initialBalance) {
				System.out.println("Deposit is less then minimum balance try again(limit =" + limit + ")");
				limit--;
			} else {
				break;
			}
		}
		if (limit == 0) {
			System.out.println("You have reached your deposite limit try after some time");
			return;
		}
		accounts.setBalance(initialDeposite);

		// Generate account number

		accNo = BankApp.getBranchCode() + genrateAccNo();
		user.setAccountNo(Long.parseLong(accNo));
		// Insert user into database
		dao.insertUser(user);

		System.out.println("\n✅ Account Created Successfully!");
		System.out.println("Your Account Number: " + user.getAccountNo());
		System.out.println("Please note this number for future reference.");
		dao.insertAccount(accounts, user);
	}

	public void showAccountMenu(User user, BankDaoInterface dao, Scanner sc) {
		boolean logout = false;

		while (!logout) {
			System.out.println("\n========== ACCOUNT MENU ==========");
			System.out.println("1. Check Balance");
			System.out.println("2. Deposit Money");
			System.out.println("3. Withdraw Money");
			System.out.println("4. Transfer Money");
			System.out.println("5. View Profile");
			System.out.println("6. Change Password");
			System.out.println("7. Bank Details");
			System.out.println("8. Logout");
			System.out.print("Enter your choice: ");

			int choice = Integer.parseInt(sc.nextLine());

			switch (choice) {
			case 1:
				accounts.checkBalance(user, dao, sc);
				break;
			case 2:
				accounts.depositMoney(user, dao, sc);
				break;
			case 3:
				accounts.withdrawMoney(user, dao, sc);
				break;
			case 4:
				accounts.transferMoney(user, dao, sc);
				break;

			case 5:
				user.displayProfile();
				break;
			case 6:
				accounts.changePassword(user, dao, sc);
				break;
			case 7:
				displayBankDetails();
				break;
			case 8:
				logout = true;
				System.out.println("Logging out... Thank you for banking with us!");
				break;
			default:
				System.out.println("Invalid choice. Please try again.");
			}
		}
	}

	private String genrateAccNo() {
		int acc = (int) (Math.random() * 10000); // generate up to 4 digits
		String tempAccNo = String.format("%04d", acc); // ensures always 4 digits
		return tempAccNo;
	}

}
