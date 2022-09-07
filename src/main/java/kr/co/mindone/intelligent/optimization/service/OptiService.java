package kr.co.mindone.intelligent.optimization.service;

import kr.co.mindone.intelligent.optimization.mapper.OptiMapper;
import kr.co.mindone.intelligent.optimization.vo.OptiPumpVo;
import kr.co.mindone.intelligent.optimization.vo.OptiWattVo;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@AllArgsConstructor
public class OptiService {
	OptiMapper optiMapper;
	public List<OptiPumpVo> getOptiPump() {
		return optiMapper.getOptiPump();
	}

	public List<OptiWattVo> getOptiWatt() {
		return optiMapper.getOptiWatt();
	}
}
