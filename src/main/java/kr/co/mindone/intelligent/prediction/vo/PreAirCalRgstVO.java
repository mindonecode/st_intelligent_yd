package kr.co.mindone.intelligent.prediction.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;

@ApiModel(value = "운영데이터 필요송풍량 계산 VO")
public class PreAirCalRgstVO {
    public Date update_time;
    //시트 수질관리
    public double firstSttnk_1st_bod;
    public double firstSttnk_1st_toc;
    public double firstSttnk_1st_tn;
    public double firstSttnk_1st_tp;
    public double finalSttnk_bod;
    public double finalSttnk_toc;
    public double finalSttnk_ss;
    public double finalSttnk_tn;
    public double finalSttnk_tp;
    public double psbr_infl_bod;
    public double psbr_infl_toc;
    public double psbr_infl_tn;
    public double psbr_infl_tp;
    public double psbr_spil_bod;
    public double psbr_spil_toc;
    public double psbr_spil_ss;
    public double psbr_spil_tn;
    public double psbr_spil_tp;
    public double intrmArtnk_no2;
    public double intrmArtnk_bncRate;
    public double denipho_rctnTank_wtemp;
    public double denipho_rctnTank_do;
    public double denipho_rctnTank_mlss;
    public double psbr_rctnTank_wtemp;
    public double psbr_rctnTank_do;
    public double psbr_rctnTank_mlss;
    //시트 수질데이터관리
    public double schinOtflw;
    public double psbr_inflwSwg;
    public double psbr_dschrTrwtr;
    public double ttlphInflw;
    public double finalSttnk_excwtAmnt;
    public double intrmArtnk_dschrAmnar;
    public double psbr_rctnTank_dschrAmnar;
    public double psbr_rctnTank_excwtAmnt;

    //필요공기량
    public double rqrdAirvl;

}