package kr.co.mindone.intelligent.optimization.vo;

import io.swagger.annotations.ApiModel;

import java.util.Date;

@ApiModel(value = "지능화 제어 운전 데이터", description = "지능화 제어 운전데이터")
public class OptiCntrDataPsbrVo {
	public boolean m1002a_optmz;
	public boolean m1002b_optmz;
	public boolean pm1009a_optmz;
	public boolean pm1009b_optmz;

	public String flag;
	public String mark;

	public String status;
	public Date recd_dt;

}
