package kr.co.mindone.intelligent.prediction.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;
@ApiModel(value = "유입량 예측", description = "prcs_anly_infl Domain Class")
public class PreInflowVO {
    @ApiModelProperty(value = "유입량 예측 아이디")
    public int prcs_anly_infl_Id;
    @ApiModelProperty(value = "날짜")
    public Date update_time;
    @ApiModelProperty(value = "예측 여부")
    public String flag;
    @ApiModelProperty(value = "유입량 순시")
    public float fi102_ai_fl;
    @ApiModelProperty(value = "유입량 적산")
    public float FI804_AI_FL;
    @ApiModelProperty(value = "유량 순시")
    public String p_fi102_ai_fl;
    @ApiModelProperty(value = "비상방류 순시")
    public String p_fi101_ai_fl;
    @ApiModelProperty(value = "회분식 반응조 공급량 순시")
    public float fi201_ai_fl;
    @ApiModelProperty(value = "포기용 송풍기 토출량 순시")
    public float fi402_ai_fl;
    @ApiModelProperty(value = "회분식 반응조 수위")
    public float lt201_ai_lev;
    @ApiModelProperty(value = "MBR 유입량")
    public float fte101_ai_fl;
    @ApiModelProperty(value = "비상 방류 순시")
    public float fi101_ai_fl;
    @ApiModelProperty(value = "방류 유량 순시")
    public float fi301_ai_fl;
    @ApiModelProperty(value = "BYPASS 방류유량순시")
    public float ftn102_ai_fl;
    @ApiModelProperty(value = "BYPASS 유입유량순시")
    public float ftn101_ai_fl;
    @ApiModelProperty(value = "유량조정조 수위")
    public float lt101_ai_lev;
    @ApiModelProperty(value = "유량조정조 A 수위")
    public float lte101a_ai_lev;
    @ApiModelProperty(value = "약품투입량")
    public float pfi1003_ai_fl;
}
