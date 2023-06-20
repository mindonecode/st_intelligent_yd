package kr.co.mindone.intelligent.manage.controller;

import com.google.gson.Gson;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import kr.co.mindone.intelligent.common.base.BaseContoller;
import kr.co.mindone.intelligent.common.config.response.ResponseMessage;
import kr.co.mindone.intelligent.common.config.response.ResponseObject;
import kr.co.mindone.intelligent.manage.service.*;
import kr.co.mindone.intelligent.manage.vo.*;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Slf4j
@Api(tags = "Manage")
@RequestMapping("mng")
@RestController
public class ManageController extends BaseContoller {
    @Autowired
    CodeService codeService;
    @Autowired
    MenuService menuService;
    @Autowired
    FcltyService fcltyService;
    @Autowired
    AlarmService alarmService;

    @Autowired
    AgentService agentService;
//    코드관리 시작
    @ApiOperation(
            value = "그룹코드 출력",
            notes = "그룹코드 관리"
    )
    @GetMapping("/getCommonCode")
    public ResponseObject<List<CodeInfo>> getCommonCode(){
        List<CodeInfo> list = codeService.getCommonCode();
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,list);
    }
    @ApiOperation(
            value = "상세 공통코드 출력",
            notes = "상세 공통코드 관리"
    )
    @GetMapping("/getDetailCommonCode/{grp_cd}")
    public ResponseObject<List<CodeInfo>> getDetailCommonCode(@PathVariable String grp_cd){
        List<CodeInfo> list = codeService.getDetailCommonCode(grp_cd);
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
    @PostMapping("/postWorking")
    public ResponseObject<String> postWorking(@RequestBody WorkingVo workingVo){

        alarmService.postWorking(workingVo);
        return makeSuccessObj(ResponseMessage.INSERT_SUCCESS, "ok");
    }

    @ApiOperation(
            value = "작업 일지 수정",
            notes = "작업 일지 수정 update"
    )
    @PostMapping("/postWorkingUpdate")
    public ResponseObject<String> postWorkingUpdate(@RequestBody WorkingVo workingVo){

        alarmService.postWorkingUpdate(workingVo);
        return makeSuccessObj(ResponseMessage.INSERT_SUCCESS, "ok");
    }
    @ApiOperation(
            value = "작업 일지 삭제",
            notes = "작업 일지 삭제 delete"
    )
    @DeleteMapping("/postWorkingDelete")
    public ResponseObject<String> postWorkingDelete(@RequestBody WorkingVo workingVo){
        alarmService.postWorkingDelete(workingVo);
        return makeSuccessObj(ResponseMessage.DELETE_SUCCESS, "ok");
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
    @PostMapping("/deleteCommonCode")
    public ResponseObject<String> deleteCommonCode(@RequestBody CodeInfo codeInfo){
        codeService.deleteCommonCode(codeInfo);
        return makeSuccessObj(ResponseMessage.DELETE_SUCCESS, "delete complete : ");
    }
    @ApiOperation(
            value = "그룹코드 삭제",
            notes = "그룹코드 DELETE"
    )
    @PostMapping("/deleteDetailCommonCode")
    public ResponseObject<String> deleteDetailCommonCode(@RequestBody CodeInfo codeInfo){
        codeService.deleteDetailCommonCode(codeInfo);
        return makeSuccessObj(ResponseMessage.DELETE_SUCCESS, "delete complete : ");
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
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,list);
    }
    @ApiOperation(
            value = "프로그램 목록 출력",
            notes = "프로그램 목록 관리"
    )
    @GetMapping("/getProgmList/{menu_cd}")
    public ResponseObject<List<MenuVo>> getProgmList(@PathVariable String menu_cd){
        List<MenuVo> list = menuService.getProgmList(menu_cd);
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
    public ResponseObject<String> deleteMenuList(@RequestBody MenuVo menuVo) {
        menuService.deleteMenuList(menuVo);
        return makeSuccessObj(ResponseMessage.DELETE_SUCCESS, "delete complete");
    }
    @ApiOperation(
            value = "프로그램 목록 삭제",
            notes = "프로그램 목록 DELETE"
    )
    @DeleteMapping("/deleteProgmList")
    public ResponseObject<String> deleteProgmList(@RequestBody MenuVo menuVo){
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
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,list);
    }

    @ApiOperation(
            value = "알람 검색 히스토리",
            notes = "알람 검색 히스토리"
    )
    @PostMapping("/getSearchAlrmHistory")
    public ResponseObject<List<AlarmVo>> getSearchAlrmHistory(@RequestBody AlarmVo alarmVo){

        List<AlarmVo> list = alarmService.getSearchAlrmHistory(alarmVo);
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,list);
    }

    @ApiOperation(
            value = "알람 update",
            notes = "알람 최신화"
    )
    @PostMapping("/updateAlrm")
    public ResponseObject<String> updateAlrm(@RequestBody AlarmVo alarmVo){

        alarmService.updateAlrm(alarmVo);
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,"");
    }

    @ApiOperation(
            value = "알람 history",
            notes = "알람 history 팝업을 보여주는 데이터"
    )
    @GetMapping("/getAlrmHistoryForPopup")
    public ResponseObject<List<AlarmVo>> getAlrmHistoryForPopup(){
        List<AlarmVo> list = alarmService.getAlrmHistoryForPopup();
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,list);
    }

    @ApiOperation(
            value = "알람 history Interval",
            notes = "알람 history Interval 팝업을 보여주는 데이터"
    )
    @GetMapping("/getAlrmHistoryForPopupInterval/{select_date}")
    public ResponseObject<List<AlarmVo>> getAlrmHistoryForPopupInterval(@PathVariable String select_date){
        List<AlarmVo> list = alarmService.getAlrmHistoryForPopupInterval(select_date);
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,list);
    }

    @ApiOperation(
            value = "수집기상태감시 테이블 데이터 가져오는 api",
            notes = "내림차순으로 최신 데이터를 가져옴"
    )
    @PostMapping("/getAgentMonitoringData")
    public ResponseObject<Map<String, Object>> getAgentMonitoringData(@RequestBody AgentVo agentVo) {
        System.out.println(agentVo);
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, agentService.getAgentMonitoringData(agentVo));
    }

}
