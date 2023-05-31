package kr.co.mindone.intelligent.optimization.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

@ApiModel(value = "모의 현황의 실제 데이터", description = "모의 현황에 필요한 데이터")
@Getter
@Setter
public class OptiMchnDataVo {
	@ApiModelProperty(value = "전체 전력량 평균")
	private double ai_wh_avg;
	@ApiModelProperty(value = "전력 발생 갯수")
	private float ai_w_cnt;
	@ApiModelProperty(value = "전체 토출량 평균")
	private float fi102_ai_fl_avg;
	@ApiModelProperty(value = "전체 수심 평균")
	private float lt101_ai_lev_avg;
	@ApiModelProperty(value = "최초침전지 by pass 유량 평균")
	private float ftn102_ai_fl_avg;
	@ApiModelProperty(value = "유량조정조 by pass 유량 평균")
	private float ftn101_ai_fl_avg;
	@ApiModelProperty(value = "mbr 처리량 평균")
	private float fte101_ai_fl_avg;
	@ApiModelProperty(value = "sbr 처리량 평균")
	private float fi201_ai_fl_avg;
	@ApiModelProperty(value = "유량조정조 수심")
	private float lt201_ai_lev_avg;
	@ApiModelProperty(value = "최초침전지 처리량")
	private float fi301_ai_fl_avg;
	@ApiModelProperty(value = "DeNiPho 송풍량 평균")
	private float fi402_ai_fl_avg;
	@ApiModelProperty(value = "SBR 송풍량 평균")
	private float fi1001_ai_fl_avg;
	@ApiModelProperty(value = "슬러지 반송량 평균")
	private float fi501_ai_fl_avg;
}
