package com.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.entity.User;
import com.demo.request.AddvaceReq;
import com.demo.request.UserDTO;
import com.demo.request.UserRequest;
import com.demo.service.UserService;

@CrossOrigin
@RestController
@RequestMapping("/api/user")
public class UserController {

	@Autowired
	UserService userservice;

	@PostMapping("/add")
	public User save(@RequestBody UserDTO userdto) {

		return userservice.save(userdto);
	}

	@PutMapping("/update")
	public User update(@RequestBody UserRequest req) {
		return userservice.update(req);
	}

	@GetMapping("userById/{id}")
	public User getById(@PathVariable("id") int id) {
		return userservice.getById(id);
	}

	@GetMapping("allUser")
	public List<User> gellAllUser() {
		AddvaceReq req=new AddvaceReq();
		return userservice.getAll(req);

	}

	@DeleteMapping("{id}")
	public int delete(@PathVariable("id") int id) {
		return userservice.delete(id);
	}
}
