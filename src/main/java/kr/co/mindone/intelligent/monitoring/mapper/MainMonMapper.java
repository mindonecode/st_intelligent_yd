package kr.co.mindone.intelligent.monitoring.mapper;

import org.apache.ibatis.annotations.Mapper;

import java.util.HashMap;
import java.util.List;

@Mapper
public interface MainMonMapper {

    HashMap<String, Double> wtgPmdayData(String startDate, String endDate);

	List<HashMap<String, Object>> ttpmpPowerData(String startDate, String endDate);

    List<HashMap<String, Object>> getFlowTankInflData(String startDate, String endDate);

    List<HashMap<String, Object>> getinflVlmData(String startDate, String endDate);


    List<HashMap<String, Object>> getBypassData(String startDate, String endDate);
}
