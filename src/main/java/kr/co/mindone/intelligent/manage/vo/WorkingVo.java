package kr.co.mindone.intelligent.manage.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel(value = "작업일지 내용", description = "syst_mngm_working_hist Domain Class")
public class WorkingVo {

    @ApiModelProperty(value = "작업ID")
    public String working_id;
    @ApiModelProperty(value = "시설 코드")
    public String cmmn_cd;
    @ApiModelProperty(value = "작업일지 생성 시간")
    public String update_time;
    @ApiModelProperty(value = "작업 조치 내용")
    public String content;

    @Override
    public String toString() {
        return "WorkingVo{" +
                "working_id='" + working_id + '\'' +
                ", cmmn_cd='" + cmmn_cd + '\'' +
                ", update_time='" + update_time + '\'' +
                ", content='" + content + '\'' +
                '}';
    }
}