package kr.co.mindone.intelligent.optimization.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel(value = "계절별 mlss 가중치", description = "계절을 월로 표현한 mlss 가중치")
public class OptiUseMlssVo {
	@ApiModelProperty(value = "계절에 대한 월정보")
	public int month;
	@ApiModelProperty(value = "목표치 mlss")
	public int use_mlss;
	@ApiModelProperty(value = "목표치 srt")
	public double use_srt;
}
