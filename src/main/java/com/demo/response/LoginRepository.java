package com.demo.response;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.entity.Login;

@Repository
public interface LoginRepository extends JpaRepository<Login, Integer> {

}
