package kr.co.mindone.intelligent.prediction.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;
@ApiModel(value = "일자료 등록항목", description = "prcs_dgns_dlyd_rgst Domain Class")
public class PreRgstDataVO {
    @ApiModelProperty(value = "일자료 등록항목 아이디")
    public int prcs_mntr_dlyd_rgst_id;
    @ApiModelProperty(value = "날짜")
    public Date date;
    @ApiModelProperty(value = "구분")
    public String flag;
    @ApiModelProperty(value = "유입부 강우량")
    public float inlt_rain_fall;
    @ApiModelProperty(value = "유입부 유입유량")
    public float inlt_infl_flow;
    @ApiModelProperty(value = "유입부 BOD")
    public float inlt_bod;
    @ApiModelProperty(value = "유입부 TOC")
    public float inlt_toc;
    @ApiModelProperty(value = "유입부 SS")
    public float inlt_ss;
    @ApiModelProperty(value = "유입부 T-N")
    public float inlt_tn;
    @ApiModelProperty(value = "유입부 T-P")
    public float inlt_tp;
    @ApiModelProperty(value = "유입부 대장균")
    public int inlt_esch_coli;
    @ApiModelProperty(value = "반응조 운전인자 BOD용적부하")
    public float rctn_drvn_fctr_bod_vlmt_load;
    @ApiModelProperty(value = "반응조 운전인자 SRT")
    public float rctn_drvn_fctr_srt;
    @ApiModelProperty(value = "반응조 운전인자 반송율")
    public float rctn_drvn_fctr_bnc_rate;
    @ApiModelProperty(value = "반응조 운전인자 수온")
    public float rctn_drvn_fctr_wtr_tmpr;
    @ApiModelProperty(value = "반응조 운전인자 DO")
    public float rctn_drvn_fctr_do;
    @ApiModelProperty(value = "반응조 운전인자 SVI")
    public float rctn_drvn_fctr_svi;
    @ApiModelProperty(value = "반응조 운전인자 MLSS")
    public float rctn_drvn_fctr_mlss;
    @ApiModelProperty(value = "반응조 운전인자 폭기용 송풍량")
    public float rctn_drvn_fctr_for_artn_air_vlm;
    @ApiModelProperty(value = "유출부 BOD")
    public float otlt_bod;
    @ApiModelProperty(value = "유출부 TOC")
    public float otlt_toc;
    @ApiModelProperty(value = "유출부 SS")
    public float otlt_ss;
    @ApiModelProperty(value = "유출부 T-N")
    public float otlt_tn;
    @ApiModelProperty(value = "유출부 T-P")
    public float otlt_tp;
    @ApiModelProperty(value = "유출부 대장균")
    public int otlt_esch_coli;
    @ApiModelProperty(value = "반송슬러지 농도(%)")
    public float sldg_drwn_rtrn_cncn;
    @ApiModelProperty(value = " 반송슬러지량(㎥/일)")
    public float sldg_drwn_rtrn_vlm;
    @ApiModelProperty(value = " 잉여슬러지량인발량(㎥/일)")
    public float sldg_drwn_srpl_sldg_pull_out;
    @ApiModelProperty(value = "생성자")
    public String regt_id;
    @ApiModelProperty(value = "생성일")
    public Date regt_dt;
    @ApiModelProperty(value = "수정자")
    public String updt_id;
    @ApiModelProperty(value = "수정일")
    public Date updt_dt;
}