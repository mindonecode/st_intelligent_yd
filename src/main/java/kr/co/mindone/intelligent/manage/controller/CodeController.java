package kr.co.mindone.intelligent.manage.controller;
import com.google.gson.Gson;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import kr.co.mindone.intelligent.common.base.BaseContoller;
import kr.co.mindone.intelligent.common.config.response.ResponseMessage;
import kr.co.mindone.intelligent.common.config.response.ResponseObject;
import kr.co.mindone.intelligent.manage.service.CodeService;
import kr.co.mindone.intelligent.manage.service.MenuService;
import kr.co.mindone.intelligent.manage.vo.CodeInfo;
import kr.co.mindone.intelligent.manage.vo.MenuVo;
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
    MenuService menuService;

//    코드관리 시작
    @ApiOperation(
            value = "그룹코드 출력",
            notes = "그룹코드 관리"
    )
    @GetMapping("/getCommonCode")
    public ResponseObject getCommonCode(){
        List<CodeInfo> list = codeService.getCommonCode();
        System.out.println(list);
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,list);
    }
    @ApiOperation(
            value = "상세 공통코드 출력",
            notes = "상세 공통코드 관리"
    )
    @GetMapping("/getDetailCommonCode")
    public ResponseObject getDetailCommonCode(){
        List<CodeInfo> list = codeService.getDetailCommonCode();
        System.out.println(list);
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,list);
    }

    @ApiOperation(
            value = "상세 공통코드 추가 및 수정",
            notes = "상세 공통코드 INSERT(UPSERT 주석)"
    )
    @PostMapping("/setCommonCode")
    public ResponseObject setCommonCode(@RequestBody CodeInfo codeInfo){
        codeService.setCommonCode(codeInfo);
        String codeInfoJson = new Gson().toJson(codeInfo);
        return makeSuccessObj(ResponseMessage.INSERT_SUCCESS,codeInfoJson);
    }

    @ApiOperation(
            value = "그룹코드 추가 및 수정",
            notes = "그룹코드 INSERT(UPSERT 주석)"
    )
    @PostMapping("/setGroupCommonCode")
    public ResponseObject setGroupCommonCode(@RequestBody CodeInfo codeInfo){
        codeService.setGroupCommonCode(codeInfo);
        String groupCodeInfoJson = new Gson().toJson(codeInfo);
        return makeSuccessObj(ResponseMessage.INSERT_SUCCESS,groupCodeInfoJson);
    }

    @ApiOperation(
            value = "상세 공통코드 삭제",
            notes = "상세 공통코드 DELETE"
    )
    @DeleteMapping("/deleteCommonCode")
    public @ResponseBody ResponseObject deleteCommonCode(@RequestBody CodeInfo codeInfo) throws NullPointerException {
        int insertCnt = codeService.deleteCommonCode(codeInfo);
        return makeSuccessObj(ResponseMessage.DELETE_SUCCESS, "delete complete");
    }
    @ApiOperation(
            value = "그룹코드 삭제",
            notes = "그룹코드 DELETE"
    )
    @DeleteMapping("/deleteDetailCommonCode")
    public @ResponseBody ResponseObject deleteDetailCommonCode(@RequestBody CodeInfo codeInfo) throws NullPointerException {
        int insertCnt = codeService.deleteDetailCommonCode(codeInfo);
        return makeSuccessObj(ResponseMessage.DELETE_SUCCESS, "delete complete");
    }
    //코드관리 끝

    //메뉴관리 시작
    @ApiOperation(
            value = "메뉴 목록 출력",
            notes = "메뉴 목록 관리"
    )
    @GetMapping("/getMenuList")
    public ResponseObject getMenuList(){
        List<MenuVo> list = menuService.getMenuList();
        System.out.println(list);
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,list);
    }
    @ApiOperation(
            value = "프로그램 목록 출력",
            notes = "프로그램 목록 관리"
    )
    @GetMapping("/getProgmList")
    public ResponseObject getProgmList(){
        List<MenuVo> list = menuService.getProgmList();
        System.out.println(list);
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,list);
    }

    @ApiOperation(
            value = "메뉴 목록 추가 및 수정",
            notes = "메뉴 목록 INSERT"
    )
    @PostMapping("/setMenuList")
    public ResponseObject setMenuList(@RequestBody MenuVo menuVo){
        menuService.setMenuList(menuVo);
        String menuListJson = new Gson().toJson(menuVo);
        return makeSuccessObj(ResponseMessage.INSERT_SUCCESS,menuListJson);
    }

    @ApiOperation(
            value = "프로그램 목록 추가 및 수정",
            notes = "프로그램 목록 INSERT"
    )
    @PostMapping("/setProgmList")
    public ResponseObject setProgmList(@RequestBody MenuVo menuVo){
        menuService.setProgmList(menuVo);
        String progmListInfoJson = new Gson().toJson(menuVo);
        return makeSuccessObj(ResponseMessage.INSERT_SUCCESS,progmListInfoJson);
    }

    @ApiOperation(
            value = "메뉴 목록 삭제",
            notes = "메뉴 목록 DELETE"
    )
    @DeleteMapping("/deleteMenuList")
    public @ResponseBody ResponseObject deleteMenuList(@RequestBody MenuVo menuVo) throws NullPointerException {
        int insertCnt = menuService.deleteMenuList(menuVo);
        return makeSuccessObj(ResponseMessage.DELETE_SUCCESS, "delete complete");
    }
    @ApiOperation(
            value = "프로그램 목록 삭제",
            notes = "프로그램 목록 DELETE"
    )
    @DeleteMapping("/deleteProgmList")
    public @ResponseBody ResponseObject deleteProgmList(@RequestBody MenuVo menuVo) throws NullPointerException {
        int insertCnt = menuService.deleteProgmList(menuVo);
        return makeSuccessObj(ResponseMessage.DELETE_SUCCESS, "delete complete");
    }
    //메뉴관리 끝

}
