package com.capgemini.model.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.capgemini.model.entity.Student;
import com.capgemini.model.repository.StudentRepository;


@Service
public class StudentDetailsService implements UserDetailsService {
	@Autowired
	StudentRepository studentRepository;
	
	@Override
	public UserDetails loadUserByUsername(String mailId) throws UsernameNotFoundException {
		System.out.println("Trying to load user: " + mailId);
		Student user = studentRepository.findByMailId(mailId).
				orElseThrow(() -> new UsernameNotFoundException("User Not Found"));
		
		return org.springframework.security.core.userdetails.User.builder().
				username(user.getMailId()).
				password(user.getPassword()).
				roles("user").build();
	}  
}