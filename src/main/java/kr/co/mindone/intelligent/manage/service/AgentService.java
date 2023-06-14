package kr.co.mindone.intelligent.manage.service;

import kr.co.mindone.intelligent.manage.mapper.AgentMapper;
import kr.co.mindone.intelligent.manage.vo.AgentVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
public class AgentService {
	@Autowired
	AgentMapper agentMapper;

	public Map<String, Object> getAgentMonitoringData(AgentVo agentVo) {
		Map<String, Object> returnMap = new HashMap<>();
		returnMap.put("rows", agentMapper.getAgentMonitoringData(agentVo));
		System.out.println(returnMap.get("rows"));
		int totalRecords = agentMapper.getAgentCount(agentVo);
//		int totalPages = (int) Math.ceil((double) totalRecords / agentVo.pageSize);
		returnMap.put("totalRecords",totalRecords);
		return returnMap;
	}


}
