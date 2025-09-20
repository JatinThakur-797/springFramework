package in.bankingsystem.services;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import in.bankingsystem.classes.Address;
import in.bankingsystem.classes.User;

public class UserRowMapper implements RowMapper<User> {

	@Override
	public User mapRow(ResultSet rs, int rowNum) throws SQLException {
		User user = new User();
		user.setUsername(rs.getString("username"));
		user.setPassword(rs.getString("password"));
		user.setAccountNo(rs.getLong("account_no"));
		user.setSecurityPin(rs.getInt("security_pin"));
		user.setFirstName(rs.getString("first_name"));
		user.setLastName(rs.getString("last_name"));
		user.setEmail(rs.getString("email"));
		user.setPhone(rs.getString("phone_number"));
		user.setDateOfBirth(rs.getDate("date_of_birth").toLocalDate());
		user.setAge(rs.getInt("age"));
		user.setAccountType(rs.getString("account_type"));
		try {
			Address address = new Address();
			address.setStreet(rs.getString("street"));
			address.setVillage(rs.getString("village"));
			address.setDistrict(rs.getString("district"));
			address.setState(rs.getString("state"));
			address.setPincode(rs.getString("pin_code"));
			user.setAddress(address);

		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		return user;
	}

}
