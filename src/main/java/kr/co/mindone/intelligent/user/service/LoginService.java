package kr.co.mindone.intelligent.user.service;

import kr.co.mindone.intelligent.common.config.response.ResponseMessage;
import kr.co.mindone.intelligent.common.encrypt.EncryptUtil;
import kr.co.mindone.intelligent.common.encrypt.JWTSecret;
import kr.co.mindone.intelligent.common.util.NetworkUtil;
import kr.co.mindone.intelligent.exception.exception.AlreadyUserException;
import kr.co.mindone.intelligent.exception.exception.PasswordIncorrectException;
import kr.co.mindone.intelligent.user.mapper.AuthMapper;
import kr.co.mindone.intelligent.user.mapper.LoginHistMapper;
import kr.co.mindone.intelligent.user.mapper.LoginMapper;
import kr.co.mindone.intelligent.user.vo.AuthInfo;
import kr.co.mindone.intelligent.user.vo.AuthMenuInfo;
import kr.co.mindone.intelligent.user.vo.LoginHist;
import kr.co.mindone.intelligent.user.vo.UserInfo;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.PermissionDeniedDataAccessException;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import java.nio.file.attribute.UserPrincipalNotFoundException;
import java.util.*;

@Service
@Slf4j
@AllArgsConstructor
public class LoginService {
    LoginMapper loginMapper;
    LoginHistMapper loginHistMapper;
    AuthMapper authMapper;
    JWTSecret jwtSecret;
    private static final String MENU_CODE = "FN-CU-003";
    private static final int MAX_LOGIN = 1000;

    public List<UserInfo> getUsers(String token){
        UserInfo loginUser = jwtSecret.getUserInfoFromToken(token);
        AuthMenuInfo authMenuInfo = authMapper.getAuthMenu(loginUser.auth_cd, MENU_CODE);
        List<UserInfo> returnUsers = new ArrayList<>();
        if(loginUser !=null && authMenuInfo.select_yn.equals("y")){
            returnUsers = loginMapper.getUsers();
        }else {
            returnUsers.add(loginMapper.getUser(loginUser.user_id));
            //throw new UserPrincipalNotFoundException(userInfo.user_id);
//            throw new PermissionDeniedDataAccessException(ResponseMessage.FORBIDDEN, null);
        }
        return returnUsers;
    }

    public List<AuthInfo> getAuth(){
        return authMapper.getAuthList();
    }

    public int saveUserInfo(UserInfo userInfo, String token) throws PasswordIncorrectException, AlreadyUserException {
        UserInfo loginUserInfo = jwtSecret.getUserInfoFromToken(token);
        AuthMenuInfo authMenuInfo = authMapper.getAuthMenu(loginUserInfo.auth_cd, MENU_CODE);
        if(userInfo.user_pwd != null && !Objects.equals(userInfo.user_pwd, "")){
            UserInfo loginUser = loginMapper.getUser(userInfo.user_id);
            if(loginUser == null){
                userInfo.salt_key = EncryptUtil.getSalt();
                byte[] decodedBytes = Base64.getDecoder().decode(userInfo.user_pwd); // Base64 디코딩
                userInfo.user_pwd = new String(decodedBytes);
                userInfo.user_pwd = EncryptUtil.encryptSHA256(userInfo.user_pwd, userInfo.salt_key);
            }else{
                throw new AlreadyUserException(userInfo.user_id);
            }
        }else{
            throw new PasswordIncorrectException(userInfo.user_id);
        }
//        log.debug("saveUserInfo");
        if(loginUserInfo !=null && authMenuInfo.insert_yn.equals("y")){
            return loginMapper.saveUserInfo(userInfo);
        }else {
            //throw new UserPrincipalNotFoundException(userInfo.user_id);
            throw new PermissionDeniedDataAccessException(ResponseMessage.FORBIDDEN, null);
        }
    }

	public int updateUserInfo(UserInfo userInfo, String token) throws UserPrincipalNotFoundException {
        if(userInfo == null ||token == null){
            throw new NullPointerException(ResponseMessage.NO_CONTENT);
        }
        UserInfo loginUser = loginMapper.getUser(userInfo.user_id);
        UserInfo loginUserInfo = jwtSecret.getUserInfoFromToken(token);
        if(loginUserInfo == null){
            throw new NullPointerException(ResponseMessage.NO_CONTENT);
        }
        AuthMenuInfo authMenuInfo = authMapper.getAuthMenu(loginUserInfo.auth_cd, MENU_CODE);

        if(loginUser == null || authMenuInfo == null){
            throw new NullPointerException(ResponseMessage.NO_CONTENT);
        }

        if(loginUser !=null && authMenuInfo.update_yn.equals("y")){
            userInfo.salt_key = EncryptUtil.getSalt();
            byte[] decodedBytes = Base64.getDecoder().decode(userInfo.user_pwd); // Base64 디코딩
            userInfo.user_pwd = new String(decodedBytes);
            userInfo.user_pwd = EncryptUtil.encryptSHA256(userInfo.user_pwd, userInfo.salt_key);
            return loginMapper.saveUserInfo(userInfo);
        }else {
            //throw new UserPrincipalNotFoundException(userInfo.user_id);
            throw new PermissionDeniedDataAccessException(ResponseMessage.FORBIDDEN, null);
        }
	}

