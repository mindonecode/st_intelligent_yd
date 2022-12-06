package kr.co.mindone.intelligent.optimization.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;

@ApiModel(value = "Denipho ", description = "prcs_anly_blow_vol Domain Class")
public class OptiCntrDeniphoVo {
	@ApiModelProperty(value = "전력량 A")
	public float m117a_ai_w;
	@ApiModelProperty(value = "전력량 B")
	public float m117b_ai_w;
	@ApiModelProperty(value = "전력량 C")
	public float m117c_ai_w;
	@ApiModelProperty(value = "전력량 D")
	public float m118_ai_w;
	@ApiModelProperty(value = "방류 유량 순시")
	public float fi301_ai_fl;
	@ApiModelProperty(value = "유량조정조 수심")
	public float lt101_ai_lev;
	@ApiModelProperty(value = "포기용 송풍기 토출량 순시")
	public float fi402_ai_fl;
	@ApiModelProperty(value = "접촉산화조 A DO")
	public float do401a_ai_do;
	// TODO: 2022/11/10 하단의 정보는 PSBR 정보로 Denipho 정보로 해야함.
	@ApiModelProperty(value = "PSBR NH4 상태")
	public float nh1002_ai_nh4;
	@ApiModelProperty(value = "PSBR No3 상태")
	public float no1002_ai_no3;
	@ApiModelProperty(value = "날짜")
	public Date update_time;
}
