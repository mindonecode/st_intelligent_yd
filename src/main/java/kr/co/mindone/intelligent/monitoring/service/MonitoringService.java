package kr.co.mindone.intelligent.monitoring.service;

import com.google.gson.internal.bind.util.ISO8601Utils;
import kr.co.mindone.intelligent.monitoring.mapper.MonitoringMapper;
import kr.co.mindone.intelligent.monitoring.vo.*;
import kr.co.mindone.intelligent.optimization.vo.AnlyPsbrStatVo;
import kr.co.mindone.intelligent.monitoring.vo.MonInflowVo;
import kr.co.mindone.intelligent.monitoring.vo.MonPacInptVo;
import kr.co.mindone.intelligent.monitoring.vo.MonReactionTankVo;
import kr.co.mindone.intelligent.monitoring.vo.MonSettlingTankVo;
import kr.co.mindone.intelligent.monitoring.vo.MonVbrtVo;
import kr.co.mindone.intelligent.prediction.mapper.PreInflowMapper;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.formula.functions.Na;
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
	public AnlyPsbrStatVo getNh4Percent(){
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
		return monitoringMapper.getEnergyUsageHour(startDate, endDate);
    }

	public List<HashMap<String, Object>> getEnergyUsageWeek(String startDate, String endDate) {
		return monitoringMapper.getEnergyUsageWeek(startDate, endDate);
	}

	public List<HashMap<String, Object>> getEnergyUsageSeason(String startDate, String endDate) {
		return monitoringMapper.getEnergyUsageSeason(startDate, endDate);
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
	public List<Map> getMonHighLowVbrt(String selectTime, String flag) throws ParseException {
		List<Map> list = monitoringMapper.getMonHighLowVbrt(selectTime, flag);
		return list;
	}	public List<Map> getEnergyDayActual(String selectTime) {
		List<Map> list = monitoringMapper.getEnergyDayActual(selectTime);
		return list;
	}

	public List<Map> getEnergyPrdct(String selectTime) {
		List<Map> list = monitoringMapper.getEnergyPrdct(selectTime);
		return list;
	}

	public List<Map> getElectricCurrentData(String selectTime) {
		List<Map> list = monitoringMapper.getElectricCurrentData(selectTime);
		return list;
	}

	public List<Map> getElectricCurrentPrdct(String selectTime) {
		List<Map> list = monitoringMapper.getElectricCurrentPrdct(selectTime);
		return list;

	}

	public List<Map> getElectricPattern(String selectTime) {
		List<Map> list = monitoringMapper.getElectricPattern(selectTime);
		return list;
	}

	public List<Map> getEnergyHourActual(String startDate, String endDate) {
		List<Map> list = monitoringMapper.getEnergyHourActual(startDate, endDate);
		return list;
	}

	public List<Map> getEnergyDateActual(String startDate, String endDate) {
		List<Map> list = monitoringMapper.getEnergyDateActual(startDate, endDate);
		return list;
	}

	public List<Map> getEnergyHourAvg(String startDate, String endDate) {
		List<Map> list = monitoringMapper.getEnergyHourAvg(startDate, endDate);
		return list;
	}
}
