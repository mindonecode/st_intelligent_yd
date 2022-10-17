package kr.co.mindone.intelligent.monitoring.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel(value = "GIS 차트 요청 정보", description = "gis_chart_info Domain Class")
public class GisChartRequestVo {

    @ApiModelProperty(value = "id")
    public String id;
    @ApiModelProperty(value = "elementType")
    public String elementType;
    @ApiModelProperty(value = "date")
    public String date;
}
