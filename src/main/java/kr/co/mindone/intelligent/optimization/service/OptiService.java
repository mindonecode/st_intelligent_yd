package kr.co.mindone.intelligent.optimization.service;

import com.google.gson.internal.bind.util.ISO8601Utils;
import kr.co.mindone.intelligent.optimization.mapper.OptiMapper;
import kr.co.mindone.intelligent.optimization.vo.AnlyPsbrStatVo;
import kr.co.mindone.intelligent.optimization.vo.OptiDeniVo;
import kr.co.mindone.intelligent.optimization.vo.OptiPumpVo;
import kr.co.mindone.intelligent.optimization.vo.OptiWattVo;
import kr.co.mindone.intelligent.prediction.mapper.PreInflowMapper;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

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
		HashMap<String, Object> params = new HashMap<>();
		Date start = ISO8601Utils.parse(startDate, new ParsePosition(0));
		Date end = ISO8601Utils.parse(endDate, new ParsePosition(0));
		params.put("startDate", start);
		params.put("endDate", end);
		params.put("flag", flag);
		return optiMapper.getPsbrStat(params);
	}

	public OptiDeniVo getOptiDenipho(){
		return optiMapper.getOptiDenipho();
	}
}
