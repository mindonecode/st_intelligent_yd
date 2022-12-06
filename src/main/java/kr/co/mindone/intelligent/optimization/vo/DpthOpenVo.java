package kr.co.mindone.intelligent.optimization.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel(value = "유입펌프장 수심에 따른 개도율", description = "유입펌프장 수심에 따른 개도율")
public class DpthOpenVo {
	@ApiModelProperty(value = "유입펌프장 수심")
	public double wter_dpth;
	@ApiModelProperty(value = "1차침전지 개도율")
	public int m207a;
	@ApiModelProperty(value = "유량조정조 개도율")
	public int m207b;
}
