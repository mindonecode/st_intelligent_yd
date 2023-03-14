package kr.co.mindone.intelligent.optimization.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;

@ApiModel(value = "최적화를 위한 수질정보", description = "최적화에 필요한 DeNiPho의 수질 및 수온 정보")
public class OptiDeniVo {
	@ApiModelProperty(value = "수질 및 수온 정보를 작성한 시간.")
	public Date update_time;
	@ApiModelProperty(value = "최적화에 필요한 DO 정보")
	public float modal_do;
	@ApiModelProperty(value = "최적화에 필요한 NO3 정보")
	public float modal_no3;
	@ApiModelProperty(value = "최적화에 필요한 NH3 정보")
	public float modal_nh3;
	@ApiModelProperty(value = "최적화에 필요한 수온 정보")
	public float modal_temperature;
	@ApiModelProperty(value = "시간")
	public String time;
	@ApiModelProperty(value = "현재 DO 정보")
	public float do401a_ai_do;
	@ApiModelProperty(value = "재실행할 DO 정보")
	public float optmz_do_low_val;
	@ApiModelProperty(value = "최적화된 데이터의 기관정보")
	public String flag;
}
