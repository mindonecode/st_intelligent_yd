package kr.co.mindone.intelligent.electric.service;

import kr.co.mindone.intelligent.common.base.BaseService;
import kr.co.mindone.intelligent.electric.mapper.PwrMapper;
import kr.co.mindone.intelligent.monitoring.mapper.MonitoringMapper;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

@Slf4j
@Service
@AllArgsConstructor
public class PwrService extends BaseService {
    PwrMapper pwrMapper;
    MonitoringMapper monitoringMapper;
    public List<Map<String, Object>> getEnergyUsageHour(String startDate, String endDate) {
        String dateKey = "hour";
        List<Map<String, Object>> hourList =
                listSumTool(
                        pwrMapper.getEnergyUsageHour(startDate, endDate),
                        pwrMapper.getEnergyUsageHourW(startDate, endDate),
                        dateKey
                );

        List<Map<String, Object>> hourUnitLvl = pwrMapper.getEnergyUnitLvl(startDate, endDate, "hour");
        return listSumTool(hourList, hourUnitLvl, dateKey);
    }

    public List<Map<String, Object>> getEnergyUsageWeek(String startDate, String endDate) {
        String dateKey = "week";
        List<Map<String, Object>> weekList =
                listSumTool(
                        pwrMapper.getEnergyUsageWeek(startDate, endDate),
                        pwrMapper.getEnergyUsageWeekW(startDate, endDate),
                        dateKey
                );

        List<Map<String, Object>> weekUnitLvl = pwrMapper.getEnergyUnitLvl(startDate, endDate, "week");
        return listSumTool(weekList, weekUnitLvl, dateKey);
    }

    public List<Map<String, Object>> getEnergyUsageSeason(String startDate, String endDate) {
        String dateKey = "season";
        List<Map<String, Object>> seasonList =
                listSumTool(
                        pwrMapper.getEnergyUsageSeason(startDate, endDate),
                        pwrMapper.getEnergyUsageSeasonW(startDate, endDate),
                        dateKey
                );

        List<Map<String, Object>> seasonUnitLvl = pwrMapper.getEnergyUnitLvl(startDate, endDate, "season");
        return listSumTool(seasonList, seasonUnitLvl, dateKey);
    }

    public List<Map<String, Object>> getEnergyDateActual(String startDate, String endDate) {
        return listSumTool(
                pwrMapper.getEnergyDateActual(startDate, endDate),
                pwrMapper.getEnergyDateActualW(startDate, endDate),
                DATE
        );
    }

    public List<Map<String, Object>> getEnergyHourAvg(String startDate, String endDate) {
        return listSumTool(
                pwrMapper.getEnergyHourAvg(startDate, endDate),
                pwrMapper.getEnergyHourAvgW(startDate, endDate),
                DATE
        );
    }

    public List<Map<String, Object>> getEnergyUsageDay(String startDate, String endDate) {
        String dateKey = DATE;
        List<Map<String, Object>> dayList =
                listSumTool(
                        pwrMapper.getEnergyUsageDay(startDate, endDate),
                        pwrMapper.getEnergyUsageDayW(startDate, endDate),
                        dateKey
                );
        List<Map<String, Object>> dayUnitLvl = pwrMapper.getEnergyUnitLvl(startDate, endDate, "day");
        return listSumTool(dayList, dayUnitLvl, dateKey);
    }

    public List<Map<String, Object>> getEnergyUsageMonth(String startDate, String endDate) {
        String dateKey = DATE;
        List<Map<String, Object>> monthList =
                listSumTool(
                        pwrMapper.getEnergyUsageMonth(startDate, endDate),
                        pwrMapper.getEnergyUsageMonthW(startDate, endDate),
                        dateKey
                );
        List<Map<String, Object>> monthUnitLvl = pwrMapper.getEnergyUnitLvl(startDate, endDate, "month");
        return listSumTool(monthList, monthUnitLvl, dateKey);
    }

    public List<Map<String, Object>> getEnergyUsageYear(String startDate, String endDate) {
        String dateKey = DATE;
        List<Map<String, Object>> yearList =
                listSumTool(
                        pwrMapper.getEnergyUsageYear(startDate, endDate),
                        pwrMapper.getEnergyUsageYearW(startDate, endDate),
                        dateKey
                );
        List<Map<String, Object>> yearUnitLvl = pwrMapper.getEnergyUnitLvl(startDate, endDate, "year");
        return listSumTool(yearList, yearUnitLvl, dateKey);
    }

    public List<Map<String, Object>> listSumTool(List<Map<String, Object>> list1, List<Map<String, Object>> list2, String dateKey) {
        for (Map<String, Object> objectMap : list1) {
            for (Map<String, Object> stringObjectMap : list2) {
                if (objectMap.get(dateKey).equals(stringObjectMap.get(dateKey))) {
                    objectMap.putAll(stringObjectMap);
                }
            }
        }
        return list1;
    }

