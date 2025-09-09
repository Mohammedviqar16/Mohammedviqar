package com.nimblixSignup.SpringBoot.serviceimpl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.nimblixSignup.SpringBoot.module.Login;
import com.nimblixSignup.SpringBoot.module.Signup;
import com.nimblixSignup.SpringBoot.module.User;
import com.nimblixSignup.SpringBoot.repository.SignupRespository;
import com.nimblixSignup.SpringBoot.service.SignupService;

@Service
public class SignupServiceImpl implements SignupService {
	
	@Autowired
	SignupRespository signupRespository;

	@Override
	public void saveSignup(Signup s) {
		User r = new User();
		r.setEmailid(s.getEmail());
		r.setPassword(s.getPassword());
		if(s.getPassword().equals(s.getConfirmpassword())) {
		signupRespository.save(r);
		}
		
	}

	@Override
	public void saveUserservice(User u) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void getpasswordbyemailid(String emial) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void validateLogin(Login l) {
		Optional<User> u=signupRespository.findById(l.getEmail());
		if(!u.isEmpty()) {
			User userv=u.get();
			if(userv.getPassword().equals(l.getPassword())){
				System.out.println("Login sucess");
				userv.setIslogin(true);
				signupRespository.save(userv);
			}
			System.out.println("Pasword incorrect");
		}
		System.out.println("User not found");
		
	}

	
	
	

}
