package kr.co.mindone.intelligent.monitoring.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;

@ApiModel(value = "PAC 투입량 예측(감시)", description = "prcs_anly_pac_inpt Domain Class")
public class MonPacInptVo {
	@ApiModelProperty(value = "PAC 투입량 예측 아이디")
	public int prcs_anly_pac_inpt_id;
	@ApiModelProperty(value = "날짜")
	public Date update_time;
	@ApiModelProperty(value = "예측여부")
	public String flag;
	@ApiModelProperty(value = "원수조 토출량 순시")
	public float pfi1001_ai_fl;
	@ApiModelProperty(value = "원수조 PO4P")
	public float pfi1001_ai_po4p;
	@ApiModelProperty(value = "원수조 PH")
	public float pfi1001_ai_ph;
	@ApiModelProperty(value = "약품 투입량 순시")
	public String a_ptime;
	@ApiModelProperty(value = "약품 투입량 예측")
	public String pfi1003_ai_fl;
	@ApiModelProperty(value = "원수조 수심")
	public float plt101_ai_lev;
	@ApiModelProperty(value = "SS 농도")
	public float ss201_ai_ss;
	@ApiModelProperty(value = "SBR처리수 유입유량")
	public float fi1002_ai_fl;
	@ApiModelProperty(value = "Denipho toc 상태")
	public float toc301_ai_toc;
	@ApiModelProperty(value = "PSBR NH4 상태")
	public float nh1002_ai_nh4;
	@ApiModelProperty(value = "PSBR No3 상태")
	public float no1002_ai_no3;
	@ApiModelProperty(value = "Denipho NH4 상태")
	public float nh4_n_cncn;
	@ApiModelProperty(value = "Denipho No3 상태")
	public float no3_n_cncn;
	@ApiModelProperty(value = "슬러지 분배조 ss")
	public float ss501_ai_ss;
	@ApiModelProperty(value = "MLSS 농도")
	public float ss1002_ai_ss;
	@ApiModelProperty(value = "슬러지수집기ASLT")
	public float slt502a_ai_slt;
	@ApiModelProperty(value = "슬러지수집기BSLT")
	public float slt502b_ai_slt;
	@ApiModelProperty(value = "슬러지수집기CSLT")
	public float slt502c_ai_slt;
	@ApiModelProperty(value = "DO 농도")
	public float do1002_ai_do;
}
