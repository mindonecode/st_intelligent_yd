package kr.co.mindone.intelligent.prediction.mapper;

import kr.co.mindone.intelligent.prediction.vo.PreInflowVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface PreInflowMapper {
    List<PreInflowVO> getInflow(Map<String, Object> hashMap);
    List<PreInflowVO> getInflowAll(Map<String, Object> hashMap);
    int setInflow(PreInflowVO preInflowVO);
    List<PreInflowVO> inflowFind(String startDate, String endDate);
	PreInflowVO getLastInflow(String flag);
}
