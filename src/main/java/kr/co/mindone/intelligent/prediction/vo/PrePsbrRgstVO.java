package kr.co.mindone.intelligent.prediction.vo;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;

@ApiModel(value = "공정진단 PSBR 운영데이터", description = "prcs_dgns_psbr_rgst Domain Class")
public class PrePsbrRgstVO {
    @ApiModelProperty(value = "기록일자")
    public Date update_time;
    @ApiModelProperty(value = "강우량")
    public double inlt_rain_fall;
    @ApiModelProperty(value = "유입유량")
    public double inlt_infl_flow;
    @ApiModelProperty(value = "TOC IN")
    public double inlt_toc;
    @ApiModelProperty(value = "SS IN")
    public double inlt_ss;
    @ApiModelProperty(value = "TN IN")
    public double inlt_tn;
    @ApiModelProperty(value = "TP IN")
    public double inlt_tp;
    @ApiModelProperty(value = "SRT")
    public double rctn_drvn_fctr_srt;
    @ApiModelProperty(value = "수온")
    public double rctn_drvn_fctr_wtr_tmpr;
    @ApiModelProperty(value = "DO")
    public double rctn_drvn_fctr_do;
    @ApiModelProperty(value = "SVI")
    public double rctn_drvn_fctr_svi;
    @ApiModelProperty(value = "MLSS")
    public double rctn_drvn_fctr_mlss;
    @ApiModelProperty(value = "TOC OUT")
    public double otlt_toc;
    @ApiModelProperty(value = "SS OUT")
    public double otlt_ss;
    @ApiModelProperty(value = "TN OUT")
    public double otlt_tn;
    @ApiModelProperty(value = "TP OUT")
    public double otlt_tp;
    @ApiModelProperty(value = "PSBR처리수배출량")
    public double trtd_dsch;
    @ApiModelProperty(value = "총인설비유입량")
    public double ttlp_fclt;
    @ApiModelProperty(value = "최종방류량")
    public double fnl_dsch;
    @ApiModelProperty(value = "등록계정")
    public String regt_id;
    @ApiModelProperty(value = "등록일시")
    public Date regt_dt;
    @ApiModelProperty(value = "수정계정")
    public String updt_id;
    @ApiModelProperty(value = "수정일시")
    public Date updt_dt;

    @SuppressFBWarnings("HE_EQUALS_USE_HASHCODE")
    @Override
    public boolean equals(Object obj) {
        if(obj != null && obj instanceof PrePsbrRgstVO){
            return  ((PrePsbrRgstVO) obj).update_time.equals(this.update_time);
        }
        return super.equals(obj);
    }
}