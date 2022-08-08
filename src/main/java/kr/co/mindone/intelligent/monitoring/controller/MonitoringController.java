package kr.co.mindone.intelligent.monitoring.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import kr.co.mindone.intelligent.common.base.BaseContoller;
import kr.co.mindone.intelligent.common.config.response.ResponseMessage;
import kr.co.mindone.intelligent.common.config.response.ResponseObject;
import kr.co.mindone.intelligent.monitoring.service.MonitoringService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.text.ParseException;

@AllArgsConstructor
@Slf4j
@Api(tags = "Monitoring")
@RequestMapping("mon")
@RestController
public class MonitoringController extends BaseContoller {
	MonitoringService monitoringService;
	@ApiOperation(
			value = "get_mon_inflow 지정날짜 36개 데이터 출력",
			notes = "문자열 형식 데이터 입력"
	)
	@GetMapping("/get_mon_inflow/{select_date}/{flag}")
	public ResponseObject monInflow(@PathVariable String select_date, String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,monitoringService.monitoringInflow(select_date, flag));
	}
}
