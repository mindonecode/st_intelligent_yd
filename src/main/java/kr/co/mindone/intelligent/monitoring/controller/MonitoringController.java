package kr.co.mindone.intelligent.monitoring.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import kr.co.mindone.intelligent.common.base.BaseContoller;
import kr.co.mindone.intelligent.common.config.response.ResponseMessage;
import kr.co.mindone.intelligent.common.config.response.ResponseObject;
import kr.co.mindone.intelligent.monitoring.service.GisService;
import kr.co.mindone.intelligent.monitoring.service.MonitoringService;
import kr.co.mindone.intelligent.monitoring.service.WeatherService;
import kr.co.mindone.intelligent.monitoring.vo.*;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.List;
import java.util.Map;

@AllArgsConstructor
@Slf4j
@Api(tags = "Monitoring")
@RequestMapping("mon")
@RestController
public class MonitoringController extends BaseContoller {
	MonitoringService monitoringService;
	WeatherService weatherService;

	GisService gisService;

	@ApiOperation(
			value = "유입하수 모니터링 테이블만의 지정날짜 36개 데이터 출력",
			notes = "문자열 형식 데이터 입력"
	)
	@GetMapping("/getMonInflow/{select_date}/{flag}")
	public ResponseObject<List<MonInflowVo>> monMainInflow(@PathVariable String select_date, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,monitoringService.monitoringInflow(select_date, flag));
	}
	@ApiOperation(
			value = "유입하수 전체데이터 지정날짜 36개 데이터 출력",
			notes = "문자열 형식 데이터 입력"
	)
	@GetMapping("/getMonStInflow/{select_date}/{flag}")
	public ResponseObject<List<MonInflowVo>> monStInflow(@PathVariable String select_date, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,monitoringService.monitoringSTInflow(select_date, flag));
	}
	@ApiOperation(
			value = "반응조 감시에 대한 데이터 지정날짜 36개 출력",
			notes = "문자열 형식 데이터 입력"
	)
	@GetMapping("/getMonReactionTank/{select_date}/{flag}")
	public ResponseObject<List<MonReactionTankVo>> monReactionTank(@PathVariable String select_date, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,monitoringService.monitoringReactionTank(select_date, flag));
	}

	@ApiOperation(
			value = "monitoring inflow 지정날짜 36개 데이터 출력",
			notes = "문자열 형식 데이터 입력"
	)
	@GetMapping("/lastInflow/{flag}")
	public ResponseObject<MonInflowVo> lastInflow(@PathVariable String flag) {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,monitoringService.monitoringLastInflow(flag));
	}

	@ApiOperation(
			value = "2차 침전지 감시에 대한 데이터 지정날짜 36개 출력",
			notes = "문자열 형식 데이터 입력"
	)
	@GetMapping("/getMonSettlingTank/{select_date}/{flag}")
	public ResponseObject<List<MonSettlingTankVo>> monSettlingTank(@PathVariable String select_date, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,monitoringService.monitoringSettlingTank(select_date, flag));
	}



	@ApiOperation(
			value = "총인처리시설 감시에 대한 데이터 지정날짜 36개 출력",
			notes = "문자열 형식 데이터 입력"
	)
	@GetMapping("/getMonPacInpt/{select_date}/{flag}")
	public ResponseObject<List<MonPacInptVo>> monPacInpt(@PathVariable String select_date, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,monitoringService.monitoringPacInpt(select_date, flag));
	}

	@ApiOperation(
			value = "최근 날씨 정보",
			notes = "가장 최근에 들어온 날씨 정보를 출력"
	)
	@GetMapping("/getWeather/")
	public ResponseObject<WeatherCndVo> monWeatherCnd() {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,weatherService.lastData());
	}

	@ApiOperation(
			value = "GIS 멘홀 정보",
			notes = "모든 멘홀 정보를 출력"
	)
	@GetMapping("/getGisManHole")
	public ResponseObject<List<GisManholeVo>> monGisManHole() {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, gisService.gisManhole());
	}

	@ApiOperation(
			value = "GIS 관로 정보",
			notes = "모든 관로 정보를 출력"
	)
	@GetMapping("/getGisPipe")
	public ResponseObject<List<GisPipeVo>> monGisPipe() {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, gisService.gisPipe());
	}

	@ApiOperation(
			value = "GIS 수용가 정보",
			notes = "모든 수용가 정보를 출력"
	)
	@GetMapping("/getGisCustomer")
	public ResponseObject<List<GisCustomerVo>> monGisCustomer() {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, gisService.gisCustomer());
	}

	@ApiOperation(
			value = "GIS 정보 엑셀 문서",
			notes = "GIS 정보 엑셀 업로드"
	)
	@PostMapping("/postGisInfo")
	public ResponseObject<String> monPostGisInfo(@RequestParam("file") MultipartFile xlsxFile) throws IOException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, gisService.inputGisInfo(xlsxFile));
	}

	@ApiOperation(
			value = "에너지 사용량 기간 내 시간별 데이터 데이터 출력",
			notes = "유효전력, 유효전력량, 부하율 분기 전체 출력"
	)
	@GetMapping("/getEnergeUsageHour/{startDate}/{endDate}")
	public ResponseObject getEnergyUsageHour(@PathVariable String startDate, @PathVariable String endDate){
		List<Map> list = monitoringService.getEnergyUsageHour(startDate, endDate);
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, list);
	}

	@ApiOperation(
			value = "에너지 사용량 기간 내 요일별 데이터 출력",
			notes = "유효전력, 유효전력량, 부하율 분기 전체 출력"
	)
	@GetMapping("/getEnergyUsageWeek/{startDate}/{endDate}")
	public ResponseObject getEnergyUsageWeek(@PathVariable String startDate, @PathVariable String endDate){
		List<Map> list = monitoringService.getEnergyUsageWeek(startDate, endDate);
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, list);
	}

	@ApiOperation(
			value = "에너지 사용량 기간 내 계절별 데이터 출력",
			notes = "유효전력, 유효전력량, 부하율 분기 전체 출력"
	)
	@GetMapping("/getEnergyUsageSeason/{startDate}/{endDate}")
	public ResponseObject getEnergyUsageSeason(@PathVariable String startDate, @PathVariable String endDate){
		List<Map> list = monitoringService.getEnergyUsageSeason(startDate, endDate);
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, list);
	}


	@ApiOperation(
			value = "진동데이터에 대한 데이터 지정날짜 12~24개 출력",
			notes = "문자열 형식 데이터 입력"
	)
	@GetMapping("/getMonStVbrt//{select_date}/{flag}")
	public ResponseObject<List<MonInflowVo>> getMonStVbrt(@PathVariable String select_date, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,monitoringService.monitoringVbrt(select_date, flag));
	}
	@ApiOperation(
			value = "진동데이터에 대한 상한값, 하한값 출력",
			notes = "문자열 형식 데이터 입력"
	)
	@GetMapping("/getMonHighLowVbrt//{startDate}/{endDate}/{flag}")
	public ResponseObject<List<MonInflowVo>> getMonHighLowVbrt(@PathVariable String startDate, @PathVariable String endDate, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getMonHighLowVbrt(startDate, endDate, flag));
	}
	@ApiOperation(
			value = "에너지 모니터링 실측값 시간 이전 24시간 데이터 출력",
			notes = "유효전력, 유효전력량, 부하율 전체 출력"
	)
	@GetMapping("/getEnergyDayActual/{selectTime}")
	public ResponseObject getEnergyDayActual(@PathVariable String selectTime){
		List<Map> list = monitoringService.getEnergyDayActual(selectTime);
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, list);
	}
	@ApiOperation(
			value = "에너지 모니터링 예측값 시간 이후 12시간 데이터 출력",
			notes = "유효전력, 유효전력량, 부하율 전체 출력"
	)
	@GetMapping("/getEnergyPrdct/{selectTime}")
	public ResponseObject getEnergyPrdct(@PathVariable String selectTime){
		List<Map> list = monitoringService.getEnergyPrdct(selectTime);
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, list);
	}
	@ApiOperation(
			value = "전류데이터 실측값 현재 시간 이전 24시간 데이터 출력",
			notes = "R상, S상, T상 전류데이터 전체 출력"
	)
	@GetMapping("/getElectricCurrentData/{selectTime}")
	public ResponseObject getElectricCurrentData(@PathVariable String selectTime){
		List<Map> list = monitoringService.getElectricCurrentData(selectTime);
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, list);
	}
	@ApiOperation(
			value = "전류데이터 예측값 현재 시간 이후 12시간 데이터 출력",
			notes = "R상, S상, T상 전류데이터 전체 출력"
	)
	@GetMapping("/getElectricCurrentPrdct/{selectTime}")
	public ResponseObject getElectricCurrentPrdct(@PathVariable String selectTime){
		List<Map> list = monitoringService.getElectricCurrentPrdct(selectTime);
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, list);

	}
	@ApiOperation(
			value = "전류데이터 상한값 및 하한값 시간 단위 출력",
			notes = "R상, S상, T상 전류데이터 패턴 출력"
	)
	@GetMapping("/getElectricPattern/{selectTime}")
	public ResponseObject getElectricPattern(@PathVariable String selectTime){
		List<Map> list = monitoringService.getElectricPattern(selectTime);
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, list);
	}
	@ApiOperation(
			value = "에너지 모니터링 기간내 시간별 데이터 출력",
			notes = "mm/dd hh24:00 형식으로 출력"
	)
	@GetMapping("/getEnergyHourActual/{startDate}/{endDate}")
	public ResponseObject getEnergyHourActual(@PathVariable String startDate, @PathVariable String endDate){
		List<Map> list = monitoringService.getEnergyHourActual(startDate, endDate);
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, list);
	}
	@ApiOperation(
			value = "에너지 모니터링 기간내 일별 데이터 출력",
			notes = "mm/dd 형식으로 출력"
	)
	@GetMapping("/getEnergyDateActual/{startDate}/{endDate}")
	public ResponseObject getEnergyDateActual(@PathVariable String startDate, @PathVariable String endDate){
		List<Map> list = monitoringService.getEnergyDateActual(startDate, endDate);
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, list);
	}
	@ApiOperation(
			value = "에너지 모니터링 기간내 시간별 평균 데이터 출력",
			notes = "hh24:00 형식으로 출력"
	)
	@GetMapping("/getEnergyHourAvg/{startDate}/{endDate}")
	public ResponseObject getEnergyHourAvg(@PathVariable String startDate, @PathVariable String endDate){
		List<Map> list = monitoringService.getEnergyHourAvg(startDate, endDate);
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, list);
	}
}
