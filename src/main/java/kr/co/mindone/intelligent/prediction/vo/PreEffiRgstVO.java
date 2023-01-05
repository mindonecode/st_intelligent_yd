package kr.co.mindone.intelligent.prediction.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;

@ApiModel(value = "처리효율 측정 데이터", description = "prcs_mntr_treat_effi Domain Class")
public class PreEffiRgstVO {
    @ApiModelProperty(value = "기록일자")
    public Date update_time;
    @ApiModelProperty(value = "최종방류수_toc")
    public double fnl_efl_concn_toc;
    @ApiModelProperty(value = "최종방류수_ss")
    public double fnl_efl_concn_ss;
    @ApiModelProperty(value = "최종방류수_in")
    public double fnl_efl_concn_tn;
    @ApiModelProperty(value = "TOC 최종방류수_tp")
    public double fnl_efl_concn_tp;
    @ApiModelProperty(value = "침사지-순수유입수_toc")
    public double pr_Inf_concn_toc;
    @ApiModelProperty(value = "침사지-순수유입수_ss")
    public double pr_Inf_concn_ss;
    @ApiModelProperty(value = "침사지-순수유입수_tn")
    public double pr_Inf_concn_tn;
    @ApiModelProperty(value = "침사지-순수유입수_tp")
    public double pr_Inf_concn_tp;
    @ApiModelProperty(value = "유입 하수량")
    public double inf_swg;
    @ApiModelProperty(value = "발효액이송량")
    public double afrmlqd_trnsf_amnt;
    @ApiModelProperty(value = "등록계정")
    public String regt_id;
    @ApiModelProperty(value = "등록일시")
    public Date regt_dt;
    @ApiModelProperty(value = "수정계정")
    public String updt_id;
    @ApiModelProperty(value = "수정일시")
    public Date updt_dt;
}