package kr.co.mindone.intelligent.monitoring.mapper;
import kr.co.mindone.intelligent.optimization.vo.AnlyPsbrStatVo;
import kr.co.mindone.intelligent.monitoring.vo.*;
import org.apache.ibatis.annotations.Mapper;

import java.util.HashMap;
import java.util.List;

@Mapper
public interface MonitoringMapper {
	List<MonInflowVo> monitoringInflow(HashMap<String, Object> map);
	List<MonInflowVo> monitoringSum(HashMap<String, Object> map);
//	List<PreBlowVol> monitoringBlowVol(HashMap<String, Object> map);
	List<MonReactionTankVo> monitoringReactionTank(HashMap<String, Object> map);
	List<MonSettlingTankVo> monitoringSettlingTank(HashMap<String, Object> map);
	List<MonPacInptVo> monitoringPacInpt(HashMap<String, Object> map);
	List<MonMainVo> mainWhKx(HashMap<String, Object> map);
	AnlyPsbrStatVo getNh4Percent(HashMap<String, Object> map);
	MonInflowVo monitoringLastInflow(String flag);
	List<AnlyPsbrStatVo> psbrStat(HashMap<String, Object> hashMap);
	HashMap<String, Double> getTimeRating();
	HashMap<String, Double> getGraph2Data();
	HashMap<String, Double> nh4no3Info();
	int insertTms(List<TmsVo> insertObjs);
	List<TmsVo> getTmsInfo(HashMap<String, Object> dateMap);
	List<MonInflowVo> getMonthInflow(HashMap<String, Object> dateMap);
	int insertInflow(List<MonInflowVo> insertObjs);
	int insertRainFall(List<RainFallVo> insertObjs);
	List<RainFallVo> getHoursAvg(HashMap<String, Object> dateMap);
	List<RainFallVo> getAvg(HashMap<String, Object> dateMap);
	List<HashMap<String, Object>> getMonHighLowVbrtNew(String selectTime, String flag);
	List<HashMap<String, Object>> monitoringVbrtNew(HashMap<String, Object> map);
	List<HashMap<String, Object>> monitoringVbrtPre(HashMap<String, Object> hashMap);
	List<HashMap<String, Object>> getMonHighLowVbrt(String selectTime, String flag);
	List<MonInfoVolAvgVo> getMonInflVolForAvg();
	List<String> getTableColumn(String tableName);
	List<HashMap<String, Object>> getMonGrpVbrt(HashMap<String, Object> map);
	List<HashMap<String, Object>> getMonWotVolForMain(String startDate, String endDate);
	List<HashMap<String, Object>> getMonPwrTagForMain(String startDate, String endDate);
	List<HashMap<String, Object>> getMonWotVolForMainSecond(String startDate, String endDate);
	List<HashMap<String, Object>> getMonPwrTagForMainSecond(String startDate, String endDate);
	List<HashMap<String, Object>> getMonIndPwrTag(String startDate);
	List<HashMap<String, Object>> getMonSltTag();
	List<HashMap<String, Object>> getMonSixPwrTag(String startDate, String endDate);
	List<HashMap<String, Object>> getMonPacInptForAvg(String startDate, String endDate, String flag);
	List<HashMap<String, Object>> getMonPo4pInptForAvg(String startDate, String endDate, String flag);

	List<HashMap<String, Object>> getMonTmsForFreq(String startDate, String endDate, String flag);
}
