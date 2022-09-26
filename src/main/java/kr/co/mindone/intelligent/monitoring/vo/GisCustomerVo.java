package kr.co.mindone.intelligent.monitoring.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel(value = "GIS 수용가 정보", description = "gis_customer_info Domain Class")
public class GisCustomerVo {
    @ApiModelProperty(value = "dmnd_no")
    public String dmnd_no;
    @ApiModelProperty(value = "x_coord")
    public double x_coord;
    @ApiModelProperty(value = "y_coord")
    public double y_coord;
    @ApiModelProperty(value = "dmnd_addr")
    public String dmnd_addr;
    @ApiModelProperty(value = "manh_id")
    public String manh_id;
    @ApiModelProperty(value = "treatment_area")
    public String treatment_area;
}
