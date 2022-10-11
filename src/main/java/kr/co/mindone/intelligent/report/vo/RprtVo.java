package kr.co.mindone.intelligent.report.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel(value = "공정제어 계측통계 보고서", description = "통계보고서 그리드 VO")
public class RprtVo {
    @ApiModelProperty(value = "시간정보")
    public int date;
    @ApiModelProperty(value = "그룹번호")
    public int grp;
    @ApiModelProperty(value = "세부번호")
    public int srt;
    @ApiModelProperty(value = "설명")
    public String expl;
    @ApiModelProperty(value = "태그 아이디")
    public String tag_id;
    @ApiModelProperty(value = "단위")
    public String unit;
    @ApiModelProperty(value = "수집 데이터(ea)")
    public double acqs_data;
    @ApiModelProperty(value = "이상 데이터(ea)")
    public double anml_data;
    @ApiModelProperty(value = "이상 계측율(ea)")
    public double abnr_msrm;
    @ApiModelProperty(value = "평군")
    public double avrg;
    @ApiModelProperty(value = "최대")
    public double mxmm;
    @ApiModelProperty(value = "최소")
    public double mnmm;
    @ApiModelProperty(value = "표준편차")
    public double stnd_dvtn;
}
