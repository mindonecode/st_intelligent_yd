package kr.co.mindone.intelligent.user.controller;

import com.google.gson.Gson;
import io.jsonwebtoken.JwtException;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import kr.co.mindone.intelligent.common.config.response.ResponseMessage;
import kr.co.mindone.intelligent.common.config.response.ResponseObject;
import kr.co.mindone.intelligent.exception.exception.AlreadyUserException;
import kr.co.mindone.intelligent.exception.exception.PasswordIncorrectException;
import kr.co.mindone.intelligent.user.service.LoginService;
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

import static org.springframework.http.HttpHeaders.AUTHORIZATION;

@RestController
@Slf4j
@RequestMapping("user")
@Api( tags = "User")
public class UserController {
    @Autowired
    LoginService loginService;

    @Autowired
    private HttpServletRequest req;

    @ApiOperation(
            value = "hello, checker",
            notes = "hello world swagger check with jwt"
    )
    @GetMapping("/")
    public ResponseObject main() throws NullPointerException {
        ResponseObject responseObject = new ResponseObject();
        responseObject.setCode(200);
        responseObject.setMessage(ResponseMessage.SELECT_SUCCESS);
        responseObject.setData("main checker");
        return responseObject;
    }

    @ApiOperation(
            value = "로그인 API",
            notes = "로그인 완료 후 token을 발급 받는 함수"
    )
    @ApiResponse(responseCode = "200", description = "로그인 완료시 jwt 토큰 발행.")
    @PostMapping("login")
    public ResponseObject login(@RequestBody UserInfo userInfo) throws Exception {
        String token = loginService.login(req, userInfo);
        ResponseObject responseObject = new ResponseObject();
        responseObject.setCode(200);
        responseObject.setMessage(ResponseMessage.LOGIN_SUCCESS);
        HashMap<String, String> map = new HashMap<>();
        map.put("token", token);
        responseObject.setData(map);
        return responseObject;
    }

    @ApiOperation(
            value = "auth 코드정보를 전달하는 API",
            notes = "auth 코드를 알려주어 회원가입 및 회원정보 수정에서 사용할 수 있도록 정보 전달."
    )
    @GetMapping("auth")
    public ResponseObject getAuths() {
        ResponseObject responseObject = new ResponseObject();
        responseObject.setCode(200);
        responseObject.setMessage(ResponseMessage.SELECT_SUCCESS);
        responseObject.setData(loginService.getAuth());
        return responseObject;
    }
    @ApiOperation(
            value = "auth 코드정보를 전달하는 API",
            notes = "auth 코드를 알려주어 회원가입 및 회원정보 수정에서 사용할 수 있도록 정보 전달."
    )
    @GetMapping("users")
    public ResponseObject getUsers() {
        log.debug("users");
        ResponseObject responseObject = new ResponseObject();
        responseObject.setCode(200);
        responseObject.setMessage(ResponseMessage.SELECT_SUCCESS);
        responseObject.setData(loginService.getUsers());
        return responseObject;
    }

    @ApiOperation(
            value = "관리자가 유저정보 등록하는 API",
            notes = "관리자가 유저 정보를 직접 입력해서 넣을때 사용하는 API로 유저에 대한 기본 정보는 꼭 입력해야 한다."
    )
    @PostMapping("register")
    public ResponseObject register(@RequestBody UserInfo userInfo) throws SQLException, NullPointerException, PasswordIncorrectException, AlreadyUserException {
        int insertCnt = loginService.saveUserInfo(userInfo);
        log.debug("register : "+insertCnt);
        if(insertCnt>0){
            userInfo.user_pwd = null;
            userInfo.salt_key = null;
            String userJson = new Gson().toJson(userInfo);
            log.info(ResponseMessage.INSERT_SUCCESS + " "+userJson);
            ResponseObject responseObject = new ResponseObject();
            responseObject.setCode(200);
            responseObject.setMessage(ResponseMessage.INSERT_SUCCESS);
            responseObject.setData(userJson);
            return responseObject;
        }else{
            throw new SQLException(ResponseMessage.INSERT_FAILURE);
        }
    }

    @ApiOperation(
            value = "유저정보 수정 API",
            notes = "유저에 대한 정보가 수정 될때 사용하는 API"
    )
    @PutMapping("user")
    public @ResponseBody ResponseObject update(@RequestBody UserInfo userInfo) throws NullPointerException, UserPrincipalNotFoundException {
        log.debug("userInfoStr : "+new Gson().toJson(userInfo));
        int insertCnt = loginService.updateUserInfo(userInfo);
        log.debug("register : "+insertCnt);
        ResponseObject responseObject = new ResponseObject();
        responseObject.setCode(200);
        responseObject.setMessage(ResponseMessage.SELECT_SUCCESS);
        responseObject.setData("update complete");
        return responseObject;
    }
    @GetMapping("refreshToken")
    public @ResponseBody ResponseObject refreshToken(@RequestHeader HttpHeaders req) {
        List<String> headers = req.get(HttpHeaders.AUTHORIZATION);
        if(headers!=null&&headers.size()>0){
            String token = headers.get(0);
            log.debug("refreshToken : " +token);
            token = loginService.refreshToken(token);
            ResponseObject responseObject = new ResponseObject();
            responseObject.setCode(200);
            responseObject.setMessage(ResponseMessage.SELECT_SUCCESS);
            HashMap<String, String> map = new HashMap<>();
            map.put("token", token);
            responseObject.setData(map);
            return responseObject;
        }else{
            throw new JwtException(ResponseMessage.UNAUTHORIZED);
        }
    }

    @GetMapping("logout")
    public @ResponseBody ResponseObject logout(@RequestHeader HttpHeaders req) {
        List<String> headers = req.get(HttpHeaders.AUTHORIZATION);
        if(headers!=null&&headers.size()>0){
            String token = headers.get(0);
            loginService.logout(token);
            ResponseObject responseObject = new ResponseObject();
            responseObject.setCode(200);
            responseObject.setMessage(ResponseMessage.SELECT_SUCCESS);
            responseObject.setData(ResponseMessage.LOGOUT_SUCCESS);
            return responseObject;
        }else{
            throw new JwtException(ResponseMessage.UNAUTHORIZED);
        }
    }
}
