package kr.co.mindone.intelligent.manage.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;

@ApiModel(value = "설비조치사항 관리", description = "prcs_anly_fclt_actn Domain Class")
public class FcltyVo {
    @ApiModelProperty(value = "설비조치사항 테이블 아이디")
    public int prcs_anly_fclt_actn_id;
    @ApiModelProperty(value = "설비조치사항 일시")
    public Date update_time;
    @ApiModelProperty(value = "설비 이름")
    public String fclty_name;
    @ApiModelProperty(value = "조치사항 이력")
    public String actn_history;

}