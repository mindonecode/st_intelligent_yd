package kr.co.mindone.intelligent.prediction.mapper;

import kr.co.mindone.intelligent.prediction.vo.PreInflowVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.HashMap;
import java.util.List;

@Mapper
public interface PreInflowMapper {
    List<PreInflowVO> getInflow(HashMap<String, Object> hashMap);
    List<PreInflowVO> getInflowAll(HashMap<String, Object> hashMap);
    int setInflow(PreInflowVO preInflowVO);
    List<PreInflowVO> inflowFind(String startDate, String endDate);
	PreInflowVO getLastInflow(String flag);
}
