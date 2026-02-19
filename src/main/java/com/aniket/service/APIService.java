package com.aniket.service;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/k8")
public class APIService {
	
	@GetMapping("/hello")
	public ResponseEntity<String> helloK8(){
		return ResponseEntity.status(HttpStatus.OK).body("Hello from Kubernetes");
	}

}
