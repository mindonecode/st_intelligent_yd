package kr.co.mindone.intelligent.monitoring.service;

import com.google.gson.internal.bind.util.ISO8601Utils;
import kr.co.mindone.intelligent.monitoring.mapper.MonitoringMapper;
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
		return monitoringMapper.monitoringInflow(hashMap);
	}
	public List<MonReactionTankVo> monitoringReactionTank(String time, String flag) throws ParseException {
		HashMap<String, Object> hashMap = mapMaker(time, flag);
		List<MonReactionTankVo> rtVos = monitoringMapper.monitoringReactionTank(hashMap);

//		List<PreBlowVol> bVos = monitoringMapper.monitoringBlowVol(hashMap);
//		List list = vos.size()<bVos.size() ?vos:bVos;
//		for (int i = 0; i < list.size(); i++) {
//			vos.get(i).do401a_ai_do = bVos.get(i).do401a_ai_do;
//			vos.get(i).orp402c_ai_orp = bVos.get(i).orp402c_ai_orp;
//			vos.get(i).mlss403a_ai_mlss = bVos.get(i).mlss403a_ai_mlss;
//		}
		return rtVos;
	}

	public MonInflowVo monitoringLastInflow(String flag) {
		return monitoringMapper.monitoringLastInflow(flag);
	}

	public List<MonInflowVo> monitoringSTInflow(String date, String flag) throws ParseException {
		HashMap<String, Object> hashMap = mapMaker(date, flag);
//		List<PreInflowVO> inflows=  preInflowMapper.getInflow(hashMap);
		List<MonInflowVo> monInflows=  monitoringMapper.monitoringInflow(hashMap);

		//		List minList = monInflows.size()<inflows.size()?monInflows:inflows;
//		for (int i = 0; i < minList.size(); i++) {
//			monInflows.get(i).fi102_ai_fl = inflows.get(i).fi102_ai_fl;
//			monInflows.get(i).rain_fall = inflows.get(i).rain_fall;
//		}
		return monInflows;
	}

	public List<MonSettlingTankVo> monitoringSettlingTank(String date, String flag) throws ParseException {
		HashMap<String, Object> hashMap = mapMaker(date, flag);
		return monitoringMapper.monitoringSettlingTank(hashMap);
	}

	public List<MonPacInptVo> monitoringPacInpt(String date, String flag) throws ParseException {
		HashMap<String, Object> hashMap = mapMaker(date, flag);
		return monitoringMapper.monitoringPacInpt(hashMap);
	}

	private HashMap mapMaker(String time, String flag) throws ParseException {
		Date date = ISO8601Utils.parse(time, new ParsePosition(0));
		HashMap<String, Object> hashMap = new HashMap<>();
		hashMap.put("time", date);
		hashMap.put("flag", flag);
		return hashMap;
	}

	private HashMap mapMaker2(String startDate, String endDate, String flag) throws ParseException {
		Date Sdate = ISO8601Utils.parse(startDate, new ParsePosition(0));
		Date Edate = ISO8601Utils.parse(endDate, new ParsePosition(0));
		HashMap<String, Object> hashMap = new HashMap<>();
		hashMap.put("startDate", Sdate);
		hashMap.put("endDate", Edate);
		hashMap.put("flag", flag);
		return hashMap;
	}

    public List<Map> getEnergyUsageHour(String startDate, String endDate) {
		List<Map> list = monitoringMapper.getEnergyUsageHour(startDate, endDate);


		return list;
    }

	public List<Map> getEnergyUsageWeek(String startDate, String endDate) {
		List<Map> list = monitoringMapper.getEnergyUsageWeek(startDate, endDate);
		return list;
	}

	public List<Map> getEnergyUsageSeason(String startDate, String endDate) {
		List<Map> list = monitoringMapper.getEnergyUsageSeason(startDate, endDate);
		return list;
	}


	public List<MonVbrtVo> monitoringVbrt(String time, String flag) throws ParseException {
		HashMap<String, Object> hashMap = mapMaker(time, flag);
		return monitoringMapper.monitoringVbrt(hashMap);
	}
	public List<Map> getMonHighLowVbrt(String startDate, String endDate, String flag) throws ParseException {
		List<Map> list = monitoringMapper.getMonHighLowVbrt(startDate, endDate, flag);
		//HashMap<String, Object> hashMap = mapMaker2();
		return list;
	}
	public List<Map> getEnergyDayActual(String selectTime) {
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
