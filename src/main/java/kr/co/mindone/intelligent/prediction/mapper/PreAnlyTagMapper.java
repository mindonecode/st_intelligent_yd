package kr.co.mindone.intelligent.prediction.mapper;

import kr.co.mindone.intelligent.prediction.vo.PreAnlyTagVo;
import org.apache.ibatis.annotations.Mapper;

import java.util.HashMap;
import java.util.List;

@Mapper
public interface PreAnlyTagMapper {

    List<PreAnlyTagVo> getPreAnlyTag(HashMap hashMap);
}
