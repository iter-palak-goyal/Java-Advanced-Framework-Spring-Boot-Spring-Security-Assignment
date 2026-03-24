package com.capgemini.model.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.capgemini.model.entity.Student;
import com.capgemini.model.repository.StudentRepository;

@Service
public class StudentService {
	@Autowired
	StudentRepository studentRepository;
	
	@Autowired
	PasswordEncoder passwordEncoder;
	
	public Student saveUser(Student user) {
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		return studentRepository.save(user);
	}
	

}