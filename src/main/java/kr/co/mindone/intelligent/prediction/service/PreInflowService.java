package kr.co.mindone.intelligent.prediction.service;

import kr.co.mindone.intelligent.prediction.mapper.PreInflowMapper;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import kr.co.mindone.intelligent.prediction.vo.PreInflowVO;

import java.util.List;

@Service
@Slf4j
@AllArgsConstructor
public class PreInflowService {
    PreInflowMapper preInflowMapper;

    public List<PreInflowVO> getInflow(){return preInflowMapper.getInflow();}
}
