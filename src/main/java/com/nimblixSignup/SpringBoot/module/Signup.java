package com.nimblixSignup.SpringBoot.module;

import org.springframework.stereotype.Component;

@Component
public class Signup {
	
	String name;
	String email;
	String password;
	String confirmpassword;
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getConfirmpassword() {
		return confirmpassword;
	}
	public void setConfirmpassword(String confirmpassword) {
		this.confirmpassword = confirmpassword;
	}
	@Override
	public String toString() {
		return "SignupModule [name=" + name + ", email=" + email + ", password=" + password + ", confirmpassword="
				+ confirmpassword + "]";
	}
	
}
