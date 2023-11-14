package com.ssafy.enjoytrip.repository;

import com.ssafy.enjoytrip.dto.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.Map;

@Mapper
public interface UserRepository {
    public User getUserInfo(String userId);
    public int idCheck(String userId);
    public void joinMember(User user);
    public User checkMember(String userId);
    public int checkUserName(User user);
    public void modifyUserInfo(User user);
    public void deleteUser(String userId);
    public User findUserId(User user);

    User findByUserId(String userId);
}
