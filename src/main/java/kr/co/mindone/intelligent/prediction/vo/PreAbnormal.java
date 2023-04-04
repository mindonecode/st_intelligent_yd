package kr.co.mindone.intelligent.prediction.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;
@ApiModel(value = "진동기반 이상감지", description = "prcs_anly_abnr_det Domain Class")
public class PreAbnormal {
    @ApiModelProperty(value = "진동기반 이상감지 아이디")
    public int prcs_anly_abnr_det_id;
    @ApiModelProperty(value = "날짜")
    public Date update_time;
    @ApiModelProperty(value = "예측여부")
    public String flag;
    @ApiModelProperty(value = "이상감지 시점")
    public Date a_ptime;
    @ApiModelProperty(value = "진동 데이터")
    public float v_data;
    @ApiModelProperty(value = "임계치1")
    public float v_thres1;
    @ApiModelProperty(value = "임계치2")
    public float v_thres2;
    @ApiModelProperty(value = "진동 태그 데이터")
    public String v_tag;
}
