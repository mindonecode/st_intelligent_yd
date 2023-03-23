package kr.co.mindone.intelligent.electric.mapper;

import org.apache.ibatis.annotations.Mapper;

import java.util.HashMap;
import java.util.List;

@Mapper
public interface PwrMapper {
    List<HashMap<String, Object>> getEnergyUsageDay(String startDate, String endDate);

    List<HashMap<String, Object>> getEnergyUsageMonth(String startDate, String endDate);

    List<HashMap<String, Object>> getEnergyUsageYear(String startDate, String endDate);

    List<HashMap<String, Object>> getEnergyUnitLvl(String startDate, String endDate, String type);

    List<HashMap<String, Object>> getEnergyUsageMinute(String startDate, String endDate);

    List<HashMap<String, Object>> getEnergyMinuteActual(String startDate, String endDate);

    List<HashMap<String, Object>> getElectricMinuteCurrentData(String startDate, String endDate);

    List<HashMap<String, Object>> getElectricMinutePattern(String selectTime);

    List<HashMap<String, Object>> getEnergyMinuteWh(String startDate, String endDate);

    List<HashMap<String, Object>> getMinuteCnt(String startDate, String endDate);

    List<HashMap<String, Object>> getEnergyUsageDayW(String startDate, String endDate);

    List<HashMap<String, Object>> getEnergyUsageMonthW(String startDate, String endDate);

    List<HashMap<String, Object>> getEnergyUsageYearW(String startDate, String endDate);

    List<HashMap<String, Object>> getEnergyUsageMinuteW(String startDate, String endDate);

    List<HashMap<String, Object>> getEnergyUsageSeasonW(String startDate, String endDate);

    List<HashMap<String, Object>> getEnergyUsageHourW(String startDate, String endDate);

    List<HashMap<String, Object>> getEnergyUsageWeekW(String startDate, String endDate);

    List<HashMap<String, Object>> getEnergyDateActualW(String startDate, String endDate);

    List<HashMap<String, Object>> getEnergyHourAvgW(String startDate, String endDate);

    List<HashMap<String, Object>> getEnergyMinuteActualW(String startDate, String endDate);

    HashMap<String, Object> getEnergyPrcnDataW(String startDate, String endDate);

    HashMap<String, Object> getEnergyPrcnDataWh(String startDate, String endDate);

    HashMap<String, Object> getEnergymxmnAvrg(String startDate, String endDate);

    List<HashMap<String, Object>> getEnergyUsageMinute2(String startDate, String endDate);

    HashMap<String, Object> getEnergyPrcnDataW2(String startDate, String endDate);

    HashMap<String, Object> getEnergyPrcnDataWh2(String startDate, String endDate);

    List<HashMap<String, Object>> getEnergyDayActual(String selectTime);

    List<HashMap<String, Object>> getEnergyPrdct(String selectTime);

    List<HashMap<String, Object>> getElectricCurrentData(String startDate, String endDate);

    List<HashMap<String, Object>> getElectricCurrentPrdct(String startDate, String endDate);

    List<HashMap<String, Object>> getElectricPattern(String selectTime);
    List<HashMap<String, Object>> getElectricGroup(HashMap selectTime);
    List<HashMap<String, Object>> getEnergyHourActual(String startDate, String endDate);

    List<HashMap<String, Object>> getEnergyDateActual(String startDate, String endDate);

    List<HashMap<String, Object>> getEnergyHourAvg(String startDate, String endDate);
    List<HashMap<String, Object>> getEnergyUsageWeek(String startDate, String endDate);

    List<HashMap<String, Object>> getEnergyUsageSeason(String startDate, String endDate);


    List<HashMap<String, Object>> getEnergyUsageHour(String startDate, String endDate);
}
