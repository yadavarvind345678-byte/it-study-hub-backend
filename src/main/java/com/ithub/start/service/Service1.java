package com.ithub.start.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ithub.start.dao.SubjectRepository;
import com.ithub.start.dao.UserReposetory;
import com.ithub.start.entity.Subject;
import com.ithub.start.entity.User;
@Service
public class Service1 {

	@Autowired 
	private UserReposetory ur;
	
	
	public void saveRegisteration(User user) {
		ur.save(user);
	}
	
	
	public User login(String email, String password) {

		User user = ur.findByEmail(email);

		if(user != null &&
		   user.getPassword().equals(password)) {

			return user;
		}

		return null;
	}
}
