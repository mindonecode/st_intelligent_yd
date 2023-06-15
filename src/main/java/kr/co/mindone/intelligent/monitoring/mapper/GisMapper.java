package kr.co.mindone.intelligent.monitoring.mapper;

import kr.co.mindone.intelligent.monitoring.vo.*;
import org.apache.ibatis.annotations.Mapper;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Mapper
public interface GisMapper {

    List<GisManholeVo> getGisManHole();
    List<Map<String, Object>> getMahnUpper(String manhId);
    Map<String, Object> getMahnRcptr(List<String> manhIds);
    List<GisPipeVo> getGisPipe();

    List<Map<String, Object>> getPrcsDvsn();

    List<GisCustomerVo> getGisCustomer();
    List<Map<String, String>> getGisCustomerIdList();

    void inputGisManholeInfo(List<HashMap<String,Object>> list);
    void inputGisPipeInfo(List<HashMap<String,Object>> list);
    void inputGisCustomerInfo(List<HashMap<String,Object>> list);
    List<Map<String, Object>> inputGisChartInfo(GisChartRequestVo gisChartRequestVo);
    List<Map<String, Object>> gisAddrList(GisAddrListVo gisAddrListVo);
    List<Map<String, Object>> getInflowMonth(HashMap<String, Object> map);
    Map<String, Object> getPplineData(String month);
    List<Map<String, Object>> getPplineCurData(String month);
    List<Map<String, Object>> inputGisCmdResultCustomerInfo(List<HashMap<String,Object>> list, String column_name);
    Map<String, Object> getRcptrCnt(String year);
    void inputGisCmdResultManholeInfo(List<Map<String,Object>> list);
    void inputGisCmdResultPipeInfo(List<Map<String,Object>> list);

}