    public List<Map<String, Object>> getEnergyUsageMinute(String startDate, String endDate) {
        String dateKey = DATE;
        List<Map<String, Object>> minuteList =
                listSumTool(
                        pwrMapper.getEnergyUsageMinute(startDate, endDate),
                        pwrMapper.getEnergyUsageMinuteW(startDate, endDate),
                        dateKey
                );
        List<Map<String, Object>> minuteUnitLvl = pwrMapper.getEnergyUnitLvl(startDate, endDate, "minute");

        return listSumTool(minuteList, minuteUnitLvl, dateKey);
    }

    public List<Map<String, Object>> getEnergyUnitLvlMinute(String startDate, String endDate) {
        return pwrMapper.getEnergyUnitLvl(startDate, endDate, "minute");
    }

    public List<Map<String, Object>> getEnergyMinuteActual(String startDate, String endDate) {
        return listSumTool(
                pwrMapper.getEnergyMinuteActual(startDate, endDate),
                pwrMapper.getEnergyMinuteActualW(startDate, endDate),
                DATE
        );

    }

    public Map<String, Object> getEnergyPrcnDataW(String startDate, String endDate) {
        return pwrMapper.getEnergyPrcnDataW(startDate, endDate);
    }

    public Map<String, Object> getEnergyPrcnDataWh(String startDate, String endDate) {
        return pwrMapper.getEnergyPrcnDataWh(startDate, endDate);
    }
    public Map<String, Object> getEnergymxmnAvrg(String startDate, String endDate) {
        return pwrMapper.getEnergymxmnAvrg(startDate, endDate);
    }
    public List<Map<String, Object>> getEnergyUsageMinute2(String startDate, String endDate) {
//        String dateKey = DATE;
        return pwrMapper.getEnergyUsageMinute2(startDate, endDate);
    }
    public Map<String, Object> getEnergyPrcnDataW2(String startDate, String endDate) {
        return pwrMapper.getEnergyPrcnDataW2(startDate, endDate);
    }
    public Map<String, Object> getEnergyPrcnDataWh2(String startDate, String endDate) {
        return pwrMapper.getEnergyPrcnDataWh2(startDate, endDate);
    }

    public List<Map<String, Object>> getEnergyDayActual(String selectTime) {
        return pwrMapper.getEnergyDayActual(selectTime);
    }

    public List<Map<String, Object>> getElectricPattern(String selectTime) {
        return pwrMapper.getElectricPattern(selectTime);
    }
    public List<Map<String, Object>> getElectricGroup(String selectTime) {
        List<String> columns = monitoringMapper.getTableColumn("pwrer_tag_clct");
        Map<String, Object> map = new HashMap<>();
        map.put("selectTime", selectTime);
        map.put("flag", "cur");
        map.put("columns", columns);
        return pwrMapper.getElectricGroup(map);
    }

    public List<Map<String, Object>> getEnergyHourActual(String startDate, String endDate) {
        return pwrMapper.getEnergyHourActual(startDate, endDate);
    }

    public static String adjustDate(String dateString, int days, int hours) throws ParseException {
        // 입력된 문자열을 'yyyy-mm-dd hh24:mi' 형식으로 파싱합니다.
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        Date date = formatter.parse(dateString);

        // 'Calendar' 객체를 생성하고, 날짜 및 시간 값을 증감시킵니다.
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(Calendar.DAY_OF_MONTH, days);
        calendar.add(Calendar.HOUR_OF_DAY, hours);

        // 결과를 'yyyy-mm-dd hh24:mi' 형식으로 반환합니다.
        return formatter.format(calendar.getTime());
    }
    public Map<String, Object> getCrntAbnrData(String selectTime) throws Exception {
        Map<String, Object> crntAbnrMap = new HashMap<>();
        crntAbnrMap.put("electricCurrentData", pwrMapper.getElectricHourCurrentData(adjustDate(selectTime, 0, -23), adjustDate(selectTime, 0, 1)));
        crntAbnrMap.put("electricCurrentPrdctData", pwrMapper.getElectricCurrentPrdct(selectTime,adjustDate(selectTime, 0, 12)));
        crntAbnrMap.put("electricHourPrdctData", pwrMapper.getEnergyPrdct(adjustDate(selectTime, -1, 0),adjustDate(selectTime, 0, 13)));
        crntAbnrMap.put("electricMinuteCurrentData", pwrMapper.getElectricMinuteCurrentData(adjustDate(selectTime, -1, 0)));
        crntAbnrMap.put("electricMinutePatternData", pwrMapper.getElectricMinutePattern(selectTime));
        return crntAbnrMap;
    }
}
