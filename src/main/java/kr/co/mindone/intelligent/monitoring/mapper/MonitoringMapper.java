package kr.co.mindone.intelligent.monitoring.mapper;

import kr.co.mindone.intelligent.monitoring.vo.*;
import kr.co.mindone.intelligent.optimization.vo.AnlyPsbrStatVo;
import org.apache.ibatis.annotations.Mapper;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Mapper
public interface MonitoringMapper {
	List<MonInflowVo> monitoringSum(Map<String, Object> map);
//	List<PreBlowVol> monitoringBlowVol(Map<String, Object> map);
	List<MonReactionTankVo> monitoringReactionTank(Map<String, Object> map);
	List<MonSettlingTankVo> monitoringSettlingTank(Map<String, Object> map);
	List<MonPacInptVo> monitoringPacInpt(Map<String, Object> map);
	List<MonMainVo> mainWhKx(Map<String, Object> map);
	AnlyPsbrStatVo getNh4Percent(Map<String, Object> map);
	MonInflowVo monitoringLastInflow(String flag);
	Map<String, Double> getTimeRating();
	Map<String, Double> getGraph2Data();
	Map<String, Double> nh4no3Info();
	int insertTms(List<TmsVo> insertObjs);
	List<Map<String, Object>> getTmsInfo(Map<String, Object> dateMap);
	List<MonInflowVo> getMonthInflow(Map<String, Object> dateMap);
	int insertInflow(List<MonInflowVo> insertObjs);
	int insertRainFall(List<RainFallVo> insertObjs);
	List<RainFallVo> getHoursAvg(Map<String, Object> dateMap);
	List<RainFallVo> getAvg(Map<String, Object> dateMap);
	List<Map<String, Object>> getMonHighLowVbrtNew(String selectTime, String flag);
	List<Map<String, Object>> monitoringVbrtNew(Map<String, Object> map);
	List<Map<String, Object>> monitoringVbrtPre(Map<String, Object> hashMap);
	List<Map<String, Object>> getMonHighLowVbrt(String selectTime, String flag);
	List<String> getTableColumn(String tableName);
	List<Map<String, Object>> getMonGrpVbrt(Map<String, Object> map);
	List<Map<String, Object>> getMonWotVolForMain(String startDate, String endDate);
	List<Map<String, Object>> getMonPwrTagForMain(String startDate, String endDate);
	List<Map<String, Object>> getMonWotVolForMainSecond(String startDate, String endDate);
	List<Map<String, Object>> getMonPwrTagForMainSecond(String startDate, String endDate);
	List<Map<String, Object>> getMonIndPwrTag(String startDate);
	List<Map<String, Object>> getMonSltTag();
	List<Map<String, Object>> getMonSixPwrTag(String startDate, String endDate);
	List<Map<String, Object>> getMonPacInptForAvg(String startDate, String endDate, String flag);
	List<Map<String, Object>> getMonPo4pInptForAvg(String startDate, String endDate, String flag);

	List<Map<String, Object>> getMonTmsForFreq(String startDate, String endDate, String flag);

	Double getThrhid(String fcltFlag);

	void setThrhid(HashMap<String, Object> thrhidInfo);

	List<Map<String, Object>>  getVbrtAlarmVal(Map<String, Object> hashMap);

	List<Map<String, Object>> getVbrtAlarmCnt(Map<String, Object> hashMap);
	List<Map<String, Object>> deniphoStatus(Map<String, Object> hashMap);
	List<Map<String, Object>> psbrStatus(Map<String, Object> hashMap);
	List<Map<String, Object>> getInflowInfo(Map<String, Object> hashMap);
	List<Map<String, Object>> getInflowPage(Map<String, Object> hashMap);
	List<Map<String, Object>> getRainFall(Map<String, Object> hashMap);
	List<Map<String, Object>> divideStatus(Map<String, Object> hashMap);
	List<Map<String, Object>> deniphoValues(Map<String, Object> hashMap);
	List<Map<String, Object>> psbrInfos(Map<String, Object> hashMap);
	List<Map<String, Object>> settlingTank(Map<String, Object> hashMap);
	List<Map<String, Object>> pacInpt(Map<String, Object> hashMap);
}
