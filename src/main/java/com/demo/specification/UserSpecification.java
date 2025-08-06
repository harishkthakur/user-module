package com.demo.specification;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import com.demo.entity.User;
import com.demo.request.AddvaceReq;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

public class UserSpecification implements Specification<User> {

	private static final long serialVersionUID = 1L;
	private AddvaceReq user;
	
	public UserSpecification(AddvaceReq user) {
		this.user=user;
	}
	

	@Override
	public Predicate toPredicate(Root<User> root, CriteriaQuery<?> query, CriteriaBuilder cb) {
		List<Predicate> predicates = new ArrayList();
		if(user.getName()!=null && !user.getName().isEmpty() ) {
			predicates.add(cb.like(cb.lower(root.get("name")),"%"+ user.getName()+"%"));
		}
		if(user.getEmailId()!=null && !user.getEmailId().isEmpty() ) {
			predicates.add(cb.like(cb.lower(root.get("emailId")),"%"+ user.getEmailId()+"%"));
		}
		if(user.getMobileNo()!=null && !user.getMobileNo().isEmpty() ) {
			predicates.add(cb.like(cb.lower(root.get("mobileNo")),"%"+ user.getMobileNo()+"%"));
		}
		
		return cb.and(predicates.toArray(new Predicate[0]));
	}
}
