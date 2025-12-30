package com.zohocrm_app.restcontroller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zohocrm_app.entity.User;
import com.zohocrm_app.reposotory.UserRepository;

@RestController
@RequestMapping("/api/v1")
public class UserController {
	 @Autowired
	 private UserRepository userRepo;
	
   @GetMapping("/listApi") //http://localhost:8080/api/v1/listApi
   public List<User>getalldata(){
	   List<User>allpassdata=userRepo.findAll();
	   return allpassdata;
   }   
	  @PostMapping("/save") //http://localhost:8080/api/v1/save
	  public void insertapi(@RequestBody User user) {
		  userRepo.save(user);
	  }
	  
	  @PutMapping("/update") //http://localhost:8080/api/v1/update
	  public void update(@RequestBody User user) {
		  userRepo.save(user);
	  }
	  @DeleteMapping("/delete/{id}") //http://localhost:8080/api/v1/delete
	  public void delete(@PathVariable long id) {
		  userRepo.deleteById(id);
	  }
  }
   

