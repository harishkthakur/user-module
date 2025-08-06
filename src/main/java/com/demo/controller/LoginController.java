package com.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.service.LoginService;
import com.demo.service.UserService;

@RestController
@RequestMapping("/api/login")
public class LoginController {
	
	@Autowired
	LoginService loginService;
	
	@Autowired
	UserService userService;

}
