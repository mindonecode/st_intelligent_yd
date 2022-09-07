package kr.co.mindone.intelligent.optimization.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import kr.co.mindone.intelligent.common.base.BaseContoller;
import kr.co.mindone.intelligent.common.config.response.ResponseMessage;
import kr.co.mindone.intelligent.common.config.response.ResponseObject;
import kr.co.mindone.intelligent.optimization.service.OptiService;
import kr.co.mindone.intelligent.optimization.vo.OptiPumpVo;
import kr.co.mindone.intelligent.optimization.vo.OptiWattVo;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@Api(tags="Optimization")
@Slf4j
@RequestMapping("opti")
@AllArgsConstructor
@RestController
public class OptiController extends BaseContoller {
	OptiService optiService;
	@ApiOperation(
			value = "최적화 펌프 데이터",
			notes = "펌프 가동을 최적화하기 위한 데이터"
	)
	@GetMapping("optiPump")
	public ResponseObject<OptiPumpVo> getOptiPump(){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.getOptiPump());
	}

	@GetMapping("pumpWatt")
	public ResponseObject<OptiWattVo> getOptiWatt(){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.getOptiWatt());
	}
}
