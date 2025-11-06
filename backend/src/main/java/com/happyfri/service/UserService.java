package com.happyfri.service;

import com.happyfri.entity.User;
import com.happyfri.entity.UserInfo;
import com.happyfri.repository.UserRepository;
import com.happyfri.repository.UserInfoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserInfoRepository userInfoRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    // 用户注册
    public User register(User user) {
        if (userRepository.existsByUsername(user.getUsername())) {
            throw new RuntimeException("Username already exists");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    // 根据用户名查找用户
    public User findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    // 根据ID查找用户
    public Optional<User> findById(Integer id) {
        return userRepository.findById(id);
    }

    // 更新用户信息
    public User updateUser(User user) {
        return userRepository.save(user);
    }

    // 删除用户
    public void deleteUser(Integer id) {
        userRepository.deleteById(id);
    }

    // 获取用户信息
    public UserInfo getUserInfo(Integer userId) {
        return userInfoRepository.findByUserId(userId);
    }

    // 保存用户信息
    public UserInfo saveUserInfo(UserInfo userInfo) {
        return userInfoRepository.save(userInfo);
    }

    // 更新用户信息
    public UserInfo updateUserInfo(UserInfo userInfo) {
        return userInfoRepository.save(userInfo);
    }

    // 删除用户信息
    public void deleteUserInfo(Integer userId) {
        userInfoRepository.deleteByUserId(userId);
    }
}