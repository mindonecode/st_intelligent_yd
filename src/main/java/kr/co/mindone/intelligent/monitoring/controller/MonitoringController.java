package kr.co.mindone.intelligent.monitoring.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.v3.oas.annotations.Parameter;
import kr.co.mindone.intelligent.common.base.BaseContoller;
import kr.co.mindone.intelligent.common.config.response.ResponseMessage;
import kr.co.mindone.intelligent.common.config.response.ResponseObject;
import kr.co.mindone.intelligent.exception.exception.ExcelParsingException;
import kr.co.mindone.intelligent.monitoring.service.GisService;
import kr.co.mindone.intelligent.monitoring.service.MainMonService;
import kr.co.mindone.intelligent.monitoring.service.MonitoringService;
import kr.co.mindone.intelligent.monitoring.service.WeatherService;
import kr.co.mindone.intelligent.monitoring.vo.*;
import kr.co.mindone.intelligent.optimization.vo.AnlyPsbrStatVo;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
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

	MainMonService mainMonService;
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
	@PostMapping(path="/postGisUsedInfo", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseObject<String> monPostGisUsedInfo(@Parameter(description = "multipart/form-data ")
			@RequestPart("file") MultipartFile xlsxFile) throws IOException {
		String result;
		if(!GisService.gisUploadingFlag){
			Workbook workbook = null;
			if (xlsxFile.getOriginalFilename() != null && xlsxFile.getOriginalFilename().endsWith(".xls")) {
				workbook = new HSSFWorkbook(xlsxFile.getInputStream());
			} else if (xlsxFile.getOriginalFilename() != null && xlsxFile.getOriginalFilename().endsWith("xlsx")) {
				workbook = new XSSFWorkbook(xlsxFile.getInputStream());
			} else {
				GisService.gisUploadingPercent = -100;
				System.out.println("workbook = " + workbook);
			}
			if(workbook != null) {
				gisService.inputGisUsedInfo(workbook);
			}
			result = "OK";
		}
		else{
			result = "NG";
		}

		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,result );
	}

	@ApiOperation(
			value = "GIS 정보 엑셀 문서",
			notes = "GIS 정보 엑셀 업로드"
	)
	@PostMapping(path="/postGisInfo", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseObject<String> monPostGisInfo(@Parameter(description = "multipart/form-data ")
													 @RequestPart("file") MultipartFile xlsxFile) throws IOException, ExcelParsingException {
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

	@GetMapping("/getTmsInfo/{selectDate}")
	public ResponseObject<List<TmsVo>> getTmsInfo(@PathVariable String selectDate) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getTmsInfo(selectDate));
	}
	@GetMapping("/getTmsInfoDay/{startDate}/{endDate}/{flag}/")
	public ResponseObject<List<TmsVo>> getTmsInfo(@PathVariable String startDate,@PathVariable String endDate,@PathVariable String flag) throws ParseException {
		log.debug(startDate);
		log.debug(endDate);
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getTmsInfo(startDate, endDate, flag));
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
	public ResponseObject<List<HashMap<String, Object>>> getMonStVbrtNew(@PathVariable String select_date, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,monitoringService.monitoringVbrtNew(select_date, flag));
	}
	@ApiOperation(
			value = "진동데이터에 분단위에 해당하는 그룹 데이터",
			notes = "문자열 형식 데이터 입력"
	)
	@GetMapping("/getMonGrpVbrt/{selectTime}/{flag}")
	public ResponseObject<List<HashMap<String, Object>>> getMonGrpVbrt(@PathVariable String selectTime, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getMonGrpVbrt(selectTime, flag));
	}

	@ApiOperation(
			value = "직전 15일 일평균 유입량 및 처리비율",
			notes = "직전 15일 일평균 유입량 및 처리비율"
	)
	@GetMapping("/getMonInflVolForAvg")
	public ResponseObject<List<MonInfoVolAvgVo>> getMonInflVolForAvg() {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getMonInflVolForAvg());
	}
	@ApiOperation(
			value = "메인페이지 - 3D보기 - 유입침사 데이터 API",
			notes = "금일 펌프별 전력량, 직전 15일 전력량, 직전 30일 전력량"
	)
	@GetMapping("/getInltSdmnData/{nowDate}")
	public ResponseObject<HashMap<String, Object>> getInltSdmnData(@PathVariable String nowDate){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, mainMonService.getInltSdmnData(nowDate));
	}

	@ApiOperation(
			value = "날짜별 송풍량",
			notes = "문자열 형식 데이터 입력"
	)
	@GetMapping("/getMonWotVolForMain/{startDate}/{endDate}")
	public ResponseObject<List<HashMap<String, Object>>> getMonWotVolForMain(@PathVariable String startDate, @PathVariable String endDate) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,monitoringService.getMonWotVolForMain(startDate, endDate));
	}
	@ApiOperation(
			value = "날짜별 전력량",
			notes = "문자열 형식 데이터 입력"
	)
	@GetMapping("/getMonPwrTagForMain/{startDate}/{endDate}")
	public ResponseObject<List<HashMap<String, Object>>> getMonPwrTagForMain(@PathVariable String startDate, @PathVariable String endDate) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getMonPwrTagForMain(startDate, endDate));

	}

	@ApiOperation(
			value = "날짜별 송풍량",
			notes = "문자열 형식 데이터 입력"
	)
	@GetMapping("/getMonWotVolForMainSecond/{startDate}/{endDate}")
	public ResponseObject<List<HashMap<String, Object>>> getMonWotVolForMainSecond(@PathVariable String startDate, @PathVariable String endDate) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,monitoringService.getMonWotVolForMainSecond(startDate, endDate));
	}
	@ApiOperation(
			value = "날짜별 전력량",
			notes = "문자열 형식 데이터 입력"
	)
	@GetMapping("/getMonPwrTagForMainSecond/{startDate}/{endDate}")
	public ResponseObject<List<HashMap<String, Object>>> getMonPwrTagForMainSecond(@PathVariable String startDate, @PathVariable String endDate) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getMonPwrTagForMainSecond(startDate, endDate));

	}

	@ApiOperation(
			value = "현재 계면고",
			notes = "문자열 형식 데이터 입력"
	)
	@GetMapping("/getMonSltTag")
	public ResponseObject<List<HashMap<String, Object>>> getMonSltTag() throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getMonSltTag());

	}

	@ApiOperation(
			value = "개별 누적 전력량",
			notes = "문자열 형식 데이터 입력"
	)
	@GetMapping("/getMonIndPwrTag/{startDate}")
	public ResponseObject<List<HashMap<String, Object>>> getMonIndPwrTag(@PathVariable String startDate) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,monitoringService.getMonIndPwrTag(startDate));
	}
	@ApiOperation(
			value = "6개 설비 날짜별 전력량",
			notes = "문자열 형식 데이터 입력"
	)
	@GetMapping("/getMonSixPwrTag/{startDate}/{endDate}")
	public ResponseObject<List<HashMap<String, Object>>> getMonSixPwrTag(@PathVariable String startDate, @PathVariable String endDate) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getMonSixPwrTag(startDate, endDate));

	}
	@ApiOperation(
			value = "일별 PAC 투입량 ",
			notes = "문자열 형식 데이터 입력"
	)
	@GetMapping("/getMonPacInptForAvg/{startDate}/{endDate}/{flag}")
	public ResponseObject<List<HashMap<String, Object>>> getMonPacInptForAvg(@PathVariable String startDate, @PathVariable String endDate, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getMonPacInptForAvg(startDate, endDate, flag));

	}
	@ApiOperation(
			value = "일별 PO4P 투입량 ",
			notes = "문자열 형식 데이터 입력"
	)
	@GetMapping("/getMonPo4pInptForAvg/{startDate}/{endDate}/{flag}")
	public ResponseObject<List<HashMap<String, Object>>> getMonPo4pInptForAvg(@PathVariable String startDate, @PathVariable String endDate, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getMonPo4pInptForAvg(startDate, endDate, flag));
	}
	@ApiOperation(
				value = "메인페이지 - 3D보기 - 분배조 데이터 API",
				notes = "분배조 현재 차단율, 직전 15일 1차 침전지 유입량, 직전 15일 유량조정조 유입량"
	)
	@GetMapping("/getDstrTankData/{nowDate}")
	public ResponseObject<HashMap<String, Object>> getDstrTankData(@PathVariable String nowDate){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, mainMonService.getDstrTankData(nowDate));
	}

	@ApiOperation(
				value = "메인페이지 - 3D보기 - 유량조정조 데이터 API",
				notes = "유량조정조 현재 차단율, 직전 15일 1차 침전지 유입량, 직전 15일 유량조정조 유입량"
	)
	@GetMapping("/getFlowCntrTankData/{nowDate}")
	public ResponseObject<HashMap<String, Object>> getFlowCntrTankData(@PathVariable String nowDate){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, mainMonService.getFlowCntrTankData(nowDate));
	}

	@ApiOperation(
					value = "메인페이지 - 3D보기 - 1차 침전지 데이터 API",
					notes = "1차침전지 유입량 , bypass 방류유량, bypass 유입유량"
	)
	@GetMapping("/getPrmrClrfData/{nowDate}")
	public ResponseObject<HashMap<String, Object>> getPrmrClrfData(@PathVariable String nowDate){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, mainMonService.getPrmrClrfData(nowDate));
	}
	@ApiOperation(
			value = "메인페이지 - 3D보기 - 분배조 데이터 펌프 관련 실시간 데이터",
			notes = "펌프 수심 및 차단율"
	)
	@GetMapping("/getPumpWtrDepth/{nowDate}")
	public ResponseObject<HashMap<String, Object>> getPumpWtrDepth(@PathVariable String nowDate){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, mainMonService.getPumpWtrDepth(nowDate));
	}

	@GetMapping("/getMainChartData/{nowDate}")
	public ResponseObject<HashMap<String, Object>> getMainChartData(@PathVariable String nowDate){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, mainMonService.getMainChartData(nowDate));
	}
	@GetMapping("/getMonTmsForFreq/{startDate}/{endDate}/{flag}")
	public ResponseObject<List<HashMap<String, Object>>> getMonTmsForFreq(@PathVariable String startDate, @PathVariable String endDate, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getMonTmsForFreq(startDate, endDate, flag));
	}
}
