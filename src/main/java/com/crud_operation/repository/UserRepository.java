package com.crud_operation.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crud_operation.entity.User;

public interface UserRepository  extends JpaRepository<User, Long> {

}
