package com.example.springbootjpa.service;

import com.example.springbootjpa.dao.UserAuthRepo;
import com.example.springbootjpa.dao.UserInfoRepo;
import com.example.springbootjpa.model.onetoone.UserInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    UserAuthRepo userAuthRepo;

    @Autowired
    UserInfoRepo userInfoRepo;

    public void saveUserInfo(UserInfo userInfo) {
        userInfoRepo.save(userInfo);
    }

    public Optional<UserInfo> getUserInfo(int user_id) {
        return userInfoRepo.findById(user_id);
    }
}
