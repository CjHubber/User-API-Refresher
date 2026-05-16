package com.chris.user_api_refresher.repository;

import com.chris.user_api_refresher.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository


public interface UserRepository extends JpaRepository<User, Long> { }