package com.happyfri.controller;

import com.happyfri.entity.User;
import com.happyfri.entity.UserInfo;
import com.happyfri.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    // 获取用户信息
    @GetMapping("/{id}")
    public ResponseEntity<?> getUser(@PathVariable Integer id) {
        Optional<User> user = userService.findById(id);
        if (user.isPresent()) {
            return ResponseEntity.ok(user.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // 更新用户信息
    @PutMapping("/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Integer id, @RequestBody User user) {
        Optional<User> existingUser = userService.findById(id);
        if (existingUser.isPresent()) {
            user.setId(id);
            User updatedUser = userService.updateUser(user);
            return ResponseEntity.ok(updatedUser);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // 删除用户
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id) {
        Optional<User> existingUser = userService.findById(id);
        if (existingUser.isPresent()) {
            userService.deleteUser(id);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // 获取用户详细信息
    @GetMapping("/info/{userId}")
    public ResponseEntity<?> getUserInfo(@PathVariable Integer userId) {
        UserInfo userInfo = userService.getUserInfo(userId);
        if (userInfo != null) {
            return ResponseEntity.ok(userInfo);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // 保存用户详细信息
    @PostMapping("/info")
    public ResponseEntity<?> saveUserInfo(@RequestBody UserInfo userInfo) {
        UserInfo savedUserInfo = userService.saveUserInfo(userInfo);
        return ResponseEntity.ok(savedUserInfo);
    }

    // 更新用户详细信息
    @PutMapping("/info/{id}")
    public ResponseEntity<?> updateUserInfo(@PathVariable Integer id, @RequestBody UserInfo userInfo) {
        UserInfo existingUserInfo = userService.getUserInfo(id);
        if (existingUserInfo != null) {
            userInfo.setId(id);
            UserInfo updatedUserInfo = userService.updateUserInfo(userInfo);
            return ResponseEntity.ok(updatedUserInfo);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // 删除用户详细信息
    @DeleteMapping("/info/{userId}")
    public ResponseEntity<?> deleteUserInfo(@PathVariable Integer userId) {
        UserInfo existingUserInfo = userService.getUserInfo(userId);
        if (existingUserInfo != null) {
            userService.deleteUserInfo(userId);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}