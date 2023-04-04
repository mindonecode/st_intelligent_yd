package kr.co.mindone.intelligent.prediction.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;
@ApiModel(value = "유량 조절설비", description = "prcs_anly_flow_adj Domain Class")
public class PreFlowAdjVO {
    @ApiModelProperty(value = "유량 조절설비 아이디")
    public int prcs_anly_flow_adj_id;
    @ApiModelProperty(value = "날짜")
    public Date update_time;
    @ApiModelProperty(value = "예측여부")
    public String flag;
    @ApiModelProperty(value = "유량조정조수위 A")
    public double lte101a_ai_lev;
    @ApiModelProperty(value = "유량조정조수위 B")
    public double lte101b_ai_lev;
    @ApiModelProperty(value = "회분식 반응조 공급량 순시")
    public float fi201_ai_fl;
    @ApiModelProperty(value = "회분식 반응조 공급량 적산")
    public float fq201_ai_flsm;
    @ApiModelProperty(value = "회분식 반응조 수위")
    public float lt1001_ai_lev;
    @ApiModelProperty(value = "회분식 반응조 공급량 관련")
    public String pre_bat_fe;
    @ApiModelProperty(value = "최초 침전지 공급량 관련")
    public String pre_sed_fe;
}
