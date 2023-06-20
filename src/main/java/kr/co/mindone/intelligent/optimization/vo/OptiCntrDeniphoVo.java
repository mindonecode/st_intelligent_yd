package kr.co.mindone.intelligent.optimization.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;

@ApiModel(value = "Denipho ", description = "prcs_anly_blow_vol Domain Class")
public class OptiCntrDeniphoVo {
	@ApiModelProperty(value = "405 전력량 A")
	public float m405a_ai_w;
	@ApiModelProperty(value = "405 전력량 B")
	public float m405b_ai_w;
	@ApiModelProperty(value = "방류 유량 순시")
	public float fi301_ai_fl;
	@ApiModelProperty(value = "방류 유량 순시")
	public float fi701_ai_fl;
	@ApiModelProperty(value = "포기용 송풍기 토출량 순시")
	public float fi402_ai_fl;
	@ApiModelProperty(value = "접촉산화조 A DO")
	public float do401a_ai_do;
	@ApiModelProperty(value = "접촉산화조 C DO")
	public float do401c_ai_do;
	@ApiModelProperty(value = "Denipho NH4 수온 상태")
	public float nh4_n_clss;
	@ApiModelProperty(value = "Denipho NO3 수온 상태")
	public float no3_n_clss;
	@ApiModelProperty(value = "Denipho NH4 상태")
	public float nh4_n_cncn;
	@ApiModelProperty(value = "Denipho No3 상태")
	public float no3_n_cncn;
	@ApiModelProperty(value = "날짜")
	public Date update_time;
	@ApiModelProperty(value = "유량조정조 수위")
	public float lt101_ai_lev;
	@ApiModelProperty(value = "405 전력누계 A")
	public float m405a_ai_wh;
	@ApiModelProperty(value = "405 전력누계 B")
	public float m405b_ai_wh;
}
