package kr.co.mindone.intelligent.prediction.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;

@ApiModel(value = "운영데이터 필요송풍량 계산 VO")
public class PreAirCalRgstVO {
    public Date update_time;
    //시트 수질관리
    public double firststtnk_1st_bod;
    public double firststtnk_1st_toc;
    public double firststtnk_1st_tn;
    public double firststtnk_1st_tp;
    public double finalsttnk_bod;
    public double finalsttnk_toc;
    public double finalsttnk_ss;
    public double finalsttnk_tn;
    public double finalsttnk_tp;
    public double psbr_infl_bod;
    public double psbr_infl_toc;
    public double psbr_infl_tn;
    public double psbr_infl_tp;
    public double psbr_spil_bod;
    public double psbr_spil_toc;
    public double psbr_spil_ss;
    public double psbr_spil_tn;
    public double psbr_spil_tp;
    public double intrmartnk_no2;
    public double intrmartnk_bncrate;
    public double denipho_rctntank_wtemp;
    public double denipho_rctntank_do;
    public double denipho_rctntank_mlss;
    public double psbr_rctntank_wtemp;
    public double psbr_rctntank_do;
    public double psbr_rctntank_mlss;

    //시트 수질데이터관리
    public double schinotflw;
    public double psbr_inflwswg;
    public double psbr_dschrtrwtr;
    public double ttlphinflw;
    public double finalsttnk_excwtamnt;
    public double intrmartnk_dschramnar;
    public double psbr_rctntank_dschramnar;
    public double psbr_rctntank_excwtamnt;


    //필요공기량
    public double rqrdAirvl;

}