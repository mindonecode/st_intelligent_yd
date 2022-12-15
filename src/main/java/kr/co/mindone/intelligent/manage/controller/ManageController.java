package kr.co.mindone.intelligent.manage.controller;
import com.google.gson.Gson;
import io.jsonwebtoken.JwtException;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import kr.co.mindone.intelligent.common.base.BaseContoller;
import kr.co.mindone.intelligent.common.config.response.ResponseMessage;
import kr.co.mindone.intelligent.common.config.response.ResponseObject;
import kr.co.mindone.intelligent.common.encrypt.JWTSecret;
import kr.co.mindone.intelligent.manage.service.*;
import kr.co.mindone.intelligent.manage.vo.*;
import kr.co.mindone.intelligent.user.vo.UserInfo;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@Api(tags = "Manage")
@RequestMapping("mng")
@RestController
@AllArgsConstructor
public class ManageController extends BaseContoller {
    CodeService codeService;
    MenuService menuService;
    UserService userService;
    FcltyService fcltyService;
    AlarmService alarmService;

//    코드관리 시작
    @ApiOperation(
            value = "그룹코드 출력",
            notes = "그룹코드 관리"
    )
    @GetMapping("/getCommonCode")
    public ResponseObject<List<CodeInfo>> getCommonCode(){
        List<CodeInfo> list = codeService.getCommonCode();
        System.out.println(list);
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,list);
    }
    @ApiOperation(
            value = "상세 공통코드 출력",
            notes = "상세 공통코드 관리"
    )
    @GetMapping("/getDetailCommonCode/{grp_cd}")
    public ResponseObject<List<CodeInfo>> getDetailCommonCode(@PathVariable String grp_cd){
        List<CodeInfo> list = codeService.getDetailCommonCode(grp_cd);
        System.out.println(list);
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,list);
    }

    @ApiOperation(
            value = "상세 공통코드 추가 및 수정",
            notes = "상세 공통코드 INSERT(UPSERT 주석)"
    )
    @PostMapping("/setCommonCode")
    public ResponseObject<String> setCommonCode(@RequestBody CodeInfo codeInfo){
        codeService.setCommonCode(codeInfo);
        String codeInfoJson = new Gson().toJson(codeInfo);
        return makeSuccessObj(ResponseMessage.INSERT_SUCCESS,codeInfoJson);
    }

    @ApiOperation(
            value = "작업 일지 이력",
            notes = "작업 일지 이력 select"
    )
    @GetMapping("/getWorkingList/{cmmn_cd}")
    public ResponseObject<List<WorkingVo>> getWorkingList(@PathVariable String cmmn_cd){
        List<WorkingVo> list =alarmService.getworkingHistory(cmmn_cd);
        return makeSuccessObj(ResponseMessage.INSERT_SUCCESS,list);
    }

    @ApiOperation(
            value = "작업 일지 추가",
            notes = "작업 일지 추가 insert"
    )
    @PostMapping("/PostWorkingList")
    public ResponseObject<String> PostWorkingList(@RequestBody List<WorkingVo> workingVoList){


        alarmService.PostWorkingList(workingVoList);
        return makeSuccessObj(ResponseMessage.INSERT_SUCCESS, "ok");
    }

    @ApiOperation(
            value = "작업 일지 수정",
            notes = "작업 일지 수정 update"
    )
    @PostMapping("/PostWorkingListForUpdate")
    public ResponseObject<String> PostWorkingListForUpdate(@RequestBody List<WorkingVo> workingVoList){

        System.out.println("workingVoList = " + workingVoList);
        System.out.println("----------------------------------------------------------------------");
        alarmService.PostWorkingListForUpdate(workingVoList);
        return makeSuccessObj(ResponseMessage.INSERT_SUCCESS, "ok");
    }


    @ApiOperation(
            value = "그룹코드 추가 및 수정",
            notes = "그룹코드 INSERT(UPSERT 주석)"
    )
    @PostMapping("/setGroupCommonCode")
    public ResponseObject<String> setGroupCommonCode(@RequestBody CodeInfo codeInfo){
        codeService.setGroupCommonCode(codeInfo);
        String groupCodeInfoJson = new Gson().toJson(codeInfo);
        return makeSuccessObj(ResponseMessage.INSERT_SUCCESS,groupCodeInfoJson);
    }

    @ApiOperation(
            value = "상세 공통코드 삭제",
            notes = "상세 공통코드 DELETE"
    )
    @DeleteMapping("/deleteCommonCode")
    public @ResponseBody ResponseObject<String> deleteCommonCode(@RequestBody CodeInfo codeInfo) throws NullPointerException {
        codeService.deleteCommonCode(codeInfo);
        return makeSuccessObj(ResponseMessage.DELETE_SUCCESS, "delete complete");
    }
    @ApiOperation(
            value = "그룹코드 삭제",
            notes = "그룹코드 DELETE"
    )
    @DeleteMapping("/deleteDetailCommonCode")
    public @ResponseBody ResponseObject<String> deleteDetailCommonCode(@RequestBody CodeInfo codeInfo) throws NullPointerException {
        codeService.deleteDetailCommonCode(codeInfo);
        return makeSuccessObj(ResponseMessage.DELETE_SUCCESS, "delete complete");
    }
    //코드관리 끝

    //메뉴관리 시작
    @ApiOperation(
            value = "메뉴 목록 출력",
            notes = "메뉴 목록 관리"
    )
    @GetMapping("/getMenuList")
    public ResponseObject<List<MenuVo>> getMenuList(){
        List<MenuVo> list = menuService.getMenuList();
        System.out.println(list);
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,list);
    }
    @ApiOperation(
            value = "프로그램 목록 출력",
            notes = "프로그램 목록 관리"
    )
    @GetMapping("/getProgmList/{menu_cd}")
    public ResponseObject<List<MenuVo>> getProgmList(@PathVariable String menu_cd){
        List<MenuVo> list = menuService.getProgmList(menu_cd);
        System.out.println(list);
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,list);
    }

    @ApiOperation(
            value = "메뉴 목록 추가 및 수정",
            notes = "메뉴 목록 INSERT"
    )
    @PostMapping("/setMenuList")
    public ResponseObject<String> setMenuList(@RequestBody MenuVo menuVo){
        menuService.setMenuList(menuVo);
        String menuListJson = new Gson().toJson(menuVo);
        return makeSuccessObj(ResponseMessage.INSERT_SUCCESS,menuListJson);
    }
    @ApiOperation(
            value = "메뉴 목록 수정",
            notes = "메뉴 목록 UPDATE"
    )
    @PutMapping("/updateMenuList")
    public ResponseObject<String> updateMenuList(@RequestBody MenuVo menuVo){
        menuService.updateMenuList(menuVo);
        String menuListJson = new Gson().toJson(menuVo);
        return makeSuccessObj(ResponseMessage.INSERT_SUCCESS,menuListJson);
    }

    @ApiOperation(
            value = "프로그램 목록 추가 및 수정",
            notes = "프로그램 목록 INSERT"
    )
    @PostMapping("/setProgmList")
    public ResponseObject<String> setProgmList(@RequestBody MenuVo menuVo){
        menuService.setProgmList(menuVo);
        String progmListInfoJson = new Gson().toJson(menuVo);
        return makeSuccessObj(ResponseMessage.INSERT_SUCCESS,progmListInfoJson);
    }

    @ApiOperation(
            value = "메뉴 목록 삭제",
            notes = "메뉴 목록 DELETE"
    )
    @DeleteMapping("/deleteMenuList")
    public @ResponseBody ResponseObject<String> deleteMenuList(@RequestBody MenuVo menuVo) throws NullPointerException {
        menuService.deleteMenuList(menuVo);
        return makeSuccessObj(ResponseMessage.DELETE_SUCCESS, "delete complete");
    }
    @ApiOperation(
            value = "프로그램 목록 삭제",
            notes = "프로그램 목록 DELETE"
    )
    @DeleteMapping("/deleteProgmList")
    public @ResponseBody ResponseObject<String> deleteProgmList(@RequestBody MenuVo menuVo) throws NullPointerException {
        menuService.deleteProgmList(menuVo);
        return makeSuccessObj(ResponseMessage.DELETE_SUCCESS, "delete complete");
    }
    //메뉴관리 끝


    @ApiOperation(
            value = "설비조치사항 목록 출력",
            notes = "설비조치사항 목록 관리"
    )
    @GetMapping("/getFcltyHistory/{select_time}/{fclty_name}")
    public ResponseObject<List<FcltyVo>> getFcltyHistory(@PathVariable String select_time, @PathVariable String fclty_name){
        List<FcltyVo> list = fcltyService.getFcltyHistory(select_time, fclty_name);
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,list);
    }


    @ApiOperation(
            value = "알람 전체 히스토리",
            notes = "알람 전체 히스토리"
    )
    @GetMapping("/getAlrmHistory")
    public ResponseObject<List<AlarmVo>> getAlrmHistory(){
        List<AlarmVo> list = alarmService.getAlrmHistory();
        System.out.println(list);
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,list);
    }

    @ApiOperation(
            value = "알람 검색 히스토리",
            notes = "알람 검색 히스토리"
    )
    @PostMapping("/getSearchAlrmHistory")
    public ResponseObject<List<AlarmVo>> getSearchAlrmHistory(@RequestBody AlarmVo alarmVo){

        System.out.println("alarmVo = " + alarmVo.toString());
        List<AlarmVo> list = alarmService.getSearchAlrmHistory(alarmVo);
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,list);
    }

    @ApiOperation(
            value = "알람 update",
            notes = "알람 update"
    )
    @PostMapping("/updateAlrm")
    public ResponseObject<String> updateAlrm(@RequestBody AlarmVo alarmVo){

        System.out.println("alarmVo = " + alarmVo);
        alarmService.updateAlrm(alarmVo);
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,"");
    }

    @ApiOperation(
            value = "알람 update",
            notes = "알람 update"
    )
    @GetMapping("/getAlrmHistoryForPopup")
    public ResponseObject<List<AlarmVo>> getAlrmHistoryForPopup(){

        List<AlarmVo> list = alarmService.getAlrmHistoryForPopup();
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,list);
    }



}
