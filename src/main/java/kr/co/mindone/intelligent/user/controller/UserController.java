package kr.co.mindone.intelligent.user.controller;

import com.google.gson.Gson;
import io.jsonwebtoken.JwtException;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import kr.co.mindone.intelligent.common.base.BaseContoller;
import kr.co.mindone.intelligent.common.config.response.ResponseMessage;
import kr.co.mindone.intelligent.common.config.response.ResponseObject;
import kr.co.mindone.intelligent.exception.exception.AlreadyUserException;
import kr.co.mindone.intelligent.exception.exception.PasswordIncorrectException;
import kr.co.mindone.intelligent.user.service.LoginService;
import kr.co.mindone.intelligent.user.vo.AuthInfo;
import kr.co.mindone.intelligent.user.vo.AuthMenuInfo;
import kr.co.mindone.intelligent.user.vo.UserInfo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.nio.file.attribute.UserPrincipalNotFoundException;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;

@RestController
@Slf4j
@RequestMapping("user")
@Api( tags = "User")
public class UserController extends BaseContoller {
    @Autowired
    LoginService loginService;

    @Autowired
    private HttpServletRequest req;

    @ApiOperation(
            value = "hello, checker",
            notes = "hello world swagger check with jwt"
    )
    @GetMapping("/checker")
    public ResponseObject<String> main() throws NullPointerException {
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, "main checker");
    }

    @ApiOperation(
            value = "로그인 API",
            notes = "로그인 완료 후 token을 발급 받는 함수"
    )
    @ApiResponse(responseCode = "200", description = "로그인 완료시 jwt 토큰 발행.")
    @PostMapping("login")
    public ResponseObject<HashMap<String, String>> login(@RequestBody UserInfo userInfo) throws UserPrincipalNotFoundException, PasswordIncorrectException, AlreadyUserException {
        String token = loginService.login(req, userInfo);
        HashMap<String, String> map = new HashMap<>();
        map.put("token", token);
        return makeSuccessObj(ResponseMessage.LOGIN_SUCCESS, map);
    }

    @ApiOperation(
            value = "auth 코드정보를 전달하는 API",
            notes = "auth 코드를 알려주어 회원가입 및 회원정보 수정에서 사용할 수 있도록 정보 전달."
    )
    @GetMapping("auth")
    public ResponseObject<List<AuthInfo>> getAuths() {
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, loginService.getAuth());
    }
    @ApiOperation(
            value = "auth 코드정보를 전달하는 API",
            notes = "auth 코드를 알려주어 회원가입 및 회원정보 수정에서 사용할 수 있도록 정보 전달."
    )
    @GetMapping("users")
    public ResponseObject<List<UserInfo>> getUsers(@RequestHeader HttpHeaders req) {
        List<String> headers = req.get(HttpHeaders.AUTHORIZATION);
//        log.debug("users");
        if(headers!=null && headers.size()>0){
            String token = headers.get(0);
            return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, loginService.getUsers(token));
        }else{
            throw new JwtException(ResponseMessage.UNAUTHORIZED);
        }
    }

    @ApiOperation(
            value = "관리자가 유저정보 등록하는 API",
            notes = "관리자가 유저 정보를 직접 입력해서 넣을때 사용하는 API로 유저에 대한 기본 정보는 꼭 입력해야 한다."
    )
    @PostMapping("register")
    public ResponseObject<String> register(@RequestHeader HttpHeaders req, @RequestBody UserInfo userInfo) throws SQLException, NullPointerException, PasswordIncorrectException, AlreadyUserException {
        List<String> headers = req.get(HttpHeaders.AUTHORIZATION);
        if(headers!=null && headers.size()>0){
            String token = headers.get(0);
            loginService.saveUserInfo(userInfo,token);
            userInfo.user_pwd = null;
            userInfo.salt_key = null;
            String userJson = new Gson().toJson(userInfo);
//            log.info(ResponseMessage.INSERT_SUCCESS + " "+userJson);
            return makeSuccessObj(ResponseMessage.INSERT_SUCCESS, userJson);
        }else{
            throw new SQLException(ResponseMessage.INSERT_FAILURE);
        }
    }

    @ApiOperation(
            value = "유저정보 수정 API",
            notes = "유저에 대한 정보가 수정 될때 사용하는 API"
    )
    @PutMapping("user")
    public @ResponseBody ResponseObject<String> update(@RequestHeader HttpHeaders req, @RequestBody UserInfo userInfo) throws NullPointerException, UserPrincipalNotFoundException {
        List<String> headers = req.get(HttpHeaders.AUTHORIZATION);
        if(headers!=null&&headers.size()>0){
            String token = headers.get(0);
            loginService.updateUserInfo(userInfo,token);
            return makeSuccessObj(ResponseMessage.INSERT_SUCCESS, "update complete");
        }
        else{
            throw new JwtException(ResponseMessage.UNAUTHORIZED);
        }
    }

    @DeleteMapping("delete")
    public @ResponseBody ResponseObject<String> delete(@RequestHeader HttpHeaders req, @RequestBody UserInfo userInfo) throws NullPointerException, UserPrincipalNotFoundException {
        List<String> headers = req.get(HttpHeaders.AUTHORIZATION);
        if(headers!=null&&headers.size()>0){
            String token = headers.get(0);
            loginService.deleteUserInfo(userInfo,token);
            return makeSuccessObj(ResponseMessage.DELETE_SUCCESS, "delete complete");
        }else{
            throw new JwtException(ResponseMessage.UNAUTHORIZED);
        }
    }

    @GetMapping("refreshToken")
    public @ResponseBody ResponseObject<HashMap<String, String>> refreshToken(@RequestHeader HttpHeaders req) {
        List<String> headers = req.get(HttpHeaders.AUTHORIZATION);
        if(headers!=null&&headers.size()>0){
            String token = headers.get(0);
//            log.debug("refreshToken : " +token);
            token = loginService.refreshToken(token);
            HashMap<String, String> map = new HashMap<>();
            map.put("token", token);
            return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, map);
        }else{
            throw new JwtException(ResponseMessage.UNAUTHORIZED);
        }
    }

    @GetMapping("logout")
    public @ResponseBody ResponseObject<String> logout(@RequestHeader HttpHeaders req) {
        List<String> headers = req.get(HttpHeaders.AUTHORIZATION);
        if(headers!=null&&headers.size()>0){
            String token = headers.get(0);
            loginService.logout(token);
            return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, ResponseMessage.LOGOUT_SUCCESS);
        }else{
            throw new JwtException(ResponseMessage.UNAUTHORIZED);
        }
    }

    @ApiOperation(
            value = "로그인한 유저의 토큰에서 ID 받아온 API",
            notes = "데이터 수정시 로그인한 ID정보가 필요할 때 사용하는 API"
    )
    @GetMapping("tokenUserCheck")
    public @ResponseBody ResponseObject<HashMap<String,Object>> tokenUserCheck(@RequestHeader HttpHeaders req){
        List<String> headers = req.get(HttpHeaders.AUTHORIZATION);
        if(headers!=null&&headers.size()>0){
            String token = headers.get(0);

            return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, loginService.tokenUserCheck(token));
        }else{
            throw new JwtException(ResponseMessage.UNAUTHORIZED);
        }
    }
    @ApiOperation(
            value = "시스템 관리 로그인 API",
            notes = "시스템 관리 로그인 완료 후 user_id 반환"
    )
    @ApiResponse(responseCode = "200", description = "로그인 완료시 user_id 반환.")
    @PostMapping("systemLogin")
    public ResponseObject<HashMap<String, String>> systemLogin(@RequestBody UserInfo userInfo) throws UserPrincipalNotFoundException, PasswordIncorrectException {
        String system_user = loginService.systemLogin(req, userInfo);
        HashMap<String, String> map = new HashMap<>();
        map.put("system_user", system_user);
        return makeSuccessObj(ResponseMessage.LOGIN_SUCCESS, map);
    }
}
