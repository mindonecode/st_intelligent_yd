package kr.co.mindone.intelligent.electric.mapper;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface PwrMapper {
    List<Map<String, Object>> getEnergyUsageDay(String startDate, String endDate);

    List<Map<String, Object>> getEnergyUsageMonth(String startDate, String endDate);

    List<Map<String, Object>> getEnergyUsageYear(String startDate, String endDate);

    List<Map<String, Object>> getEnergyUnitLvl(String startDate, String endDate, String type);

    List<Map<String, Object>> getEnergyUsageMinute(String startDate, String endDate);

    List<Map<String, Object>> getEnergyMinuteActual(String startDate, String endDate);

    List<Map<String, Object>> getElectricMinuteCurrentData(String selectTime);

    List<Map<String, Object>> getElectricMinutePattern(String selectTime);

    List<Map<String, Object>> getEnergyUsageDayW(String startDate, String endDate);

    List<Map<String, Object>> getEnergyUsageMonthW(String startDate, String endDate);

    List<Map<String, Object>> getEnergyUsageYearW(String startDate, String endDate);

    List<Map<String, Object>> getEnergyUsageMinuteW(String startDate, String endDate);

    List<Map<String, Object>> getEnergyUsageSeasonW(String startDate, String endDate);

    List<Map<String, Object>> getEnergyUsageHourW(String startDate, String endDate);

    List<Map<String, Object>> getEnergyUsageWeekW(String startDate, String endDate);

    List<Map<String, Object>> getEnergyDateActualW(String startDate, String endDate);

    List<Map<String, Object>> getEnergyHourAvgW(String startDate, String endDate);

    List<Map<String, Object>> getEnergyMinuteActualW(String startDate, String endDate);

    Map<String, Object> getEnergyPrcnDataW(String startDate, String endDate);

    Map<String, Object> getEnergyPrcnDataWh(String startDate, String endDate);

    Map<String, Object> getEnergymxmnAvrg(String startDate, String endDate);

    List<Map<String, Object>> getEnergyUsageMinute2(String startDate, String endDate);

    Map<String, Object> getEnergyPrcnDataW2(String startDate, String endDate);

    Map<String, Object> getEnergyPrcnDataWh2(String startDate, String endDate);

    List<Map<String, Object>> getEnergyDayActual(String selectTime);

    List<Map<String, Object>> getEnergyPrdct(String startDate, String endDate);

    List<Map<String, Object>> getElectricHourCurrentData(String startDate, String endDate);

    List<Map<String, Object>> getElectricCurrentPrdct(String startDate, String endDate);

    List<Map<String, Object>> getElectricPattern(String selectTime);
    List<Map<String, Object>> getElectricGroup(Map selectTime);
    List<Map<String, Object>> getEnergyHourActual(String startDate, String endDate);

    List<Map<String, Object>> getEnergyDateActual(String startDate, String endDate);

    List<Map<String, Object>> getEnergyHourAvg(String startDate, String endDate);
    List<Map<String, Object>> getEnergyUsageWeek(String startDate, String endDate);

    List<Map<String, Object>> getEnergyUsageSeason(String startDate, String endDate);


    List<Map<String, Object>> getEnergyUsageHour(String startDate, String endDate);
}
