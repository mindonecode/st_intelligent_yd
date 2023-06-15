package kr.co.mindone.intelligent.manage.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.xmlbeans.impl.xb.xsdschema.Public;

@ApiModel(value = "Agent 수집기록 검색 Vo", description = "clctr_stus_mntrg Domain Class")
public class AgentVo {

    @ApiModelProperty(value = "페이지 조회 row")
    public int pageSize;
    @ApiModelProperty(value = "페이지 순번")
    public int offset;
    @ApiModelProperty(value = "검색 코드")
    public String code;

    @ApiModelProperty(value = "시작날짜")
    public String startDate;

    @ApiModelProperty(value = "종료날짜")
    public String endDate;
}