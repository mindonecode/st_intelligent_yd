package kr.co.mindone.intelligent.electric.mapper;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface PwrMapper {
    List<Map<String, Object>> getEnergyUsageDay(String startDate, String endDate, String type);

    List<Map<String, Object>> getEnergyUsageMonth(String startDate, String endDate, String type);

    List<Map<String, Object>> getEnergyUsageYear(String startDate, String endDate, String type);


    List<Map<String, Object>> getEnergyMinuteActual(String startDate, String endDate);

    List<Map<String, Object>> getElectricMinuteCurrentData(String selectTime);

    List<Map<String, Object>> getElectricMinutePattern(String selectTime);


    List<Map<String, Object>> getEnergyDateActualW(String startDate, String endDate);

    List<Map<String, Object>> getEnergyHourAvgW(String startDate, String endDate);

    List<Map<String, Object>> getEnergyMinuteActualW(String startDate, String endDate);

    Map<String, Object> getPwrMonitoringPrcnData(String startDate, String endDate);

    Map<String, Object> getEnergymxmnAvrg(String startDate, String endDate);

    List<Map<String, Object>> getEnergyAnlyMinuteData(String startDate, String endDate);



    Map<String, Object> getEnergyAnlyPrcnData(String startDate, String endDate);

    List<Map<String, Object>> getEnergyPrdct(String startDate, String endDate);

    List<Map<String, Object>> getElectricHourCurrentData(String startDate, String endDate);

    List<Map<String, Object>> getElectricGroup(Map selectTime);

    List<Map<String, Object>> getEnergyDateActual(String startDate, String endDate);

    List<Map<String, Object>> getEnergyHourAvg(String startDate, String endDate);
    List<Map<String, Object>> getEnergyUsageWeek(String startDate, String endDate, String type);

    List<Map<String, Object>> getEnergyUsageSeason(String startDate, String endDate, String type);


    List<Map<String, Object>> getEnergyUsageHour(String startDate, String endDate, String type);

    Integer getPwrThrhidCnt(String selectTime, String fclt_tag);

    List<Map<String, Object>> getPwrThrhidVal(String selectTime, String fclt_tag);

    List<Map<String, Object>> getEnergyUsageMinute(String startDate, String endDate, String type);

    Map<String, Object> getPwrMonitoringPrcnWData(String startDate, String endDate);

    List<Map<String, Double>> getCntrDaysData(String startDate, String endDate);
}
