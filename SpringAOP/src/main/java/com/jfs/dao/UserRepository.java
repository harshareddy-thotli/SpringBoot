package com.jfs.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jfs.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

}
