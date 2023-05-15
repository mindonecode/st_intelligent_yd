package kr.co.mindone.intelligent.monitoring.controller;

import com.google.gson.Gson;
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
import kr.co.mindone.intelligent.user.vo.UserInfo;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.sql.SQLException;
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
			value = "유입하수 모니터링 테이블만의 지정날짜 36시간 데이터 출력",
			notes = "최근 날짜로부터 36시간의 데이터를 출력"
	)
	@GetMapping("/getMonInflow/{select_date}/{flag}")
	public ResponseObject<List<MonInflowVo>> monMainInflow(@PathVariable String select_date, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,monitoringService.monitoringInflow(select_date, flag));
	}
	@ApiOperation(
			value = "분배조 상태를 가져오는 함수",
			notes = "분배조 상태를 가져오는 함수"
	)
	@GetMapping("/divideStatus/{start_date}/{end_date}/{flag}")
	public ResponseObject<List<Map<String, Object>>> divideStatus(@PathVariable String start_date, @PathVariable String end_date, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,monitoringService.divideStatus(start_date, end_date, flag));
	}
	@ApiOperation(
			value = "데니포 값을 가져오는 함수",
			notes = "데니포 값를 가져오는 함수"
	)
	@GetMapping("/deniphoValues/{start_date}/{end_date}/{flag}")
	public ResponseObject<List<Map<String, Object>>> deniphoValues(@PathVariable String start_date, @PathVariable String end_date, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,monitoringService.deniphoValues(start_date, end_date, flag));
	}
	@ApiOperation(
			value = "데니포 상태를 가져오는 함수",
			notes = "데니포 상태를 가져오는 함수"
	)
	@GetMapping("/deniphoStatus/{select_date}/{flag}")
	public ResponseObject<List<Map<String, Object>>> deniphoStatus(@PathVariable String select_date, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,monitoringService.deniphoStatus(select_date, flag));
	}
	@ApiOperation(
			value = "유입하수 상태를 가져오는 함수",
			notes = "유입하수 상태를 가져오는 함수"
	)
	@GetMapping("/inflowInfo/{startDate}/{endDate}/{flag}")
	public ResponseObject<List<Map<String, Object>>> getInflowInfo(@PathVariable String startDate, @PathVariable String endDate, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,monitoringService.getInflowInfo(startDate, endDate, flag));
	}
	@ApiOperation(
			value = "유입침사지 상태를 가져오는 함수",
			notes = "유입침사지 상태를 가져오는 함수"
	)
	@GetMapping("/inflowPage/{startDate}/{endDate}/{flag}")
	public ResponseObject<List<Map<String, Object>>> getInflowPage(@PathVariable String startDate, @PathVariable String endDate, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,monitoringService.getInflowPage(startDate, endDate, flag));
	}
	@GetMapping("/rainFall/{startDate}/{endDate}/")
	public ResponseObject<List<Map<String, Object>>> getRainFall(@PathVariable String startDate, @PathVariable String endDate) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,monitoringService.getRainFall(startDate, endDate));
	}
	@ApiOperation(
			value = "PSBR 상태를 가져오는 함수",
			notes = "PSBR 상태를 가져오는 함수"
	)
	@GetMapping("/psbrStatus/{select_date}/{flag}")
	public ResponseObject<List<Map<String, Object>>> psbrStatus(@PathVariable String select_date, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,monitoringService.psbrStatus(select_date, flag));
	}
	@ApiOperation(
			value = "반응조 감시에 대한 데이터 지정날짜 36시간 출력",
			notes = "반응조 관련된 데이터 출력"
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
			value = "nh4 no3 최대 최소값 가져오는 API",
			notes = "nh4 no3 최대 최소값"
	)
	@GetMapping("/nh4no3Info/")
	public ResponseObject<Map<String, Double>> nh4no3Info(){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,monitoringService.nh4no3Info());
	}
	@ApiOperation(
			value = "monitoring inflow 지정날짜 36개 데이터 출력",
			notes = "태그 정보만 입력하여 가져옴"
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
	value = "2차 침전지 감시에 대한 데이터 지정날짜 36시간 출력",
	notes = "2차 침전지에서 가져올 날짜 및 cur 플래그 값 입력."
			)
	@GetMapping("/getMonSettlingTank/{select_date}/{flag}")
	public ResponseObject<List<MonSettlingTankVo>> monSettlingTank(@PathVariable String select_date, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,monitoringService.monitoringSettlingTank(select_date, flag));
	}
	@ApiOperation(
	value = "2차 침전지 감시에 대한 데이터 지정날짜 36시간 출력",
	notes = "2차 침전지에서 가져올 날짜 및 cur 플래그 값 입력."
			)
	@GetMapping("/settlingTank/{startDate}/{endDate}/{flag}")
	public ResponseObject<List<Map<String, Object>>> settlingTank(@PathVariable String startDate, @PathVariable String endDate, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,monitoringService.settlingTank(startDate, endDate, flag));
	}
	@ApiOperation(
			value = "psbr 감시에 대한 데이터 지정날짜 36시간 출력",
			notes = "psbr 가져올 날짜 및 cur 플래그 값 입력."
	)
	@GetMapping("/psbrInfos/{startDate}/{endDate}/{flag}")
	public ResponseObject<List<Map<String, Object>>> psbrInfos(@PathVariable String startDate, @PathVariable String endDate, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,monitoringService.psbrInfos(startDate, endDate, flag));
	}
	@ApiOperation(
			value = "pac 감시에 대한 데이터 지정날짜 36시간 출력",
			notes = "pac 가져올 날짜 및 cur 플래그 값 입력."
	)
	@GetMapping("/pacInpt/{startDate}/{endDate}/{flag}")
	public ResponseObject<List<Map<String, Object>>> pacInpt(@PathVariable String startDate, @PathVariable String endDate, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,monitoringService.pacInpt(startDate, endDate, flag));
	}



	@ApiOperation(
			value = "총인처리시설 감시에 대한 데이터 지정날짜 36시간 출력",
			notes = "총인처리시설에서 가져올 날짜 및 cur 플래그 값 입력."
	)
	@GetMapping("/getMonPacInpt/{select_date}/{flag}")
	public ResponseObject<List<MonPacInptVo>> monPacInpt(@PathVariable String select_date, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,monitoringService.monitoringPacInpt(select_date, flag));
	}
	@ApiOperation(
			value = "유입유량 시간별 비율",
			notes = "유입유량 시간별 비율 데이터"
	)
	@GetMapping("/getTimeRating/")
	public ResponseObject<Map<String, Double>> getInflTimeRating() {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,monitoringService.getTimeRating());
	}
	@ApiOperation(
			value = "그래프2 관련 데이터만 가져오는 API",
			notes = "그래프2 관련 데이터"
	)
	@GetMapping("/getGraph2Data/")
	public ResponseObject<Map<String, Double>> getGraph2Data() {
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
	public ResponseObject<Map<String, Object>> monGisUploadState() {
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
	public ResponseObject<String> monPostGisUsedInfo(@Parameter(description = multiFile)
			@RequestPart(file) MultipartFile xlsxFile) throws IOException {
		String result;
		if(!GisService.gisUploadingFlag){
			Workbook workbook = null;
			if (xlsxFile.getOriginalFilename() != null && xlsxFile.getOriginalFilename().endsWith(".xls")) {
				workbook = new HSSFWorkbook(xlsxFile.getInputStream());
			} else if (xlsxFile.getOriginalFilename() != null && xlsxFile.getOriginalFilename().endsWith("xlsx")) {
				workbook = new XSSFWorkbook(xlsxFile.getInputStream());
			} else {
				GisService.gisUploadingPercent = -100;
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
	public ResponseObject<String> monPostGisInfo(@Parameter(description = multiFile)
													 @RequestPart(file) MultipartFile xlsxFile) throws IOException, ExcelParsingException {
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
			notes = "GIS 주소 정보 데이터"
	)
	@PostMapping("/ajaxGisAddrList")
	public ResponseObject<List<Map<String, Object>>> monPostGisAddrList(@RequestBody GisAddrListVo gisAddrListVo) throws IOException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, gisService.GisAddrList(gisAddrListVo));
	}
	@ApiOperation(
			value = "TMS 정보 조회",
			notes = "TMS 정보 데이터 해당 시간으로 부터 하위 24시간 기준으로 가져옴"
	)
	@GetMapping("/getTmsInfo/{selectDate}")
	public ResponseObject<List<Map<String, Object>>> getTmsInfo(@PathVariable String selectDate) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getTmsInfo(selectDate));
	}
	@ApiOperation(
			value = "TMS 정보 조회",
			notes = "TMS 정보 데이터 필요한 시간대만 날짜별 분데이터로 호출하여 flag에 맞는 값만 표출"
	)
	@GetMapping("/getTmsInfoDay/{startDate}/{endDate}/{flag}/")
	public ResponseObject<List<Map<String, Object>>> getTmsInfo(@PathVariable String startDate, @PathVariable String endDate, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getTmsInfo(startDate, endDate, flag));
	}
	@ApiOperation(
			value = "1개월치 유입유량 데이터",
			notes = "1개월치 데이터 분산 데이터 표현 구조"
	)
	@GetMapping("/getMonthInflow/{selectDate}/{flag}")
	public ResponseObject<List<MonInflowVo>> getMonthInflow(@PathVariable String selectDate, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getMonthInflow(selectDate, flag));
	}
	@ApiOperation(
			value = "강우량 시간당 평균 데이터",
			notes = "강우량 시간당 데이터"
	)
	@GetMapping("/getHoursAvg/{startDate}/{endDate}/{flag}")
	public ResponseObject<List<RainFallVo>> getHoursAvg(@PathVariable String startDate, @PathVariable String endDate, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getHoursAvg(startDate, endDate, flag));
	}
	@ApiOperation(
			value = "강우시 시간당 평균 데이터",
			notes = "강우시 시간당 데이터"
	)
	@GetMapping("/getHoursAvg/{startDate}/{endDate}/{flag}/{isRain}")
	public ResponseObject<List<RainFallVo>> getHoursAvg(@PathVariable String startDate, @PathVariable String endDate, @PathVariable String flag, @PathVariable boolean isRain) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getHoursAvgWithRain(startDate, endDate, flag, isRain));
	}
	@ApiOperation(
			value = "강우 데이터 ",
			notes = "강우시 시간단위 또는 월, 일 등등의 평균 데이터"
	)
	@GetMapping("/getAvg/{startDate}/{endDate}/{flag}/{dateType}")
	public ResponseObject<List<RainFallVo>> getAvg(@PathVariable String startDate, @PathVariable String endDate, @PathVariable String flag, @PathVariable String dateType) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getAvg(startDate, endDate, flag, dateType));
	}

	@ApiOperation(
			value = "TMS 정보 입력",
			notes = "엑셀로 만들어진 데이터 입력"
	)
	@PostMapping(path="/setTmsInfo/", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseObject<Integer> setMchnHmiExcelData(
			@Parameter(description = multiFile)
			@RequestPart(file)
			MultipartFile xlsxFile) throws IOException, InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.setExcelTms(xlsxFile));
	}
	@ApiOperation(
			value = "유입량 정보 입력",
			notes = "엑셀로 만들어진 유입량 데이터 입력"
	)
	@PostMapping(path="/setMonInflow/", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseObject<Integer> setMonInflow(
			@Parameter(description = multiFile)
			@RequestPart(file)
			MultipartFile xlsxFile) throws IOException, InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.setExcelInflow(xlsxFile));
	}
	@ApiOperation(
			value = "강우량 정보 입력",
			notes = "엑셀로 만들어진 강우량 데이터 입력"
	)
	@PostMapping(path="/setExcelRainFall/", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseObject<Integer> setExcelRainFall(
			@Parameter(description = multiFile)
			@RequestPart(file)
			MultipartFile xlsxFile) throws IOException, InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.setExcelRainFall(xlsxFile));
	}

	@ApiOperation(
			value = "진동데이터에 대한 6개 태그의 데이터 지정날짜 12~36시간 출력",
			notes = "날짜에 해당하는 진동데이터 36시간 데이터 출력"
	)
	@GetMapping("/getMonStVbrtNew/{select_date}/{flag}")
	public ResponseObject<List<Map<String, Object>>> getMonStVbrtNew(@PathVariable String select_date, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,monitoringService.monitoringVbrtNew(select_date, flag));
	}
	@ApiOperation(
			value = "진동데이터에 분단위에 해당하는 그룹 데이터",
			notes = "날짜에 해당하는 진동데이터 데이터 출력"
	)
	@GetMapping("/getMonGrpVbrt/{selectTime}/{flag}")
	public ResponseObject<List<Map<String, Object>>> getMonGrpVbrt(@PathVariable String selectTime, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getMonGrpVbrt(selectTime, flag));
	}

	@ApiOperation(
			value = "메인페이지 - 3D보기 - 유입침사 데이터 API",
			notes = "금일 펌프별 전력량, 직전 15일 전력량, 직전 30일 전력량"
	)
	@GetMapping("/getInltSdmnData/{nowDate}")
	public ResponseObject<Map<String, Object>> getInltSdmnData(@PathVariable String nowDate){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, mainMonService.getInltSdmnData(nowDate));
	}

	@ApiOperation(
			value = "날짜별 송풍량 fi401",
			notes = "문자열 형식 날짜 데이터 입력하여 송풍량 출력"
	)
	@GetMapping("/getMonWotVolForMain/{startDate}/{endDate}")
	public ResponseObject<List<Map<String, Object>>> getMonWotVolForMain(@PathVariable String startDate, @PathVariable String endDate) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,monitoringService.getMonWotVolForMain(startDate, endDate));
	}
	@ApiOperation(
			value = "날짜별 전력량 m405a",
			notes = "문자열 형식 날짜 데이터 입력하여 전력량 출력"
	)
	@GetMapping("/getMonPwrTagForMain/{startDate}/{endDate}")
	public ResponseObject<List<Map<String, Object>>> getMonPwrTagForMain(@PathVariable String startDate, @PathVariable String endDate) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getMonPwrTagForMain(startDate, endDate));

	}

	@ApiOperation(
			value = "날짜별 송풍량 fi1001",
			notes = "문자열 형식 날짜 데이터 입력하여 송풍량 출력"
	)
	@GetMapping("/getMonWotVolForMainSecond/{startDate}/{endDate}")
	public ResponseObject<List<Map<String, Object>>> getMonWotVolForMainSecond(@PathVariable String startDate, @PathVariable String endDate) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,monitoringService.getMonWotVolForMainSecond(startDate, endDate));
	}
	@ApiOperation(
			value = "날짜별 전력량 m1002a",
			notes = "문자열 형식 데이터 입력"
	)
	@GetMapping("/getMonPwrTagForMainSecond/{startDate}/{endDate}")
	public ResponseObject<List<Map<String, Object>>> getMonPwrTagForMainSecond(@PathVariable String startDate, @PathVariable String endDate) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getMonPwrTagForMainSecond(startDate, endDate));

	}

	@ApiOperation(
			value = "현재 계면고",
			notes = "계면고 데이터"
	)
	@GetMapping("/getMonSltTag")
	public ResponseObject<List<Map<String, Object>>> getMonSltTag() throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getMonSltTag());

	}

	@ApiOperation(
			value = "개별 누적 전력량",
			notes = "문자열 형식 전력량 데이터 입력"
	)
	@GetMapping("/getMonIndPwrTag/{startDate}")
	public ResponseObject<List<Map<String, Object>>> getMonIndPwrTag(@PathVariable String startDate) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS,monitoringService.getMonIndPwrTag(startDate));
	}
	@ApiOperation(
			value = "6개 설비 날짜별 전력량",
			notes = "6개 태그에 해당하는 날짜를 문자열 형식 데이터 입력"
	)
	@GetMapping("/getMonSixPwrTag/{startDate}/{endDate}")
	public ResponseObject<List<Map<String, Object>>> getMonSixPwrTag(@PathVariable String startDate, @PathVariable String endDate) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getMonSixPwrTag(startDate, endDate));

	}
	@ApiOperation(
			value = "일별 PAC 투입량 ",
			notes = "PAC 투입량 날짜를 문자열 형식 데이터 입력"
	)
	@GetMapping("/getMonPacInptForAvg/{startDate}/{endDate}/{flag}")
	public ResponseObject<List<Map<String, Object>>> getMonPacInptForAvg(@PathVariable String startDate, @PathVariable String endDate, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getMonPacInptForAvg(startDate, endDate, flag));

	}
	@ApiOperation(
			value = "일별 PO4P 투입량 ",
			notes = "PO4P 날짜를 문자열 형식 데이터 입력"
	)
	@GetMapping("/getMonPo4pInptForAvg/{startDate}/{endDate}/{flag}")
	public ResponseObject<List<Map<String, Object>>> getMonPo4pInptForAvg(@PathVariable String startDate, @PathVariable String endDate, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getMonPo4pInptForAvg(startDate, endDate, flag));
	}
	@ApiOperation(
				value = "메인페이지 - 3D보기 - 분배조 데이터 API",
				notes = "분배조 현재 차단율, 직전 15일 1차 침전지 유입량, 직전 15일 유량조정조 유입량"
	)
	@GetMapping("/getDstrTankData/{nowDate}")
	public ResponseObject<Map<String, Object>> getDstrTankData(@PathVariable String nowDate){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, mainMonService.getDstrTankData(nowDate));
	}

	@ApiOperation(
				value = "메인페이지 - 3D보기 - 유량조정조 데이터 API",
				notes = "유량조정조 현재 차단율, 직전 15일 1차 침전지 유입량, 직전 15일 유량조정조 유입량"
	)
	@GetMapping("/getFlowCntrTankData/{nowDate}")
	public ResponseObject<Map<String, Object>> getFlowCntrTankData(@PathVariable String nowDate){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, mainMonService.getFlowCntrTankData(nowDate));
	}

	@ApiOperation(
					value = "메인페이지 - 3D보기 - 1차 침전지 데이터 API",
					notes = "1차침전지 유입량 , bypass 방류유량, bypass 유입유량"
	)
	@GetMapping("/getPrmrClrfData/{nowDate}")
	public ResponseObject<Map<String, Object>> getPrmrClrfData(@PathVariable String nowDate){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, mainMonService.getPrmrClrfData(nowDate));
	}
	@ApiOperation(
			value = "메인페이지 - 3D보기 - 분배조 데이터 펌프 관련 실시간 데이터",
			notes = "펌프 수심 및 차단율"
	)
	@GetMapping("/getPumpWtrDepth/{nowDate}")
	public ResponseObject<Map<String, Object>> getPumpWtrDepth(@PathVariable String nowDate){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, mainMonService.getPumpWtrDepth(nowDate));
	}
	@ApiOperation(
			value = "TMS 마지막 시간 기준 36시간 데이터",
			notes = "마지막 시간에 해당하는 날짜 데이터를 문자열로 받음."
	)
	@GetMapping("/getMainChartData/{nowDate}")
	public ResponseObject<Map<String, Object>> getMainChartData(@PathVariable String nowDate){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, mainMonService.getMainChartData(nowDate));
	}
	@ApiOperation(
			value = "TMS 데이터 최신 데이터로 가져옴",
			notes = "TMS 시작 및 종료 시간 flag 추가"
	)
	@GetMapping("/getMonTmsForFreq/{startDate}/{endDate}/{flag}")
	public ResponseObject<List<Map<String, Object>>> getMonTmsForFreq(@PathVariable String startDate, @PathVariable String endDate, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getMonTmsForFreq(startDate, endDate, flag));
	}

	@ApiOperation(
			value = "전류 및 진동 임계값을 들고오는 API",
			notes = "날짜 기준으로 파라미터로 지정된 시설 종류의 가장 마지막 임계값을 가져옴"
	)
	@GetMapping("/getThrhid/{fclt_flag}")
	public ResponseObject<Double> getThrhid(@PathVariable String fclt_flag){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getThrhid(fclt_flag));
	}

	@ApiOperation(
			value = "전류 및 진동 임계값을 설정하는 API",
			notes = "현재 날짜 기준으로 파라미터가 지정된 종류의 마지막 임계값을 저장"
	)
	@PostMapping("/setThrhid")
	public ResponseObject<String> getThrhid(@RequestHeader HttpHeaders req, @RequestBody HashMap<String, Object> thrhidInfo) throws SQLException {
		List<String> headers = req.get(HttpHeaders.AUTHORIZATION);

		if(headers!=null && headers.size()>0){
			String token = headers.get(0);

			String thrhidJson = new Gson().toJson(thrhidInfo);
//			log.info(ResponseMessage.INSERT_SUCCESS + " "+thrhidJson);
			monitoringService.setThrhid(thrhidInfo, token);
			return makeSuccessObj(ResponseMessage.INSERT_SUCCESS, thrhidJson);
		}else{
			throw new SQLException(ResponseMessage.INSERT_FAILURE);
		}
	}
	@ApiOperation(
			value = "진동 이상시점을 들고오는 API",
			notes = "날짜 기준으로 파라미터로 지정된 시설 종류의 이상시점"
	)
	@GetMapping("/getVbrtAlarmVal/{time}/{fcltFlag}")
	public ResponseObject<List<Map<String, Object>>> getVbrtAlarmVal(@PathVariable String time, @PathVariable String fcltFlag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getVbrtAlarmVal(time,fcltFlag));
	}
	@ApiOperation(
			value = "진동 이상시점을 들고오는 API",
			notes = "날짜 기준으로 파라미터로 지정된 시설 종류의 이상시점"
	)
	@GetMapping("/getVbrtAlarmCnt/{time}/{fcltFlag}")
	public ResponseObject<List<Map<String, Object>>> getVbrtAlarmCnt(@PathVariable String time, @PathVariable String fcltFlag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, monitoringService.getVbrtAlarmCnt(time,fcltFlag));
	}
}
