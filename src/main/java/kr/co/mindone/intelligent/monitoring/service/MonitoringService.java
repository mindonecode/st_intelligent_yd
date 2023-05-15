package kr.co.mindone.intelligent.monitoring.service;

import com.google.gson.internal.bind.util.ISO8601Utils;
import kr.co.mindone.intelligent.common.base.BaseService;
import kr.co.mindone.intelligent.common.encrypt.JWTSecret;
import kr.co.mindone.intelligent.common.util.PoiExcelParser;
import kr.co.mindone.intelligent.monitoring.mapper.MonitoringMapper;
import kr.co.mindone.intelligent.monitoring.vo.*;
import kr.co.mindone.intelligent.optimization.vo.AnlyPsbrStatVo;
import kr.co.mindone.intelligent.prediction.mapper.PreInflowMapper;
import kr.co.mindone.intelligent.user.vo.UserInfo;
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
public class MonitoringService extends BaseService {
    MonitoringMapper monitoringMapper;
    PreInflowMapper preInflowMapper;
    JWTSecret jwtSecret;
	public List<MonInflowVo> monitoringInflow(String time, String flag) throws ParseException {
        Map<String, Object> hashMap = mapMaker(time, flag);
        return monitoringMapper.monitoringSum(hashMap);
    }

    public List<MonReactionTankVo> monitoringReactionTank(String time, String flag) throws ParseException {
        Map<String, Object> hashMap = mapMaker(time, flag);

        return monitoringMapper.monitoringReactionTank(hashMap);
    }

    public MonInflowVo monitoringLastInflow(String flag) {
        return monitoringMapper.monitoringLastInflow(flag);
    }

    public List<Map<String, Object>> deniphoStatus(String date, String flag) throws ParseException {
        Map<String, Object> hashMap = mapMaker(date, flag);
        return monitoringMapper.deniphoStatus(hashMap);
    }
    public List<Map<String, Object>> getInflowInfo(String startDate, String endDate, String flag) throws ParseException {
        Map<String, Object> hashMap = new HashMap<>();
        hashMap.put("startDate",ISO8601Utils.parse(startDate, new ParsePosition(0)));
        hashMap.put("endDate", ISO8601Utils.parse(endDate, new ParsePosition(0)));
        hashMap.put("flag", flag);
        return monitoringMapper.getInflowInfo(hashMap);
    }
    public List<Map<String, Object>> divideStatus(String startDate, String endDate, String flag) throws ParseException {
        Map<String, Object> hashMap = new HashMap<>();
        hashMap.put("startDate",ISO8601Utils.parse(startDate, new ParsePosition(0)));
        hashMap.put("endDate", ISO8601Utils.parse(endDate, new ParsePosition(0)));
        hashMap.put("flag", flag);
        return monitoringMapper.divideStatus(hashMap);
    }
    public List<Map<String, Object>> deniphoValues(String startDate, String endDate, String flag) throws ParseException {
        Map<String, Object> hashMap = new HashMap<>();
        hashMap.put("startDate",ISO8601Utils.parse(startDate, new ParsePosition(0)));
        hashMap.put("endDate", ISO8601Utils.parse(endDate, new ParsePosition(0)));
        hashMap.put("flag", flag);
        return monitoringMapper.deniphoValues(hashMap);
    }
    public List<Map<String, Object>> psbrInfos(String startDate, String endDate, String flag) throws ParseException {
        Map<String, Object> hashMap = new HashMap<>();
        hashMap.put("startDate",ISO8601Utils.parse(startDate, new ParsePosition(0)));
        hashMap.put("endDate", ISO8601Utils.parse(endDate, new ParsePosition(0)));
        hashMap.put("flag", flag);
        return monitoringMapper.psbrInfos(hashMap);
    }
    public List<Map<String, Object>> settlingTank(String startDate, String endDate, String flag) throws ParseException {
        Map<String, Object> hashMap = new HashMap<>();
        hashMap.put("startDate",ISO8601Utils.parse(startDate, new ParsePosition(0)));
        hashMap.put("endDate", ISO8601Utils.parse(endDate, new ParsePosition(0)));
        hashMap.put("flag", flag);
        return monitoringMapper.settlingTank(hashMap);
    }
    public List<Map<String, Object>> pacInpt(String startDate, String endDate, String flag) throws ParseException {
        Map<String, Object> hashMap = new HashMap<>();
        hashMap.put("startDate",ISO8601Utils.parse(startDate, new ParsePosition(0)));
        hashMap.put("endDate", ISO8601Utils.parse(endDate, new ParsePosition(0)));
        hashMap.put("flag", flag);
        return monitoringMapper.pacInpt(hashMap);
    }
    public List<Map<String, Object>> getRainFall(String startDate, String endDate) throws ParseException {
        Map<String, Object> hashMap = new HashMap<>();
        hashMap.put("startDate",ISO8601Utils.parse(startDate, new ParsePosition(0)));
        hashMap.put("endDate", ISO8601Utils.parse(endDate, new ParsePosition(0)));
        return monitoringMapper.getRainFall(hashMap);
    }
    public List<Map<String, Object>> getInflowPage(String startDate, String endDate, String flag) throws ParseException {
        Map<String, Object> hashMap = new HashMap<>();
        hashMap.put("startDate",ISO8601Utils.parse(startDate, new ParsePosition(0)));
        hashMap.put("endDate", ISO8601Utils.parse(endDate, new ParsePosition(0)));
        hashMap.put("flag", flag);
        return monitoringMapper.getInflowPage(hashMap);
    }
    public List<Map<String, Object>> psbrStatus(String date, String flag) throws ParseException {
        Map<String, Object> hashMap = mapMaker(date, flag);
        return monitoringMapper.psbrStatus(hashMap);
    }


