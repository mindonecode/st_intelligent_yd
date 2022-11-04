package kr.co.mindone.intelligent.manage.mapper;

import kr.co.mindone.intelligent.manage.vo.FcltyVo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface FcltyMapper {

    List<FcltyVo> getFcltyHistory(String select_time, String fclty_name);
}
