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



    public HashMap<String, Double> getTimeRating() {
        return monitoringMapper.getTimeRating();
    }

    public HashMap<String, Double> getGraph2Data() {
        return monitoringMapper.getGraph2Data();
    }

    public HashMap<String, Double> nh4no3Info() {
        return monitoringMapper.nh4no3Info();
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
        HashMap<String, Object> dateMap = makeMonthDate(selectDate);
        dateMap.put("flag", "cur");
        return monitoringMapper.getTmsInfo(dateMap);
    }
    public List<TmsVo> getTmsInfo(String startDate, String endDate, String flag) throws ParseException {
        Date startTime = ISO8601Utils.parse(startDate, new ParsePosition(0));
        Date endTime = ISO8601Utils.parse(endDate, new ParsePosition(0));
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("startDate", startTime);
        hashMap.put("endDate", endTime);
        hashMap.put("flag", flag);
        return monitoringMapper.getTmsInfo(hashMap);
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

    public HashMap<String, Object> makeMonthDate(String selectDate) throws ParseException {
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
        HashMap<String, Object> dateMap = new HashMap<>();
        dateMap.put("startDate", startDate);
        dateMap.put("endDate", endDate);
        return dateMap;
    }


    public List<HashMap<String, Object>> monitoringVbrtNew(String time, String flag) throws ParseException {
        HashMap<String, Object> hashMap = new HashMap<>();
        Date startTime = ISO8601Utils.parse(time, new ParsePosition(0));
        startTime.setHours(startTime.getHours()-24);
        hashMap.put("startTime", startTime);
        Date endTime = ISO8601Utils.parse(time, new ParsePosition(0));
        if(flag.equals("pre")){
            endTime.setHours(endTime.getHours()+12);
        }
        hashMap.put("endTime", endTime);
        hashMap.put("flag", flag);
        if(flag.equals("pre")){
            List<String> columns = monitoringMapper.getTableColumn("vibrat_tag_clct");
            hashMap.put("columns", columns);
            return monitoringMapper.monitoringVbrtPre(hashMap);
        }else
        return monitoringMapper.monitoringVbrtNew(hashMap);
    }

    public List<HashMap<String, Object>> getMonGrpVbrt(String selectTime, String flag) {
        List<String> columns = monitoringMapper.getTableColumn("vibrat_tag_clct");
        HashMap<String, Object> map = new HashMap<>();
        map.put("selectTime", selectTime);
        map.put("flag", flag);
        map.put("columns", columns);
        return monitoringMapper.getMonGrpVbrt(map);
    }

    public List<MonInfoVolAvgVo> getMonInflVolForAvg() {
        return monitoringMapper.getMonInflVolForAvg();
    }

    public List<HashMap<String, Object>> getMonWotVolForMain(String startDate, String endDate) {
        return monitoringMapper.getMonWotVolForMain(startDate, endDate);
    }

    public List<HashMap<String, Object>> getMonPwrTagForMain(String startDate, String endDate) {
        return monitoringMapper.getMonPwrTagForMain(startDate, endDate);
    }

    public List<HashMap<String, Object>> getMonWotVolForMainSecond(String startDate, String endDate) {
        return monitoringMapper.getMonWotVolForMainSecond(startDate, endDate);
    }

    public List<HashMap<String, Object>> getMonPwrTagForMainSecond(String startDate, String endDate) {
        return monitoringMapper.getMonPwrTagForMainSecond(startDate, endDate);
    }

    public List<HashMap<String, Object>> getMonIndPwrTag(String startDate) {
        return monitoringMapper.getMonIndPwrTag(startDate);
    }

    public List<HashMap<String, Object>> getMonSltTag() {
        return monitoringMapper.getMonSltTag();
    }

    public List<HashMap<String, Object>> getMonSixPwrTag(String startDate, String endDate) {
        return monitoringMapper.getMonSixPwrTag(startDate, endDate);
    }
    public List<HashMap<String, Object>> getMonPacInptForAvg(String startDate, String endDate, String flag) {
        return monitoringMapper.getMonPacInptForAvg(startDate, endDate, flag);
    }
    public List<HashMap<String, Object>> getMonPo4pInptForAvg(String startDate, String endDate, String flag) {
        return monitoringMapper.getMonPo4pInptForAvg(startDate, endDate, flag);
    }
    public List<HashMap<String, Object>> getMonTmsForFreq(String startDate, String endDate, String flag) {
        return monitoringMapper.getMonTmsForFreq(startDate, endDate, flag);
    }
}
