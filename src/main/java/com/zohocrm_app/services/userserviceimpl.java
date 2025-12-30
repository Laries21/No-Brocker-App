package com.zohocrm_app.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zohocrm_app.entity.User;
import com.zohocrm_app.reposotory.UserRepository;
@Service
public class userserviceimpl implements userservice {
	@Autowired
 private UserRepository userRepo;
	@Override
	public void saveUserData(User pass) {
	 	userRepo.save(pass);
	}

}
