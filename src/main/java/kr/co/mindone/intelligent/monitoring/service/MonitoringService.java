package kr.co.mindone.intelligent.monitoring.service;

import com.google.gson.internal.bind.util.ISO8601Utils;
import kr.co.mindone.intelligent.monitoring.mapper.MonitoringMapper;
import kr.co.mindone.intelligent.monitoring.vo.*;
import kr.co.mindone.intelligent.optimization.vo.AnlyPsbrStatVo;
import kr.co.mindone.intelligent.prediction.mapper.PreInflowMapper;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.text.ParsePosition;
import java.util.*;

@Service
@Slf4j
@AllArgsConstructor
public class MonitoringService {
    MonitoringMapper monitoringMapper;
    PreInflowMapper preInflowMapper;

    public List<MonInflowVo> monitoringInflow(String time, String flag) throws ParseException {
        HashMap<String, Object> hashMap = mapMaker(time, flag);
        return monitoringMapper.monitoringSum(hashMap);
    }

    public List<MonReactionTankVo> monitoringReactionTank(String time, String flag) throws ParseException {
        HashMap<String, Object> hashMap = mapMaker(time, flag);

        return monitoringMapper.monitoringReactionTank(hashMap);
    }

    public MonInflowVo monitoringLastInflow(String flag) {
        return monitoringMapper.monitoringLastInflow(flag);
    }

    public List<MonInflowVo> monitoringSTInflow(String date, String flag) throws ParseException {
        HashMap<String, Object> hashMap = mapMaker(date, flag);
        return monitoringMapper.monitoringInflow(hashMap);
    }

    public MonMainVo mainWhKx(String date, String flag) throws ParseException {
        HashMap<String, Object> hashMap = mapMaker(date, flag);
        return monitoringMapper.mainWhKx(hashMap);
    }

    public List<MonSettlingTankVo> monitoringSettlingTank(String date, String flag) throws ParseException {
        HashMap<String, Object> hashMap = mapMaker(date, flag);
        return monitoringMapper.monitoringSettlingTank(hashMap);
    }

    public AnlyPsbrStatVo getNh4Percent() {
        HashMap<String, Object> hashMap = new HashMap<>();
        Calendar calendar = GregorianCalendar.getInstance();
        calendar.set(GregorianCalendar.HOUR, calendar.get(Calendar.HOUR_OF_DAY) - 11);
        Date date = calendar.getTime();
        hashMap.put("time", date);
        hashMap.put("flag", "avg");
        return monitoringMapper.getNh4Percent(hashMap);
    }

    public List<AnlyPsbrStatVo> psbrStat(String date, String flag) throws ParseException {
        HashMap<String, Object> hashMap = mapMaker(date, flag);
        return monitoringMapper.psbrStat(hashMap);
    }

    public List<MonPacInptVo> monitoringPacInpt(String date, String flag) throws ParseException {
        HashMap<String, Object> hashMap = mapMaker(date, flag);
        return monitoringMapper.monitoringPacInpt(hashMap);
    }

    private HashMap<String, Object> mapMaker(String time, String flag) throws ParseException {
        Date date = ISO8601Utils.parse(time, new ParsePosition(0));
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("time", date);
        hashMap.put("flag", flag);
        return hashMap;
    }

    public HashMap<String, Double> getTimeRating() {
        return monitoringMapper.getTimeRating();
    }

    public HashMap<String, Double> getGraph2Data() {
        return monitoringMapper.getGraph2Data();
    }

    public HashMap<String, Double> nh4no3Info() {
        return monitoringMapper.nh4no3Info();
    }


    public List<MonVbrtVo> monitoringVbrt(String time, String flag) throws ParseException {
        HashMap<String, Object> hashMap = mapMaker(time, flag);
        return monitoringMapper.monitoringVbrt(hashMap);
    }

    public List<HashMap<String, Object>> getMonHighLowVbrt(String selectTime, String flag) {
        return monitoringMapper.getMonHighLowVbrt(selectTime, flag);
    }

    public List<HashMap<String, Object>> getEnergyDayActual(String selectTime) {
        return monitoringMapper.getEnergyDayActual(selectTime);
    }

    public List<HashMap<String, Object>> getEnergyPrdct(String selectTime) {
        return monitoringMapper.getEnergyPrdct(selectTime);
    }

    public List<HashMap<String, Object>> getElectricCurrentData(String selectTime) {
        return monitoringMapper.getElectricCurrentData(selectTime);
    }

    public List<HashMap<String, Object>> getElectricCurrentPrdct(String selectTime) {
        return monitoringMapper.getElectricCurrentPrdct(selectTime);

    }

    public List<HashMap<String, Object>> getElectricPattern(String selectTime) {
        return monitoringMapper.getElectricPattern(selectTime);
    }

    public List<HashMap<String, Object>> getEnergyHourActual(String startDate, String endDate) {
        return monitoringMapper.getEnergyHourActual(startDate, endDate);
    }

    public List<HashMap<String, Object>> getEnergyDateActual(String startDate, String endDate) {
        return listSumTool(
                monitoringMapper.getEnergyDateActual(startDate, endDate),
                monitoringMapper.getEnergyDateActualW(startDate, endDate),
                "date"
        );

    }

