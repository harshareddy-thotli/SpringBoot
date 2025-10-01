package com.jfs.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.jfs.model.User;

@Repository //optional
public interface UserRepository extends JpaRepository<User, Integer> {
	
	@Query("select u from User u where u.empId=:empId")
	User findByIds(@Param("empId")int empId);
	
	@Query(value="select * from employees where email=:email",nativeQuery=true)
	User getByEmail(@Param("email")String email);
	
	User findByEmail(String email);
	
	User findByEmailAndSalary(String email,Double salary);
	
	
	User findByEmailOrSalary(String email,Double salary);
	
	User findByEmailStartingWith(String email);
	
	
}
