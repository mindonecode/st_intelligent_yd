package kr.co.mindone.intelligent.prediction.controller;

import com.google.gson.Gson;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import kr.co.mindone.intelligent.common.config.response.ResponseMessage;
import kr.co.mindone.intelligent.common.config.response.ResponseObject;
import kr.co.mindone.intelligent.prediction.service.PreBlowVolService;
import kr.co.mindone.intelligent.prediction.service.PreInflowService;
import kr.co.mindone.intelligent.prediction.vo.PreBlowVol;
import kr.co.mindone.intelligent.prediction.vo.PreInflowVO;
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
public class PreController {

    @Autowired
    PreBlowVolService preBlowVolService;
    @Autowired
    PreInflowService preinflowService;

    @ApiOperation(
            value = "test 가장 최근 최근날짜의 데이터 출력",
            notes = "test 출력"
    )
    @GetMapping("lastData")
    public ResponseObject lastData(){
        ResponseObject responseObject = new ResponseObject();
        responseObject.setCode(200);
        responseObject.setMessage(ResponseMessage.SELECT_SUCCESS);
        responseObject.setData(preBlowVolService.lastData());
        return responseObject;
    }

    @ApiOperation(
            value = "지정날짜 이하의 1만개 데이터 출력",
            notes = "문자열 형식 데이터 입력"
    )
    @GetMapping("/get_preBlow_data/{select_date}")
    public ResponseObject getPreBlowData(@PathVariable String select_date){

        List<PreBlowVol> list = preBlowVolService.getPreBlowData(select_date);
        ResponseObject responseObject = new ResponseObject();
        responseObject.setCode(200);
        responseObject.setMessage(ResponseMessage.SELECT_SUCCESS);
        responseObject.setData(list);
        return responseObject;
    }

    @PostMapping("preBlowRegister")
    public ResponseObject preBlowRegister(@RequestBody PreBlowVol preBlowVol){
        preBlowVolService.savePreBlowInfo(preBlowVol);
        String preBlowJson = new Gson().toJson(preBlowVol);
        ResponseObject responseObject = new ResponseObject();
        responseObject.setCode(200);
        responseObject.setMessage(ResponseMessage.INSERT_SUCCESS);
        responseObject.setData(preBlowJson);

        return responseObject;
    }


    @ApiOperation(
            value = "select",
            notes = "select time"
    )
    @GetMapping("/{time}")
    public ResponseObject select(@PathVariable String time) throws ParseException {
        //log.debug("param time:"+ time);
        ResponseObject responseObject = new ResponseObject();
        responseObject.setCode(200);
        responseObject.setMessage(ResponseMessage.SELECT_SUCCESS);
        responseObject.setData(preinflowService.getInflow(time));
        return responseObject;
    }

    @ApiOperation(
            value = "insert",
            notes = "setInflow"
    )
    @PostMapping("setInflow")
    public ResponseObject setInflow(@RequestBody PreInflowVO preInflowVO) throws SQLException {
        log.debug("setInflow : "+new Gson().toJson(preInflowVO));
        int insertCnt = preinflowService.setInflow(preInflowVO);
        //log.debug("register : "+insertCnt);
        if(insertCnt>0){
            String inflowJson = new Gson().toJson(preInflowVO);
            ResponseObject responseObject = new ResponseObject();
            responseObject.setCode(200);
            responseObject.setMessage(ResponseMessage.INSERT_SUCCESS);
            responseObject.setData(inflowJson);
            return responseObject;
        }else{
            throw new SQLException(ResponseMessage.INSERT_FAILURE);
        }
    }
}
