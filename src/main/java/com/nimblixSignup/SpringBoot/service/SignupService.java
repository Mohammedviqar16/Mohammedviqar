package com.nimblixSignup.SpringBoot.service;
import com.nimblixSignup.SpringBoot.module.Login;
import com.nimblixSignup.SpringBoot.module.Signup;
import com.nimblixSignup.SpringBoot.module.User;

public interface SignupService {
	public void saveSignup(Signup s);
	public void saveUserservice(User u);
	public void getpasswordbyemailid(String emial);
	public void validateLogin(Login l);
}
