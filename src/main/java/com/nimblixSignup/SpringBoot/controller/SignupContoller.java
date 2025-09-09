package com.nimblixSignup.SpringBoot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nimblixSignup.SpringBoot.module.Login;
import com.nimblixSignup.SpringBoot.module.Signup;
import com.nimblixSignup.SpringBoot.module.User;
import com.nimblixSignup.SpringBoot.service.SignupService;

@RestController
@RequestMapping("/nimblix")
public class SignupContoller {
	
	@Autowired
	SignupService signupservice;
	
	@PostMapping("/save")
	public void saveSingup(@RequestBody Signup s)
	{
		signupservice.saveSignup(s);
	}
	
	@PostMapping("/saveuser")
	public void saveUser(@RequestBody User u) {
		signupservice.saveUserservice(u);
	}
	
	@PostMapping("/login")
	public void login(@RequestBody Login l) {
		signupservice.validateLogin(l);
	}
}
