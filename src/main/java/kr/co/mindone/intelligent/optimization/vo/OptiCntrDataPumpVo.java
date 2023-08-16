package kr.co.mindone.intelligent.optimization.vo;

import io.swagger.annotations.ApiModel;

import java.util.Date;

@ApiModel(value = "지능화 제어 운전 데이터", description = "지능화 제어 운전데이터")
public class OptiCntrDataPumpVo {
	public String fclt_knd;
	public String fclt_name;
	public int m117a_ordr;
	public int m117b_ordr;
	public int m117c_ordr;
	public int m118_ordr;
	public double h1_hz;
	public double h2_hz;
	public double h3_hz;
	public double h4_hz;
	public double h5_hz;

	public String mark;
	public String status;
	public String flag;

	public Date recd_dt;

}
