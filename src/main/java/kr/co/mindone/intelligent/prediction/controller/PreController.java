package kr.co.mindone.intelligent.prediction.controller;

import com.google.gson.Gson;
import io.jsonwebtoken.JwtException;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.v3.oas.annotations.Parameter;
import kr.co.mindone.intelligent.common.base.BaseContoller;
import kr.co.mindone.intelligent.common.config.response.ResponseMessage;
import kr.co.mindone.intelligent.common.config.response.ResponseObject;
import kr.co.mindone.intelligent.prediction.service.*;
import kr.co.mindone.intelligent.prediction.vo.*;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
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


@Slf4j
@Api(tags = "Prediction")
@RequestMapping("pre")
@RestController
@AllArgsConstructor
public class PreController extends BaseContoller {

    PreBlowVolService preBlowVolService;
    PreInflowService preinflowService;
    PrePacInputService prePacInputService;
    PreAbnormalService preAbnormalService;
    PreSettlingService preSettlingService;
    PreFlowAdjService preFlowAdjService;
    PreRgstDataService preRgstDataService;
    PreAnlyTagService preAnlyTagService;

    @ApiOperation(
            value = "preStBlowVolume 지정날짜 이하의 1,000개 데이터 출력",
            notes = "문자열 형식 데이터 입력"
    )
    @GetMapping("/getPreBlowData/{select_date}")
    public ResponseObject<List<PreBlowVol>> getPreBlowData(@PathVariable String select_date) {
        List<PreBlowVol> list = preBlowVolService.getPreBlowData(select_date);
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, list);
    }

    @ApiOperation(
            value = "insert",
            notes = "setBlowVolume"
    )
    @PostMapping("setStBlowVol")
    public ResponseObject<String> preBlowRegister(@RequestBody PreBlowVol preBlowVol) {
        preBlowVolService.savePreBlowInfo(preBlowVol);
        String preBlowJson = new Gson().toJson(preBlowVol);
        return makeSuccessObj(ResponseMessage.INSERT_SUCCESS, preBlowJson);
    }


    @ApiOperation(
            value = "지정날짜 이후의 유입하수 데이터 출력",
            notes = "유입하수 데이터"
    )
    @GetMapping("/preInflow/{time}/{flag}")
    public ResponseObject<List<PreInflowVO>> getInflow(@PathVariable String time, @PathVariable String flag) throws ParseException {
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, preinflowService.getInflow(time, flag));
    }

    @ApiOperation(
            value = "유입하수 마지막 데이터 출력",
            notes = "유입하수 마지막 데이터"
    )
    @GetMapping("/lastInflow/{flag}")
    public ResponseObject<PreInflowVO> getLastInflow(@PathVariable String flag) {
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, preinflowService.getLastInflow(flag));
    }

    @ApiOperation(
            value = "유입하수 예측 데이터 입력",
            notes = "유입하수 예측 데이터"
    )
    @PostMapping("setInflow")
    public ResponseObject<String> setInflow(@RequestBody PreInflowVO preInflowVO) throws SQLException {
        log.debug("setInflow : " + new Gson().toJson(preInflowVO));
        int insertCnt = preinflowService.setInflow(preInflowVO);
        //log.debug("register : "+insertCnt);
        if (insertCnt > 0) {
            String inflowJson = new Gson().toJson(preInflowVO);
            return makeSuccessObj(ResponseMessage.INSERT_SUCCESS, inflowJson);
        } else {
            throw new SQLException(ResponseMessage.INSERT_FAILURE);
        }
    }

    @ApiOperation(
            value = "preAbnormalDetection 지정날짜 이하의 1000개 데이터 출력",
            notes = "날짜 형식의 데이터 입력"
    )
    @GetMapping("/getAbnormalData/{select_date}")
    public ResponseObject<List<PreAbnormal>> lastAbnormalDetect(@PathVariable String select_date) {
        List<PreAbnormal> list = preAbnormalService.lastAbnormalDetect(select_date);
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, list);
    }

    @ApiOperation(
            value = "abnormal insert(a_ptime 제외)",
            notes = "날짜 형식의 데이터 입력"
    )
    @PostMapping("setAbnormal")
    public ResponseObject<String> setAbnormalData(@RequestBody PreAbnormal preAbnormal) {
        preAbnormalService.setAbnormalData(preAbnormal);
        String abnormalJson = new Gson().toJson(preAbnormal);
        return makeSuccessObj(ResponseMessage.INSERT_SUCCESS, abnormalJson);
    }


    @ApiOperation(
            value = "지정날짜 이후의 PAC 투입량 예측 데이터 출력",
            notes = "PAC 투입량 예측 데이터"
    )
    @GetMapping("/prepacInput/{time}")
    public ResponseObject<List<PrePacInputVO>> getPacInput(@PathVariable String time) throws ParseException {
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, prePacInputService.getPacInput(time));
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
    @GetMapping("/getInflowAll/{startDate}/{endDate}/{orderParam}")
    public ResponseObject<List<PreInflowVO>> getInflowAll(@PathVariable String startDate, @PathVariable String endDate, @PathVariable String orderParam) throws ParseException {
        List<PreInflowVO> list = preinflowService.getInflowAll(startDate, endDate, orderParam);
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, list);
    }

    @ApiOperation(
            value = "지정 날짜 일자료 등록항목 출력",
            notes = "날짜 형식의 데이터 입력 2개"
    )
    @GetMapping("/getRgstData/{startDate}/{endDate}/{orderParam}")
    public ResponseObject<List<PreRgstDataVO>> getRgstData(@PathVariable String startDate, @PathVariable String endDate, @PathVariable String orderParam) {
        List<PreRgstDataVO> list = preRgstDataService.getPreRgstData(startDate, endDate, orderParam);
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, list);
    }

    @ApiOperation(
            value = "PAC 투입량 예측 데이터 입력",
            notes = "PAC 투입량 예측 데이터"
    )

    @PostMapping("setPacInput")
    public ResponseObject<String> setPacInput(@RequestBody PrePacInputVO prePacInputVO) throws SQLException {
        log.debug("setPacInput : " + new Gson().toJson(prePacInputVO));
        int insertCnt = prePacInputService.setPacInput(prePacInputVO);
        //log.debug("register : "+insertCnt);
        if (insertCnt > 0) {
            String PacInputJson = new Gson().toJson(prePacInputVO);
            return makeSuccessObj(ResponseMessage.INSERT_SUCCESS, PacInputJson);
        } else {
            throw new SQLException(ResponseMessage.INSERT_FAILURE);
        }
    }

    @ApiOperation(
            value = "지정날짜 이후의 유량 조정설비 데이터 출력",
            notes = "유량 조정설비 데이터"
    )
    @GetMapping("/preFlowAdj/{time}")
    public ResponseObject<List<PreFlowAdjVO>> getFlowAdj(@PathVariable String time) throws ParseException {
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, preFlowAdjService.getFlowAdj((time)));
    }

    @ApiOperation(
            value = "유량 조정설비 데이터 입력",
            notes = "유량 조정설비 데이터"
    )
    @PostMapping("setFlowAdj")
    public ResponseObject<String> setFlowAdj(@RequestBody PreFlowAdjVO preFlowAdjVO) throws SQLException {
        int insertCnt = preFlowAdjService.setFlowAdj(preFlowAdjVO);
        //log.debug("register : "+insertCnt);
        if (insertCnt > 0) {
            String PreFlowJson = new Gson().toJson(preFlowAdjVO);
            return makeSuccessObj(ResponseMessage.INSERT_SUCCESS, PreFlowJson);
        } else {
            throw new SQLException(ResponseMessage.INSERT_FAILURE);
        }
    }

    @ApiOperation(
            value = "지정 날짜 inflow 일일 데이터 출력",
            notes = "날짜 형식의 데이터 입력 2개"
    )
    @GetMapping("/inflowFind/{startDate}/{endDate}")
    public ResponseObject<List<PreInflowVO>> inflowFindList(@PathVariable String startDate, @PathVariable String endDate) {
        List<PreInflowVO> list = preinflowService.inflowFind(startDate, endDate);
        System.out.println(list);
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, list);
    }

    @ApiOperation(
            value = "preSettlingTank 지정날짜 이하의 1000개 데이터 출력",
            notes = "날짜 형식의 데이터 입력"
    )
    @GetMapping("/getSettlingData/{select_date}")
    public ResponseObject<List<PreSettling>> getSettlingData(@PathVariable String select_date) {
        List<PreSettling> list = preSettlingService.getSettlingData(select_date);
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, list);
    }

    @ApiOperation(
            value = "settling insert",
            notes = "settling insert"
    )
    @PostMapping("setSettling")
    public ResponseObject<String> setSettlingData(@RequestBody PreSettling preSettling) {
        preSettlingService.setSettlingData(preSettling);
        String settlingJson = new Gson().toJson(preSettling);
        return makeSuccessObj(ResponseMessage.INSERT_SUCCESS, settlingJson);
    }

    @ApiOperation(
            value = "지정 날짜 일자료 타입별 데이터 출력",
            notes = "그리드 출력용 데이터"
    )
    @GetMapping("/getRgstSelectData/{startDate}/{endDate}/{flag}")
    public ResponseObject<List<PreRgstDataVO>> getRgstSelectData(@PathVariable String startDate, @PathVariable String endDate, @PathVariable String flag) {
        List<PreRgstDataVO> list = preRgstDataService.getRgstSelectData(startDate, endDate, flag);
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, list);
    }

    @ApiOperation(
            value = "지정 날짜 일자료 타입별 데이터 정규화 후 주성분 계산",
            notes = "리스트 형식 데이터 출력"
    )
    @GetMapping("/getRgstNormalizaion/{startDate}/{endDate}/{flag}/{kind}")
    public ResponseObject<List<HashMap<String, Object>>> getRgstNormalizaion(@PathVariable String startDate, @PathVariable String endDate, @PathVariable String flag, @PathVariable String kind) {
        List<HashMap<String, Object>> list = preRgstDataService.getRgstNormalizaion(startDate, endDate, flag, kind);
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, list);
    }

    @ApiOperation(
            value = "주성분 계산된 데이터 군집분석 판별함수로 계산",
            notes = "날짜, 타입, 그룹번호 출력"
    )
    @PostMapping("/rgstDgnsClstAnly")
    public ResponseObject<HashMap<String, Object>> rgstDgnsClstAnly(@RequestBody HashMap<String, Object> clstMap) {
        HashMap<String, Object> map = preRgstDataService.rgstDgnsClstAnly(clstMap);
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, map);
    }

    //    공정예측진단
    @ApiOperation(
            value = "지정 날짜 예측자료 타입별 데이터 출력",
            notes = "그리드 출력용 데이터"
    )
    @GetMapping("/getPrdcRgstSelectData/{startDate}/{endDate}/{prdcStartDate}/{prdcEndDate}/{flag}")
    public ResponseObject<List<PreRgstDataVO>> getPrdcRgstSelectData(@PathVariable String startDate, @PathVariable String endDate, @PathVariable String prdcStartDate, @PathVariable String prdcEndDate, @PathVariable String flag) {
        List<PreRgstDataVO> list = preRgstDataService.getPrdcRgstSelectData(startDate, endDate, prdcStartDate, prdcEndDate, flag);
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, list);
    }

    @ApiOperation(
            value = "지정 날짜 예측자료 타입별 데이터 정규화 후 주성분 계산",
            notes = "리스트 형식 데이터 출력"
    )
    @GetMapping("/getPrdcRgstNormalizaion/{startDate}/{endDate}/{prdcStartDate}/{prdcEndDate}/{flag}/{kind}")
    public ResponseObject<List<HashMap<String, Object>>> getPrdcRgstNormalizaion(@PathVariable String startDate, @PathVariable String endDate, @PathVariable String prdcStartDate, @PathVariable String prdcEndDate, @PathVariable String flag, @PathVariable String kind) {
        List<HashMap<String, Object>> list = preRgstDataService.getPrdcRgstNormalizaion(startDate, endDate, prdcStartDate, prdcEndDate, flag, kind);
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, list);
    }

    @ApiOperation(
            value = "일자료 등록 현황 엑셀 데이터 입력",
            notes = "DB 등록을 위한 자료 등록."
    )
    @PostMapping(path = "/postDgnsDlydRgstData", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseObject<Integer> setRgstExcelData(@Parameter(description = "multipart/form-data 형식의 이미지 리스트를 input으로 받습니다. 이때 key 값은 file 입니다.") @RequestPart("file") MultipartFile xlsxFile) throws IOException, InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {

        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, preRgstDataService.setRgstExcelData(xlsxFile));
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
            notes = "진단에 필요 데이터 0이 아닌 경우의 데이터만 출력"
    )
    @GetMapping("/getPsbrSelectData/{startDate}/{endDate}")
    public ResponseObject<List<PrePsbrRgstVO>> getPsbrSelectData(@PathVariable String startDate, @PathVariable String endDate) {
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, preRgstDataService.getPsbrSelectData(startDate, endDate));
    }

    @ApiOperation(
            value = "공정진단 Denipho 운영데이터 기간내 출력",
            notes = "진단에 필요 데이터 0이 아닌 경우의 데이터만 출력"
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
            notes = "군집 계산 뒤 일자 별 출력"
    )
    @GetMapping("/getDeniphoCmnt/{startDate}/{endDate}")
    public ResponseObject<List<Map<String, Object>>> getDeniphoCmnt(@PathVariable String startDate, @PathVariable String endDate) {
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, preRgstDataService.getDeniphoCmnt(startDate, endDate));
    }

    @ApiOperation(
            value = "공정진단 PSBR 운영데이터 군집 분류 함수 계수 계산 뒤 출력",
            notes = "군집 계산 뒤 일자 별 출력"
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
            notes = "진단에 필요 데이터 0이 아닌 경우의 데이터만 출력"
    )
    @GetMapping("/getPrdcPsbrSelectData/{startDate}/{endDate}/{startPrdcDate}/{endPrdcDate}")
    public ResponseObject<List<PrePsbrRgstVO>> getPrdcPsbrSelectData(@PathVariable String startDate, @PathVariable String endDate,@PathVariable String startPrdcDate, @PathVariable String endPrdcDate) {
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, preRgstDataService.getPrdcPsbrSelectData(startDate, endDate, startPrdcDate, endPrdcDate));
    }

    @ApiOperation(
            value = "공정진단 Denipho 예측데이터 기간내 출력",
            notes = "진단에 필요 데이터 0이 아닌 경우의 데이터만 출력"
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
    public ResponseObject<List<PreUtilizationVO>> getAvgWeekUtilization(@PathVariable String todayDate) {
        return makeSuccessObj(ResponseMessage.SELECT_SUCCESS, preRgstDataService.getAvgWeekUtilization(todayDate));
    }

}
