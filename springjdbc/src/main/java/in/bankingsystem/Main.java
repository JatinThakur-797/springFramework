package in.bankingsystem;

import java.util.Scanner;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import in.bankingsystem.classes.AccountsMannager;
import in.bankingsystem.classes.User;
import in.bankingsystem.services.BankDaoInterface;
import in.bankingsystem.services.jdbcConfig;

public class Main {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		ApplicationContext context = new AnnotationConfigApplicationContext(jdbcConfig.class);
		BankDaoInterface dao = context.getBean("bankDao", BankDaoInterface.class);
		AccountsMannager accountsMannager = context.getBean("accountsMannager", AccountsMannager.class);

		System.out.println("==========================================");
		System.out.println("    WELCOME TO STATE BANK OF INDIA");
		System.out.println("==========================================");

		while (true) {
			System.out.println("\nPlease select an option:");
			System.out.println("1. Login");
			System.out.println("2. Sign Up");
			System.out.println("3. Bank Details");
			System.out.println("0. Exit");
			System.out.print("Enter your choice: ");

			int choose = accountsMannager.choice(sc, 3);

			if (choose == 1) {
				User loggedInUser = accountsMannager.login(dao, sc);

				if (loggedInUser != null) {
					accountsMannager.showAccountMenu(loggedInUser, dao, sc);
				} else {
					System.out.println("Login failed. Please try again.");
				}
			} else if (choose == 2) {
				// For sign up, we still need a fresh User object to populate
				User newUser = context.getBean("user", User.class);
				boolean isSignedUp = accountsMannager.signUp(newUser, accountsMannager, dao, sc);
				if (isSignedUp) {
					accountsMannager.showAccountMenu(newUser, dao, sc);
				}
			} else if (choose == 3) {
				accountsMannager.displayBankDetails();
			} else if (choose == 0) {
				System.out.println("\nThank you for using our banking system. Goodbye!");
				break;
			} else {
				System.out.println("❌ Invalid choice. Please try again.");
			}
		}
		sc.close();
	}
}