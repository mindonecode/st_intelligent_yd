package kr.co.mindone.intelligent.manage.controller;
import com.google.gson.Gson;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import kr.co.mindone.intelligent.common.base.BaseContoller;
import kr.co.mindone.intelligent.common.config.response.ResponseMessage;
import kr.co.mindone.intelligent.common.config.response.ResponseObject;
import kr.co.mindone.intelligent.manage.service.CodeService;
import kr.co.mindone.intelligent.manage.vo.CodeInfo;
import kr.co.mindone.intelligent.prediction.vo.PreSettling;
import kr.co.mindone.intelligent.user.vo.UserInfo;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Delete;
import org.springframework.web.bind.annotation.*;

import java.nio.file.attribute.UserPrincipalNotFoundException;
import java.util.List;

@Slf4j
@Api(tags = "Manage")
@RequestMapping("mng")
@RestController
@AllArgsConstructor
public class CodeController extends BaseContoller {
    CodeService codeService;

    @ApiOperation(
            value = "공통코드 출력",
            notes = "공통코드 관리"
    )
    @GetMapping("/getCommonCode")
    public ResponseObject getCommonCode(){
        List<CodeInfo> list = codeService.getCommonCode();
        System.out.println(list);
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,list);
    }
    @GetMapping("/getDetailCommonCode")
    public ResponseObject getDetailCommonCode(){
        List<CodeInfo> list = codeService.getDetailCommonCode();
        System.out.println(list);
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,list);
    }

    @PostMapping("/setCommonCode")
    public ResponseObject setCommonCode(@RequestBody CodeInfo codeInfo){
        codeService.setCommonCode(codeInfo);
        String codeInfoJson = new Gson().toJson(codeInfo);
        return makeSuccessObj(ResponseMessage.INSERT_SUCCESS,codeInfoJson);
    }
    @PostMapping("/setGroupCommonCode")
    public ResponseObject setGroupCommonCode(@RequestBody CodeInfo codeInfo){
        codeService.setGroupCommonCode(codeInfo);
        String groupCodeInfoJson = new Gson().toJson(codeInfo);
        return makeSuccessObj(ResponseMessage.INSERT_SUCCESS,groupCodeInfoJson);
    }
    @DeleteMapping("/deleteCommonCode")
    public @ResponseBody ResponseObject deleteCommonCode(@RequestBody CodeInfo codeInfo) throws NullPointerException {
        int insertCnt = codeService.deleteCommonCode(codeInfo);
        return makeSuccessObj(ResponseMessage.DELETE_SUCCESS, "delete complete");
    }
    @DeleteMapping("/deleteDetailCommonCode")
    public @ResponseBody ResponseObject deleteDetailCommonCode(@RequestBody CodeInfo codeInfo) throws NullPointerException {
        int insertCnt = codeService.deleteDetailCommonCode(codeInfo);
        return makeSuccessObj(ResponseMessage.DELETE_SUCCESS, "delete complete");
    }

}
