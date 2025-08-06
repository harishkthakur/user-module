package com.demo.service;

import java.util.List;

import com.demo.entity.User;
import com.demo.generic.GenericInterface;
import com.demo.request.AddvaceReq;
import com.demo.request.UserDTO;
import com.demo.request.UserRequest;

public interface UserService  {
	public  User save(UserDTO req);

	public User update(UserRequest req);

	public User getById(int id);

	public int delete(int id);

	public List<User> getAll(AddvaceReq req);

}
