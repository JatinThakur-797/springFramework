package in.bankingsystem.services;

import in.bankingsystem.classes.Accounts;
import in.bankingsystem.classes.User;

public interface BankDaoInterface {

	boolean checkUserName(String username);

	void insertUser(User user);

	User selectForLogin(String username, String password);

	double getBalance(long accountNo);

	boolean deposit(long accountNo, double amount, String string);

	boolean withdraw(long accountNo, double amount, String string);

	boolean transfer(long accountNo, long recipientAccNo, double amount, String string);

	boolean changePassword(String username, String newPassword);

	void insertAccount(Accounts accounts, User user);

}
