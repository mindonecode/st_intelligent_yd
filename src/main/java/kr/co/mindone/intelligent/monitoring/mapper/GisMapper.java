package kr.co.mindone.intelligent.monitoring.mapper;

import kr.co.mindone.intelligent.monitoring.vo.*;
import org.apache.ibatis.annotations.Mapper;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Mapper
public interface GisMapper {

    List<GisManholeVo> getGisManHole();
    List<GisPipeVo> getGisPipe();
    List<GisCustomerVo> getGisCustomer();
    List<Map<String, String>> getGisCustomerIdList();

    void inputGisManholeInfo(List<HashMap<String,Object>> list);
    void inputGisPipeInfo(List<HashMap<String,Object>> list);
    void inputGisCustomerInfo(List<HashMap<String,Object>> list);
    List<Map<String, Object>> inputGisChartInfo(GisChartRequestVo gisChartRequestVo);
    List<Map<String, Object>> GisAddrList(GisAddrListVo gisAddrListVo);

    List<Map<String, Object>> inputGisCmdResultCustomerInfo(List<HashMap<String,Object>> list, String column_name);
    void inputGisCmdResultManholeInfo(List<HashMap<String,Object>> list);
    void inputGisCmdResultPipeInfo(List<HashMap<String,Object>> list);

}
