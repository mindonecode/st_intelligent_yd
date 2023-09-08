package kr.co.mindone.intelligent.optimization.controller;

import com.google.gson.Gson;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import kr.co.mindone.intelligent.common.base.BaseController;
import kr.co.mindone.intelligent.common.config.response.ResponseMessage;
import kr.co.mindone.intelligent.common.config.response.ResponseObject;
import kr.co.mindone.intelligent.optimization.service.OptiService;
import kr.co.mindone.intelligent.optimization.vo.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Api(tags="Optimization")
@Slf4j
@RequestMapping("opti")
@RestController
public class OptiController extends BaseController {
	@Autowired
	OptiService optiService;
	@ApiOperation(
			value = "최적화 펌프 데이터",
			notes = "펌프 가동을 최적화하기 위한 데이터"
	)
	@GetMapping("optiPump")
	public ResponseObject<List<OptiPumpVo>> getOptiPump(){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.getOptiPump());
	}

	@ApiOperation(value = "실제 펌프에서 사용하는 전력", notes = "실제 펌프에서 사용중인 전력 현황 정보")
	@GetMapping("pumpWatt/{startDate}/{endDate}/{flag}")
	public ResponseObject<List<OptiWattVo>> getOptiWatt(@PathVariable String startDate, @PathVariable String endDate, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.getOptiWatt(startDate, endDate, flag));
	}
	@ApiOperation(value = "실제 펌프에서 사용하는 전력", notes = "실제 펌프에서 사용중인 전력 현황 정보")
	@GetMapping("onlyPumpWatt/{startDate}/{endDate}/{flag}")
	public ResponseObject<List<HashMap<String, Object>>> getOnlyPumpWatt(@PathVariable String startDate, @PathVariable String endDate, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.getOnlyPumpWatt(startDate, endDate, flag));
	}
	@ApiOperation(value = "제어화면에서 필요한 데이터 추가", notes = "제어화면에서 필요한 데이터만 불러오는 정보.")
	@GetMapping("cntrDenipho/{startDate}/{endDate}/{flag}")
	public ResponseObject<List<OptiCntrDeniphoVo>> getCntrDeniphoVo(@PathVariable String startDate, @PathVariable String endDate, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.getCntrDeniphoVo(startDate, endDate, flag));
	}
	@ApiOperation(value = "제어화면에서 필요한 데이터 추가", notes = "제어화면에서 필요한 데이터만 불러오는 정보.")
	@GetMapping("cntrDeniphoKwh/{startDate}/{endDate}/{flag}")
	public ResponseObject<List<OptiCntrDeniphoVo>> getCntrDeniphoVo_4(@PathVariable String startDate, @PathVariable String endDate, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.getCntrDeniphoVo_4(startDate, endDate, flag));
	}
	@ApiOperation(value = "PSBR 수질 현황", notes = "PSBR 수질 현황 추이")
	@GetMapping("psbrStat/{startDate}/{endDate}/{flag}")
	public ResponseObject<List<Map<String, Object>>> getPsbrStat(@PathVariable String startDate, @PathVariable String endDate, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.getPsbrStat(startDate, endDate, flag));
	}
	@ApiOperation(value = "denipho에 최적화를 하기 위한 수질 정보", notes = "denipho에 들어온 do, no3, 수온 정보에 따라 최적화가 되도록 해주는 정보.")
	@GetMapping("denipho/")
	public ResponseObject<OptiDeniVo> getOptiDenipho() {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.getOptiDenipho());
	}
	@ApiOperation(value = "denipho에 마지막 정보", notes = "denipho에 들어온 마지막 정보")
	@GetMapping("lastDeniphoVo/")
	public ResponseObject<OptiCntrDeniphoVo> getLastOptiDenipho() {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.lastDeniphoVo());
	}
	@ApiOperation(value = "psbr에 최적화를 하기 위한 수질 정보", notes = "psbr에 들어온 do, no3, 수온 정보에 따라 최적화가 되도록 해주는 정보.")
	@GetMapping("psbr/")
	public ResponseObject<OptiDeniVo> getOptiPsbr() {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.getOptiPsbr());
	}
	@ApiOperation(value = "최적화를 하기 위한 수질 전체 정보", notes = "공정별 do, no3, 수온 정보에 따라 최적화가 되도록 해주는 정보.")
	@GetMapping("all/")
	public ResponseObject<List<OptiDeniVo>> getOptiCntrAll() {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.getOptiCntrAll());
	}
	@ApiOperation(value = "최적화를 하기 위한 수질 전체 정보", notes = "공정별 do, no3, 수온 정보에 따라 최적화가 되도록 해주는 정보.")
	@PostMapping("insertOptiSetting/")
	public ResponseObject<List<OptiDeniVo>> setOptiCntrAll(@RequestBody List<OptiDeniVo> vos) {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.setOptiCntrAll(vos));
	}

	@ApiOperation(value = "반송량 정보", notes = "반송량 그래프를 위한 정보")
	@GetMapping("rtrn/{startDate}/{endDate}/{flag}")
	public ResponseObject<List<OptiRtrnVo>> getOptiRtrns(@PathVariable String startDate, @PathVariable String endDate, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.getOptiRtrns(startDate, endDate, flag));
	}
	@ApiOperation(value = "PAC 투입량", notes = "PAC 투입량 정보")
	@GetMapping("pacInpt/{startDate}/{endDate}/{flag}")
	public ResponseObject<List<Map<String, Object>>> getPacInpt(@PathVariable String startDate, @PathVariable String endDate, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.getPacInpt(startDate, endDate, flag));
	}
	@ApiOperation(value = "MLSS 날짜 형태에 따른 데이터", notes = "MLSS 정보를 월 평균, 일 평균 형태로 받을 수 있도록 적용.")
	@GetMapping("mlssAvg/{startDate}/{endDate}/{flag}/{dateType}")
	public ResponseObject<List<Map<String, Object>>> getMlssAvg(@PathVariable String startDate, @PathVariable String endDate, @PathVariable String flag, @PathVariable String dateType) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.getMlssAvg(startDate, endDate, flag, dateType));
	}
	@ApiOperation(value = "모의 현황 샘플데이터", notes = "모의 현황 샘플 데이터")
	@GetMapping("mchnSmpl/{startDate}/{endDate}/{flag}")
	public ResponseObject<List<HmiMchnVo>> getOptiSample(@PathVariable String startDate, @PathVariable String endDate, @PathVariable String flag) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.getOptiSample(startDate, endDate, flag));
	}
	@ApiOperation(value = "계절별 mlss 가중치 정보", notes = "계절별 mlss 가중치")
	@GetMapping("useMlss")
	public ResponseObject<List<OptiUseMlssVo>> getOptiUseMlss() {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.getOptiUseMlss());
	}
	@ApiOperation(value = "엑셀로 입력된 운전조건 정보", notes = "실제 운전조건에 해당하는 정보")
	@GetMapping("cntrCndts/{endDate}/")
	public ResponseObject<List<OptiCntrCndtVo>> getOptiCntrCndts(@PathVariable String endDate) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.getOptiCntrCndts(endDate));
	}
	@ApiOperation(value = "월별 데이터 가져오도록 수정.", notes = "월별 데이터의 일별 평균 값.")
	@GetMapping("monthCndts/{date}/")
	public ResponseObject<List<Map<String, Object>>> getOptiMonthCndts(@PathVariable String date) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.getOptiMonthCndts(date));
	}
	@ApiOperation(value = "운전조건 정보", notes = "실제 운전상태에 해당하는 정보")
	@GetMapping("cntrCndts/{startDate}/{endDate}/")
	public ResponseObject<List<OptiCntrCndtVo>> getOptiCntrCndts(@PathVariable String startDate, @PathVariable String endDate) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.getOptiCntrCndts(startDate, endDate));
	}
	@ApiOperation(value = "운전조건 정보", notes = "실제 운전조건에 해당하는 어제 정보")
	@GetMapping("cntrCndt/{startDate}/")
	public ResponseObject<OptiCntrCndtVo> getOptiCntrCndt(@PathVariable String startDate) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.getOptiCntrCndt(startDate));
	}
	@ApiOperation(value = "모의  현황 실제 정보에 해당하는 데이터", notes = "모의 현황 실제 정보에 해당하는 데이터")
	@GetMapping("mchnData/{startDate}/{endDate}/")
	public ResponseObject<OptiMchnDataVo> getMchnData(@PathVariable String startDate, @PathVariable String endDate) throws ParseException {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.getMchnData(startDate, endDate));
	}
	@ApiOperation(value = "전력 제어를 위한 테이블", notes = "유량에 따른 전력을 제어해야 하는 내용")
	@GetMapping("cntrPacPump/")
	public ResponseObject<List<OptiCntrPacPumpVo>> getOptiCntrPacPump(){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.getOptiCntrPacPump());
	}

	@ApiOperation(value = "유입펌프장 수심에 따른 개도율", notes = "유입펌프장 수심에 따른 개도율")
	@GetMapping("getDpthOpenVo/")
	public ResponseObject<List<DpthOpenVo>> getDpthOpenVo(){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.getDpthOpenVo());
	}

	@ApiOperation(value = "지능화 PAC투입량 실측값", notes = "지능화 PAC투입량 실측값")
	@GetMapping("getIntlPacInpt/{startDate}/{endDate}/")
	public ResponseObject<List<Map<String, Object>>> getIntlPacInpt(@PathVariable String startDate, @PathVariable String endDate) throws ParseException{
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.getIntlPacInpt(startDate, endDate, "cur"));
	}

	@ApiOperation(value = "지능화 Denipho 송풍량 실측값", notes = "지능화 Denipho 송풍량 실측값")
	@GetMapping("getIntlDeniphoTrend/{endDate}/{hours}")
	public ResponseObject<List<Map<String, Object>>> getIntlDeniphoTrend(@PathVariable String endDate, @PathVariable String hours) throws ParseException{
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.getIntlDeniphoTrend(endDate, hours));
	}

	@ApiOperation(value = "지능화 PSBR 송풍량 실측값", notes = "지능화 PSBR 송풍량 실측값")
	@GetMapping("getIntlPsbrTrend/{endDate}/{hours}")
	public ResponseObject<List<Map<String, Object>>> getIntlPsbrTrend(@PathVariable String endDate, @PathVariable String hours) throws ParseException{
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.getIntlPsbrTrend(endDate, hours));
	}
	@ApiOperation(value = "송풍기 운전값", notes = "송풍기 운전값")
	@GetMapping("getIntlBlwrOpr/{kind}/{flag}")
	public ResponseObject<List<Map<String, Object>>> getIntlBlwrOpr(@PathVariable String kind, @PathVariable String flag) throws ParseException{
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.getIntlBlwrOpr(kind, flag));
	}

	@ApiOperation(value = "송풍기 운전값", notes = "송풍기 운전값")
	@PostMapping("postIntlBlwrOpr/")
	public ResponseObject<String> postIntlBlwrOpr(@RequestBody IntlBlwrVo intlBlwrVo) {
		optiService.postIntlBlwrOpr(intlBlwrVo);
		String intlListJson = new Gson().toJson(intlBlwrVo);
		return makeSuccessObj(ResponseMessage.INSERT_SUCCESS,intlListJson);
	}