    public List<HashMap<String, Object>> getEnergyHourAvg(String startDate, String endDate) {
        return listSumTool(
                monitoringMapper.getEnergyHourAvg(startDate, endDate),
                monitoringMapper.getEnergyHourAvgW(startDate, endDate),
                "date"
        );

    }
    public List<HashMap<String, Object>> getEnergyMinuteActual(String startDate, String endDate) {
         return listSumTool(
                 monitoringMapper.getEnergyMinuteActual(startDate, endDate),
                 monitoringMapper.getEnergyMinuteActualW(startDate, endDate),
                 "date"
         );

     }
    public List<HashMap<String, Object>> getEnergyUsageDay(String startDate, String endDate) {
        String dateKey = "date";
        List<HashMap<String, Object>> dayList =
                listSumTool(
                        monitoringMapper.getEnergyUsageDay(startDate, endDate),
                        monitoringMapper.getEnergyUsageDayW(startDate, endDate),
                        dateKey
                );
        List<HashMap<String, Object>> dayUnitLvl = monitoringMapper.getEnergyUnitLvl(startDate, endDate, "day");
        return listSumTool(dayList, dayUnitLvl, dateKey);
    }

    public List<HashMap<String, Object>> getEnergyUsageMonth(String startDate, String endDate) {
        String dateKey = "date";
        List<HashMap<String, Object>> monthList =
                listSumTool(
                        monitoringMapper.getEnergyUsageMonth(startDate, endDate),
                        monitoringMapper.getEnergyUsageMonthW(startDate, endDate),
                        dateKey
                );
        List<HashMap<String, Object>> monthUnitLvl = monitoringMapper.getEnergyUnitLvl(startDate, endDate, "month");
        return listSumTool(monthList, monthUnitLvl, dateKey);
    }

    public List<HashMap<String, Object>> getEnergyUsageYear(String startDate, String endDate) {
        String dateKey = "date";
        List<HashMap<String, Object>> yearList =
                listSumTool(
                        monitoringMapper.getEnergyUsageYear(startDate, endDate),
                        monitoringMapper.getEnergyUsageYearW(startDate, endDate),
                        dateKey
                );
        List<HashMap<String, Object>> yearUnitLvl = monitoringMapper.getEnergyUnitLvl(startDate, endDate, "year");
        return listSumTool(yearList, yearUnitLvl, dateKey);
    }

    public List<HashMap<String, Object>> getEnergyUsageHour(String startDate, String endDate) {
        String dateKey = "hour";
        List<HashMap<String, Object>> hourList =
                listSumTool(
                        monitoringMapper.getEnergyUsageHour(startDate, endDate),
                        monitoringMapper.getEnergyUsageHourW(startDate, endDate),
                        dateKey
                );

        List<HashMap<String, Object>> hourUnitLvl = monitoringMapper.getEnergyUnitLvl(startDate, endDate, "hour");
        return listSumTool(hourList, hourUnitLvl, dateKey);
    }

    public List<HashMap<String, Object>> getEnergyUsageWeek(String startDate, String endDate) {
        String dateKey = "week";
        List<HashMap<String, Object>> weekList =
                listSumTool(
                        monitoringMapper.getEnergyUsageWeek(startDate, endDate),
                        monitoringMapper.getEnergyUsageWeekW(startDate, endDate),
                        dateKey
                );

        List<HashMap<String, Object>> weekUnitLvl = monitoringMapper.getEnergyUnitLvl(startDate, endDate, "week");
        return listSumTool(weekList, weekUnitLvl, dateKey);
    }

    public List<HashMap<String, Object>> getEnergyUsageSeason(String startDate, String endDate) {
        String dateKey = "season";
        List<HashMap<String, Object>> seasonList =
                listSumTool(
                        monitoringMapper.getEnergyUsageSeason(startDate, endDate),
                        monitoringMapper.getEnergyUsageSeasonW(startDate, endDate),
                        dateKey
                );

        List<HashMap<String, Object>> seasonUnitLvl = monitoringMapper.getEnergyUnitLvl(startDate, endDate, "season");
        return listSumTool(seasonList, seasonUnitLvl, dateKey);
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
                        monitoringMapper.getEnergyUsageMinute(startDate, endDate),
                        monitoringMapper.getEnergyUsageMinuteW(startDate, endDate),
                        dateKey
                );
        List<HashMap<String, Object>> minuteUnitLvl = monitoringMapper.getEnergyUnitLvl(startDate, endDate, "minute");

        return listSumTool(minuteList, minuteUnitLvl, dateKey);
        //return monitoringMapper.getEnergyUsageMinute(startDate, endDate);
    }

    public List<HashMap<String, Object>> getEnergyUnitLvlMinute(String startDate, String endDate) {
        return monitoringMapper.getEnergyUnitLvl(startDate, endDate, "minute");
    }



    public List<HashMap<String, Object>> getElectricMinuteCurrentData(String selectTime) {
        return monitoringMapper.getElectricMinuteCurrentData(selectTime);
    }

    public List<HashMap<String, Object>> getElectricMinutePattern(String selectTime) {
        return monitoringMapper.getElectricMinutePattern(selectTime);
    }

    public HashMap<String, Object> getEnergyPrcnDataW(String startDate, String endDate) {
        return monitoringMapper.getEnergyPrcnDataW(startDate, endDate);
    }

    public HashMap<String, Object> getEnergyPrcnDataWh(String startDate, String endDate) {
        return monitoringMapper.getEnergyPrcnDataWh(startDate, endDate);
    }
}
