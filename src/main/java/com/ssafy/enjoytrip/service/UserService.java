package com.ssafy.enjoytrip.service;

import com.ssafy.enjoytrip.dto.User;
import com.ssafy.enjoytrip.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class UserService {
    private UserRepository userRepository;
    private final BCryptPasswordEncoder encoder;

    @Autowired
    public UserService(UserRepository userRepository, BCryptPasswordEncoder encoder){
        this.userRepository = userRepository;
        this.encoder = encoder;
    }

    public int idCheck(String userId) throws Exception {
        return userRepository.idCheck(userId);
    }

    public void joinMember(User user) throws Exception {
        String pwd = user.getUser_password();
        user.setUser_password(encoder.encode(pwd));
        userRepository.joinMember(user);
    }

    public User loginMember(Map<String, String> map) throws Exception {
        User user = userRepository.loginMember(map);
        if(!encoder.matches(map.get("userpwd"), user.getUser_password())){
            throw new Exception("비밀번호가 올바르지 않습니다.");
        }
        return userRepository.loginMember(map);
    }
}
