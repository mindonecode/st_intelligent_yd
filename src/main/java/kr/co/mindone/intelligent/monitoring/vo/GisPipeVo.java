package kr.co.mindone.intelligent.monitoring.vo;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel(value = "GIS 파이프 정보", description = "gis_pipe_info Domain Class")
public class GisPipeVo {
    @ApiModelProperty(value = "pipe_id")
    public String pipe_id;
    @ApiModelProperty(value = "inletnode")
    public String inletnode;
    @ApiModelProperty(value = "outletnode")
    public String outletnode;
    @ApiModelProperty(value = "pipe_length")
    public String pipe_length;
    @ApiModelProperty(value = "xsection")
    public String xsection;
    @ApiModelProperty(value = "geom")
    public String geom;
    @ApiModelProperty(value = "slope")
    public String slope;
    @ApiModelProperty(value = "flow_rate_cmh")
    public String flow_rate_cmh;
    @ApiModelProperty(value = "inletnode_x")
    public double  inletnode_x;
    @ApiModelProperty(value = "inletnode_y")
    public double  inletnode_y;
    @ApiModelProperty(value = "outletnode_x")
    public double outletnode_x;
    @ApiModelProperty(value = "outletnode_y")
    public double outletnode_y;

}



