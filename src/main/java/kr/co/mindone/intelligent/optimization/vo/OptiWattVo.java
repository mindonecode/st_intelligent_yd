package kr.co.mindone.intelligent.optimization.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;
@ApiModel(value = "DeNiPho 전력 정보", description = "DeNiPho 펌프의 전력 정보")
public class OptiWattVo {

	@ApiModelProperty(value = "전력정보 ID")
	public int prcs_anly_infl_pump_id;
	@ApiModelProperty(value = "전력정보가 들어온 시간 정보")
	public Date update_time;
	@ApiModelProperty(value = "전력정보가 들어온 형태 값(SUM, AVG, MIN, MAX)")
	public String flag;
	@ApiModelProperty(value = "펌프 A 에 해당하는 전력")
	public float m117a_ai_w;
	@ApiModelProperty(value = "펌프 A 에 해당하는 전력량")
	public float m117a_ai_wh;
	@ApiModelProperty(value = "펌프 B 에 해당하는 전력")
	public float m117b_ai_w;
	@ApiModelProperty(value = "펌프 B 에 해당하는 전력량")
	public float m117b_ai_wh;
	@ApiModelProperty(value = "펌프 C 에 해당하는 전력")
	public float m117c_ai_w;
	@ApiModelProperty(value = "펌프 C 에 해당하는 전력량")
	public float m117c_ai_wh;
	@ApiModelProperty(value = "펌프 D 에 해당하는 전력")
	public float m118_ai_w;
	@ApiModelProperty(value = "펌프 D 에 해당하는 전력량")
	public float m118_ai_wh;
	@ApiModelProperty(value = "DeNiPho 유입량")
	public float fi102_ai_fl;
	@ApiModelProperty(value = "유량조정조 수심")
	public float lt101_ai_lev;
	@ApiModelProperty(value = "회분식 수심")
	public float lt201_ai_lev;
}
