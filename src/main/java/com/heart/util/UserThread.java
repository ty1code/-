package com.heart.util;

import com.heart.domain.User;
import org.springframework.stereotype.Component;

@Component
public class UserThread {
    private ThreadLocal<User> users=new ThreadLocal<>();//初始化ThreadLocal

    public void setUser(User user){
        users.set(user);//user信息存入
    }

    public User getUser(){
        return users.get();
    }

    //用户信息还要清掉，防止堆积
    public void clear(){
        users.remove();
    }
}
