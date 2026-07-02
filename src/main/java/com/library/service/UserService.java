package com.library.service;

import com.library.entity.User;
import com.library.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserMapper userMapper;

    //登录业务
    public User login(String username, String password) {
        return userMapper.login(username, password);
    }

    //注册业务
    public boolean register(User user) {
        //账号存在不能注册
        User exist = userMapper.findUserByName(user.getUsername());
        if (exist != null) {
            return false;
        }
        return userMapper.addUser(user) > 0;
    }

    //获取所有用户
    public List<User> getAllUsers() {
        return userMapper.getAllUsers();
    }

    //更新用户信息
    public boolean updateUser(User user) {
        return userMapper.updateUser(user) > 0;
    }

    //删除用户
    public boolean deleteUser(int id) {
        return userMapper.deleteUser(id) > 0;
    }
}
