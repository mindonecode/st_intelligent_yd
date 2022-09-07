package kr.co.mindone.intelligent.optimization.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel(value = "최적화 데이터 펌프", description = "최적화에 필요한 데이터들로 DeNiPho 펌프만 해당됨.")
public class OptiPumpVo {
	@ApiModelProperty(value = "유량이 들어오는 수심")
	public float infl_num;
	@ApiModelProperty(value = "펌프 A")
	public int pump_a;
	@ApiModelProperty(value = "펌프 B")
	public int pump_b;
	@ApiModelProperty(value = "펌프 C")
	public int pump_c;
	@ApiModelProperty(value = "펌프 D")
	public int pump_d;
}
