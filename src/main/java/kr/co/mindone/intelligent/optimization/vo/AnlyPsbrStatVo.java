package kr.co.mindone.intelligent.optimization.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;
@ApiModel(value = "PSBR 현재 수질 정보", description = "PSBR 현재 수질 데이터")
public class AnlyPsbrStatVo {
	@ApiModelProperty(value = "PSBR 수질 상태를 기록한 시간.")
	public Date update_time;
	@ApiModelProperty(value = "avg, sum, max, min, cur 등등의 플래그 정보")
	public String flag;
	@ApiModelProperty(value = "NH4 정보")
	public float nh1002_ai_nh4;
	@ApiModelProperty(value = "NO3 정보")
	public float no1002_ai_no3;
	@ApiModelProperty(value = "DO 정보")
	public float do1002_ai_do;
	@ApiModelProperty(value = "PSBR 송풍량 정보")
	public float fi1001_ai_fl;
	@ApiModelProperty(value = "PSBR 전력량 A")
	public float m1002a_ai_w;
	@ApiModelProperty(value = "PSBR 전력량 B")
	public float m1002b_ai_w;
	@ApiModelProperty(value = "송풍량")
	public float fi402_ai_fl;
	@ApiModelProperty(value = "수온")
	public float nh4_n_clss;
}
