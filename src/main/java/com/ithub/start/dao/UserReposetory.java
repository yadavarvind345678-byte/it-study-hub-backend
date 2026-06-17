package com.ithub.start.dao;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.ithub.start.entity.User;

@Repository
public interface UserReposetory extends CrudRepository<User, Integer> {
	User findByEmail(String email);
}
