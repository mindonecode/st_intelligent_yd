package kr.co.mindone.intelligent.prediction.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;
@ApiModel(value = "공정분석 예측Tag", description = "prcs_anly Domain Class")
public class PreAnlyTagVo {
    @ApiModelProperty(value = "날짜")
    public Date update_time;
    @ApiModelProperty(value = "예측여부")
    public String flag;
    @ApiModelProperty(value = "유입량 순시")
    public float fi102_ai_fl;
    @ApiModelProperty(value = "회분식 반응조 수위")
    public float lt201_ai_lev;
    @ApiModelProperty(value = "방류유량 순시")
    public float fi301_ai_fl;
    @ApiModelProperty(value = "약품 투입량 예측")
    public String pfi1003_ai_fl;
    @ApiModelProperty(value = "PSBR송풍량 예측")
    public float p_fi1001_ai_fl;
    @ApiModelProperty(value = "SS 농도")
    public float ss201_ai_ss;
    @ApiModelProperty(value = "DeNipho송풍량 예측")
    public float p_fi402_ai_fl;
    @ApiModelProperty(value = "접촉산화조공기공급량A 순시")
    public float fi401a_ai_fl;
    @ApiModelProperty(value = "송풍기토출량 순시")
    public float fi1001_ai_fl;
    @ApiModelProperty(value = "반송슬러지 농도")
    public float dt501_ai_ph;
    @ApiModelProperty(value = "슬러지 인발량")
    public float fi501_al_fl;
    @ApiModelProperty(value = "유량조정조 유입량")
    public float fi199_ai_fl;

}
