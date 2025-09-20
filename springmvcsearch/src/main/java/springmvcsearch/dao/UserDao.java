package springmvcsearch.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import springmvcsearch.model.User;

@Repository
public class UserDao {
	SessionFactory sessionFactory;

	@Autowired
	public UserDao(SessionFactory sessionFactory) {
		super();
		this.sessionFactory = sessionFactory;
	}

	@Transactional
	public void saveUsers(User user) {
		Session session = sessionFactory.getCurrentSession();
		session.persist(user);

	}

}
