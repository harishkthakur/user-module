package com.demo.objectMapper;

import com.demo.entity.Login;
import com.demo.entity.Role;
import com.demo.entity.User;
import com.demo.request.UserDTO;
import com.demo.request.UserRequest;

public class UserMapper {

	public static User usermapper(UserDTO req) {
	User user=new User();
	user.setName(req.getName());
	user.setMobileNo(req.getMobileNo());
	user.setEmailId(req.getEmailId());
	user.setAddress(req.getAddress());
	user.setCity(req.getCity());
	user.setState(req.getState());
	user.setCountry(req.getCountry());
	return user;
	}
	
	public static UserRequest userMapperToUserReq(User req) {
		UserRequest user=new UserRequest();
		user.setId(req.getId());
		user.setName(req.getName());
		user.setMobileNo(req.getMobileNo());
		user.setEmailId(req.getEmailId());
		user.setAddress(req.getAddress());
		user.setCity(req.getCity());
		user.setState(req.getState());
		user.setCountry(req.getCountry());
		return user;
		}
	
	public static Login loginMapper(UserDTO dto) {
		Login login=new Login();
		login.setUsername(dto.getUsername());
		login.setPassword(dto.getPassword());
		return login;
	}
	
	public static Role roleMapper(UserDTO dto) {
		Role role=new Role();
		role.setUsername(dto.getUsername());
		role.setRole(dto.getRole());
		return role;
	}
}
