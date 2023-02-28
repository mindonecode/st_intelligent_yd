package kr.co.mindone.intelligent.monitoring.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;

@ApiModel(value = "유입량태그수집  테이블", description = "infl_vol_tag_clct Domain Class")
public class MonInfoVolAvgVo {

        @ApiModelProperty(value = "기록시간")
        public Date recd_dt;

        @ApiModelProperty(value = "방류유량순시")
        public double fi301_ai_fl_avg;

        @ApiModelProperty(value = "회분식반응조공급량순시")
        public double fi201_ai_fl_avg;

        @ApiModelProperty(value = "비상방류순시")
        public double fte101_ai_fl_avg;

}
