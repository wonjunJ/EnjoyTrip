package com.ssafy.enjoytrip.service;

import com.ssafy.enjoytrip.dto.User;
import com.ssafy.enjoytrip.exception.user.DuplicateUserIdException;
import com.ssafy.enjoytrip.exception.user.InvalidPasswordException;
import com.ssafy.enjoytrip.exception.user.UserIdNotFoundException;
import com.ssafy.enjoytrip.exception.user.UserNotFoundException;
import com.ssafy.enjoytrip.repository.UserRepository;
import com.ssafy.enjoytrip.type.UserRole;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {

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

    public User checkMember(String userId, String userPassword) {
        User user = userRepository.checkMember(userId);
        if(user == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "아이디 또는 비밀번호 확인 후 다시 로그인하세요!");
            //throw new UserNotFoundException("아이디 또는 비밀번호 확인 후 다시 로그인하세요!");
        }
        if(!encoder.matches(userPassword, user.getUser_password())){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "비밀번호가 올바르지 않습니다.");
            //throw new InvalidPasswordException("비밀번호가 올바르지 않습니다.");
        }

        return user;
    }

    public void modifyUserInfo(User user) {
        userRepository.modifyUserInfo(user);
    }

    public void deleteUser(String userId) {
        userRepository.deleteUser(userId);
    }

    @Override
    public UserDetails loadUserByUsername(String userId) throws UsernameNotFoundException {
        User foundUser = userRepository.findByUserId(userId);

        if(foundUser != null){
            if(foundUser.getIs_admin() == 1){
                foundUser.getRoles().add(UserRole.ADMIN);
            }
            return foundUser;
        }

        throw new UserIdNotFoundException("아이디 또는 비밀번호를 찾을 수 없습니다.");
    }
}