    public int deleteUserInfo(UserInfo userInfo, String token) throws UserPrincipalNotFoundException {
        UserInfo loginUser = jwtSecret.getUserInfoFromToken(token);
        AuthMenuInfo authMenuInfo = authMapper.getAuthMenu(loginUser.auth_cd, MENU_CODE);
        if(loginUser !=null && authMenuInfo.delete_yn.equals("y")){
            return loginMapper.deleteUserInfo(userInfo);
        }else {
            //throw new UserPrincipalNotFoundException(userInfo.user_id);
            throw new PermissionDeniedDataAccessException(ResponseMessage.FORBIDDEN, null);
        }
    }
	public String login(HttpServletRequest req, UserInfo userInfo) throws PasswordIncorrectException, UserPrincipalNotFoundException, AlreadyUserException {
        UserInfo loginUser = loginMapper.getUser(userInfo.user_id);
        if(loginUser !=null){
            int loginCnt = loginHistMapper.getLoginHist(loginUser.user_id);
            if(loginCnt >MAX_LOGIN){
                LoginHist loginHist = new LoginHist();
                loginHist.user_id=loginUser.user_id;
                loginHist.login_ip = NetworkUtil.getIp(req);
                loginMapper.loginHist(loginHist);
                throw new AlreadyUserException(userInfo.user_id);
            }
            loginMapper.tryLogin(loginUser);
            byte[] decodedBytes = Base64.getDecoder().decode(userInfo.user_pwd); // Base64 디코딩
            userInfo.user_pwd = new String(decodedBytes);
            String wrotePwd = EncryptUtil.encryptSHA256(userInfo.user_pwd, loginUser.salt_key);
            if(loginUser.user_pwd.equals(wrotePwd)){
                loginMapper.login(loginUser);
                LoginHist loginHist = new LoginHist();
                loginHist.user_id=loginUser.user_id;
                loginHist.login_ip = NetworkUtil.getIp(req);
//                log.debug("login_ip : "+loginHist.login_ip);
                loginMapper.loginHist(loginHist);
                return jwtSecret.makeJwtToken(loginUser);
            }else{
                LoginHist loginHist = new LoginHist();
                loginHist.user_id=loginUser.user_id;
                loginHist.login_ip = NetworkUtil.getIp(req);
                loginMapper.loginHist(loginHist);
                throw new PasswordIncorrectException(userInfo.user_id);
            }
        }else {
            LoginHist loginHist = new LoginHist();
            loginHist.user_id=loginUser.user_id;
            loginHist.login_ip = NetworkUtil.getIp(req);
            loginMapper.loginHist(loginHist);
            throw new UserPrincipalNotFoundException(userInfo.user_id);
        }
	}

    public int logout(String token){
        if(token == null){
            throw new NullPointerException(ResponseMessage.NO_CONTENT);
        }
        UserInfo userInfo = jwtSecret.getUserInfoFromToken(token);
        LoginHist loginHist = new LoginHist();
        loginHist.user_id = userInfo.user_id;
        return loginMapper.logoutHist(loginHist);
    }

    public String refreshToken(String token) {
        if(token == null){
            throw new NullPointerException(ResponseMessage.NO_CONTENT);
        }
        return jwtSecret.refreshToken(token);
    }

    public HashMap<String, Object> tokenUserCheck(String token) {
        UserInfo loginUser = jwtSecret.getUserInfoFromToken(token);
        AuthMenuInfo authMenuInfo = authMapper.getAuthMenu(loginUser.auth_cd, MENU_CODE);
        HashMap<String, Object> userAuth = new HashMap<>();
        userAuth.put("select", authMenuInfo.select_yn);
        userAuth.put("insert", authMenuInfo.insert_yn);
        userAuth.put("update", authMenuInfo.update_yn);
        userAuth.put("delete", authMenuInfo.delete_yn);
        userAuth.put("userInfo", loginUser);
        return userAuth;
    }
    public String systemLogin(HttpServletRequest req, UserInfo userInfo) throws PasswordIncorrectException, UserPrincipalNotFoundException {
        UserInfo loginUser = loginMapper.getUser(userInfo.user_id);
        if(loginUser !=null){
            loginMapper.tryLogin(loginUser);
            byte[] decodedBytes = Base64.getDecoder().decode(userInfo.user_pwd); // Base64 디코딩
            userInfo.user_pwd = new String(decodedBytes);
            String wrotePwd = EncryptUtil.encryptSHA256(userInfo.user_pwd, loginUser.salt_key);
            if(loginUser.user_pwd.equals(wrotePwd)){
                loginMapper.login(loginUser);
                return userInfo.user_id;
            }else{
                throw new PasswordIncorrectException(userInfo.user_id);
            }
        }else {
            throw new UserPrincipalNotFoundException(userInfo.user_id);
        }
    }
}
