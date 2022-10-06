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

	List<MonInflowVo> monitoringInflow(HashMap<String, Object> map);
	List<MonInflowVo> monitoringSum(HashMap<String, Object> map);
	List<PreBlowVol> monitoringBlowVol(HashMap<String, Object> map);
	List<MonReactionTankVo> monitoringReactionTank(HashMap<String, Object> map);

	List<MonSettlingTankVo> monitoringSettlingTank(HashMap<String, Object> map);

	List<MonPacInptVo> monitoringPacInpt(HashMap<String, Object> map);
	MonInflowVo monitoringLastInflow(String flag);

	List<Map> getEnergyUsageWeek(String startDate, String endDate);

	List<Map> getEnergyUsageSeason(String startDate, String endDate);
}
