package kr.co.mindone.intelligent.prediction.mapper;

import kr.co.mindone.intelligent.prediction.vo.PreAnlyTagVo;
import org.apache.ibatis.annotations.Mapper;

import java.util.HashMap;
import java.util.List;

@Mapper
public interface PreAnlyTagMapper {

    List<PreAnlyTagVo> getPreAnlyTag(HashMap hashMap);
    List<HashMap<String, Object>> getInflPreWithCurData(HashMap hashMap);
    List<HashMap<String, Object>> getDivPreWithCurData(HashMap hashMap);
    List<HashMap<String, Object>> getVolPreWithCurData(HashMap hashMap);
    List<HashMap<String, Object>> getSlgPreWithCurData(HashMap hashMap);
    List<HashMap<String, Object>> getPacPreWithCurData(HashMap hashMap);
    List<HashMap<String, Object>> getFlwPreWithCurData(HashMap hashMap);
}
