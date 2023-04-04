package kr.co.mindone.intelligent.monitoring.mapper;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface MainMonMapper {

    Map<String, Double> wtgPmdayData(String startDate, String endDate);

	List<Map<String, Object>> ttpmpPowerData(String startDate, String endDate);

    List<Map<String, Object>> getFlowTankInflData(String startDate, String endDate);

    List<Map<String, Object>> getinflVlmData(String startDate, String endDate);


    List<Map<String, Object>> getBypassData(String startDate, String endDate);

    Double getPumpWtrDpth();

    List<Map<String, Object>> getDailyInflow(String startDate, String endDate);

    Map<String, Double> getEnrgyCnsmp(String startDate, String endDate);

    Map<String, Object> getPrcsEfc();

    List<Map<String, Double>> getDepthWaterData();

    List<Map<String, Double>> getAvgThrghData(String startDate, String endDate);

    List<Map<String, Double>> getTmsData();
}
