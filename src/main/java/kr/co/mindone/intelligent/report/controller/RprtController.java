package kr.co.mindone.intelligent.report.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import kr.co.mindone.intelligent.report.service.RprtService;
import kr.co.mindone.intelligent.report.vo.RprtVo;
import kr.co.mindone.intelligent.common.base.BaseContoller;
import kr.co.mindone.intelligent.common.config.response.ResponseMessage;
import kr.co.mindone.intelligent.common.config.response.ResponseObject;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;

@Api(tags = "Report")
@Slf4j
@RequestMapping("rprt")
@AllArgsConstructor
@RestController
public class RprtController extends BaseContoller {
    RprtService rprtService;

    @ApiOperation(
            value = "계측통계 보고서 그리드 출력 데이터",
            notes = "계측통계 보고서의 그리드를 표출하기 위한 데이터"
    )
    @GetMapping("/getReportData/{startDate}/{endDate}")
    public ResponseObject<List<RprtVo>> getReportData(@PathVariable String startDate, @PathVariable String endDate) {
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, rprtService.getReportData(startDate, endDate));
    }

    @ApiOperation(
            value = "계측통계 보고서 차트 출력 데이터",
            notes = "타입에 따른 시간, 요일, 월별 데이터 출력"
    )
    @GetMapping("/getReportChartData/{startDate}/{endDate}/{type}")
    public ResponseObject<List<RprtVo>> getReportChartData(@PathVariable String startDate, @PathVariable String endDate, @PathVariable String type) {
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, rprtService.getReportChartData(startDate, endDate, type));
    }

    @ApiOperation(
            value = "계측통계 보고서를 위한 태그데이터 집합 출력",
            notes = "기간 별 태그데이터 출력"
    )
    @GetMapping("/getRprtData/{startDate}/{endDate}/{type}")
    public ResponseObject<HashMap<String, Object>> getRprtData(@PathVariable String startDate, @PathVariable String endDate, @PathVariable String type){
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, rprtService.getRprtData(startDate, endDate, type));
    }
}
