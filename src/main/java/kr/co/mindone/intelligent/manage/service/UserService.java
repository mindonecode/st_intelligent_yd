package kr.co.mindone.intelligent.manage.service;

import kr.co.mindone.intelligent.common.encrypt.JWTSecret;
import kr.co.mindone.intelligent.manage.mapper.UserMapper;
import kr.co.mindone.intelligent.user.vo.UserInfo;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@AllArgsConstructor
public class UserService {
    JWTSecret jwtSecret;
    UserMapper userMapper;

    public List<UserInfo> getUserInfo(String token,String user_id){
        UserInfo userInfo = jwtSecret.getUserInfoFromToken(token);
            return userMapper.getUserInfo(user_id);
    }
}
