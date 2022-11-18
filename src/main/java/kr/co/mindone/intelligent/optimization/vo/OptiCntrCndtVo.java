package kr.co.mindone.intelligent.optimization.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;

@ApiModel(value = "일일 반응조 운전 데이터", description = "일일 엑셀에서 입력되는 반응조의 운전데이터")
public class OptiCntrCndtVo {
	@ApiModelProperty(value = "반응조 운전인자 SRT")
	public double rctn_drvn_fctr_srt;

	@ApiModelProperty(value = "실제 MLSS 농도")
	public double rctn_drvn_fctr_mlss;

	@ApiModelProperty(value = "최종방류량")
	public double fnl_dsch;

	@ApiModelProperty(value = "PSBR 처리량")
	public double trtd_dsch;

	@ApiModelProperty(value = "반응조 운전인자 반송율")
	public double rctn_drvn_fctr_bnc_rate;

	@ApiModelProperty(value = "반송슬러지량(㎥/일)")
	public double sldg_drwn_rtrn_vlm;

	@ApiModelProperty(value = "잉여슬러지량인발량(㎥/일)")
	public double sldg_drwn_srpl_sldg_pull_out;

	@ApiModelProperty(value = "반송슬러지 농도(%)")
	public double sldg_drwn_rtrn_cncn;

	@ApiModelProperty(value = "등록된 날짜")
	public Date update_time;
}
