package kr.co.mindone.intelligent.prediction.mapper;

import kr.co.mindone.intelligent.prediction.vo.PreFlowAdjVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Date;
import java.util.List;

@Mapper
public interface PreFlowAdjMapper {
    List<PreFlowAdjVO> getFlowAdj(Date time);
    int setFlowAdj(PreFlowAdjVO preFlowAdjVO);
}
