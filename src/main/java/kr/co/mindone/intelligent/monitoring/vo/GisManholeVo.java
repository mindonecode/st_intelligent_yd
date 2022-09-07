package kr.co.mindone.intelligent.monitoring.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel(value = "GIS 맨홀 정보", description = "gis_manh_info Domain Class")
public class GisManholeVo {
    @ApiModelProperty(value = "맨홀 아이디")
    public String manh_id;
    @ApiModelProperty(value = "x좌표")
    public double point_x;
    @ApiModelProperty(value = "y좌표")
    public double point_y;
}
