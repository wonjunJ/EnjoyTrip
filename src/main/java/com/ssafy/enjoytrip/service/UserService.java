package com.ssafy.enjoytrip.service;

import com.ssafy.enjoytrip.dto.User;
import com.ssafy.enjoytrip.exception.user.DuplicateUserIdException;
import com.ssafy.enjoytrip.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder encoder;

    public void idCheck(String userId) {
        int result = userRepository.idCheck(userId);

        if(result > 0){
            throw new DuplicateUserIdException("중복된 유저 아이디입니다.");
        }
    }

    public void joinMember(User user) {
        String password = user.getUser_password();
        user.setUser_password(encoder.encode(password));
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
