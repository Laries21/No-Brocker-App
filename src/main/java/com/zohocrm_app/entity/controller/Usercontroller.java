package com.zohocrm_app.entity.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.zohocrm_app.entity.User;
import com.zohocrm_app.services.userservice;


@Controller
@RequestMapping("/")
public class Usercontroller {
	@Autowired
      private userservice userserv;
	
      @GetMapping("/usersInfo")     //http://localhost:8080/usersInfo
	  public String showuser() {
		  return "NewFile";
		  }
      
	  @PostMapping("/savepassdata")  
	  public String saveUser(User user) {
		  userserv.saveUserData(user);
		  return "NewFile";
	  }
		  
	  
}
