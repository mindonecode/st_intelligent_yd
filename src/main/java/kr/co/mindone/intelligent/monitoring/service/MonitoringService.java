package kr.co.mindone.intelligent.monitoring.service;

import com.google.gson.Gson;
import com.google.gson.internal.bind.util.ISO8601Utils;
import kr.co.mindone.intelligent.monitoring.mapper.MonitoringMapper;
import kr.co.mindone.intelligent.monitoring.vo.MonInflowVo;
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

	public List<MonInflowVo> monitoringInflow(String time, String flag) throws ParseException {
		log.debug("monitoringInflow : "+time);
		Date date = ISO8601Utils.parse(time, new ParsePosition(0));
		HashMap<String, Object> hashMap = new HashMap<>();
		hashMap.put("date", date);
		hashMap.put("flag", flag);
		log.debug("monitoringInflow : "+new Gson().toJson(hashMap));
		return monitoringMapper.monitoringInflow(hashMap);
	}

	public MonInflowVo monitoringLastInflow(String flag) {
		return monitoringMapper.monitoringLastInflow(flag);
	}

	public List<MonInflowVo> monitoringSTInflow(String select_date, String flag) {
		return null;
	}
}
