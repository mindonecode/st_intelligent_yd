package kr.co.mindone.intelligent.manage.mapper;

import kr.co.mindone.intelligent.manage.vo.AgentVo;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Mapper
public interface AgentMapper {
	List<AgentVo> getAgentMonitoringData(AgentVo agentVo);

	int getAgentCount(String code);
}
