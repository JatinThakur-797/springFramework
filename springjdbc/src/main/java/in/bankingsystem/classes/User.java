package in.bankingsystem.classes;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("user")
public class User extends AccountsMannager {
	private String username, password, firstName, lastName, email, phone;
	private long accountNo;
	private int securityPin;
	private int age;
	@Autowired
	private Address address;
	private LocalDate dateOfBirth;
	private String accountType; // Savings, Current, etc.
	private LocalDate accountCreationDate;

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public long getAccountNo() {
		return accountNo;
	}

	public void setAccountNo(long accountNo) {
		this.accountNo = accountNo;
	}

	public int getSecurityPin() {
		return securityPin;
	}

	public void setSecurityPin(int securityPin) {
		this.securityPin = securityPin;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}

	public LocalDate getDateOfBirth() {
		return dateOfBirth;
	}

	public void setDateOfBirth(LocalDate dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	public String getAccountType() {
		return accountType;
	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}

	public LocalDate getAccountCreationDate() {
		return accountCreationDate;
	}

	public User(String username, String password, String firstName, String lastName, String email, String phone,
			long accountNo, int securityPin, int age, Address address, LocalDate dateOfBirth, String accountType,
			LocalDate accountCreationDate) {
		super();
		this.username = username;
		this.password = password;
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
		this.phone = phone;
		this.accountNo = accountNo;
		this.securityPin = securityPin;
		this.age = age;
		this.address = address;
		this.dateOfBirth = dateOfBirth;
		this.accountType = accountType;
		this.accountCreationDate = accountCreationDate;
	}

	public User() {

		this.accountCreationDate = LocalDate.now();
		// TODO Auto-generated constructor stub
	}

	public void setAccountCreationDate(LocalDate accountCreationDate) {
		this.accountCreationDate = accountCreationDate;
	}

	public void displayProfile() {
		System.out.println("\n========== USER PROFILE ==========");
		System.out.println("Name: " + firstName + " " + lastName);
		System.out.println("Username: " + username);
		System.out.println("Email: " + email);
		System.out.println("Phone: " + phone);
		System.out.println("Date of Birth: " + dateOfBirth);
		System.out.println("Age: " + age);
		System.out.println("Account Number: " + accountNo);
		System.out.println("Account Type: " + accountType);
		System.out.println("Account Created: " + accountCreationDate);
		if (address != null) {
			System.out.println("Address: " + address.getStreet() + ", " + address.getVillage() + ", "
					+ address.getDistrict() + ", " + address.getState() + " - " + address.getPincode());
		}
	}
}
