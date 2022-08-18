package kr.co.mindone.intelligent.monitoring.mapper;

import kr.co.mindone.intelligent.monitoring.vo.WeatherCndVo;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface WeatherMapper {
	WeatherCndVo lastData();
}
