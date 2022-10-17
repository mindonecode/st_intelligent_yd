package kr.co.mindone.intelligent.monitoring.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel(value = "GIS 주소 요청 정보", description = "gis_customer_info Domain Class")
public class GisAddrListVo {
    @ApiModelProperty(value = "inputAddr")
    public String inputAddr;
}
