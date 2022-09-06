package kr.co.mindone.intelligent.prediction.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;
@ApiModel(value = "PAC 투입량 예측", description = "prcs_anly_pac_inpt Domain Class")
public class PrePacInputVO {
    @ApiModelProperty(value = "PAC 투입량 예측 아이디")
    public int prcs_anly_pac_inpt_id;
    @ApiModelProperty(value = "날짜")
    public Date update_time;
    @ApiModelProperty(value = "예측여부")
    public String flag;
    @ApiModelProperty(value = "원수조 토출량 순시")
    public float PFI1001_AI_FL;
    @ApiModelProperty(value = "원수조 PO4P")
    public float PFI1001_AI_PO4P;
    @ApiModelProperty(value = "원수조 PH")
    public float PFI1001_AI_PH;
    @ApiModelProperty(value = "약품 투입량 순시")
    public String a_ptime;
    @ApiModelProperty(value = "약품 투입량 예측")
    public String PFI1003_AI_FL;
    @ApiModelProperty(value = "SBR처리수 유입유량")
    public float fi1002_ai_fl;
}
