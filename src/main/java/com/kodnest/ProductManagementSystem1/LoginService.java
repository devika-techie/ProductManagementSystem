package com.kodnest.ProductManagementSystem1;

import org.hibernate.Session;
import org.hibernate.query.Query;

public class LoginService {

	public User login(String username, String pwd) {
		// TODO Auto-generated method stub
		Session session = HibernateUtil.getSession();
		Query<User> query = session.createQuery("from User where username = :u and password = :p", User.class);
		
		query.setParameter("u", username);
		query.setParameter("p", pwd);
		User user = query.uniqueResult();
		
		System.out.println("Entered username: " + username);
		System.out.println("Entered password: " + pwd);
		System.out.println("Fetched user: " + user);
		
		
		session.close();
		return user;
	}

}
