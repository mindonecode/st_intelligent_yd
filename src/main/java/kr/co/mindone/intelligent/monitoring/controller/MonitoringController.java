package kr.co.mindone.intelligent.monitoring.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.v3.oas.annotations.Parameter;
import kr.co.mindone.intelligent.common.base.BaseContoller;
import kr.co.mindone.intelligent.common.config.response.ResponseMessage;
import kr.co.mindone.intelligent.common.config.response.ResponseObject;
import kr.co.mindone.intelligent.monitoring.service.GisService;
import kr.co.mindone.intelligent.monitoring.service.MonitoringService;
import kr.co.mindone.intelligent.monitoring.service.WeatherService;
import kr.co.mindone.intelligent.monitoring.vo.*;
import kr.co.mindone.intelligent.optimization.vo.AnlyPsbrStatVo;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.text.ParseException;
import java.util.HashMap;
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
			value = "nh4 지정날짜 이후 값 가져오기",
			notes = "nh4 정보만 전달."
	)
	@GetMapping("/getNh4Percent/")
	public ResponseObject<AnlyPsbrStatVo> getNh4Percent() {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,monitoringService.getNh4Percent());
	}
	@ApiOperation(
			value = "nh4 지정날짜 이후 값 가져오기",
			notes = "nh4 정보만 전달."
	)
	@GetMapping("/psbrStat/{select_date}/{flag}")
	public ResponseObject<List<AnlyPsbrStatVo>> psbrStat(@PathVariable String select_date, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,monitoringService.psbrStat(select_date, flag));
	}
	@ApiOperation(
			value = "nh4 no3 최대 최소값 가져오는 API",
			notes = "nh4 no3 최대 최소값 가져오는 API"
	)
	@GetMapping("/nh4no3Info/")
	public ResponseObject<HashMap<String, Double>> nh4no3Info(){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,monitoringService.nh4no3Info());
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
			value = "메인화면 전력량 합계 및 진동센서 합계",
			notes = "메인화면에 나올 전력량 합계 및 진동센서 합계 정보"
	)
	@GetMapping("/getMainWhKx/{select_date}/{flag}")
	public ResponseObject<List<MonMainVo>> mainWhKx(@PathVariable String select_date, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,monitoringService.mainWhKx(select_date, flag));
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
			value = "유입유량 시간별 비율",
			notes = "유입유량 시간별 비율"
	)
	@GetMapping("/getTimeRating/")
	public ResponseObject<HashMap<String, Double>> getInflTimeRating() {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,monitoringService.getTimeRating());
	}
	@ApiOperation(
			value = "그래프2 관련 데이터만 가져오는 API",
			notes = "그래프2 관련 데이터만 가져오는 API"
	)
	@GetMapping("/getGraph2Data/")
	public ResponseObject<HashMap<String, Double>> getGraph2Data() {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,monitoringService.getGraph2Data());
	}
	@ApiOperation(
			value = "최근 날씨 정보",
			notes = "가장 최근에 들어온 날씨 정보를 출력"
	)
	@GetMapping("/getWeatherLast/")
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
			value = "GIS 업로드 상태",
			notes = "GIS 업로드 상태 출력"
	)
	@GetMapping("/getGisUploadState")
	public ResponseObject<HashMap<String, Object>> monGisUploadState() {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, gisService.gisUploadState());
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
			value = "GIS 사용량 정보 엑셀 문서",
			notes = "GIS 사용량 정보 엑셀 업로드"
	)
	@PostMapping("/postGisUsedInfo")
	public ResponseObject<String> monPostGisUsedInfo(@RequestParam("file") MultipartFile xlsxFile) throws IOException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, gisService.inputGisUsedInfo(xlsxFile));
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
			value = "GIS 정보 엑셀 문서",
			notes = "GIS 정보 엑셀 업로드"
	)
	@PostMapping("/ajaxGisChartInfo")
	public ResponseObject<List<Map<String, Object>>> monPostGisChartInfo(@RequestBody GisChartRequestVo gisChartRequestVo) throws IOException {

		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, gisService.inputGisChartInfo(gisChartRequestVo));
	}

	@ApiOperation(
			value = "GIS 주소 정보 조회",
			notes = "GIS 주소 정보 조회"
	)
	@PostMapping("/ajaxGisAddrList")
	public ResponseObject<List<Map<String, Object>>> monPostGisAddrList(@RequestBody GisAddrListVo gisAddrListVo) throws IOException {

		System.out.println("gisAddrListVo.inputAddr = " + gisAddrListVo.inputAddr);
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, gisService.GisAddrList(gisAddrListVo));
	}

	@ApiOperation(
			value = "에너지 사용량 기간 내 시간별 데이터 데이터 출력",
			notes = "유효전력, 유효전력량, 부하율 분기 전체 출력"
	)
	@GetMapping("/getEnergeUsageHour/{startDate}/{endDate}")
	public ResponseObject<List<HashMap<String, Object>>> getEnergyUsageHour(@PathVariable String startDate, @PathVariable String endDate){
		List<HashMap<String, Object>> list = monitoringService.getEnergyUsageHour(startDate, endDate);
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, list);
	}

	@ApiOperation(
			value = "에너지 사용량 기간 내 요일별 데이터 출력",
			notes = "유효전력, 유효전력량, 부하율 분기 전체 출력"
	)
	@GetMapping("/getEnergyUsageWeek/{startDate}/{endDate}")
	public ResponseObject<List<HashMap<String, Object>>> getEnergyUsageWeek(@PathVariable String startDate, @PathVariable String endDate){
		List<HashMap<String, Object>> list = monitoringService.getEnergyUsageWeek(startDate, endDate);
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, list);
	}

	@ApiOperation(
			value = "에너지 사용량 기간 내 계절별 데이터 출력",
			notes = "유효전력, 유효전력량, 부하율 분기 전체 출력"
	)
	@GetMapping("/getEnergyUsageSeason/{startDate}/{endDate}")
	public ResponseObject<List<HashMap<String, Object>>> getEnergyUsageSeason(@PathVariable String startDate, @PathVariable String endDate){
		List<HashMap<String, Object>> list = monitoringService.getEnergyUsageSeason(startDate, endDate);
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, list);
	}


	@ApiOperation(
			value = "진동데이터에 대한 데이터 지정날짜 12~24개 출력",
			notes = "문자열 형식 데이터 입력"
	)
	@GetMapping("/getMonStVbrt/{select_date}/{flag}")
	public ResponseObject<List<MonVbrtVo>> getMonStVbrt(@PathVariable String select_date, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,monitoringService.monitoringVbrt(select_date, flag));
	}
	@ApiOperation(
			value = "진동데이터에 대한 상한값, 하한값 출력",
			notes = "문자열 형식 데이터 입력"
	)
	@GetMapping("/getMonHighLowVbrt//{selectTime}/{flag}")
	public ResponseObject<List<HashMap<String, Object>>> getMonHighLowVbrt(@PathVariable String selectTime, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getMonHighLowVbrt(selectTime, flag));
	}
	@ApiOperation(
			value = "에너지 모니터링 실측값 시간 이전 24시간 데이터 출력",
			notes = "유효전력, 유효전력량, 부하율 전체 출력"
	)
	@GetMapping("/getEnergyDayActual/{selectTime}")
	public ResponseObject<List<HashMap<String, Object>>> getEnergyDayActual(@PathVariable String selectTime){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getEnergyDayActual(selectTime));
	}
	@ApiOperation(
			value = "에너지 모니터링 예측값 시간 이후 12시간 데이터 출력",
			notes = "유효전력, 유효전력량, 부하율 전체 출력"
	)
	@GetMapping("/getEnergyPrdct/{selectTime}")
	public ResponseObject<List<HashMap<String, Object>>> getEnergyPrdct(@PathVariable String selectTime){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getEnergyPrdct(selectTime));
	}
	@ApiOperation(
			value = "전류데이터 실측값 현재 시간 이전 24시간 데이터 출력",
			notes = "R상, S상, T상 전류데이터 전체 출력"
	)
	@GetMapping("/getElectricCurrentData/{selectTime}")
	public ResponseObject<List<HashMap<String, Object>>> getElectricCurrentData(@PathVariable String selectTime){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getElectricCurrentData(selectTime));
	}
	@ApiOperation(
			value = "전류데이터 예측값 현재 시간 이후 12시간 데이터 출력",
			notes = "R상, S상, T상 전류데이터 전체 출력"
	)
	@GetMapping("/getElectricCurrentPrdct/{selectTime}")
	public ResponseObject<List<HashMap<String, Object>>> getElectricCurrentPrdct(@PathVariable String selectTime){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getElectricCurrentPrdct(selectTime));

	}
	@ApiOperation(
			value = "전류데이터 상한값 및 하한값 시간 단위 출력",
			notes = "R상, S상, T상 전류데이터 패턴 출력"
	)
	@GetMapping("/getElectricPattern/{selectTime}")
	public ResponseObject<List<HashMap<String, Object>>> getElectricPattern(@PathVariable String selectTime){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getElectricPattern(selectTime));
	}
	@ApiOperation(
			value = "에너지 모니터링 기간내 시간별 데이터 출력",
			notes = "mm/dd hh24:00 형식으로 출력"
	)
	@GetMapping("/getEnergyHourActual/{startDate}/{endDate}")
	public ResponseObject<List<HashMap<String, Object>>> getEnergyHourActual(@PathVariable String startDate, @PathVariable String endDate){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getEnergyHourActual(startDate, endDate));
	}
	@ApiOperation(
			value = "에너지 모니터링 기간내 일별 데이터 출력",
			notes = "mm/dd 형식으로 출력"
	)
	@GetMapping("/getEnergyDateActual/{startDate}/{endDate}")
	public ResponseObject<List<HashMap<String, Object>>> getEnergyDateActual(@PathVariable String startDate, @PathVariable String endDate){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getEnergyDateActual(startDate, endDate));
	}
	@ApiOperation(
			value = "에너지 모니터링 기간내 시간별 평균 데이터 출력",
			notes = "hh24:00 형식으로 출력"
	)
	@GetMapping("/getEnergyHourAvg/{startDate}/{endDate}")
	public ResponseObject<List<HashMap<String, Object>>> getEnergyHourAvg(@PathVariable String startDate, @PathVariable String endDate){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getEnergyHourAvg(startDate, endDate));
	}
	@ApiOperation(
			value = "에너지 사용량 기간내 일별 평균 데이터 출력",
			notes = "mm/dd hh24:00 형식 출력"
	)
	@GetMapping("/getEnergyUsageDay/{startDate}/{endDate}")
	public ResponseObject<List<HashMap<String, Object>>> getEnergyUsageDay(@PathVariable String startDate, @PathVariable String endDate){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getEnergyUsageDay(startDate, endDate));
	}
	@ApiOperation(
			value = "에너지 사용량 기간내 월별 평균 데이터 출력",
			notes = "m 형식 출력"
	)
	@GetMapping("/getEnergyUsageMonth/{startDate}/{endDate}")
	public ResponseObject<List<HashMap<String, Object>>> getEnergyUsageMonth(@PathVariable String startDate, @PathVariable String endDate){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getEnergyUsageMonth(startDate, endDate));
	}
	@ApiOperation(
			value = "에너지 사용량 기간내 연별 평균 데이터 출력",
			notes = "yyyy 형식 출력"
	)
	@GetMapping("/getEnergyUsageYear/{startDate}/{endDate}")
	public ResponseObject<List<HashMap<String, Object>>> getEnergyUsageYear(@PathVariable String startDate, @PathVariable String endDate){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getEnergyUsageYear(startDate, endDate));
	}
	@ApiOperation(
				value = "에너지 사용량 기간내 분 데이터 출력",
				notes = "mm/dd hh24:mm 형식 출력"
	)
	@GetMapping("/getEnergyUsageMinute/{startDate}/{endDate}")
	public ResponseObject<List<HashMap<String, Object>>> getEnergyUsageMinute(@PathVariable String startDate, @PathVariable String endDate){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getEnergyUsageMinute(startDate, endDate));
	}
	@ApiOperation(
				value = "에너지 사용량 - 전력령 원단위 - 기간내 분 데이터 출력",
				notes = "mm/dd hh24:mm 형식 출력"
	)
	@GetMapping("/getEnergyUnitLvlMinute/{startDate}/{endDate}")
	public ResponseObject<List<HashMap<String, Object>>> getEnergyUnitLvlMinute(@PathVariable String startDate, @PathVariable String endDate){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getEnergyUnitLvlMinute(startDate, endDate));
	}

	@ApiOperation(
			value = "에너지 모니터링 기간내 분 데이터 출력",
			notes = "mm/dd hh24:mi 형식 flag='cur' 데이터 출력"
	)
	@GetMapping("/getEnergyMinuteActual/{startDate}/{endDate}")
	public ResponseObject<List<HashMap<String, Object>>> getEnergyMinuteActual(@PathVariable String startDate, @PathVariable String endDate){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getEnergyMinuteActual(startDate, endDate));
	}

	@ApiOperation(
			value = "전류데이터 실측값 현재 시간 이전 24시간 데이터 분단위 출력",
			notes = "R상, S상, T상 전류데이터 전체 출력"
	)
	@GetMapping("/getElectricMinuteCurrentData/{selectTime}")
	public ResponseObject<List<HashMap<String, Object>>> getElectricMinuteCurrentData(@PathVariable String selectTime){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getElectricMinuteCurrentData(selectTime));
	}

	@ApiOperation(
			value = "전류데이터 상한값 및 하한값 분 단위 출력",
			notes = "R상, S상, T상 전류데이터 패턴 출력"
	)
	@GetMapping("/getElectricMinutePattern/{selectTime}")
	public ResponseObject<List<HashMap<String, Object>>> getElectricMinutePattern(@PathVariable String selectTime){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getElectricMinutePattern(selectTime));
	}

	@GetMapping("/getTmsInfo/{selectDate}")
	public ResponseObject<List<TmsVo>> getTmsInfo(@PathVariable String selectDate) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getTmsInfo(selectDate));
	}
	@GetMapping("/getMonthInflow/{selectDate}/{flag}")
	public ResponseObject<List<MonInflowVo>> getMonthInflow(@PathVariable String selectDate, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getMonthInflow(selectDate, flag));
	}
	@GetMapping("/getHoursAvg/{startDate}/{endDate}/{flag}")
	public ResponseObject<List<RainFallVo>> getHoursAvg(@PathVariable String startDate, @PathVariable String endDate, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getHoursAvg(startDate, endDate, flag));
	}
	@GetMapping("/getHoursAvg/{startDate}/{endDate}/{flag}/{isRain}")
	public ResponseObject<List<RainFallVo>> getHoursAvg(@PathVariable String startDate, @PathVariable String endDate, @PathVariable String flag, @PathVariable boolean isRain) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getHoursAvgWithRain(startDate, endDate, flag, isRain));
	}
	@GetMapping("/getAvg/{startDate}/{endDate}/{flag}/{dateType}")
	public ResponseObject<List<RainFallVo>> getAvg(@PathVariable String startDate, @PathVariable String endDate, @PathVariable String flag, @PathVariable String dateType) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getAvg(startDate, endDate, flag, dateType));
	}

	@PostMapping(path="/setTmsInfo/", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseObject<Integer> setMchnHmiExcelData(
			@Parameter(description = "multipart/form-data ")
			@RequestPart("file")
			MultipartFile xlsxFile) throws IOException, InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.setExcelTms(xlsxFile));
	}
	@PostMapping(path="/setMonInflow/", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseObject<Integer> setMonInflow(
			@Parameter(description = "multipart/form-data ")
			@RequestPart("file")
			MultipartFile xlsxFile) throws IOException, InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.setExcelInflow(xlsxFile));
	}
	@PostMapping(path="/setExcelRainFall/", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseObject<Integer> setExcelRainFall(
			@Parameter(description = "multipart/form-data ")
			@RequestPart("file")
			MultipartFile xlsxFile) throws IOException, InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.setExcelRainFall(xlsxFile));
	}

	@ApiOperation(
			value = "진동데이터에 대한 6개 태그의 데이터 지정날짜 12~36개 출력",
			notes = "문자열 형식 데이터 입력"
	)
	@GetMapping("/getMonStVbrtNew/{select_date}/{flag}")
	public ResponseObject<List<MonVbrtVo>> getMonStVbrtNew(@PathVariable String select_date, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,monitoringService.monitoringVbrtNew(select_date, flag));
	}
	@ApiOperation(
			value = "진동데이터에 대한 6개 태그의 데이터 상한값, 하한값 출력",
			notes = "문자열 형식 데이터 입력"
	)
	@GetMapping("/getMonHighLowVbrtNew/{selectTime}/{flag}")
	public ResponseObject<List<HashMap<String, Object>>> getMonHighLowVbrtNew(@PathVariable String selectTime, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getMonHighLowVbrtNew(selectTime, flag));
	}
	@GetMapping("/getEnergyPrcnDataW/{startDate}/{endDate}")
	public ResponseObject<HashMap<String, Object>> getEnergyPrcnDataW(@PathVariable String startDate, @PathVariable String endDate){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getEnergyPrcnDataW(startDate, endDate));
	}

	@GetMapping("/getEnergyPrcnDataWh/{startDate}/{endDate}")
	public ResponseObject<HashMap<String, Object>> getEnergyPrcnDataWh(@PathVariable String startDate, @PathVariable String endDate){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getEnergyPrcnDataWh(startDate, endDate));
	}

	@ApiOperation(
			value = "전력 및 전력량 최대, 최소, 평균값",
			notes = "최소값은 현재 0으로 출력 됨"
	)
	@GetMapping("/getEnergymxmnAvrg/{startDate}/{endDate}")
	public ResponseObject<HashMap<String, Object>> getEnergymxmnAvrg(@PathVariable String startDate, @PathVariable String endDate){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getEnergymxmnAvrg(startDate, endDate));
	}

	@ApiOperation(
				value = "에너지 사용량 기간내 분 데이터 출력(원단위 제외)",
				notes = "mm/dd hh24:mm 형식 출력"
	)
	@GetMapping("/getEnergyUsageMinute2/{startDate}/{endDate}")
	public ResponseObject<List<HashMap<String, Object>>> getEnergyUsageMinute2(@PathVariable String startDate, @PathVariable String endDate){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getEnergyUsageMinute2(startDate, endDate));
	}

	@GetMapping("/getEnergyPrcnDataW2/{startDate}/{endDate}")
	public ResponseObject<HashMap<String, Object>> getEnergyPrcnDataW2(@PathVariable String startDate, @PathVariable String endDate){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getEnergyPrcnDataW2(startDate, endDate));
	}

	@GetMapping("/getEnergyPrcnDataWh2/{startDate}/{endDate}")
	public ResponseObject<HashMap<String, Object>> getEnergyPrcnDataWh2(@PathVariable String startDate, @PathVariable String endDate){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getEnergyPrcnDataWh2(startDate, endDate));
	}
}
