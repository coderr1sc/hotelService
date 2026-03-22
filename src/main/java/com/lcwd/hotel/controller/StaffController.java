package com.lcwd.hotel.controller;

import org.springframework.web.bind.annotation.RestController;


import java.util.Arrays;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;



@RestController
@RequestMapping("/staff")
public class StaffController {

	@GetMapping
	public ResponseEntity<List<String>> getStaff(){
		
		List<String> list = Arrays.asList("ram", "shyam", "sita", "gita");
		return new ResponseEntity<>(list, HttpStatus.OK);
		
	}
}
