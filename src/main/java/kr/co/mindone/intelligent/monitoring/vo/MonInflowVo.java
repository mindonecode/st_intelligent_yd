package kr.co.mindone.intelligent.monitoring.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;

@ApiModel(value = "유입량 감시", description = "prcs_mntr_infl Domain Class")
public class MonInflowVo {
	@ApiModelProperty(value = "유입량 감시 아이디")
	public int prcs_mntr_infl_id;
	@ApiModelProperty(value = "날짜")
	public Date update_time;
	@ApiModelProperty(value = "예측 여부")
	public String flag;
	@ApiModelProperty(value = "회분식 반응조 공급량 순시")
	public double fi201_ai_fl;
	@ApiModelProperty(value = "회분식 반응조 수위")
	public double lt201_ai_lev;
	@ApiModelProperty(value = "펌프장 수위")
	public double lt101_ai_lev;
	@ApiModelProperty(value = "방류 유량 순시")
	public double fi301_ai_fl;
	@ApiModelProperty(value = "MBR 유입량")
	public double fte101_ai_fl;
	@ApiModelProperty(value = "비상 방류 순시")
	public double fi101_ai_fl;
	@ApiModelProperty(value = "유입량 순시")
	public double fi102_ai_fl;
	@ApiModelProperty(value = "psbr 유량")
	public double psbr_ai_fl;
	@ApiModelProperty(value = "denipho 유량")
	public double denipho_ai_fl;
	@ApiModelProperty(value = "강우량")
	public double rain_fall;
}
