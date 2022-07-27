package kr.co.mindone.intelligent.prediction.mapper;

import kr.co.mindone.intelligent.prediction.vo.PreInflowVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface PreInflowMapper {
    List<PreInflowVO> getInflow();

}
