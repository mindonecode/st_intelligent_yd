package kr.co.mindone.intelligent.prediction.controller;

import io.jsonwebtoken.JwtException;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.v3.oas.annotations.Parameter;
import kr.co.mindone.intelligent.common.base.BaseController;
import kr.co.mindone.intelligent.common.config.response.ResponseMessage;
import kr.co.mindone.intelligent.common.config.response.ResponseObject;
import kr.co.mindone.intelligent.prediction.service.*;
import kr.co.mindone.intelligent.prediction.vo.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.text.ParseException;
import java.util.List;
import java.util.Map;


@Slf4j
@Api(tags = "Prediction")
@RequestMapping("pre")
@RestController
public class PreController extends BaseController {
    @Autowired
    PreInflowService preinflowService;
    @Autowired
    PreSettlingService preSettlingService;
    @Autowired
    PreRgstDataService preRgstDataService;
    @Autowired
    PreAnlyTagService preAnlyTagService;

    @ApiOperation(
            value = "유입관련 예측 및 실측 데이터 출력",
            notes = "유입 예측 및 실측 데이터"
    )
    @GetMapping("/getInflPreWithCurData/{select_date}")
    public ResponseObject<List<Map<String, Object>>> getInflPreWithCurData(@PathVariable String select_date) throws ParseException {
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, preAnlyTagService.getInflPreWithCurData(select_date));
    }
    @ApiOperation(
            value = "분배조 예측 및 실측 데이터 출력",
            notes = "분배조 예측 및 실측 데이터"
    )
    @GetMapping("/getDivPreWithCurData/{select_date}")
    public ResponseObject<List<Map<String, Object>>> getDivPreWithCurData(@PathVariable String select_date) throws ParseException {
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, preAnlyTagService.getDivPreWithCurData(select_date));
    }
    @ApiOperation(
            value = "송풍량 예측 및 실측 데이터 출력",
            notes = "송풍량 예측 및 실측 데이터"
    )
    @GetMapping("/getVolPreWithCurData/{select_date}")
    public ResponseObject<List<Map<String, Object>>> getVolPreWithCurData(@PathVariable String select_date) throws ParseException {
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, preAnlyTagService.getVolPreWithCurData(select_date));
    }
    @ApiOperation(
            value = "반송슬러지 예측 및 실측 데이터 출력",
            notes = "반송슬러지 예측 및 실측 데이터"
    )
    @GetMapping("/getSlgPreWithCurData/{select_date}")
    public ResponseObject<List<Map<String, Object>>> getSlgPreWithCurData(@PathVariable String select_date) throws ParseException {
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, preAnlyTagService.getSlgPreWithCurData(select_date));
    }
    @ApiOperation(
            value = "PAC 투입량 예측 및 실측 데이터 출력",
            notes = "PAC 투입량 예측 및 실측 데이터"
    )
    @GetMapping("/getPacPreWithCurData/{select_date}")
    public ResponseObject<List<Map<String, Object>>> getPacPreWithCurData(@PathVariable String select_date) throws ParseException {
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, preAnlyTagService.getPacPreWithCurData(select_date));
    }
    @ApiOperation(
            value = "방류수 예측 및 실측 데이터 출력",
            notes = "방류수 예측 및 실측 데이터"
    )
    @GetMapping("/getFlwPreWithCurData/{select_date}")
    public ResponseObject<List<Map<String, Object>>> getFlwPreWithCurData(@PathVariable String select_date) throws ParseException {
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, preAnlyTagService.getFlwPreWithCurData(select_date));
    }

    @ApiOperation(
            value = "지정 날짜 settling 일일 데이터 출력",
            notes = "날짜 형식의 데이터 입력 2개"
    )
    @GetMapping("/settlingFind/{startDate}/{endDate}/{orderParam}")
    public ResponseObject<List<PreSettling>> settlingFindList(@PathVariable String startDate, @PathVariable String endDate, @PathVariable String orderParam) {
        List<PreSettling> list = preSettlingService.settlingFind(startDate, endDate, orderParam);
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, list);
    }

    @ApiOperation(
            value = "지정 날짜 Inflow 데이터 출력",
            notes = "지정 날짜 사이의 태그 값 전부를 출력"
    )
    @GetMapping("/getInflowAll/{startDate}/{endDate}/{flag}")
    public ResponseObject<List<PreInflowVO>> getInflowAll(@PathVariable String startDate, @PathVariable String endDate, @PathVariable String flag) throws ParseException {
        List<PreInflowVO> list = preinflowService.getInflowAll(startDate, endDate, flag);
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, list);
    }

    @GetMapping("/getPreAnlyTag/{time}/{flag}")
    public ResponseObject<List<PreAnlyTagVo>> getPreAnlyTag(@PathVariable String time, @PathVariable String flag) throws ParseException {
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, preAnlyTagService.getPreAnlyTag(time, flag));
    }

    @ApiOperation(
            value = "공정진단 운영데이터 엑셀 데이터 업로드",
            notes = "DB 등록을 위한 자료 등록."
    )
    @PostMapping(path = "/postExcelRgstData", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseObject<Integer> setPreExcelData(@RequestHeader HttpHeaders req , @Parameter(description = "multipart/form-data 형식의 이미지 리스트를 input으로 받습니다. 이때 key 값은 file 입니다.") @RequestPart("file") MultipartFile xlsxFile) throws IOException, InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
        List<String> headers = req.get(HttpHeaders.AUTHORIZATION);
        if(headers!=null&&headers.size()>0){
            String token = headers.get(0);
            return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, preRgstDataService.setPreRgstExcelData(xlsxFile, token));
        }else {
            throw new JwtException(ResponseMessage.UNAUTHORIZED);
        }
    }

    @ApiOperation(
            value = "공정진단 PSBR 운영데이터 기간내 출력",
            notes = "공정진단 PSBR 운영데이터 0이 아닌 경우의 데이터만 출력"
    )
    @GetMapping("/getPsbrSelectData/{startDate}/{endDate}")
    public ResponseObject<List<PrePsbrRgstVO>> getPsbrSelectData(@PathVariable String startDate, @PathVariable String endDate) {
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, preRgstDataService.getPsbrSelectData(startDate, endDate));
    }

    @ApiOperation(
            value = "공정진단 Denipho 운영데이터 기간내 출력",
            notes = "공정진단 Denipho 운영데이터 0이 아닌 경우의 데이터만 출력"
    )
    @GetMapping("/getDeniphoSelectDate/{startDate}/{endDate}")
    public ResponseObject<List<PreDeniphoRgstVO>> getDeniphoSelectDate(@PathVariable String startDate, @PathVariable String endDate) {
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, preRgstDataService.getDeniphoSelectData(startDate, endDate));
    }

    @ApiOperation(
            value = "공정진단 PSBR 성분행렬 계수와 운영데이터 기간내 전처리된 데이터 계산 뒤 출력",
            notes = "pc1 ~ pc4까지 일자 별 출력"
    )
    @GetMapping("/getPsbrMtrx/{startDate}/{endDate}")
    public ResponseObject<List<Map<String, Object>>> getPsbrMtrx(@PathVariable String startDate, @PathVariable String endDate) {
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, preRgstDataService.getPsbrMtrx(startDate, endDate));
    }

    @ApiOperation(
            value = "공정진단 Denipho 성분행렬 계수와 운영데이터 기간내 전처리된 데이터 계산 뒤 출력",
            notes = "pc1 ~ pc5까지 일자 별 출력"
    )
    @GetMapping("/getDeniphoMtrx/{startDate}/{endDate}")
    public ResponseObject<List<Map<String, Object>>> getDeniphoMtrx(@PathVariable String startDate, @PathVariable String endDate) {
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, preRgstDataService.getDeniphoMtrx(startDate, endDate));
    }

    @ApiOperation(
            value = "공정진단 Denipho 운영데이터 군집 분류 함수 계수 계산 뒤 출력",
            notes = "공정진단 Denipho 운영데이터 군집 계산 뒤 일자 별 출력"
    )
    @GetMapping("/getDeniphoCmnt/{startDate}/{endDate}")
    public ResponseObject<List<Map<String, Object>>> getDeniphoCmnt(@PathVariable String startDate, @PathVariable String endDate) {
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, preRgstDataService.getDeniphoCmnt(startDate, endDate));
    }

    @ApiOperation(
            value = "공정진단 PSBR 운영데이터 군집 분류 함수 계수 계산 뒤 출력",
            notes = "공정진단 PSBR 운영데이터 군집 계산 뒤 일자 별 출력"
    )
    @GetMapping("/getPsbrCmnt/{startDate}/{endDate}")
    public ResponseObject<List<Map<String, Object>>> getPsbrCmnt(@PathVariable String startDate, @PathVariable String endDate) {
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, preRgstDataService.getPsbrCmnt(startDate, endDate));
    }

    @ApiOperation(
            value = "공정진단 운영시스템 최종군집중심 계수 출력",
            notes = "군집 2 출력"
    )
    @GetMapping("/getFnlcCntr/{dgnsType}")
    public ResponseObject<Map<String, Object>> getFnlcCntr(@PathVariable String dgnsType){
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, preRgstDataService.getFnlcCntr(dgnsType));
    }

    @ApiOperation(
            value = "공정진단 PSBR 예측데이터 기간내 출력",
            notes = "공정진단 PSBR 예측데이터 0이 아닌 경우의 데이터만 출력"
    )
    @GetMapping("/getPrdcPsbrSelectData/{startDate}/{endDate}/{startPrdcDate}/{endPrdcDate}")
    public ResponseObject<List<PrePsbrRgstVO>> getPrdcPsbrSelectData(@PathVariable String startDate, @PathVariable String endDate,@PathVariable String startPrdcDate, @PathVariable String endPrdcDate) {
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, preRgstDataService.getPrdcPsbrSelectData(startDate, endDate, startPrdcDate, endPrdcDate));
    }

    @ApiOperation(
            value = "공정진단 Denipho 예측데이터 기간내 출력",
            notes = "공정진단 Denipho 예측데이터 0이 아닌 경우의 데이터만 출력"
    )
    @GetMapping("/getPrdcDeniphoSelectData/{startDate}/{endDate}/{startPrdcDate}/{endPrdcDate}")
    public ResponseObject<List<PreDeniphoRgstVO>> getPrdcDeniphoSelectData(@PathVariable String startDate, @PathVariable String endDate,@PathVariable String startPrdcDate, @PathVariable String endPrdcDate) {
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, preRgstDataService.getPrdcDeniphoSelectData(startDate, endDate, startPrdcDate, endPrdcDate));
    }

    @ApiOperation(
            value = "공정진단 PSBR 성분행렬 계수와 예측데이터 기간내 전처리된 데이터 계산 뒤 출력",
            notes = "pc1 ~ pc4까지 일자 별 출력"
    )
    @GetMapping("/getPrdcPsbrMtrx/{startDate}/{endDate}/{startPrdcDate}/{endPrdcDate}")
    public ResponseObject<List<Map<String, Object>>> getPrdcPsbrMtrx(@PathVariable String startDate, @PathVariable String endDate,@PathVariable String startPrdcDate, @PathVariable String endPrdcDate) {
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, preRgstDataService.getPrdcPsbrMtrx(startDate, endDate, startPrdcDate, endPrdcDate));
    }

    @ApiOperation(
            value = "공정진단 Denipho 성분행렬 계수와 예측데이터 기간내 전처리된 데이터 계산 뒤 출력",
            notes = "pc1 ~ pc5까지 일자 별 출력"
    )
    @GetMapping("/getPrdcDeniphoMtrx/{startDate}/{endDate}/{startPrdcDate}/{endPrdcDate}")
    public ResponseObject<List<Map<String, Object>>> getPrdcDeniphoMtrx(@PathVariable String startDate, @PathVariable String endDate,@PathVariable String startPrdcDate, @PathVariable String endPrdcDate) {
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, preRgstDataService.getPrdcDeniphoMtrx(startDate, endDate, startPrdcDate, endPrdcDate));
    }

    @ApiOperation(
            value = "공정진단 Denipho 예측데이터 군집 분류 함수 계수 계산 뒤 출력",
            notes = "군집 계산 뒤 일자 별 출력"
    )
    @GetMapping("/getPrdcDeniphoCmnt/{startDate}/{endDate}/{startPrdcDate}/{endPrdcDate}")
    public ResponseObject<List<Map<String, Object>>> getPrdcDeniphoCmnt(@PathVariable String startDate, @PathVariable String endDate,@PathVariable String startPrdcDate, @PathVariable String endPrdcDate) {
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, preRgstDataService.getPrdcDeniphoCmnt(startDate, endDate, startPrdcDate, endPrdcDate));
    }

    @ApiOperation(
            value = "공정진단 PSBR 예측데이터 군집 분류 함수 계수 계산 뒤 출력",
            notes = "군집 계산 뒤 일자 별 출력"
    )
    @GetMapping("/getPrdcPsbrCmnt/{startDate}/{endDate}/{startPrdcDate}/{endPrdcDate}")
    public ResponseObject<List<Map<String, Object>>> getPrdcPsbrCmnt(@PathVariable String startDate, @PathVariable String endDate,@PathVariable String startPrdcDate, @PathVariable String endPrdcDate) {
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, preRgstDataService.getPrdcPsbrCmnt(startDate, endDate, startPrdcDate, endPrdcDate));
    }

    @ApiOperation(
            value = "일자료 기반 처리효율",
            notes = "일자료 기반 처리효율"
    )
    @GetMapping("/getOnedayUtilization/{todayDate}")
    public ResponseObject<List<PreUtilizationVO>> getOnedayUtilization(@PathVariable String todayDate) {

        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, preRgstDataService.getOnedayUtilization(todayDate));
    }



    @ApiOperation(
            value = "주단위 기반 처리효율",
            notes = "주단위 기반 처리효율"
    )
    @GetMapping("/getAvgWeekUtilization/{todayDate}")
    public ResponseObject<List<PreUtilizationVO>> getAvgWeekUtilization(@PathVariable String todayDate) throws IllegalAccessException {
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, preRgstDataService.getAvgWeekUtilization(todayDate));
    }

    @GetMapping("/getGsChartData/{selectDate}/{type}")
    public ResponseObject<List<Map<String, Object>>> getGsChartData(@PathVariable String selectDate, @PathVariable String type){
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, preRgstDataService.getGsChartData(selectDate, type));
    }

    @GetMapping("/getProcsMntrgPrcsEfcData/{selectDate}")
    public ResponseObject<List<Map<String, Object>>> getProcsMntrgPrcsEfcData(@PathVariable String selectDate){
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, preRgstDataService.getProcsMntrgPrcsEfcData(selectDate));
    }

    @GetMapping("/getOneDayFluxData/{selectDate}")
    public ResponseObject<List<Map<String, Object>>> getOneDayFluxData(@PathVariable String selectDate){
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, preRgstDataService.getOneDayFluxData(selectDate));
    }

}
