package kr.co.mindone.intelligent.monitoring.mapper;

import kr.co.mindone.intelligent.monitoring.vo.MonInflowVo;
import org.apache.ibatis.annotations.Mapper;

import java.util.HashMap;
import java.util.List;

@Mapper
public interface MonitoringMapper {
	List<MonInflowVo> monitoringInflow(HashMap map);

	MonInflowVo monitoringLastInflow(String flag);
}
