package kr.co.mindone.intelligent.prediction.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;

@ApiModel(value = "일처리효율 측정 데이터", description = "prcs_mntr_treat_effi Domain Class")
public class PreUtilizationVO {
    @ApiModelProperty(value = "기록일자")  public Date update_time;
    @ApiModelProperty(value = "disposal_toc") public double disposal_toc;
    @ApiModelProperty(value = "disposal_ss") public double disposal_ss;
    @ApiModelProperty(value = "disposal_tn") public double disposal_tn;
    @ApiModelProperty(value = "disposal_tp") public double disposal_tp;
    @ApiModelProperty(value = "denipho_toc") public double denipho_toc;
    @ApiModelProperty(value = "denipho_ss") public double denipho_ss;
    @ApiModelProperty(value = "denipho_tn") public double denipho_tn;
    @ApiModelProperty(value = "denipho_tp") public double denipho_tp;
    @ApiModelProperty(value = "psbr_toc") public double psbr_toc;
    @ApiModelProperty(value = "psbr_ss") public double psbr_ss;
    @ApiModelProperty(value = "psbr_tn") public double psbr_tn;
    @ApiModelProperty(value = "psbr_tp") public double psbr_tp;

}