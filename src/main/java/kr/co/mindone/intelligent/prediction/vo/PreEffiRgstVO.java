package kr.co.mindone.intelligent.prediction.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;

@ApiModel(value = "처리효율 측정 데이터", description = "prcs_mntr_treat_effi Domain Class")
public class PreEffiRgstVO {
    @ApiModelProperty(value = "기록일자")  public Date update_time;
    @ApiModelProperty(value = "침사지-순수유입수 농도_toc") public double pr_inf_concn_toc;
    @ApiModelProperty(value = "침사지-순수유입수 농도_ss") public double pr_inf_concn_ss;
    @ApiModelProperty(value = "침사지-순수유입수 농도_tn") public double pr_inf_concn_tn;
    @ApiModelProperty(value = "침사지-순수유입수 농도_tp") public double pr_inf_concn_tp;
    @ApiModelProperty(value = "최종방류수 농도_toc") public double fnl_efl_concn_toc;
    @ApiModelProperty(value = "최종방류수 농도_ss") public double fnl_efl_concn_ss;
    @ApiModelProperty(value = "최종방류수 농도_tn") public double fnl_efl_concn_tn;
    @ApiModelProperty(value = "최종방류수 농도_tp") public double fnl_efl_concn_tp;
    @ApiModelProperty(value = "최초침전지 유입수 농도_toc") public double init_inf_incom_concn_toc;
    @ApiModelProperty(value = "최초침전지 유입수 농도_ss") public double init_inf_incom_concn_ss;
    @ApiModelProperty(value = "최초침전지 유입수 농도_tn") public double init_inf_incom_concn_tn;
    @ApiModelProperty(value = "최초침전지 유입수 농도_tp") public double init_inf_incom_concn_tp;
    @ApiModelProperty(value = "종침처리수 농도_toc") public double chong_treat_concn_toc;
    @ApiModelProperty(value = "종침처리수 농도_ss") public double chong_treat_concn_ss;
    @ApiModelProperty(value = "종침처리수 농도_tn") public double chong_treat_concn_tn;
    @ApiModelProperty(value = "종침처리수 농도_tp") public double chong_treat_concn_tp;
    @ApiModelProperty(value = "PSBR유입수 농도_toc") public double psbr_incom_concn_toc;
    @ApiModelProperty(value = "PSBR유입수 농도_ss") public double psbr_incom_concn_ss;
    @ApiModelProperty(value = "PSBR유입수 농도_tn") public double psbr_incom_concn_tn;
    @ApiModelProperty(value = "PSBR유입수 농도_tp") public double psbr_incom_concn_tp;
    @ApiModelProperty(value = "PSBR유출수 농도_toc") public double psbr_outcom_concn_toc;
    @ApiModelProperty(value = "PSBR유출수 농도_ss") public double psbr_outcom_concn_ss;
    @ApiModelProperty(value = "PSBR유출수 농도_tn") public double psbr_outcom_concn_tn;
    @ApiModelProperty(value = "PSBR유출수 농도_tp") public double psbr_outcom_concn_tp;
    @ApiModelProperty(value = "유입하수량") public double incom_amount;
    @ApiModelProperty(value = "최종방류량") public double fnl_outcom_amount;
    @ApiModelProperty(value = "초침유입하수량") public double fir_incom_amount;
    @ApiModelProperty(value = "발효액이송량") public double ferm_move_amount;
    @ApiModelProperty(value = "잉여슬러지 인발량") public double exce_slud_amount;
    @ApiModelProperty(value = "PSBR유입하수량") public double psbr_incom_amount;
    @ApiModelProperty(value = "PSBR처리수배출량") public double psbr_treat_amount;
    @ApiModelProperty(value = "등록계정")    public String regt_id;
    @ApiModelProperty(value = "등록일시")    public Date regt_dt;
    @ApiModelProperty(value = "수정계정")    public String updt_id;
    @ApiModelProperty(value = "수정일시")    public Date updt_dt;
    public double gtcb_purity_infwtr_bod;
    public double last_eflec_bod;
    public double frst_inflow_dnsty_bod;
    public double denipho_inflow_dnsty_bod;
    public double denipho_inflow_dnsty_toc;
    public double denipho_inflow_dnsty_ss;
    public double denipho_inflow_dnsty_tn;
    public double denipho_inflow_dnsty_tp;
    public double last_trt_wt_dnsty_bod;
    public double psbr_inflow_dnsty_bod;
    public double psbr_eflec_dnsty_bod;
    public double tpfct_inflow_dnsty_bod;
    public double tpfct_inflow_dnsty_toc;
    public double tpfct_inflow_dnsty_ss;
    public double tpfct_inflow_dnsty_tn;
    public double tpfct_inflow_dnsty_tp;
    public double tpfct_eflec_dnsty_bod;
    public double tpfct_eflec_dnsty_toc;
    public double tpfct_eflec_dnsty_ss;
    public double tpfct_eflec_dnsty_tn;
    public double tpfct_eflec_dnsty_tp;
    public double tpfct_inflow_swge_vol;
}