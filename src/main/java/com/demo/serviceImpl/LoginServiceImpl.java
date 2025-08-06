package com.demo.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import com.demo.entity.Login;
import com.demo.entity.Role;
import com.demo.request.LoginRequest;
import com.demo.request.UserDTO;
import com.demo.response.LoginRepository;
import com.demo.response.RoleRepository;
import com.demo.service.LoginService;

@Service
public class LoginServiceImpl implements LoginService {

	@Autowired
	LoginRepository loginDB;
	@Autowired
	RoleRepository roleDB;

	@Override
	public <T> Login save(T req) {
		Login login=new Login();
		UserDTO req1=(UserDTO)req;
		login.setUsername(req1.getUsername());
		login.setPassword(req1.getPassword());
		loginDB.save(login);
		Role role=new Role();
		role.setRole(req1.getRole());
		role.setUsername(req1.getUsername());
		roleDB.save(role);
		return null;
	}

	@Override
	public <U> Login update(U req) {
		return null;
	}

	@Override
	public <U> Login getById(String id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public <ID> ID delete(ID id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public <U> List<Login> getAll(String req) {
		// TODO Auto-generated method stub
		return null;
	}

	
	
}
