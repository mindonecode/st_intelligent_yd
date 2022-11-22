package kr.co.mindone.intelligent.monitoring.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;
@ApiModel(value = "최초 침전지(감시)", description = "prcs_anly_stng_tank Domain Class")
public class MonSettlingTankVo {
	@ApiModelProperty(value = "최초 침전지 아이디")
	public int prcs_anly_stng_tank_id;
	@ApiModelProperty(value = "날짜")
	public Date update_time;
	@ApiModelProperty(value = "예측여부")
	public String flag;
	@ApiModelProperty(value = "분배조수위")
	public double lt501_ai_lev;
	@ApiModelProperty(value = "반송슬러지량(시간)")
	public float fte203a_ai_fl;
	@ApiModelProperty(value = "반송슬러지량(일)")
	public float fte203a_ai_flsm;
	@ApiModelProperty(value = "반송슬러지농도")
	public float dt501_ai_ph;
	@ApiModelProperty(value = "잉여슬러지량(시간)")
	public float fi805a_ai_fl;
	@ApiModelProperty(value = "잉여슬러지량(일)")
	public float fq1003_ai_flsm;
	@ApiModelProperty(value = "잉여슬러지순시")
	public float fi1003_ai_fl;
	@ApiModelProperty(value = "반송 슬러지 량")
	public float fi1004_ai_fl;
	@ApiModelProperty(value = "잉여슬러지공식")
	public float fq1003_ai_flsm03;
	@ApiModelProperty(value = "(예정)하수원수수질")
	public String pre_q_rw;
	@ApiModelProperty(value = "PAC공급유량순시")
	public float pei1003_ai_fl;
	@ApiModelProperty(value = "슬러지발생량")
	public String pre_sl_gen;
	@ApiModelProperty(value = "슬러지인발시점")
	public String pre_sl_extrac;
	@ApiModelProperty(value = "슬러지 인발량")
	public float fi501_al_fl;
	@ApiModelProperty(value = "반송슬러지")
	public float fi502_al_fl;
	@ApiModelProperty(value = "합산 결과값 : 슬러지 인발량 + 반송슬러지")
	public float fi501_al_fl$SUM$fi502_al_fl;   // 합산 결과값 : fi501_al_fl + fi502_al_fl

}