//	@ApiOperation(value = "update", notes = "")
//	@GetMapping("updateDeniphoMonth/{dateStr}")
//	public ResponseObject<Integer> updateDenipho(String dateStr) throws ParseException {
//		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.updateDenipho(dateStr));
//	}

//	@ApiOperation(
//			value = "hmi 엑셀 데이터 입력",
//			notes = "모의현황을 위한 샘플 데이터 입력."
//	)
//	@PostMapping(path="/postHmiSample/{dataType}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
//	public ResponseObject<Integer> setMchnHmiExcelData(
//			@Parameter(description = "multipart/form-data hmi 샘플 정보 xls 파일")
//			@RequestPart("file")
//			MultipartFile xlsxFile, @PathVariable String dataType) throws IOException, InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
//		if(dataType.equals("hmi"))
//		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.setMchnHmiExcelData(xlsxFile));
//		else return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.setMchnOptiExcelData(xlsxFile));
//	}

	@ApiOperation(
			value = "송풍기 제어 페이지 운전변수 데이터",
			notes = "주어진 날짜에 대해 Time시간 데이터 가져옴"
	)
	@GetMapping("/getDrvnListData/{selectDate}/{time}")
	public ResponseObject<List<Map<String, Double>>> getDrvnListData(@PathVariable String selectDate, @PathVariable String time){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.getDrvnListData(selectDate, time));
	}

	@ApiOperation(
			value = "Denipho 송풍기 제어 송풍량 제어 데이터",
			notes = "주어진 날짜에 대해 Time시간 데이터 가져옴"
	)
	@GetMapping("/getDeniphoCntrPanelData/{selectDate}/{time}")
	public ResponseObject<List<Map<String, Object>>> getDeniphoCntrPanelData(@PathVariable String selectDate, @PathVariable String time){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.getDeniphoCntrPanelData(selectDate, time));
	}

	@ApiOperation(
			value = "Denipho 송풍기 제어 송풍량 제어 데이터",
			notes = "주어진 날짜에 대해 Time시간 데이터 가져옴"
	)
	@GetMapping("/getPsbrCntrPanelData/{selectDate}/{time}")
	public ResponseObject<List<Map<String, Object>>> getPsbrCntrPanelData(@PathVariable String selectDate, @PathVariable String time) {
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.getPsbrCntrPanelData(selectDate, time));
	}
	@ApiOperation(
			value = "지능화 제어 계측정보 데이터",
			notes = "제일 최근의 1개 데이터 가져옴"
	)
	@GetMapping("/getMsrmInfoData")
	public ResponseObject<List<Map<String, Object>>> getMsrmInfoData(){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.getMsrmInfoData());
	}

	@ApiOperation(
			value = "지능화 제어 운전정보 데이터",
			notes = "제일 최근의 1개 데이터 가져옴"
	)
	@GetMapping("/getOptiCntrDataDenipho")
	public ResponseObject<List<Map<String, Object>>> getOptiCntrDataDenipho(){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.getOptiCntrDataDenipho());
	}

	@ApiOperation(value = "지능화 제어 운전값", notes = "지능화 제어 운전값")

	@PostMapping("postOptiCntrDataDenipho")
	public ResponseObject<String> postOptiCntrDataDenipho(@RequestBody OptiCntrDataDeniphoVo optiCntrDataDeniphoVo) {
		optiService.postOptiCntrDataDenipho(optiCntrDataDeniphoVo);
		String cntrListJson = new Gson().toJson(optiCntrDataDeniphoVo);
		return makeSuccessObj(ResponseMessage.INSERT_SUCCESS,cntrListJson);
	}

	@ApiOperation(value = "지능화 제어 운전값", notes = "지능화 제어 운전값")

	@PostMapping("updateOptiCntrDataDenipho")
	public ResponseObject<String> updateOptiCntrDataDenipho(@RequestBody OptiCntrDataDeniphoVo optiCntrDataDeniphoVo) {
		optiService.updateOptiCntrDataDenipho(optiCntrDataDeniphoVo);
		String cntrListJson = new Gson().toJson(optiCntrDataDeniphoVo);
		return makeSuccessObj(ResponseMessage.INSERT_SUCCESS,cntrListJson);
	}

	@ApiOperation(
			value = "지능화 제어 운전정보 데이터",
			notes = "제일 최근의 1개 데이터 가져옴"
	)
	@GetMapping("/getOptiCntrDataMlss")
	public ResponseObject<List<Map<String, Object>>> getOptiCntrDataMlss(){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.getOptiCntrDataMlss());
	}

	@ApiOperation(value = "지능화 제어 운전값", notes = "지능화 제어 운전값")

	@PostMapping("postOptiCntrDataMlss")
	public ResponseObject<String> postOptiCntrDataMlss(@RequestBody OptiCntrDataMlssVo optiCntrDataMlssVo) {
		optiService.postOptiCntrDataMlss(optiCntrDataMlssVo);
		String cntrListJson = new Gson().toJson(optiCntrDataMlssVo);
		return makeSuccessObj(ResponseMessage.INSERT_SUCCESS,cntrListJson);
	}

	@ApiOperation(value = "지능화 제어 운전값", notes = "지능화 제어 운전값")

	@PostMapping("updateOptiCntrDataMlss")
	public ResponseObject<String> updateOptiCntrDataMlss(@RequestBody OptiCntrDataMlssVo optiCntrDataMlssVo) {
		optiService.updateOptiCntrDataMlss(optiCntrDataMlssVo);
		String cntrListJson = new Gson().toJson(optiCntrDataMlssVo);
		return makeSuccessObj(ResponseMessage.INSERT_SUCCESS,cntrListJson);
	}

	@ApiOperation(
			value = "지능화 제어 운전정보 데이터",
			notes = "제일 최근의 1개 데이터 가져옴"
	)
	@GetMapping("/getOptiCntrDataPac")
	public ResponseObject<List<Map<String, Object>>> getOptiCntrDataPac(){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.getOptiCntrDataPac());
	}

	@ApiOperation(value = "지능화 제어 운전값", notes = "지능화 제어 운전값")

	@PostMapping("postOptiCntrDataPac")
	public ResponseObject<String> postOptiCntrDataPac(@RequestBody OptiCntrDataPacVo optiCntrDataPacVo) {
		optiService.postOptiCntrDataPac(optiCntrDataPacVo);
		String cntrListJson = new Gson().toJson(optiCntrDataPacVo);
		return makeSuccessObj(ResponseMessage.INSERT_SUCCESS,cntrListJson);
	}

	@ApiOperation(value = "지능화 제어 운전값", notes = "지능화 제어 운전값")

	@PostMapping("updateOptiCntrDataPac")
	public ResponseObject<String> updateOptiCntrDataPac(@RequestBody OptiCntrDataPacVo optiCntrDataPacVo) {
		optiService.updateOptiCntrDataPac(optiCntrDataPacVo);
		String cntrListJson = new Gson().toJson(optiCntrDataPacVo);
		return makeSuccessObj(ResponseMessage.INSERT_SUCCESS,cntrListJson);
	}

	@ApiOperation(
			value = "지능화 제어 운전정보 데이터",
			notes = "제일 최근의 1개 데이터 가져옴"
	)
	@GetMapping("/getOptiCntrDataPsbr")
	public ResponseObject<List<Map<String, Object>>> getOptiCntrDataPsbr(){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.getOptiCntrDataPsbr());
	}

	@ApiOperation(value = "지능화 제어 운전값", notes = "지능화 제어 운전값")

	@PostMapping("postOptiCntrDataPsbr")
	public ResponseObject<String> postOptiCntrDataPsbr(@RequestBody OptiCntrDataPsbrVo optiCntrDataPsbrVo) {
		optiService.postOptiCntrDataPsbr(optiCntrDataPsbrVo);
		String cntrListJson = new Gson().toJson(optiCntrDataPsbrVo);
		return makeSuccessObj(ResponseMessage.INSERT_SUCCESS,cntrListJson);
	}

	@ApiOperation(value = "지능화 제어 운전값", notes = "지능화 제어 운전값")

	@PostMapping("updateOptiCntrDataPsbr")
	public ResponseObject<String> updateOptiCntrDataPsbr(@RequestBody OptiCntrDataPsbrVo optiCntrDataPsbrVo) {
		optiService.updateOptiCntrDataPsbr(optiCntrDataPsbrVo);
		String cntrListJson = new Gson().toJson(optiCntrDataPsbrVo);
		return makeSuccessObj(ResponseMessage.INSERT_SUCCESS,cntrListJson);
	}

	@ApiOperation(
			value = "지능화 제어 운전정보 데이터",
			notes = "제일 최근의 1개 데이터 가져옴"
	)
	@GetMapping("/getOptiCntrDataPump")
	public ResponseObject<List<Map<String, Object>>> getOptiCntrDataPump(){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.getOptiCntrDataPump());
	}

	@ApiOperation(value = "지능화 제어 운전값", notes = "지능화 제어 운전값")

	@PostMapping("postOptiCntrDataPump")
	public ResponseObject<String> postOptiCntrDataPump(@RequestBody OptiCntrDataPumpVo optiCntrDataPumpVo) {
		optiService.postOptiCntrDataPump(optiCntrDataPumpVo);
		String cntrListJson = new Gson().toJson(optiCntrDataPumpVo);
		return makeSuccessObj(ResponseMessage.INSERT_SUCCESS,cntrListJson);
	}

	@ApiOperation(value = "지능화 제어 운전값", notes = "지능화 제어 운전값")

	@PostMapping("updateOptiCntrDataPump")
	public ResponseObject<String> updateOptiCntrDataPump(@RequestBody OptiCntrDataPumpVo optiCntrDataPumpVo) {
		optiService.updateOptiCntrDataPump(optiCntrDataPumpVo);
		String cntrListJson = new Gson().toJson(optiCntrDataPumpVo);
		return makeSuccessObj(ResponseMessage.INSERT_SUCCESS,cntrListJson);
	}

	@ApiOperation(
			value = "지능화 제어 유입펌프 순서 데이터",
			notes = "제일 최근의 1개 데이터 가져옴"
	)
	@GetMapping("/getOptiCntrDataPumpOrdr")
	public ResponseObject<List<Map<String, Object>>> getOptiCntrDataPumpOrdr(){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.getOptiCntrDataPumpOrdr());
	}

	@ApiOperation(
			value = "지능화 제어 DeNipho 직전 값",
			notes = "제일 최근의 1개 데이터 가져옴"
	)
	@GetMapping("/getOptiCntrDataPastDenipho")
	public ResponseObject<List<Map<String, Object>>> getOptiCntrDataPastDenipho(){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.getOptiCntrDataPastDenipho());
	}

	@ApiOperation(
			value = "지능화 제어 Pump 최적화 기준 값",
			notes = "flag ='low_infl' 1개 데이터 가져옴"
	)
	@GetMapping("/getOptiPumpStdData")
	public ResponseObject<List<Map<String, Object>>> getOptiPumpStdData(){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.getOptiPumpStdData());
	}

	@ApiOperation(
			value = "지능화 제어 Denipho 최적화 설정 값",
			notes = "mark = 'Y' 최근 1개 데이터 가져옴"
	)
	@GetMapping("/getOptiDeniphoSettingData")
	public ResponseObject<List<Map<String, Object>>> getOptiDeniphoSettingData(){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.getOptiDeniphoSettingData());
	}

	@ApiOperation(
			value = "지능화 제어 Pump 최적화 설정 값",
			notes = "mark = 'Y' 최근 1개 데이터 가져옴"
	)
	@GetMapping("/getOptiPumpSettingData")
	public ResponseObject<List<Map<String, Object>>> getOptiPumpSettingData(){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.getOptiPumpSettingData());
	}

	@ApiOperation(
			value = "지능화 제어 동작중인 Denipho 시설명",
			notes = "값이 1인 최근 1개 데이터 가져옴"
	)
	@GetMapping("/getOptiDeniphoUseFclty")
	public ResponseObject<List<Map<String, Object>>> getOptiDeniphoUseFclty(){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.getOptiDeniphoUseFclty());
	}

	@ApiOperation(
			value = "유입펌프 30분 이동평균",
			notes = "1개 데이터 가져옴"
	)
	@GetMapping("/getThirtyMinuteMoveAvg")
	public ResponseObject<List<Map<String, Object>>> getThirtyMinuteMoveAvg(){
		return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, optiService.getThirtyMinuteMoveAvg());
	}

}

