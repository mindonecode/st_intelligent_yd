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

    Double getPumpWtrDpth();

    List<HashMap<String, Object>> getDailyInflow(String startDate, String endDate);

    HashMap<String, Double> getEnrgyCnsmp(String startDate, String endDate);

    HashMap<String, Object> getPrcsEfc();

    List<HashMap<String, Double>> getDepthWaterData();

    List<HashMap<String, Double>> getAvgThrghData(String startDate, String endDate);

    List<HashMap<String, Double>> getTmsData();
}
