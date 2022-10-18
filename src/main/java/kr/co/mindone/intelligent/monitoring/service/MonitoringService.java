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
		return monitoringMapper.getEnergyDateActual(startDate, endDate);
	}

	public List<HashMap<String, Object>> getEnergyHourAvg(String startDate, String endDate) {
		return monitoringMapper.getEnergyHourAvg(startDate, endDate);
	}

	public List<HashMap<String, Object>> getEnergyUsageDay(String startDate, String endDate) {
		return monitoringMapper.getEnergyUsageDay(startDate, endDate);
	}

	public List<HashMap<String, Object>> getEnergyUsageMonth(String startDate, String endDate) {
		return monitoringMapper.getEnergyUsageMonth(startDate, endDate);
	}

	public List<HashMap<String, Object>> getEnergyUsageYear(String startDate, String endDate) {
		return monitoringMapper.getEnergyUsageYear(startDate, endDate);
	}
}
