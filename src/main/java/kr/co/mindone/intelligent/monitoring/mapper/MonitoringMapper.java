package kr.co.mindone.intelligent.monitoring.mapper;

import kr.co.mindone.intelligent.monitoring.vo.MonInflowVo;
import kr.co.mindone.intelligent.monitoring.vo.MonReactionTankVo;
import kr.co.mindone.intelligent.prediction.vo.PreBlowVol;
import org.apache.ibatis.annotations.Mapper;

import java.util.HashMap;
import java.util.List;

@Mapper
public interface MonitoringMapper {
	List<MonInflowVo> monitoringInflow(HashMap map);
	List<PreBlowVol> monitoringBlowVol(HashMap map);
	List<MonReactionTankVo> monitoringReactionTank(HashMap map);

	MonInflowVo monitoringLastInflow(String flag);
}
