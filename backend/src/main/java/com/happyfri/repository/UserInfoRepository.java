package com.happyfri.repository;

import com.happyfri.entity.UserInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserInfoRepository extends JpaRepository<UserInfo, Integer> {
    UserInfo findByUserId(Integer userId);
    void deleteByUserId(Integer userId);
}