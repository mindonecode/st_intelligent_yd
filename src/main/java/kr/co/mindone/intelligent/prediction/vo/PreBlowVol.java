package kr.co.mindone.intelligent.prediction.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;
@ApiModel(value = "송풍량 예측", description = "prcs_anly_blow_vol Domain Class")
public class PreBlowVol {
    @ApiModelProperty(value = "송풍량 예측 아이디")
    public int prcs_anly_blow_vol_id;
    @ApiModelProperty(value = "날짜")
    public Date update_time;
    @ApiModelProperty(value = "예측여부")
    public String flag;
    @ApiModelProperty(value = "송풍기 토출량 순시")
    public float fi1001_ai_fl;
    @ApiModelProperty(value = "포기용 송풍기 토출량 순시")
    public float fi402_ai_fl;
    @ApiModelProperty(value = "접촉산화조 공기 공급량 A순시")
    public float fi401a_ai_fl;
    @ApiModelProperty(value = "접촉산화조 공기 공급량 B순시")
    public float fi401b_ai_fl;
    @ApiModelProperty(value = "접촉산화조 공기 공급량 C순시")
    public float fi401c_ai_fl;
    @ApiModelProperty(value = "접촉산화조 공기 공급량 D순시")
    public float fi401d_ai_fl;
    @ApiModelProperty(value = "접촉산화조 A DO")
    public float do401a_ai_do;
    @ApiModelProperty(value = "접촉산화조 B DO")
    public float do401b_ai_do;
    @ApiModelProperty(value = "접촉산화조 C DO")
    public float do401c_ai_do;
    @ApiModelProperty(value = "접촉산화조 D DO")
    public float do401d_ai_do;
    @ApiModelProperty(value = "접촉산화조 A ORP")
    public float orp402a_ai_orp;
    @ApiModelProperty(value = "접촉산화조 B ORP")
    public float orp402b_ai_orp;
    @ApiModelProperty(value = "접촉산화조 C ORP")
    public float orp402c_ai_orp;
    @ApiModelProperty(value = "접촉산화조 A MLSS")
    public float mlss403a_ai_mlss;
    @ApiModelProperty(value = "접촉 산화조 BMLSS")
    public float mlss403b_ai_mlss;
    @ApiModelProperty(value = "송풍량 예측")
    public String p_fi1001_ai_fl;
    @ApiModelProperty(value = "송풍량 예측")
    public String p_fi402_ai_fl;
    @ApiModelProperty(value = "PSBR DO 정보")
    public float do1001_ai_do;
    @ApiModelProperty(value = "PSBR ORP 정보")
    public float orp1002_ai_orp;
    @ApiModelProperty(value = "PSBR MLSS 정보")
    public float mlss1003_ai_mlss;
    @ApiModelProperty(value = "PSBR PH 정보")
    public float slt1001_ai_ph;
    @ApiModelProperty(value = "Denipho PH 정보")
    public float dt404_ai_ph;
}
