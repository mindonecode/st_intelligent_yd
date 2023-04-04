package kr.co.mindone.intelligent.prediction.mapper;

import kr.co.mindone.intelligent.prediction.vo.PreAnlyTagVo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface PreAnlyTagMapper {

    List<PreAnlyTagVo> getPreAnlyTag(Map hashMap);
    List<Map<String, Object>> getInflPreWithCurData(Map hashMap);
    List<Map<String, Object>> getDivPreWithCurData(Map hashMap);
    List<Map<String, Object>> getVolPreWithCurData(Map hashMap);
    List<Map<String, Object>> getSlgPreWithCurData(Map hashMap);
    List<Map<String, Object>> getPacPreWithCurData(Map hashMap);
    List<Map<String, Object>> getFlwPreWithCurData(Map hashMap);
}
