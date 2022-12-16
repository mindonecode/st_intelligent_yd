package kr.co.mindone.intelligent.monitoring.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;

@ApiModel(value = "전력량 및 진동센서 정보", description = "전력량 및 진동센서 합계량")
public class MonMainVo {
	@ApiModelProperty(value = "유입펌프 전력량 합계")
	public double pump_ai_wh;
	@ApiModelProperty(value = "슬러지 전력량 합계")
	public double ss_ai_wh;
	@ApiModelProperty(value = "denipho 전력량 합계")
	public double denipho_ai_wh;
	@ApiModelProperty(value = "PSBR 전력량 합계")
	public double psbr_ai_wh;
	@ApiModelProperty(value = "반송슬러지 전력량 합계")
	public double return_sludge;
	@ApiModelProperty(value = "원심 농축기 전력량 합계")
	public double rotary_concent;
	@ApiModelProperty(value = "원심 탈수기 전력량 합계")
	public double rotary_dehy;
	@ApiModelProperty(value = "분뇨처리 진동센서")
	public double manu_ai_kx;
	@ApiModelProperty(value = "슬러지 진동센서")
	public double ss_ai_kx;
	@ApiModelProperty(value = "denipho 진동센서")
	public double denipho_ai_kx;
	@ApiModelProperty(value = "시간")
	public Date update_time;
	@ApiModelProperty(value = "psbr 진동센서")
	public double psbr_ai_kx;
}
