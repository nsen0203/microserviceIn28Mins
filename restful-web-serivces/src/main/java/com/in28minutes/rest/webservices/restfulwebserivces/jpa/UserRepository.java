package com.in28minutes.rest.webservices.restfulwebserivces.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import com.in28minutes.rest.webservices.restfulwebserivces.user.User;

public interface UserRepository extends JpaRepository<User, Integer>{

}
