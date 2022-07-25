package kr.co.mindone.intelligent.user.service;

import kr.co.mindone.intelligent.common.encrypt.EncryptUtil;
import kr.co.mindone.intelligent.common.encrypt.JWTSecret;
import kr.co.mindone.intelligent.exception.exception.AlreadyUserException;
import kr.co.mindone.intelligent.exception.exception.PasswordIncorrectException;
import kr.co.mindone.intelligent.user.mapper.AuthMapper;
import kr.co.mindone.intelligent.user.mapper.LoginMapper;
import kr.co.mindone.intelligent.user.vo.AuthInfo;
import kr.co.mindone.intelligent.user.vo.UserInfo;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.nio.file.attribute.UserPrincipalNotFoundException;
import java.util.List;
import java.util.Objects;

@Service
@Slf4j
@AllArgsConstructor
public class LoginService {
    LoginMapper loginMapper;
    AuthMapper authMapper;
    JWTSecret jwtSecret;
    public List<UserInfo> getUsers(){
        return loginMapper.getUsers();
    }

    public List<AuthInfo> getAuth(){
        return authMapper.getAuthList();
    }

    public int saveUserInfo(UserInfo userInfo) throws PasswordIncorrectException, AlreadyUserException {
        if(userInfo.user_pwd != null && !Objects.equals(userInfo.user_pwd, "")){
            UserInfo loginUser = loginMapper.getUser(userInfo.user_id);
            if(loginUser == null){
                userInfo.salt_key = EncryptUtil.getSalt();
                userInfo.user_pwd = EncryptUtil.encryptSHA256(userInfo.user_pwd, userInfo.salt_key);
            }else{
                throw new AlreadyUserException(userInfo.user_id);
            }
        }else{
            throw new PasswordIncorrectException();
        }
        log.debug("saveUserInfo");
        return loginMapper.saveUserInfo(userInfo);
    }

	public int updateUserInfo(UserInfo userInfo) throws UserPrincipalNotFoundException {
        UserInfo loginUser = loginMapper.getUser(userInfo.user_id);
        if(loginUser !=null){
            userInfo.user_pwd = loginUser.user_pwd;
            userInfo.salt_key = loginUser.salt_key;
            return loginMapper.saveUserInfo(userInfo);
        }else {
            throw new UserPrincipalNotFoundException(userInfo.user_id);
        }
	}
	public String login(UserInfo userInfo) throws Exception{
        UserInfo loginUser = loginMapper.getUser(userInfo.user_id);
        if(loginUser !=null){
            loginMapper.tryLogin(loginUser);
            String wrotePwd = EncryptUtil.encryptSHA256(userInfo.user_pwd, loginUser.salt_key);
            if(loginUser.user_pwd.equals(wrotePwd)){
                loginMapper.login(loginUser);
                return jwtSecret.makeJwtToken(loginUser);
            }else{
                throw new PasswordIncorrectException();
            }
        }else {
            throw new UserPrincipalNotFoundException(userInfo.user_id);
        }
	}

    public String refreshToken(String token) {
        return jwtSecret.refreshToken(token);
    }
}
