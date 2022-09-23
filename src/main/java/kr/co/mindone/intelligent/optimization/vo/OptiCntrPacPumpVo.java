package kr.co.mindone.intelligent.optimization.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel(value = "PAC 투입 펌프 부하량 제어", description = "유량에 따른 투입펌프 설정량")
public class OptiCntrPacPumpVo {
	@ApiModelProperty(value = "유량")
	public float cntr_infl;
	@ApiModelProperty(value = "유량에 따른 PAC 투입 펌프의 속도제어")
	public int pac_pump_hz;
}
