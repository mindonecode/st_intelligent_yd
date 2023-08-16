package kr.co.mindone.intelligent.optimization.vo;

import io.swagger.annotations.ApiModel;

import java.util.Date;

@ApiModel(value = "지능화 제어 운전 데이터", description = "지능화 제어 운전데이터")
public class OptiCntrDataDeniphoVo {
	public String fclt_knd;
	public double stng_val;

	public String flag;

	public String mark;

	public String status;

	public Date recd_dt;

}
