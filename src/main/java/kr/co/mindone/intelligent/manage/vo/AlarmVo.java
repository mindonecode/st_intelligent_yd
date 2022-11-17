package kr.co.mindone.intelligent.manage.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;

@ApiModel(value = "알람 내용", description = "syst_mngm_alrm_hist Domain Class")
public class AlarmVo {

    @ApiModelProperty(value = "알람 레벨")
    public String alrm_level;
    @ApiModelProperty(value = "알람 생성 시간")
    public Date update_time;
    @ApiModelProperty(value = "확인 시간")
    public String start_time;
    @ApiModelProperty(value = "검색 시작 시간")
    public String end_time;
    @ApiModelProperty(value = "검색 끝 시간")
    public Date confirm_time;
    @ApiModelProperty(value = "카테고리 종류")
    public String category;
    @ApiModelProperty(value = "알람 내용")
    public String content;
    @ApiModelProperty(value = "조치내역")
    public String action_details;
    @ApiModelProperty(value = "확인 시간")
    public String confirmor_name;
    @ApiModelProperty(value = "처리 유무")
    public String action_flag;
    @ApiModelProperty(value = "알람ID")
    public String alarm_id;
    @ApiModelProperty(value = "알람수량")
    public String alarm_count;

}