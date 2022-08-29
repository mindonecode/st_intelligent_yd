package kr.co.mindone.intelligent.user.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import kr.co.mindone.intelligent.common.base.BaseContoller;
import kr.co.mindone.intelligent.common.config.response.ResponseMessage;
import kr.co.mindone.intelligent.common.config.response.ResponseObject;
import kr.co.mindone.intelligent.user.service.LoginHistService;
import kr.co.mindone.intelligent.user.vo.LoginHist;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Api(tags = "LoginHistory")
@AllArgsConstructor
@Slf4j
@RestController
@RequestMapping("loginHist")
public class LoginHistController extends BaseContoller {
    LoginHistService loginHistService;

    @ApiOperation(
            value = "유저 로그인 사용자 전체 리스트 날짜 내림차순 출력",
            notes = "CRUD 기본 출력, 로그인 기록 전체 리스트 출력"
    )
    @GetMapping("/getLoginHistList")
    public ResponseObject getLoginHistList(){
        List<LoginHist> list = loginHistService.getLoginHistList();
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, list);
    }
}
