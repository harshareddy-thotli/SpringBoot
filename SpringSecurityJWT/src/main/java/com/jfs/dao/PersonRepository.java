package com.jfs.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jfs.model.Person;

public interface PersonRepository extends JpaRepository<Person, Long> {

	public Person findByEmail(String username);

}
 