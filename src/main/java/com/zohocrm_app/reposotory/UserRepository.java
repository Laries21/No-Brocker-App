package com.zohocrm_app.reposotory;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.zohocrm_app.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

}
