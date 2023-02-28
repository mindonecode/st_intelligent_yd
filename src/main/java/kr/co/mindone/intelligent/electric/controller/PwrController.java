package kr.co.mindone.intelligent.electric.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import kr.co.mindone.intelligent.common.base.BaseContoller;
import kr.co.mindone.intelligent.common.config.response.ResponseMessage;
import kr.co.mindone.intelligent.common.config.response.ResponseObject;
import kr.co.mindone.intelligent.electric.service.PwrService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;

@Api(tags="electric")
@Slf4j
@RequestMapping("pwr")
@AllArgsConstructor
@RestController
public class PwrController extends BaseContoller {
    PwrService pwrService;

    @ApiOperation(
   			value = "에너지 사용량 기간 내 시간별 데이터 데이터 출력",
   			notes = "유효전력, 유효전력량, 부하율 분기 전체 출력"
   	)
   	@GetMapping("/getEnergeUsageHour/{startDate}/{endDate}")
   	public ResponseObject<List<HashMap<String, Object>>> getEnergyUsageHour(@PathVariable String startDate, @PathVariable String endDate){
   		List<HashMap<String, Object>> list = pwrService.getEnergyUsageHour(startDate, endDate);
   		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, list);
   	}

   	@ApiOperation(
   			value = "에너지 사용량 기간 내 요일별 데이터 출력",
   			notes = "유효전력, 유효전력량, 부하율 분기 전체 출력"
   	)
   	@GetMapping("/getEnergyUsageWeek/{startDate}/{endDate}")
   	public ResponseObject<List<HashMap<String, Object>>> getEnergyUsageWeek(@PathVariable String startDate, @PathVariable String endDate){
   		List<HashMap<String, Object>> list = pwrService.getEnergyUsageWeek(startDate, endDate);
   		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, list);
   	}

   	@ApiOperation(
   			value = "에너지 사용량 기간 내 계절별 데이터 출력",
   			notes = "유효전력, 유효전력량, 부하율 분기 전체 출력"
   	)
   	@GetMapping("/getEnergyUsageSeason/{startDate}/{endDate}")
   	public ResponseObject<List<HashMap<String, Object>>> getEnergyUsageSeason(@PathVariable String startDate, @PathVariable String endDate){
   		List<HashMap<String, Object>> list = pwrService.getEnergyUsageSeason(startDate, endDate);
   		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, list);
   	}
    @ApiOperation(
   			value = "에너지 모니터링 실측값 시간 이전 24시간 데이터 출력",
   			notes = "유효전력, 유효전력량, 부하율 전체 출력"
   	)
   	@GetMapping("/getEnergyDayActual/{selectTime}")
   	public ResponseObject<List<HashMap<String, Object>>> getEnergyDayActual(@PathVariable String selectTime){
   		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, pwrService.getEnergyDayActual(selectTime));
   	}
   	@ApiOperation(
   			value = "에너지 모니터링 예측값 시간 이후 12시간 데이터 출력",
   			notes = "유효전력, 유효전력량, 부하율 전체 출력"
   	)
   	@GetMapping("/getEnergyPrdct/{selectTime}")
   	public ResponseObject<List<HashMap<String, Object>>> getEnergyPrdct(@PathVariable String selectTime){
   		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, pwrService.getEnergyPrdct(selectTime));
   	}
   	@ApiOperation(
   			value = "전류데이터 실측값 현재 시간 이전 24시간 데이터 출력",
   			notes = "R상, S상, T상 전류데이터 전체 출력"
   	)
   	@GetMapping("/getElectricCurrentData/{startDate}/{endDate}")
   	public ResponseObject<List<HashMap<String, Object>>> getElectricCurrentData(@PathVariable String startDate, @PathVariable String endDate){
   		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, pwrService.getElectricCurrentData(startDate, endDate));
   	}
   	@ApiOperation(
   			value = "전류데이터 예측값 현재 시간 이후 12시간 데이터 출력",
   			notes = "R상, S상, T상 전류데이터 전체 출력"
   	)
   	@GetMapping("/getElectricCurrentPrdct/{startDate}/{endDate}")
   	public ResponseObject<List<HashMap<String, Object>>> getElectricCurrentPrdct(@PathVariable String startDate, @PathVariable String endDate){
   		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, pwrService.getElectricCurrentPrdct(startDate, endDate));
   
   	}
   	@ApiOperation(
   			value = "전류데이터 상한값 및 하한값 시간 단위 출력",
   			notes = "R상, S상, T상 전류데이터 패턴 출력"
   	)
   	@GetMapping("/getElectricPattern/{selectTime}")
   	public ResponseObject<List<HashMap<String, Object>>> getElectricPattern(@PathVariable String selectTime){
   		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, pwrService.getElectricPattern(selectTime));
   	}
   	@ApiOperation(
   			value = "에너지 모니터링 기간내 시간별 데이터 출력",
   			notes = "mm/dd hh24:00 형식으로 출력"
   	)
   	@GetMapping("/getEnergyHourActual/{startDate}/{endDate}")
   	public ResponseObject<List<HashMap<String, Object>>> getEnergyHourActual(@PathVariable String startDate, @PathVariable String endDate){
   		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, pwrService.getEnergyHourActual(startDate, endDate));
   	}
   	@ApiOperation(
   			value = "에너지 모니터링 기간내 일별 데이터 출력",
   			notes = "mm/dd 형식으로 출력"
   	)
   	@GetMapping("/getEnergyDateActual/{startDate}/{endDate}")
   	public ResponseObject<List<HashMap<String, Object>>> getEnergyDateActual(@PathVariable String startDate, @PathVariable String endDate){
   		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, pwrService.getEnergyDateActual(startDate, endDate));
   	}
   	@ApiOperation(
   			value = "에너지 모니터링 기간내 시간별 평균 데이터 출력",
   			notes = "hh24:00 형식으로 출력"
   	)
   	@GetMapping("/getEnergyHourAvg/{startDate}/{endDate}")
   	public ResponseObject<List<HashMap<String, Object>>> getEnergyHourAvg(@PathVariable String startDate, @PathVariable String endDate){
   		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, pwrService.getEnergyHourAvg(startDate, endDate));
   	}
   	@ApiOperation(
   			value = "에너지 사용량 기간내 일별 평균 데이터 출력",
   			notes = "mm/dd hh24:00 형식 출력"
   	)
   	@GetMapping("/getEnergyUsageDay/{startDate}/{endDate}")
   	public ResponseObject<List<HashMap<String, Object>>> getEnergyUsageDay(@PathVariable String startDate, @PathVariable String endDate){
   		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, pwrService.getEnergyUsageDay(startDate, endDate));
   	}
   	@ApiOperation(
   			value = "에너지 사용량 기간내 월별 평균 데이터 출력",
   			notes = "m 형식 출력"
   	)
   	@GetMapping("/getEnergyUsageMonth/{startDate}/{endDate}")
   	public ResponseObject<List<HashMap<String, Object>>> getEnergyUsageMonth(@PathVariable String startDate, @PathVariable String endDate){
   		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, pwrService.getEnergyUsageMonth(startDate, endDate));
   	}
   	@ApiOperation(
   			value = "에너지 사용량 기간내 연별 평균 데이터 출력",
   			notes = "yyyy 형식 출력"
   	)
   	@GetMapping("/getEnergyUsageYear/{startDate}/{endDate}")
   	public ResponseObject<List<HashMap<String, Object>>> getEnergyUsageYear(@PathVariable String startDate, @PathVariable String endDate){
   		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, pwrService.getEnergyUsageYear(startDate, endDate));
   	}
   	@ApiOperation(
   				value = "에너지 사용량 기간내 분 데이터 출력",
   				notes = "mm/dd hh24:mm 형식 출력"
   	)
   	@GetMapping("/getEnergyUsageMinute/{startDate}/{endDate}")
   	public ResponseObject<List<HashMap<String, Object>>> getEnergyUsageMinute(@PathVariable String startDate, @PathVariable String endDate){
   		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, pwrService.getEnergyUsageMinute(startDate, endDate));
   	}
   	@ApiOperation(
   				value = "에너지 사용량 - 전력령 원단위 - 기간내 분 데이터 출력",
   				notes = "mm/dd hh24:mm 형식 출력"
   	)
   	@GetMapping("/getEnergyUnitLvlMinute/{startDate}/{endDate}")
   	public ResponseObject<List<HashMap<String, Object>>> getEnergyUnitLvlMinute(@PathVariable String startDate, @PathVariable String endDate){
   		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, pwrService.getEnergyUnitLvlMinute(startDate, endDate));
   	}
   
   	@ApiOperation(
   			value = "에너지 모니터링 기간내 분 데이터 출력",
   			notes = "mm/dd hh24:mi 형식 flag='cur' 데이터 출력"
   	)
   	@GetMapping("/getEnergyMinuteActual/{startDate}/{endDate}")
   	public ResponseObject<List<HashMap<String, Object>>> getEnergyMinuteActual(@PathVariable String startDate, @PathVariable String endDate){
   		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, pwrService.getEnergyMinuteActual(startDate, endDate));
   	}
   
   	@ApiOperation(
   			value = "전류데이터 실측값 현재 시간 이전 24시간 데이터 분단위 출력",
   			notes = "R상, S상, T상 전류데이터 전체 출력"
   	)
   	@GetMapping("/getElectricMinuteCurrentData/{startDate}/{endDate}")
   	public ResponseObject<List<HashMap<String, Object>>> getElectricMinuteCurrentData(@PathVariable String startDate, @PathVariable String endDate){
   		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, pwrService.getElectricMinuteCurrentData(startDate, endDate));
   	}
   
   	@ApiOperation(
   			value = "전류데이터 상한값 및 하한값 분 단위 출력",
   			notes = "R상, S상, T상 전류데이터 패턴 출력"
   	)
   	@GetMapping("/getElectricMinutePattern/{selectTime}")
   	public ResponseObject<List<HashMap<String, Object>>> getElectricMinutePattern(@PathVariable String selectTime){
   		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, pwrService.getElectricMinutePattern(selectTime));
   	}
       
    @GetMapping("/getEnergyPrcnDataW/{startDate}/{endDate}")
   	public ResponseObject<HashMap<String, Object>> getEnergyPrcnDataW(@PathVariable String startDate, @PathVariable String endDate){
   		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, pwrService.getEnergyPrcnDataW(startDate, endDate));
   	}
   
   	@GetMapping("/getEnergyPrcnDataWh/{startDate}/{endDate}")
   	public ResponseObject<HashMap<String, Object>> getEnergyPrcnDataWh(@PathVariable String startDate, @PathVariable String endDate){
   		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, pwrService.getEnergyPrcnDataWh(startDate, endDate));
   	}
   
   	@ApiOperation(
   			value = "전력 및 전력량 최대, 최소, 평균값",
   			notes = "최소값은 현재 0으로 출력 됨"
   	)
   	@GetMapping("/getEnergymxmnAvrg/{startDate}/{endDate}")
   	public ResponseObject<HashMap<String, Object>> getEnergymxmnAvrg(@PathVariable String startDate, @PathVariable String endDate){
   		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, pwrService.getEnergymxmnAvrg(startDate, endDate));
   	}
   
   	@ApiOperation(
   				value = "에너지 사용량 기간내 분 데이터 출력(원단위 제외)",
   				notes = "mm/dd hh24:mm 형식 출력"
   	)
   	@GetMapping("/getEnergyUsageMinute2/{startDate}/{endDate}")
   	public ResponseObject<List<HashMap<String, Object>>> getEnergyUsageMinute2(@PathVariable String startDate, @PathVariable String endDate){
   		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, pwrService.getEnergyUsageMinute2(startDate, endDate));
   	}
   
   	@GetMapping("/getEnergyPrcnDataW2/{startDate}/{endDate}")
   	public ResponseObject<HashMap<String, Object>> getEnergyPrcnDataW2(@PathVariable String startDate, @PathVariable String endDate){
   		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, pwrService.getEnergyPrcnDataW2(startDate, endDate));
   	}
   
   	@GetMapping("/getEnergyPrcnDataWh2/{startDate}/{endDate}")
   	public ResponseObject<HashMap<String, Object>> getEnergyPrcnDataWh2(@PathVariable String startDate, @PathVariable String endDate){
   		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, pwrService.getEnergyPrcnDataWh2(startDate, endDate));
   	}   

}
