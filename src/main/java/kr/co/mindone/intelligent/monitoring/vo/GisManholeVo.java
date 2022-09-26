package kr.co.mindone.intelligent.monitoring.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel(value = "GIS 멘홀 정보", description = "gis_manhole_info Domain Class")
public class GisManholeVo {
    @ApiModelProperty(value = "x")
    public double x;
    @ApiModelProperty(value = "y")
    public double y;
    @ApiModelProperty(value = "manh_id")
    public String manh_id;
    @ApiModelProperty(value = "invertelev")
    public String invertelev;
    @ApiModelProperty(value = "rimelev")
    public String rimelev;
    @ApiModelProperty(value = "depthmanhole")
    public String depthmanhole;
    @ApiModelProperty(value = "depthwater")
    public String depthwater;
}
