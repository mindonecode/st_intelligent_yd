package kr.co.mindone.intelligent.optimization.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;

@ApiModel(value = "반송량", description = "반송량 정보를 표현하기 위한 obj")
public class OptiRtrnVo {
	@ApiModelProperty(value = "반송잉여 슬러지량 순시(DeNiPho)")
	public float fi502_ai_fl;
	@ApiModelProperty(value = "반송 슬러지량 순시(DeNiPho)")
	public float fi501_ai_fl;
	@ApiModelProperty(value = "접촉산화조 A MLSS")
	public float mlss403a_ai_mlss;
	@ApiModelProperty(value = "(슬러지)분배조 SS")
	public float ss501_ai_ss;
	@ApiModelProperty(value = "상태를 기록한 시간.")
	public Date update_time;
}
