package kr.co.mindone.intelligent.optimization.mapper;

import kr.co.mindone.intelligent.optimization.vo.*;
import org.apache.ibatis.annotations.Mapper;

import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Mapper
public interface OptiMapper {
	List<OptiPumpVo> getOptiPump();

	List<OptiWattVo> getOptiWatt(Map<String, Object> params);

	List<HashMap<String, Object>> getOnlyPumpWatt(Map<String, Object> params);

	OptiDeniVo getOptiDenipho();

	List<OptiDeniVo> getOptiCntrAll();

	List<Map<String, Object>> getPsbrStat(Map<String, Object> params);

	OptiDeniVo getOptiPsbr();

	List<OptiRtrnVo> getOptiRtrns(Map<String, Object> params);

	List<OptiCntrCndtVo> getOptiCntrCndts(Map<String, Object> params);

	List<Map<String, Object>> getPacInpt(Map<String, Object> params);
	List<Map<String, Object>> getMlssAvg(Map<String, Object> params);

	List<OptiUseMlssVo> getOptiUseMlss();

	List<OptiCntrPacPumpVo> getOptiCntrPacPump();

	OptiMchnDataVo getMchnData(Map<String, Object> hashMap);

	Map<String, BigDecimal> getAiWh(Map<String, Object> hashMap);

	int insertHmi(List<HmiMchnVo> hmiMchnVos);

	int insertOptiHmi(List<HmiMchnVo> hmiMchnVos);

	List<HmiMchnVo> getHmiSample(Map<String, Object> mapMaker);

	//	List<OptiCntrDeniphoVo> getCntrDeniphoVo(Map<String, Object> mapMaker);
	List<OptiCntrDeniphoVo> getCntrDeniphoVo_1(Map<String, Object> mapMaker);

	List<OptiCntrDeniphoVo> getCntrDeniphoVo_2(Map<String, Object> mapMaker);

	List<OptiCntrDeniphoVo> getCntrDeniphoVo_3(Map<String, Object> mapMaker);

	List<OptiCntrDeniphoVo> getCntrDeniphoVo_4(Map<String, Object> mapMaker);

	List<DpthOpenVo> getDpthOpenVo();

	List<DeniphoVo> getDenipho(Date date);

	int updateDenipho(DeniphoVo deniphoVo);

	int setOptiCntrAll(List<OptiDeniVo> vos);

	OptiCntrDeniphoVo lastDeniphoVo();

	List<Map<String, Object>> getOptiMonthCndts(Map<String, Object> hashMap);

	OptiCntrCndtVo getOptiCntrCndt(HashMap<String, Object> params);

	List<Map<String, Object>> getIntlPacInpt(Map<String, Object> mapMaker);

	List<Map<String, Object>> getIntlDeniphoTrend(String endDate, String hours);

	List<Map<String, Object>> getIntlPsbrTrend(String endDate, String hours);

	List<Map<String, Double>> getDrvnListData(String selectDate, String time);

	List<Map<String, Object>> getIntlBlwrOpr(String kind, String flag);

	List<Map<String, Object>> getDeniphoCntrPanelData(String selectDate, String time);

	List<Map<String, Object>> getPsbrCntrPanelData(String selectDate, String time);

	void postIntlBlwrOpr(IntlBlwrVo intlBlwrVo);

	double getBlwValLast();

    List<Map<String, Object>> getMsrmInfoData();

	List<Map<String, Object>> getOptiCntrDataDenipho();

	void postOptiCntrDataDenipho(OptiCntrDataDeniphoVo optiCntrDataDeniphoVo);
	void updateOptiCntrDataDenipho(OptiCntrDataDeniphoVo optiCntrDataDeniphoVo);

	List<Map<String, Object>> getOptiCntrDataMlss();

	void postOptiCntrDataMlss(OptiCntrDataMlssVo optiCntrDataMlssVo);
	void updateOptiCntrDataMlss(OptiCntrDataMlssVo optiCntrDataMlssVo);

	List<Map<String, Object>> getOptiCntrDataPac();

	void postOptiCntrDataPac(OptiCntrDataPacVo optiCntrDataPacVo);
	void updateOptiCntrDataPac(OptiCntrDataPacVo optiCntrDataPacVo);
	List<Map<String, Object>> getOptiCntrDataPsbr();

	void postOptiCntrDataPsbr(OptiCntrDataPsbrVo optiCntrDataPsbrVo);

	void updateOptiCntrDataPsbr(OptiCntrDataPsbrVo optiCntrDataPsbrVo);

	List<Map<String, Object>> getOptiCntrDataPump();

	void postOptiCntrDataPump(OptiCntrDataPumpVo optiCntrDataPumpVo);
	void updateOptiCntrDataPump(OptiCntrDataPumpVo optiCntrDataPumpVo);

	List<Map<String, Object>> getOptiCntrDataPumpOrdr();
	List<Map<String, Object>> getOptiCntrDataPastDenipho();
	List<Map<String, Object>> getOptiPumpStdData();
	List<Map<String, Object>> getOptiDeniphoSettingData();
	List<Map<String, Object>> getOptiPumpSettingData();
	List<Map<String, Object>> getOptiDeniphoUseFclty();


	List<Map<String, Object>> getThirtyMinuteMoveAvg();
}