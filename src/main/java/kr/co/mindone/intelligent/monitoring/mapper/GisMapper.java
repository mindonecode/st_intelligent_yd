package kr.co.mindone.intelligent.monitoring.mapper;

import kr.co.mindone.intelligent.monitoring.vo.GisManholeVo;
import org.apache.ibatis.annotations.Mapper;

import java.util.HashMap;
import java.util.List;

@Mapper
public interface GisMapper {

    List<GisManholeVo> gisManHole();

    String inputGisInfo(List<HashMap<String,Object>> list);

}