    public List<MonMainVo> mainWhKx(String date, String flag) throws ParseException {
        Map<String, Object> hashMap = mapMaker(date, flag);
        return monitoringMapper.mainWhKx(hashMap);
    }

    public List<MonSettlingTankVo> monitoringSettlingTank(String date, String flag) throws ParseException {
        Map<String, Object> hashMap = mapMaker(date, flag);
        return monitoringMapper.monitoringSettlingTank(hashMap);
    }

    public AnlyPsbrStatVo getNh4Percent() {
        Map<String, Object> hashMap = new HashMap<>();
        Calendar calendar = GregorianCalendar.getInstance();
        calendar.set(GregorianCalendar.HOUR, calendar.get(Calendar.HOUR_OF_DAY) - 11);
        Date date = calendar.getTime();
        hashMap.put("time", date);
        hashMap.put(FLAG, "avg");
        return monitoringMapper.getNh4Percent(hashMap);
    }

    public List<MonPacInptVo> monitoringPacInpt(String date, String flag) throws ParseException {
        return monitoringMapper.monitoringPacInpt(mapMaker(date, flag));
    }

    private Map<String, Object> mapMaker(String time, String flag) throws ParseException {
        Date date = ISO8601Utils.parse(time, new ParsePosition(0));
        Map<String, Object> hashMap = new HashMap<>();
        hashMap.put("time", date);
        hashMap.put(FLAG, flag);
        return hashMap;
    }

    public Map<String, Double> getTimeRating() {
        return monitoringMapper.getTimeRating();
    }

    public Map<String, Double> getGraph2Data() {
        return monitoringMapper.getGraph2Data();
    }

    public Map<String, Double> nh4no3Info() {
        return monitoringMapper.nh4no3Info();
    }

