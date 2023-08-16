package kr.co.mindone.intelligent.optimization.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;

@ApiModel(value = "지능화 제어 운전 데이터", description = "지능화 제어 운전데이터")
public class OptiCntrDataVo {
	public String fclt_knd;
	public String fclt_name;
	public double stng_val;
	public double rltm_stng_val;
	public String drvn_cndt;
	public String rltm_oprt;

	public String flag;
	public String mark;

	public String status;

	public Date recd_dt;

}
