package kr.co.mindone.intelligent.optimization.mapper;

import kr.co.mindone.intelligent.optimization.vo.AnlyPsbrStatVo;
import kr.co.mindone.intelligent.optimization.vo.OptiDeniVo;
import kr.co.mindone.intelligent.optimization.vo.OptiPumpVo;
import kr.co.mindone.intelligent.optimization.vo.OptiWattVo;
import org.apache.ibatis.annotations.Mapper;

import java.util.HashMap;
import java.util.List;

@Mapper
public interface OptiMapper {
	List<OptiPumpVo> getOptiPump();

	List<OptiWattVo> getOptiWatt(HashMap<String, Object> params);

	OptiDeniVo getOptiDenipho();

	List<AnlyPsbrStatVo> getPsbrStat(HashMap<String, Object> params);
}