package kr.co.mindone.intelligent.monitoring.mapper;
import kr.co.mindone.intelligent.optimization.vo.AnlyPsbrStatVo;
import kr.co.mindone.intelligent.monitoring.vo.*;
import org.apache.ibatis.annotations.Mapper;

import java.util.Date;
import java.util.HashMap;
import java.util.List;

@Mapper
public interface MonitoringMapper {
	List<HashMap<String, Object>> getEnergyUsageHour(String startDate, String endDate);

	List<MonInflowVo> monitoringInflow(HashMap<String, Object> map);
	List<MonInflowVo> monitoringSum(HashMap<String, Object> map);
//	List<PreBlowVol> monitoringBlowVol(HashMap<String, Object> map);
	List<MonReactionTankVo> monitoringReactionTank(HashMap<String, Object> map);

	List<MonSettlingTankVo> monitoringSettlingTank(HashMap<String, Object> map);

	List<MonPacInptVo> monitoringPacInpt(HashMap<String, Object> map);
	List<MonMainVo> mainWhKx(HashMap<String, Object> map);
	AnlyPsbrStatVo getNh4Percent(HashMap<String, Object> map);
	MonInflowVo monitoringLastInflow(String flag);

	List<HashMap<String, Object>> getEnergyUsageWeek(String startDate, String endDate);

	List<HashMap<String, Object>> getEnergyUsageSeason(String startDate, String endDate);

	List<AnlyPsbrStatVo> psbrStat(HashMap<String, Object> hashMap);

	HashMap<String, Double> getTimeRating();

	HashMap<String, Double> getGraph2Data();
	HashMap<String, Double> nh4no3Info();
	List<MonVbrtVo> monitoringVbrt(HashMap<String, Object> map);

	List<HashMap<String, Object>> getMonHighLowVbrt(String selectTime, String flag);

	List<HashMap<String, Object>> getEnergyDayActual(String selectTime);

	List<HashMap<String, Object>> getEnergyPrdct(String selectTime);

	List<HashMap<String, Object>> getElectricCurrentData(String selectTime);

	List<HashMap<String, Object>> getElectricCurrentPrdct(String selectTime);

	List<HashMap<String, Object>> getElectricPattern(String selectTime);

    List<HashMap<String, Object>> getEnergyHourActual(String startDate, String endDate);

	List<HashMap<String, Object>> getEnergyDateActual(String startDate, String endDate);

	List<HashMap<String, Object>> getEnergyHourAvg(String startDate, String endDate);

	List<HashMap<String, Object>> getEnergyUsageDay(String startDate, String endDate);

	List<HashMap<String, Object>> getEnergyUsageMonth(String startDate, String endDate);

	List<HashMap<String, Object>> getEnergyUsageYear(String startDate, String endDate);

    List<HashMap<String, Object>> getEnergyUnitLvl(String startDate, String endDate, String type);

	List<HashMap<String, Object>> getEnergyUsageMinute(String startDate, String endDate);

	List<HashMap<String, Object>> getEnergyMinuteActual(String startDate, String endDate);

    List<HashMap<String, Object>> getElectricMinuteCurrentData(String selectTime);

	List<HashMap<String, Object>> getElectricMinutePattern(String selectTime);

	int insertTms(List<TmsVo> insertObjs);

	List<TmsVo> getTmsInfo(HashMap<String, Date> dateMap);

	List<MonInflowVo> getMonthInflow(HashMap<String, Object> dateMap);

	int insertInflow(List<MonInflowVo> insertObjs);

	int insertRainFall(List<RainFallVo> insertObjs);
	List<RainFallVo> getHoursAvg(HashMap<String, Object> dateMap);

	List<RainFallVo> getAvg(HashMap<String, Object> dateMap);

	List<MonVbrtVo> monitoringVbrtNew(HashMap<String, Object> map);

	List<HashMap<String, Object>> getMonHighLowVbrtNew(String selectTime, String flag);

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
}
