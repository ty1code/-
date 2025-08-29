package com.heart.service.impl;

import com.heart.domain.User;
import com.heart.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    UserMapper userMapper;
    public boolean login(String name,String password){
        User user=userMapper.login(name);
        if (user!=null&&user.getPassword().equals(password)){
            return true;
        }

        return false;
    }

    public boolean regNum(String name){
        int num= userMapper.num(name);
        System.out.println(num);
        if(num==0) return true;

        return false;
    }

    public boolean password(String name,String password){
        if(userMapper.password(name, password) == 1){
            return true;
        }
        return false;
    }

}
