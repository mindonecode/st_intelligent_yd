package kr.co.mindone.intelligent.monitoring.service;

import kr.co.mindone.intelligent.monitoring.mapper.WeatherMapper;
import kr.co.mindone.intelligent.monitoring.vo.WeatherCndVo;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@AllArgsConstructor
public class WeatherService {
	WeatherMapper weatherMapper;

	public WeatherCndVo lastData(){
		return weatherMapper.lastData();
	}
}
