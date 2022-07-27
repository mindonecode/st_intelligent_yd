package kr.co.mindone.intelligent.prediction.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import kr.co.mindone.intelligent.common.config.response.ResponseMessage;
import kr.co.mindone.intelligent.common.config.response.ResponseObject;
import kr.co.mindone.intelligent.prediction.service.PreBlowVolService;
import kr.co.mindone.intelligent.prediction.service.PreInflowService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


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
            value = "select",
            notes = "select practice"
    )
    @GetMapping("/")
    public ResponseObject select() {
        ResponseObject responseObject = new ResponseObject();
        responseObject.setCode(200);
        responseObject.setMessage(ResponseMessage.SELECT_SUCCESS);
        responseObject.setData(preinflowService.getInflow());
        return responseObject;
    }
}
