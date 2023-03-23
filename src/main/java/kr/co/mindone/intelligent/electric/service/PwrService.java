package kr.co.mindone.intelligent.electric.service;

import kr.co.mindone.intelligent.common.base.BaseService;
import kr.co.mindone.intelligent.electric.mapper.PwrMapper;
import kr.co.mindone.intelligent.monitoring.mapper.MonitoringMapper;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;

@Slf4j
@Service
@AllArgsConstructor
public class PwrService extends BaseService {
    PwrMapper pwrMapper;
    MonitoringMapper monitoringMapper;
    public List<HashMap<String, Object>> getEnergyUsageHour(String startDate, String endDate) {
        String dateKey = "hour";
        List<HashMap<String, Object>> hourList =
                listSumTool(
                        pwrMapper.getEnergyUsageHour(startDate, endDate),
                        pwrMapper.getEnergyUsageHourW(startDate, endDate),
                        dateKey
                );

        List<HashMap<String, Object>> hourUnitLvl = pwrMapper.getEnergyUnitLvl(startDate, endDate, "hour");
        return listSumTool(hourList, hourUnitLvl, dateKey);
    }

    public List<HashMap<String, Object>> getEnergyUsageWeek(String startDate, String endDate) {
        String dateKey = "week";
        List<HashMap<String, Object>> weekList =
                listSumTool(
                        pwrMapper.getEnergyUsageWeek(startDate, endDate),
                        pwrMapper.getEnergyUsageWeekW(startDate, endDate),
                        dateKey
                );

        List<HashMap<String, Object>> weekUnitLvl = pwrMapper.getEnergyUnitLvl(startDate, endDate, "week");
        return listSumTool(weekList, weekUnitLvl, dateKey);
    }

    public List<HashMap<String, Object>> getEnergyUsageSeason(String startDate, String endDate) {
        String dateKey = "season";
        List<HashMap<String, Object>> seasonList =
                listSumTool(
                        pwrMapper.getEnergyUsageSeason(startDate, endDate),
                        pwrMapper.getEnergyUsageSeasonW(startDate, endDate),
                        dateKey
                );

        List<HashMap<String, Object>> seasonUnitLvl = pwrMapper.getEnergyUnitLvl(startDate, endDate, "season");
        return listSumTool(seasonList, seasonUnitLvl, dateKey);
    }

    public List<HashMap<String, Object>> getEnergyDateActual(String startDate, String endDate) {
        return listSumTool(
                pwrMapper.getEnergyDateActual(startDate, endDate),
                pwrMapper.getEnergyDateActualW(startDate, endDate),
                "date"
        );
    }

    public List<HashMap<String, Object>> getEnergyHourAvg(String startDate, String endDate) {
        return listSumTool(
                pwrMapper.getEnergyHourAvg(startDate, endDate),
                pwrMapper.getEnergyHourAvgW(startDate, endDate),
                "date"
        );
    }

    public List<HashMap<String, Object>> getEnergyUsageDay(String startDate, String endDate) {
        String dateKey = "date";
        List<HashMap<String, Object>> dayList =
                listSumTool(
                        pwrMapper.getEnergyUsageDay(startDate, endDate),
                        pwrMapper.getEnergyUsageDayW(startDate, endDate),
                        dateKey
                );
        List<HashMap<String, Object>> dayUnitLvl = pwrMapper.getEnergyUnitLvl(startDate, endDate, "day");
        return listSumTool(dayList, dayUnitLvl, dateKey);
    }

    public List<HashMap<String, Object>> getEnergyUsageMonth(String startDate, String endDate) {
        String dateKey = "date";
        List<HashMap<String, Object>> monthList =
                listSumTool(
                        pwrMapper.getEnergyUsageMonth(startDate, endDate),
                        pwrMapper.getEnergyUsageMonthW(startDate, endDate),
                        dateKey
                );
        List<HashMap<String, Object>> monthUnitLvl = pwrMapper.getEnergyUnitLvl(startDate, endDate, "month");
        return listSumTool(monthList, monthUnitLvl, dateKey);
    }

    public List<HashMap<String, Object>> getEnergyUsageYear(String startDate, String endDate) {
        String dateKey = "date";
        List<HashMap<String, Object>> yearList =
                listSumTool(
                        pwrMapper.getEnergyUsageYear(startDate, endDate),
                        pwrMapper.getEnergyUsageYearW(startDate, endDate),
                        dateKey
                );
        List<HashMap<String, Object>> yearUnitLvl = pwrMapper.getEnergyUnitLvl(startDate, endDate, "year");
        return listSumTool(yearList, yearUnitLvl, dateKey);
    }

