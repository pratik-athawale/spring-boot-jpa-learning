package com.example.springbootjpa.controller;

import com.example.springbootjpa.model.onetoone.UserAuth;
import com.example.springbootjpa.model.onetoone.UserInfo;
import com.example.springbootjpa.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
public class OneToOneController {

    @Autowired
    UserService userService;

    @PostMapping("user")
    public void addUserInfo(@RequestBody UserInfo userInfo){
        userService.saveUserInfo(userInfo);
    }

    @GetMapping("user/{user_id}")
    public Optional<UserInfo> getUserInfo(@PathVariable int user_id){
        return userService.getUserInfo(user_id);
    }

    @PutMapping("user/{user_id}")
    public void updateUserInfo(@PathVariable int user_id, @RequestBody UserInfo updatedUserInfo){
        Optional<UserInfo> userInfoOptional = userService.getUserInfo(user_id);
        if (userInfoOptional.isPresent()) {
            UserInfo existingUserInfo = userInfoOptional.get();
            existingUserInfo.setfName(updatedUserInfo.getfName());
            existingUserInfo.setlName(updatedUserInfo.getlName());

            UserAuth existingUserAuth = existingUserInfo.getUserAuth();
            UserAuth updatedUserAuth = updatedUserInfo.getUserAuth();
            if (updatedUserAuth != null) {
                existingUserAuth.setUserName(updatedUserAuth.getUserName());
                existingUserAuth.setPassword(updatedUserAuth.getPassword());
            }
            userService.saveUserInfo(existingUserInfo);
        }
        else {
            userService.saveUserInfo(updatedUserInfo);
        }
    }
}
