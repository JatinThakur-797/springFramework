package in.bankingsystem.services;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import in.bankingsystem.classes.Accounts;
import in.bankingsystem.classes.AccountsMannager;
import in.bankingsystem.classes.Address;

@Configuration
@ComponentScan(basePackages = { "in.bankingsystem.services", "in.bankingsystem.classes" })
public class jdbcConfig {
	@Bean("ds")
	public DataSource getDataSource() {
		DriverManagerDataSource ds = new DriverManagerDataSource();

		ds.setDriverClassName("com.mysql.cj.jdbc.Driver");
		ds.setUrl("jdbc:mysql://localhost:3306/banksystem");
		ds.setUsername("root");
		ds.setPassword("Jatin@999");
		return ds;
	}

	@Bean("template")
	public JdbcTemplate getTemplate() {
		JdbcTemplate template = new JdbcTemplate();
		template.setDataSource(getDataSource());
		return template;
	}

	@Bean("address")
	public Address getAddress() {
		Address address = new Address();
		return address;

	}

	@Bean("accountsMannager")
	public AccountsMannager getAccountsMannager() {
		AccountsMannager accountsMannager = new AccountsMannager();
		return accountsMannager;

	}

	@Bean("accounts")
	public Accounts getAccounts() {
		Accounts accounts = new Accounts();
		return accounts;
	}

}
