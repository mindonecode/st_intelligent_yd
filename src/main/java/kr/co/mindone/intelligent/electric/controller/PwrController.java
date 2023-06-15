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

import java.text.ParseException;
import java.util.List;
import java.util.Map;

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
	public ResponseObject<List<Map<String, Object>>> getEnergyUsageHour(@PathVariable String startDate, @PathVariable String endDate){
		List<Map<String, Object>> list = pwrService.getEnergyUsageHour(startDate, endDate);
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, list);
	}

	@ApiOperation(
			value = "에너지 사용량 기간 내 요일별 데이터 출력",
			notes = "유효전력, 유효전력량, 부하율 분기 전체 출력"
	)
	@GetMapping("/getEnergyUsageWeek/{startDate}/{endDate}")
	public ResponseObject<List<Map<String, Object>>> getEnergyUsageWeek(@PathVariable String startDate, @PathVariable String endDate){
		List<Map<String, Object>> list = pwrService.getEnergyUsageWeek(startDate, endDate);
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, list);
	}

	@ApiOperation(
			value = "에너지 사용량 기간 내 계절별 데이터 출력",
			notes = "유효전력, 유효전력량, 부하율 분기 전체 출력"
	)
	@GetMapping("/getEnergyUsageSeason/{startDate}/{endDate}")
	public ResponseObject<List<Map<String, Object>>> getEnergyUsageSeason(@PathVariable String startDate, @PathVariable String endDate){
		List<Map<String, Object>> list = pwrService.getEnergyUsageSeason(startDate, endDate);
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, list);
	}
	@ApiOperation(
			value = "에너지 모니터링 기간내 일별 데이터 출력",
			notes = "mm/dd 형식으로 출력"
	)
	@GetMapping("/getEnergyDateActual/{startDate}/{endDate}")
	public ResponseObject<List<Map<String, Object>>> getEnergyDateActual(@PathVariable String startDate, @PathVariable String endDate){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, pwrService.getEnergyDateActual(startDate, endDate));
	}
	@ApiOperation(
			value = "에너지 모니터링 기간내 시간별 평균 데이터 출력",
			notes = "hh24:00 형식으로 출력"
	)
	@GetMapping("/getEnergyHourAvg/{startDate}/{endDate}")
	public ResponseObject<List<Map<String, Object>>> getEnergyHourAvg(@PathVariable String startDate, @PathVariable String endDate){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, pwrService.getEnergyHourAvg(startDate, endDate));
	}
	@ApiOperation(
			value = "에너지 사용량 기간내 일별 평균 데이터 출력",
			notes = "mm/dd hh24:00 형식 출력"
	)
	@GetMapping("/getEnergyUsageDay/{startDate}/{endDate}")
	public ResponseObject<List<Map<String, Object>>> getEnergyUsageDay(@PathVariable String startDate, @PathVariable String endDate){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, pwrService.getEnergyUsageDay(startDate, endDate));
	}
	@ApiOperation(
			value = "에너지 사용량 기간내 월별 평균 데이터 출력",
			notes = "m 형식 출력"
	)
	@GetMapping("/getEnergyUsageMonth/{startDate}/{endDate}")
	public ResponseObject<List<Map<String, Object>>> getEnergyUsageMonth(@PathVariable String startDate, @PathVariable String endDate){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, pwrService.getEnergyUsageMonth(startDate, endDate));
	}
	@ApiOperation(
			value = "에너지 사용량 기간내 연별 평균 데이터 출력",
			notes = "yyyy 형식 출력"
	)
	@GetMapping("/getEnergyUsageYear/{startDate}/{endDate}")
	public ResponseObject<List<Map<String, Object>>> getEnergyUsageYear(@PathVariable String startDate, @PathVariable String endDate){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, pwrService.getEnergyUsageYear(startDate, endDate));
	}
	@ApiOperation(
			value = "에너지 사용량 기간내 분 데이터 출력",
			notes = "mm/dd hh24:mm 형식 출력"
	)
	@GetMapping("/getEnergyUsageMinute/{startDate}/{endDate}")
	public ResponseObject<List<Map<String, Object>>> getEnergyUsageMinute(@PathVariable String startDate, @PathVariable String endDate){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, pwrService.getEnergyUsageMinute(startDate, endDate));
	}

	@ApiOperation(
			value = "에너지 모니터링 기간내 분 데이터 출력",
			notes = "mm/dd hh24:mi 형식 flag='cur' 데이터 출력"
	)
	@GetMapping("/getEnergyMinuteActual/{startDate}/{endDate}")
	public ResponseObject<List<Map<String, Object>>> getEnergyMinuteActual(@PathVariable String startDate, @PathVariable String endDate){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, pwrService.getEnergyMinuteActual(startDate, endDate));
	}

	@GetMapping("/getPwrMonitoringPrcnData/{startDate}/{endDate}")
	public ResponseObject<Map<String, Object>> getPwrMonitoringPrcnData(@PathVariable String startDate, @PathVariable String endDate){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, pwrService.getPwrMonitoringPrcnData(startDate, endDate));
	}
	@GetMapping("/getPwrMonitoringPrcnWData/{startDate}/{endDate}")
	public ResponseObject<Map<String, Object>> getPwrMonitoringPrcnWData(@PathVariable String startDate, @PathVariable String endDate){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, pwrService.getPwrMonitoringPrcnWData(startDate, endDate));
	}

	@ApiOperation(
			value = "전력 및 전력량 최대, 최소, 평균값",
			notes = "최소값은 현재 0으로 출력 됨"
	)
	@GetMapping("/getEnergymxmnAvrg/{startDate}/{endDate}")
	public ResponseObject<Map<String, Object>> getEnergymxmnAvrg(@PathVariable String startDate, @PathVariable String endDate){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, pwrService.getEnergymxmnAvrg(startDate, endDate));
	}

	@ApiOperation(
			value = "에너지 사용량 기간내 분 데이터 출력(원단위 제외)",
			notes = "mm/dd hh24:mm 형식 출력"
	)
	@GetMapping("/getEnergyAnlyMinuteData/{startDate}/{endDate}")
	public ResponseObject<List<Map<String, Object>>> getEnergyAnlyMinuteData(@PathVariable String startDate, @PathVariable String endDate){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, pwrService.getEnergyAnlyMinuteData(startDate, endDate));
	}

	@GetMapping("/getEnergyAnlyPrcnData/{startDate}/{endDate}")
	public ResponseObject<Map<String, Object>> getEnergyAnlyPrcnData(@PathVariable String startDate, @PathVariable String endDate){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, pwrService.getEnergyAnlyPrcnData(startDate, endDate));
	}
	@GetMapping("/getElectricGroup/{selectTime}/")
	public ResponseObject<List<Map<String, Object>>> getElectricGroup(@PathVariable String selectTime){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, pwrService.getElectricGroup(selectTime));
	}
	@ApiOperation(
			value = "전류 이상감지 페이지에 출력할 데이터를 가져오는 API",
			notes = "전류 및 전압의 cur 데이터와 pattern, 시간별 평균 데이터, pre 이상감지 데이터"
	)
	@GetMapping("/getCrntAbnrData/{selectTime}")
	public ResponseObject<Map<String, Object>> getCrntAbnrData(@PathVariable String selectTime) throws Exception {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, pwrService.getCrntAbnrData(selectTime));
	}

	@ApiOperation(
			value = "전류 이상 데이터 및 갯수를 가져오는 API",
			notes = "주어진 기간과 설비 태그에 대응 되는 데이터를 가져옴"
	)
	@GetMapping("/getPwrThrhid/{selectTime}/{fclt_tag}")
	public ResponseObject<Map<String, Object>> getPwrThrhid(@PathVariable String selectTime, @PathVariable String fclt_tag){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, pwrService.getPwrThrhid(selectTime, fclt_tag));
	}

	@GetMapping("getCntrDaysData/{startDate}/{endDate}")
	public ResponseObject<List<Map<String, Double>>> getCntrDaysData(@PathVariable String startDate, @PathVariable String endDate){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, pwrService.getCntrDaysData(startDate, endDate));
	}

}
