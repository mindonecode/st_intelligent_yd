package kr.co.mindone.intelligent.monitoring.mapper;
import kr.co.mindone.intelligent.optimization.vo.AnlyPsbrStatVo;
import kr.co.mindone.intelligent.monitoring.vo.*;
import org.apache.ibatis.annotations.Mapper;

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
	MonMainVo mainWhKx(HashMap<String, Object> map);
	AnlyPsbrStatVo getNh4Percent(HashMap<String, Object> map);
	MonInflowVo monitoringLastInflow(String flag);

	List<HashMap<String, Object>> getEnergyUsageWeek(String startDate, String endDate);

	List<HashMap<String, Object>> getEnergyUsageSeason(String startDate, String endDate);

	List<AnlyPsbrStatVo> psbrStat(HashMap<String, Object> hashMap);

	HashMap<String, Double> getTimeRating();

	HashMap<String, Double> getGraph2Data();
	HashMap<String, Double> nh4no3Info();
	List<Map> getEnergyUsageSeason(String startDate, String endDate);

	List<MonVbrtVo> monitoringVbrt(HashMap map);

	List<Map> getMonHighLowVbrt(String selectTime, String flag);

	List<Map> getEnergyDayActual(String selectTime);

	List<Map> getEnergyPrdct(String selectTime);

	List<Map> getElectricCurrentData(String selectTime);

	List<Map> getElectricCurrentPrdct(String selectTime);

	List<Map> getElectricPattern(String selectTime);

    List<Map> getEnergyHourActual(String startDate, String endDate);

	List<Map> getEnergyDateActual(String startDate, String endDate);

	List<Map> getEnergyHourAvg(String startDate, String endDate);
}
