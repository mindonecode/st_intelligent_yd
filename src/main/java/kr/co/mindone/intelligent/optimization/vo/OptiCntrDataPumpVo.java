package kr.co.mindone.intelligent.optimization.vo;

import io.swagger.annotations.ApiModel;

import java.util.Date;

@ApiModel(value = "지능화 제어 운전 데이터", description = "지능화 제어 운전데이터")
public class OptiCntrDataPumpVo {
	public String fclt_knd;
	public String fclt_name;
	public boolean m117a_optmz;
	public boolean m117b_optmz;
	public boolean m117c_optmz;
	public boolean m118_optmz;
	public double m117a_hz;
	public double m117b_hz;
	public double m117c_hz;
	public double m118_hz;

	public String flag;

	public Date recd_dt;

}
