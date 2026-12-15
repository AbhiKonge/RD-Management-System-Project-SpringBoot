package com.ab.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ab.demo.model.RDuser;
import com.ab.demo.pdto.LoginRequest;
import com.ab.demo.repo.Rduserrepo;

@Service
public class UserService {
	
	@Autowired
    private Rduserrepo rrepo;

    public RDuser login(LoginRequest request) {
        return rrepo.login(
                request.getLoginid(),
                request.getUser_password()
        );
    }
	
	

}
