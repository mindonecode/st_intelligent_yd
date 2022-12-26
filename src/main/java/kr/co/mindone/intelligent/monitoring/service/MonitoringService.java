package kr.co.mindone.intelligent.monitoring.service;

import com.google.gson.Gson;
import com.google.gson.internal.bind.util.ISO8601Utils;
import kr.co.mindone.intelligent.common.util.PoiExcelParser;
import kr.co.mindone.intelligent.monitoring.mapper.MonitoringMapper;
import kr.co.mindone.intelligent.monitoring.vo.*;
import kr.co.mindone.intelligent.optimization.vo.AnlyPsbrStatVo;
import kr.co.mindone.intelligent.prediction.mapper.PreInflowMapper;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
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

    public List<MonMainVo> mainWhKx(String date, String flag) throws ParseException {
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

    public List<HashMap<String, Object>> getEnergyMinuteActual(String startDate, String endDate) {
        return listSumTool(
                monitoringMapper.getEnergyMinuteActual(startDate, endDate),
                monitoringMapper.getEnergyMinuteActualW(startDate, endDate),
                "date"
        );

    }

    public List<HashMap<String, Object>> getElectricMinuteCurrentData(String selectTime) {
        return monitoringMapper.getElectricMinuteCurrentData(selectTime);
    }

    public List<HashMap<String, Object>> getElectricMinutePattern(String selectTime) {
        return monitoringMapper.getElectricMinutePattern(selectTime);
    }

    public int setExcelTms(MultipartFile xlsxFile) throws IOException, InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("year", 0);
        map.put("month", 1);
        map.put("day", 2);
        map.put("time", 3);
        map.put("tms_ss", 4);
        map.put("tms_toc", 5);
        map.put("tms_tn", 6);
        map.put("tms_tp", 7);
        PoiExcelParser<TmsVo> poiExcelParser = new PoiExcelParser<>();
        return poiExcelParser.insertData(TmsVo.class, poiExcelParser.getWorkBook(xlsxFile), map, 1, (insertObjs, sheetName) -> {
            insertObjs.forEach(tmsVo -> {
                log.debug(new Gson().toJson(tmsVo));
                try {
                    tmsVo.update_time = ISO8601Utils.parse(tmsVo.year + "-" + tmsVo.month + "-" + tmsVo.day + "T" + tmsVo.time + ":00+0900", new ParsePosition(0));
                } catch (ParseException e) {
                    throw new RuntimeException(e);
                }
            });
            log.debug("insertObjs : " + insertObjs.size());
            return monitoringMapper.insertTms(insertObjs);
        });
    }

    public int setExcelInflow(MultipartFile xlsxFile) throws IOException, InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("update_time", 0);
        map.put("fi102_ai_fl", 1);
        map.put("fi301_ai_fl", 2);
        map.put("flag", 3);
        PoiExcelParser<MonInflowVo> poiExcelParser = new PoiExcelParser<>();
        return poiExcelParser.insertData(MonInflowVo.class, poiExcelParser.getWorkBook(xlsxFile), map, 1,
                (insertObjs, sheetName) -> monitoringMapper.insertInflow(insertObjs));
    }

    public int setExcelRainFall(MultipartFile xlsxFile) throws IOException, InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("clct_dt", 0);
        map.put("rgn_area_cd", 1);
        map.put("rn1", 2);
        PoiExcelParser<RainFallVo> poiExcelParser = new PoiExcelParser<>();
        return poiExcelParser.insertData(RainFallVo.class, poiExcelParser.getWorkBook(xlsxFile), map, 1,
                (insertObjs, sheetName) -> monitoringMapper.insertRainFall(insertObjs));
    }

    public List<TmsVo> getTmsInfo(String selectDate) throws ParseException {
        HashMap<String, Date> dateMap = makeMonthDate(selectDate);
        return monitoringMapper.getTmsInfo(dateMap);
    }

    public List<MonInflowVo> getMonthInflow(String selectDate, String flag) throws ParseException {
        HashMap<String, Object> dateMap = makeMonthDate(selectDate);
        dateMap.put("flag", flag);
        return monitoringMapper.getMonthInflow(dateMap);
    }

    public List<RainFallVo> getAvg(String startDate, String endDate, String flag, String dateType) throws ParseException {
        HashMap<String, Object> dateMap = new HashMap<>();
        dateMap.put("startDate", ISO8601Utils.parse(startDate, new ParsePosition(0)));
        dateMap.put("endDate", ISO8601Utils.parse(endDate, new ParsePosition(0)));
        dateMap.put("flag", flag);
        dateMap.put("dateType", dateType);
        return monitoringMapper.getAvg(dateMap);
    }

    public List<RainFallVo> getHoursAvg(String startDate, String endDate, String flag) throws ParseException {
        HashMap<String, Object> dateMap = new HashMap<>();
        dateMap.put("startDate", ISO8601Utils.parse(startDate, new ParsePosition(0)));
        dateMap.put("endDate", ISO8601Utils.parse(endDate, new ParsePosition(0)));
        dateMap.put("flag", flag);
        return monitoringMapper.getHoursAvg(dateMap);
    }

    public List<RainFallVo> getHoursAvgWithRain(String startDate, String endDate, String flag, boolean isRain) throws ParseException {
        HashMap<String, Object> dateMap = new HashMap<>();
        dateMap.put("startDate", ISO8601Utils.parse(startDate, new ParsePosition(0)));
        dateMap.put("endDate", ISO8601Utils.parse(endDate, new ParsePosition(0)));
        dateMap.put("flag", flag);
        dateMap.put("isRain", isRain);
        log.debug(new Gson().toJson(dateMap));
        return monitoringMapper.getHoursAvg(dateMap);
    }

    public <T> HashMap<String, T> makeMonthDate(String selectDate) throws ParseException {
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        Date startDate = format.parse(selectDate);
        Calendar calendar = GregorianCalendar.getInstance();
        calendar.setTime(startDate);
        calendar.set(Calendar.DAY_OF_MONTH, 1);
        startDate = calendar.getTime();
        Calendar gregorianCalendar = GregorianCalendar.getInstance();
        gregorianCalendar.setTime(startDate);
        gregorianCalendar.set(Calendar.MONTH, gregorianCalendar.get(Calendar.MONTH) + 1);
        Date endDate = gregorianCalendar.getTime();
        HashMap<String, T> dateMap = new HashMap<>();
        dateMap.put("startDate", (T) startDate);
        dateMap.put("endDate", (T) endDate);
        return dateMap;
    }


    public List<MonVbrtVo> monitoringVbrtNew(String time, String flag) throws ParseException {
        HashMap<String, Object> hashMap = mapMaker(time, flag);
        return monitoringMapper.monitoringVbrtNew(hashMap);
    }

    public List<HashMap<String, Object>> getMonHighLowVbrtNew(String selectTime, String flag) {
        return monitoringMapper.getMonHighLowVbrtNew(selectTime, flag);
    }

    public HashMap<String, Object> getEnergyPrcnDataW(String startDate, String endDate) {
        return monitoringMapper.getEnergyPrcnDataW(startDate, endDate);
    }

    public HashMap<String, Object> getEnergyPrcnDataWh(String startDate, String endDate) {
        return monitoringMapper.getEnergyPrcnDataWh(startDate, endDate);
    }

    public HashMap<String, Object> getEnergymxmnAvrg(String startDate, String endDate) {
        return monitoringMapper.getEnergymxmnAvrg(startDate, endDate);
    }

    public List<HashMap<String, Object>> getEnergyUsageMinute2(String startDate, String endDate) {
        String dateKey = "date";
//		return listSumTool(
//		  monitoringMapper.getEnergyUsageMinute(startDate, endDate),
//		  monitoringMapper.getEnergyUsageMinuteW(startDate, endDate),
//		  dateKey
//		);

        return monitoringMapper.getEnergyUsageMinute2(startDate, endDate);
    }

    public HashMap<String, Object> getEnergyPrcnDataW2(String startDate, String endDate) {
        return monitoringMapper.getEnergyPrcnDataW2(startDate, endDate);
    }

    public HashMap<String, Object> getEnergyPrcnDataWh2(String startDate, String endDate) {
        return monitoringMapper.getEnergyPrcnDataWh2(startDate, endDate);
    }
}
