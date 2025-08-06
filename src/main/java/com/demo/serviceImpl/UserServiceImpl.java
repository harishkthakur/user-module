package com.demo.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.entity.User;
import com.demo.objectMapper.UserMapper;
import com.demo.request.AddvaceReq;
import com.demo.request.UserDTO;
import com.demo.request.UserRequest;
import com.demo.response.UserRepository;
import com.demo.service.LoginService;
import com.demo.service.UserService;
import com.demo.specification.UserSpecification;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	UserRepository userDB;

	@Autowired
	LoginService loginService;

	public User save(UserDTO req) {
		User user = UserMapper.usermapper(req);
		user = userDB.save(user);
//		loginService.save(req);
		return user;
	}

	public User update(UserRequest req) {
		System.out.println(req);
		Optional<User> user = userDB.findById(req.getId());
		if (user.isPresent()) {
			User u = user.get();
			u.setAddress(req.getAddress());
			u.setCity(req.getCity());
			u.setMobileNo(req.getMobileNo());
			u.setEmailId(req.getEmailId());
			u = userDB.save(u);
			return u;
		} else {
			return null;
		}
	}

	@Override
	public User getById(int id) {
		Optional<User> user = userDB.findById(id);
		if (user.isPresent()) {
			return user.get();
		} else {
			return null;
		}
	}

	@Override
	public List<User> getAll(AddvaceReq req) {
		UserSpecification us = new UserSpecification(req);
		List<User> listusers= userDB.findAll(us);
		System.out.println(listusers);
		return listusers;
	}

	@Override
	public int delete(int id) {
		userDB.deleteById((Integer) id);
		return id;
	}

}