    public List<HashMap<String, Object>> listSumTool(List<HashMap<String, Object>> list1, List<HashMap<String, Object>> list2, String dateKey) {
        for (HashMap<String, Object> objectHashMap : list1) {
            for (HashMap<String, Object> stringObjectHashMap : list2) {
                if (objectHashMap.get(dateKey).equals(stringObjectHashMap.get(dateKey))) {
                    objectHashMap.putAll(stringObjectHashMap);
                }
            }
        }
        return list1;
    }

    public List<HashMap<String, Object>> getEnergyUsageMinute(String startDate, String endDate) {
        String dateKey = "date";
        List<HashMap<String, Object>> minuteList =
                listSumTool(
                        pwrMapper.getEnergyUsageMinute(startDate, endDate),
                        pwrMapper.getEnergyUsageMinuteW(startDate, endDate),
                        dateKey
                );
        List<HashMap<String, Object>> minuteUnitLvl = pwrMapper.getEnergyUnitLvl(startDate, endDate, "minute");

        return listSumTool(minuteList, minuteUnitLvl, dateKey);
    }

    public List<HashMap<String, Object>> getEnergyUnitLvlMinute(String startDate, String endDate) {
        return pwrMapper.getEnergyUnitLvl(startDate, endDate, "minute");
    }

    public List<HashMap<String, Object>> getEnergyMinuteActual(String startDate, String endDate) {
        return listSumTool(
                pwrMapper.getEnergyMinuteActual(startDate, endDate),
                pwrMapper.getEnergyMinuteActualW(startDate, endDate),
                "date"
        );

    }

    public List<HashMap<String, Object>> getElectricMinuteCurrentData(String startDate, String endDate) {
        return pwrMapper.getElectricMinuteCurrentData(startDate, endDate);
    }

    public List<HashMap<String, Object>> getElectricMinutePattern(String selectTime) {
        return pwrMapper.getElectricMinutePattern(selectTime);
    }

    public HashMap<String, Object> getEnergyPrcnDataW(String startDate, String endDate) {
        return pwrMapper.getEnergyPrcnDataW(startDate, endDate);
    }

    public HashMap<String, Object> getEnergyPrcnDataWh(String startDate, String endDate) {
        return pwrMapper.getEnergyPrcnDataWh(startDate, endDate);
    }
    public HashMap<String, Object> getEnergymxmnAvrg(String startDate, String endDate) {
        return pwrMapper.getEnergymxmnAvrg(startDate, endDate);
    }
    public List<HashMap<String, Object>> getEnergyUsageMinute2(String startDate, String endDate) {
        String dateKey = "date";
        return pwrMapper.getEnergyUsageMinute2(startDate, endDate);
    }
    public HashMap<String, Object> getEnergyPrcnDataW2(String startDate, String endDate) {
        return pwrMapper.getEnergyPrcnDataW2(startDate, endDate);
    }
    public HashMap<String, Object> getEnergyPrcnDataWh2(String startDate, String endDate) {
        return pwrMapper.getEnergyPrcnDataWh2(startDate, endDate);
    }

    public List<HashMap<String, Object>> getEnergyDayActual(String selectTime) {
        return pwrMapper.getEnergyDayActual(selectTime);
    }

    public List<HashMap<String, Object>> getEnergyPrdct(String selectTime) {
        return pwrMapper.getEnergyPrdct(selectTime);
    }

    public List<HashMap<String, Object>> getElectricCurrentData(String startDate, String endDate) {
        return pwrMapper.getElectricCurrentData(startDate, endDate);
    }

    public List<HashMap<String, Object>> getElectricCurrentPrdct(String startDate, String endDate) {
        return pwrMapper.getElectricCurrentPrdct(startDate, endDate);
    }

    public List<HashMap<String, Object>> getElectricPattern(String selectTime) {
        return pwrMapper.getElectricPattern(selectTime);
    }
    public List<HashMap<String, Object>> getElectricGroup(String selectTime) {
        List<String> columns = monitoringMapper.getTableColumn("pwrer_tag_clct");
        HashMap<String, Object> map = new HashMap<>();
        map.put("selectTime", selectTime);
        map.put("flag", "cur");
        map.put("columns", columns);
        return pwrMapper.getElectricGroup(map);
    }

    public List<HashMap<String, Object>> getEnergyHourActual(String startDate, String endDate) {
        return pwrMapper.getEnergyHourActual(startDate, endDate);
    }
}
