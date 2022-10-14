package kr.co.mindone.intelligent.monitoring.mapper;
import kr.co.mindone.intelligent.prediction.vo.*;
import kr.co.mindone.intelligent.monitoring.vo.*;
import org.apache.ibatis.annotations.Mapper;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Mapper
public interface MonitoringMapper {
	List<Map> getEnergyUsageHour(String startDate, String endDate);

	List<MonInflowVo> monitoringInflow(HashMap map);
	List<PreBlowVol> monitoringBlowVol(HashMap map);
	List<MonReactionTankVo> monitoringReactionTank(HashMap map);

	List<MonSettlingTankVo> monitoringSettlingTank(HashMap map);

	List<MonPacInptVo> monitoringPacInpt(HashMap map);
	MonInflowVo monitoringLastInflow(String flag);

	List<Map> getEnergyUsageWeek(String startDate, String endDate);

	List<Map> getEnergyUsageSeason(String startDate, String endDate);

	List<MonVbrtVo> monitoringVbrt(HashMap map);

	List<Map> getMonHighLowVbrt(String startDate, String endDate, String flag);

	List<Map> getEnergyDayActual(String selectTime);

	List<Map> getEnergyPrdct(String selectTime);

	List<Map> getElectricCurrentData(String selectTime);

	List<Map> getElectricCurrentPrdct(String selectTime);

	List<Map> getElectricPattern(String selectTime);

    List<Map> getEnergyHourActual(String startDate, String endDate);

	List<Map> getEnergyDateActual(String startDate, String endDate);

	List<Map> getEnergyHourAvg(String startDate, String endDate);
}
