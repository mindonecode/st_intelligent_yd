package kr.co.mindone.intelligent.optimization.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;

@ApiModel(value = "일일 반응조 운전 데이터", description = "반응조의 운전데이터")
public class OptiCntrCndtVo {

	@ApiModelProperty(value = "실제 MLSS 농도")
	public double mlss403a_ai_mlss;

	@ApiModelProperty(value = "최종방류량")
	public double fi601_ai_fl;

	@ApiModelProperty(value = "PSBR 처리량")
	public double fi1002_ai_fl;

	@ApiModelProperty(value = "반송슬러지량(㎥/일)")
	public double fi501_ai_fl;

	@ApiModelProperty(value = "잉여슬러지량인발량(㎥/일)")
	public double fi502_ai_fl;

	@ApiModelProperty(value = "반송슬러지 농도(%)")
	public double ss501_ai_ss;

	@ApiModelProperty(value = "원수조토출유량")
	public double pfi1001_ai_fl;

	@ApiModelProperty(value = "등록된 날짜")
	public Date update_time;
}
