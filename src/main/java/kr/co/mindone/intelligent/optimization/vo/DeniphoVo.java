package kr.co.mindone.intelligent.optimization.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;
@ApiModel(value = "Denipho ", description = "prcs_anly_denipho")
public class DeniphoVo {
	@ApiModelProperty(value = "데니포 정보 아이디")
	public int prcs_anly_denipho_id;
	@ApiModelProperty(value = "nh4 현재 값")
	public float nh4_n_cncn;
	@ApiModelProperty(value = "no3 현재 값")
	public float no3_n_cncn;
	@ApiModelProperty(value = "nh4 수온")
	public float nh4_n_clss;
	@ApiModelProperty(value = "no3 수온")
	public float no3_n_clss;
	@ApiModelProperty(value = "flag")
	public String flag;
	@ApiModelProperty(value = "시간")
	public Date update_time;
}
