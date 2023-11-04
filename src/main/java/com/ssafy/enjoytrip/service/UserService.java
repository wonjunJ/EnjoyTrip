package com.ssafy.enjoytrip.service;

import com.ssafy.enjoytrip.dto.User;
import com.ssafy.enjoytrip.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class UserService {
    private UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public int idCheck(String userId) throws Exception {
        return userRepository.idCheck(userId);
    }

    public void joinMember(User user) throws Exception {
        userRepository.joinMember(user);
    }

    public User loginMember(Map<String, String> map) throws Exception {
        return userRepository.loginMember(map);
    }
}
