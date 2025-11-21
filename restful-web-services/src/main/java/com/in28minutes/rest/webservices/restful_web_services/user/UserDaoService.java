package com.in28minutes.rest.webservices.restful_web_services.user;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

@Component
public class UserDaoService {
	
	private static List<User> users=new ArrayList<>();
	static int userCount = 0;

	static{
		
		users.add(new User(++userCount,"afsha",LocalDate.now().minusYears(30)));
		users.add(new User(++userCount,"noor",LocalDate.now().minusYears(29)));
		users.add(new User(++userCount,"azzu",LocalDate.now().minusYears(33)));

	}
	

	
	public List<User> findAll()
	{
		return users;
	}
	
	public Optional<User> findById(Integer id)
	{
		 Optional<User> user=users.stream().filter(u->u.getId().equals(id)).findFirst();
		 return user;
	}
	
	public User save(User user)
	{
	    User userWithId = new User(++userCount, user.getName(), user.getDateOfBirth());
		 users.add(userWithId);
		 return userWithId;
	}
	
	public Optional<User> removeUserById(Integer id)
	{
		 Optional<User> user=users.stream().filter(u->u.getId().equals(id)).findFirst();
		 user.ifPresent(users::remove);
		 return user;
	}
}
