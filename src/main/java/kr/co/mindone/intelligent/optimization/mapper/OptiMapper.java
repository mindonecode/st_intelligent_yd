package kr.co.mindone.intelligent.optimization.mapper;

import kr.co.mindone.intelligent.optimization.vo.OptiPumpVo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface OptiMapper {
	List<OptiPumpVo> getOptiPump();
}
