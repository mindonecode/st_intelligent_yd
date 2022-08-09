package kr.co.mindone.intelligent.monitoring.service;

import com.google.gson.Gson;
import com.google.gson.internal.bind.util.ISO8601Utils;
import kr.co.mindone.intelligent.monitoring.mapper.MonitoringMapper;
import kr.co.mindone.intelligent.monitoring.vo.MonInflowVo;
import kr.co.mindone.intelligent.prediction.mapper.PreInflowMapper;
import kr.co.mindone.intelligent.prediction.vo.PreInflowVO;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

@Service
@Slf4j
@AllArgsConstructor
public class MonitoringService {
	MonitoringMapper monitoringMapper;
	PreInflowMapper preInflowMapper;

	public List<MonInflowVo> monitoringInflow(String time, String flag) throws ParseException {
		log.debug("monitoringInflow : "+time);
		Date date = ISO8601Utils.parse(time, new ParsePosition(0));
		HashMap<String, Object> hashMap = new HashMap<>();
		hashMap.put("time", date);
		hashMap.put("flag", flag);
		log.debug("monitoringInflow : "+new Gson().toJson(hashMap));
		return monitoringMapper.monitoringInflow(hashMap);
	}

	public MonInflowVo monitoringLastInflow(String flag) {
		return monitoringMapper.monitoringLastInflow(flag);
	}

	public List<MonInflowVo> monitoringSTInflow(String date, String flag) throws ParseException {
		Date time = ISO8601Utils.parse(date, new ParsePosition(0));
		HashMap<String, Object> hashMap = new HashMap<>();
		hashMap.put("time", time);
		hashMap.put("flag", flag);
		List<PreInflowVO> inflows=  preInflowMapper.getInflow(hashMap);
		List<MonInflowVo> monInflows=  monitoringMapper.monitoringInflow(hashMap);
		List minList = monInflows.size()<inflows.size()?monInflows:inflows;
		for (int i = 0; i < minList.size(); i++) {
			monInflows.get(i).FI102_AI_FL = inflows.get(i).FI102_AI_FL;
		}
		return monInflows;
	}
}
