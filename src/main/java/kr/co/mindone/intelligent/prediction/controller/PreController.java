package kr.co.mindone.intelligent.prediction.controller;

import com.google.gson.Gson;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import kr.co.mindone.intelligent.common.base.BaseContoller;
import kr.co.mindone.intelligent.common.config.response.ResponseMessage;
import kr.co.mindone.intelligent.common.config.response.ResponseObject;
import kr.co.mindone.intelligent.prediction.service.*;
import kr.co.mindone.intelligent.prediction.vo.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.text.ParseException;
import java.util.List;


@Slf4j
@Api(tags = "Prediction")
@RestController
@RequestMapping("pre")
public class PreController extends BaseContoller {

    @Autowired
    PreBlowVolService preBlowVolService;
    @Autowired
    PreInflowService preinflowService;
    @Autowired
    PrePacInputService prePacInputService;
    @Autowired
    PreAbnormalService preAbnormalService;
    @Autowired
    PreFlowAdjService preFlowAdjService;

    @ApiOperation(
            value = "test 가장 최근 최근날짜의 데이터 출력",
            notes = "test 출력"
    )
    @GetMapping("lastData")
    public ResponseObject lastData(){
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, preBlowVolService.lastData());
    }

    @ApiOperation(
            value = "지정날짜 이하의 1만개 데이터 출력",
            notes = "문자열 형식 데이터 입력"
    )
    @GetMapping("/get_preBlow_data/{select_date}")
    public ResponseObject getPreBlowData(@PathVariable String select_date){
        List<PreBlowVol> list = preBlowVolService.getPreBlowData(select_date);
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,list);
    }

    @ApiOperation(
            value = "insert",
            notes = "setBlowVolume"
    )
    @PostMapping("preBlowRegister")
    public ResponseObject preBlowRegister(@RequestBody PreBlowVol preBlowVol){
        String preBlowJson = new Gson().toJson(preBlowVol);
        return makeSuccessObj(ResponseMessage.INSERT_SUCCESS,preBlowJson);
    }


    @ApiOperation(
            value = "지정날짜 이후의 유입하수 데이터 출력",
            notes = "유입하수 예측 데이터"
    )
    @GetMapping("/preInflow/{time}")
    public ResponseObject getInflow(@PathVariable String time) throws ParseException {
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,preinflowService.getInflow(time));
    }

    @ApiOperation(
            value = "유입하수 예측 데이터 입력",
            notes = "유입하수 예측 데이터"
    )
    @PostMapping("setInflow")
    public ResponseObject setInflow(@RequestBody PreInflowVO preInflowVO) throws SQLException {
        log.debug("setInflow : "+new Gson().toJson(preInflowVO));
        int insertCnt = preinflowService.setInflow(preInflowVO);
        //log.debug("register : "+insertCnt);
        if(insertCnt>0){
            String inflowJson = new Gson().toJson(preInflowVO);
            return makeSuccessObj(ResponseMessage.INSERT_SUCCESS,inflowJson);
        }else{
            throw new SQLException(ResponseMessage.INSERT_FAILURE);
        }
    }

    @ApiOperation(
            value = "지정날짜 이하의 10개 데이터 출력",
            notes = "날짜 형식의 데이터 입력"
    )
    @GetMapping("/lastAbnormal/{select_date}")
    public ResponseObject lastAbnormalDetect(@PathVariable String select_date){
        List<PreAbnormal> list = preAbnormalService.lastAbnormalDetect(select_date);
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, list);
    }

    @ApiOperation(
            value = "abnormal insert(a_ptime제외)",
            notes = "날짜 형식의 데이터 입력"
    )
    @PostMapping("setAbnormal")
    public ResponseObject setAbnormalData(@RequestBody PreAbnormal preAbnormal){
        preAbnormalService.setAbnormalData(preAbnormal);
        String abnormalJson = new Gson().toJson(preAbnormal);
        return makeSuccessObj(ResponseMessage.INSERT_SUCCESS,abnormalJson);
    }



    @ApiOperation(
            value = "지정날짜 이후의 PAC 투입량 예측 데이터 출력",
            notes = "PAC 투입량 예측 데이터"
    )
    @GetMapping("/prepacInput/{time}")
    public ResponseObject getPacInput(@PathVariable String time) throws ParseException {
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,prePacInputService.getPacInput(time));
    }

    @ApiOperation(
            value = "PAC 투입량 예측 데이터 입력",
            notes = "PAC 투입량 예측 데이터"
    )
    @PostMapping("setPacInput")
    public ResponseObject setPacInput(@RequestBody PrePacInputVO prePacInputVO) throws SQLException {
        log.debug("setPacInput : "+new Gson().toJson(prePacInputVO));
        int insertCnt = prePacInputService.setPacInput(prePacInputVO);
        //log.debug("register : "+insertCnt);
        if(insertCnt>0){
            String PacInputJson = new Gson().toJson(prePacInputVO);
            return makeSuccessObj(ResponseMessage.INSERT_SUCCESS,PacInputJson);
        }else{
            throw new SQLException(ResponseMessage.INSERT_FAILURE);
        }
    }
    @ApiOperation(
            value = "지정날짜 이후의 유량 조정설비 데이터 출력",
            notes = "유량 조정설비 데이터"
    )
    @GetMapping("/preFlowAdj/{time}")
    public ResponseObject getFlowAdj(@PathVariable String time) throws ParseException {
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,preFlowAdjService.getFlowAdj((time)));
    }

    @ApiOperation(
            value = "유량 조정설비 데이터 입력",
            notes = "유량 조정설비 데이터"
    )
    @PostMapping("setFlowAdj")
    public ResponseObject setFlowAdj(@RequestBody PreFlowAdjVO preFlowAdjVO) throws SQLException {
        int insertCnt = preFlowAdjService.setFlowAdj(preFlowAdjVO);
        //log.debug("register : "+insertCnt);
        if(insertCnt>0){
            String PreFlowJson = new Gson().toJson(preFlowAdjVO);
            return makeSuccessObj(ResponseMessage.INSERT_SUCCESS,PreFlowJson);
        }else{
            throw new SQLException(ResponseMessage.INSERT_FAILURE);
        }
    }

}
