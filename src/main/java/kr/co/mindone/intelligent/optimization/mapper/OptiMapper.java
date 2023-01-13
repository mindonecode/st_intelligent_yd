package kr.co.mindone.intelligent.optimization.mapper;

import kr.co.mindone.intelligent.monitoring.vo.MonPacInptVo;
import kr.co.mindone.intelligent.optimization.vo.*;
import org.apache.ibatis.annotations.Mapper;

import java.util.Date;
import java.util.HashMap;
import java.util.List;

@Mapper
public interface OptiMapper {
	List<OptiPumpVo> getOptiPump();
	List<OptiWattVo> getOptiWatt(HashMap<String, Object> params);
	OptiDeniVo getOptiDenipho();
	List<AnlyPsbrStatVo> getPsbrStat(HashMap<String, Object> params);
	OptiPsbrVo getOptiPsbr();
	List<OptiRtrnVo> getOptiRtrns(HashMap<String, Object> params);
	OptiCntrCndtVo getOptiCntrCndt();
	double getMlss(HashMap<String, Object> params);
	double getSs(HashMap<String, Object> params);
	List<OptiCntrCndtVo> getOptiCntrCndts(HashMap<String, Object> params);
	List<MonPacInptVo> getPacInpt(HashMap<String, Object> params);
	List<OptiUseMlssVo> getOptiUseMlss();
	List<OptiCntrPacPumpVo> getOptiCntrPacPump();
	OptiMchnDataVo getMchnData(HashMap<String, Object> hashMap);
	int insertHmi(List<HmiMchnVo> hmiMchnVos);
	int insertOptiHmi(List<HmiMchnVo> hmiMchnVos);
	List<HmiMchnVo> getHmiSample(HashMap<String, Object> mapMaker);
	List<OptiCntrDeniphoVo> getCntrDeniphoVo(HashMap<String, Object> mapMaker);
	List<DpthOpenVo> getDpthOpenVo();
	List<DeniphoVo> getDenipho(Date date);
	int updateDenipho(DeniphoVo deniphoVo);
}