    public int setExcelTms(MultipartFile xlsxFile) throws IOException, InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
        Map<String, Integer> map = new HashMap<>();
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
                try {
                    tmsVo.update_time = ISO8601Utils.parse(tmsVo.year + "-" + tmsVo.month + "-" + tmsVo.day + "T" + tmsVo.time + ":00+0900", new ParsePosition(0));
                } catch (ParseException e) {
                    throw new RuntimeException(e);
                }
            });
            return monitoringMapper.insertTms(insertObjs);
        });
    }

    public int setExcelInflow(MultipartFile xlsxFile) throws IOException, InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
        Map<String, Integer> map = new HashMap<>();
        map.put("update_time", 0);
        map.put("fi102_ai_fl", 1);
        map.put("fi301_ai_fl", 2);
        map.put(FLAG, 3);
        PoiExcelParser<MonInflowVo> poiExcelParser = new PoiExcelParser<>();
        return poiExcelParser.insertData(MonInflowVo.class, poiExcelParser.getWorkBook(xlsxFile), map, 1,
                (insertObjs, sheetName) -> monitoringMapper.insertInflow(insertObjs));
    }

    public int setExcelRainFall(MultipartFile xlsxFile) throws IOException, InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
        Map<String, Integer> map = new HashMap<>();
        map.put("clct_dt", 0);
        map.put("rgn_area_cd", 1);
        map.put("rn1", 2);
        PoiExcelParser<RainFallVo> poiExcelParser = new PoiExcelParser<>();
        return poiExcelParser.insertData(RainFallVo.class, poiExcelParser.getWorkBook(xlsxFile), map, 1,
                (insertObjs, sheetName) -> monitoringMapper.insertRainFall(insertObjs));
    }

    public List<Map<String, Object>> getTmsInfo(String selectDate) throws ParseException {
        Map<String, Object> dateMap = makeMonthDate(selectDate);
        dateMap.put(FLAG, "cur");
        return monitoringMapper.getTmsInfo(dateMap);
    }
    public List<Map<String, Object>> getTmsInfo(String startDate, String endDate, String flag) throws ParseException {
        return monitoringMapper.getTmsInfo(mapMaker(startDate, endDate, flag));
    }

    public List<MonInflowVo> getMonthInflow(String selectDate, String flag) throws ParseException {
        Map<String, Object> dateMap = makeMonthDate(selectDate);
        dateMap.put(FLAG, flag);
        return monitoringMapper.getMonthInflow(dateMap);
    }

    public List<RainFallVo> getAvg(String startDate, String endDate, String flag, String dateType) throws ParseException {
        Map<String, Object> dateMap = new HashMap<>();
        dateMap.put(START_DATE, ISO8601Utils.parse(startDate, new ParsePosition(0)));
        dateMap.put(END_DATE, ISO8601Utils.parse(endDate, new ParsePosition(0)));
        dateMap.put(FLAG, flag);
        dateMap.put("dateType", dateType);
        return monitoringMapper.getAvg(dateMap);
    }

    public List<RainFallVo> getHoursAvg(String startDate, String endDate, String flag) throws ParseException {
        return monitoringMapper.getHoursAvg(mapMaker(startDate, endDate, flag));
    }

    public List<RainFallVo> getHoursAvgWithRain(String startDate, String endDate, String flag, boolean isRain) throws ParseException {
        Map<String, Object> dateMap = mapMaker(startDate, endDate, flag);
        dateMap.put("isRain", isRain);
//        log.debug(new Gson().toJson(dateMap));
        return monitoringMapper.getHoursAvg(dateMap);
    }

    public Map<String, Object> makeMonthDate(String selectDate) throws ParseException {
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
        Map<String, Object> dateMap = new HashMap<>();
        dateMap.put(START_DATE, startDate);
        dateMap.put(END_DATE, endDate);
        return dateMap;
    }


    public List<Map<String, Object>> monitoringVbrtNew(String time, String flag) throws ParseException {
        Map<String, Object> hashMap = new HashMap<>();
        Date startTime = ISO8601Utils.parse(time, new ParsePosition(0));
        startTime.setHours(startTime.getHours()-24);
        hashMap.put("startTime", startTime);
        Date endTime = ISO8601Utils.parse(time, new ParsePosition(0));
        if(flag.equals("preForAvg")) {
            endTime.setHours(endTime.getHours() - 1);
        }
        hashMap.put("endTime", endTime);
        hashMap.put(FLAG, flag);
        if(flag.equals("preForAvg")){
            List<String> columns = monitoringMapper.getTableColumn("vibrat_tag_clct");
            hashMap.put("columns", columns);
            return monitoringMapper.monitoringVbrtPre(hashMap);
        }
        return monitoringMapper.monitoringVbrtNew(hashMap);
    }

    public List<Map<String, Object>> getMonGrpVbrt(String selectTime, String flag) {
        List<String> columns = monitoringMapper.getTableColumn("vibrat_tag_clct");
        Map<String, Object> map = new HashMap<>();
        map.put("selectTime", selectTime);
        map.put(FLAG, flag);
        map.put("columns", columns);
        return monitoringMapper.getMonGrpVbrt(map);
    }

    public List<Map<String, Object>> getMonWotVolForMain(String startDate, String endDate) {
        return monitoringMapper.getMonWotVolForMain(startDate, endDate);
    }

    public List<Map<String, Object>> getMonPwrTagForMain(String startDate, String endDate) {
        return monitoringMapper.getMonPwrTagForMain(startDate, endDate);
    }

    public List<Map<String, Object>> getMonWotVolForMainSecond(String startDate, String endDate) {
        return monitoringMapper.getMonWotVolForMainSecond(startDate, endDate);
    }

    public List<Map<String, Object>> getMonPwrTagForMainSecond(String startDate, String endDate) {
        return monitoringMapper.getMonPwrTagForMainSecond(startDate, endDate);
    }

    public List<Map<String, Object>> getMonIndPwrTag(String startDate) {
        return monitoringMapper.getMonIndPwrTag(startDate);
    }

    public List<Map<String, Object>> getMonSltTag() {
        return monitoringMapper.getMonSltTag();
    }

    public List<Map<String, Object>> getMonSixPwrTag(String startDate, String endDate) {
        return monitoringMapper.getMonSixPwrTag(startDate, endDate);
    }
    public List<Map<String, Object>> getMonPacInptForAvg(String startDate, String endDate, String flag) {
        return monitoringMapper.getMonPacInptForAvg(startDate, endDate, flag);
    }
    public List<Map<String, Object>> getMonPo4pInptForAvg(String startDate, String endDate, String flag) {
        return monitoringMapper.getMonPo4pInptForAvg(startDate, endDate, flag);
    }
    public List<Map<String, Object>> getMonTmsForFreq(String startDate, String endDate, String flag) {
        return monitoringMapper.getMonTmsForFreq(startDate, endDate, flag);
    }
    public Double getThrhid(String fcltFlag) {
        return monitoringMapper.getThrhid(fcltFlag);
    }
    public void setThrhid(HashMap<String, Object> thrhidInfo, String token) {
        UserInfo loginUserInfo = jwtSecret.getUserInfoFromToken(token);
        thrhidInfo.put("reg_id", loginUserInfo.user_id);
        monitoringMapper.setThrhid(thrhidInfo);
    }

    public List<Map<String, Object>> getVbrtAlarmVal(String time,String fcltFlag) throws ParseException {
        Map<String, Object> hashMap = new HashMap<>();
        Date startTime = ISO8601Utils.parse(time, new ParsePosition(0));
        startTime.setHours(startTime.getHours()-11);
        hashMap.put("startTime", startTime);
        Date endTime = ISO8601Utils.parse(time, new ParsePosition(0));
        hashMap.put("endTime", endTime);
        hashMap.put("fcltFlag", fcltFlag);
        String fcltTag = fcltFlag;
        hashMap.put("fcltTag", fcltTag);
        return monitoringMapper.getVbrtAlarmVal(hashMap);
    }
    public List<Map<String, Object>> getVbrtAlarmCnt(String time, String fcltFlag) throws ParseException {
        Map<String, Object> hashMap = new HashMap<>();
        Date startTime = ISO8601Utils.parse(time, new ParsePosition(0));
        startTime.setHours(startTime.getHours()-9);
        hashMap.put("startTime", startTime);
        hashMap.put("fcltFlag", fcltFlag);
        return monitoringMapper.getVbrtAlarmCnt(hashMap);
    }

}
