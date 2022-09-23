package kr.co.mindone.intelligent.optimization.service;

import com.google.gson.Gson;
import com.google.gson.internal.bind.util.ISO8601Utils;
import kr.co.mindone.intelligent.monitoring.vo.MonPacInptVo;
import kr.co.mindone.intelligent.optimization.mapper.OptiMapper;
import kr.co.mindone.intelligent.optimization.vo.*;
import kr.co.mindone.intelligent.prediction.mapper.PreInflowMapper;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.logging.Logger;

@Slf4j
@Service
@AllArgsConstructor
public class OptiService {
	OptiMapper optiMapper;
	PreInflowMapper preInflowMapper;
	public List<OptiPumpVo> getOptiPump() {
		return optiMapper.getOptiPump();
	}

	public List<OptiWattVo> getOptiWatt(String startDate, String endDate, String flag) throws ParseException {
		HashMap<String, Object> params = new HashMap<>();
		Date start = ISO8601Utils.parse(startDate, new ParsePosition(0));
		Date end = ISO8601Utils.parse(endDate, new ParsePosition(0));
		params.put("startDate", start);
		params.put("endDate", end);
		params.put("flag", flag);
		return optiMapper.getOptiWatt(params);
	}

	public List<AnlyPsbrStatVo> getPsbrStat(String startDate, String endDate, String flag) throws ParseException {
		return optiMapper.getPsbrStat(mapMaker(startDate, endDate, flag));
	}

	public OptiDeniVo getOptiDenipho(){
		return optiMapper.getOptiDenipho();
	}
	public OptiPsbrVo getOptiPsbr(){
		return optiMapper.getOptiPsbr();
	}
	public List<OptiRtrnVo> getOptiRtrns(String startDate, String endDate, String flag)throws ParseException {
		return optiMapper.getOptiRtrns(mapMaker(startDate, endDate, flag));
	}
	public List<OptiUseMlssVo> getOptiUseMlss() {
		return optiMapper.getOptiUseMlss();
	}
	public OptiCntrCndtVo getOptiCntrCndt(){
		return optiMapper.getOptiCntrCndt();
	}
	public List<OptiCntrCndtVo> getOptiCntrCndts(String startDate, String endDate) throws ParseException {
		HashMap<String, Object> params = new HashMap<>();
		Date start = ISO8601Utils.parse(startDate, new ParsePosition(0));
		Date end = ISO8601Utils.parse(endDate, new ParsePosition(0));
		params.put("startDate", start);
		params.put("endDate", end);
		return optiMapper.getOptiCntrCndts(params);
	}
	public List<MonPacInptVo> getPacInpt(String startDate, String endDate, String flag) throws ParseException {
		return optiMapper.getPacInpt(mapMaker(startDate, endDate, flag));
	}

	public List<OptiCntrPacPumpVo> getOptiCntrPacPump(){
		return optiMapper.getOptiCntrPacPump();
	}
	public OptiMchnDataVo getMchnData(String startDate, String endDate) throws ParseException {
		Date start = ISO8601Utils.parse(startDate, new ParsePosition(0));
		Date end = ISO8601Utils.parse(endDate, new ParsePosition(0));
		HashMap<String, Object> hashMap = new HashMap<>();
		hashMap.put("startDate", start);
		hashMap.put("endDate", end);
		return optiMapper.getMchnData(hashMap);
	}

	private HashMap mapMaker(String startDate, String endDate, String flag) throws ParseException {
		Date start = ISO8601Utils.parse(startDate, new ParsePosition(0));
		Date end = ISO8601Utils.parse(endDate, new ParsePosition(0));
		HashMap<String, Object> hashMap = new HashMap<>();
		hashMap.put("startDate", start);
		hashMap.put("endDate", end);
		hashMap.put("flag", flag);
		return hashMap;
	}
}
