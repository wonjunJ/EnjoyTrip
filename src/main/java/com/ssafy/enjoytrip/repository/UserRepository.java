package com.ssafy.enjoytrip.repository;

import com.ssafy.enjoytrip.dto.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.Map;

@Mapper
public interface UserRepository {
    public int idCheck(String userId);
    public void joinMember(User user);
    public User loginMember(Map<String, String> map);
}
