package kr.co.mindone.intelligent.optimization.vo;

import io.swagger.annotations.ApiModel;

import java.util.Date;

@ApiModel(value = "지능화 제어 운전 데이터", description = "지능화 제어 운전데이터")
public class OptiCntrDataPumpOrdrVo {
	public int m117_ao_rus01;

	public int m117_ao_rus02;

	public int m117_ao_rus03;

	public int m117_ao_rus04;

	public double m117_ao_fqh1s;
	public double m117_ao_fqh2s;
	public double m117_ao_fqh3s;
	public double m117_ao_fqh4s;
	public double m117_ao_fqh5s;

}
