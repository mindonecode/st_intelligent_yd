package kr.co.mindone.intelligent.optimization.vo;

import io.swagger.annotations.ApiModel;

import java.util.Date;

@ApiModel(value = "지능화 제어 운전 데이터", description = "지능화 제어 운전데이터")
public class OptiCntrDataMlssVo {
	public String fclt_knd;
	public double open_stng_val;
	public double close_stng_val;

	public String mark;

	public String status;

	public String flag;

	public Date recd_dt;

}
