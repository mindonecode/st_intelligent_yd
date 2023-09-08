package kr.co.mindone.intelligent.optimization.service;

import com.google.gson.internal.bind.util.ISO8601Utils;
import kr.co.mindone.intelligent.common.base.BaseService;
import kr.co.mindone.intelligent.common.util.PoiExcelParser;
import kr.co.mindone.intelligent.optimization.mapper.OptiMapper;
import kr.co.mindone.intelligent.optimization.vo.*;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Workbook;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.*;

@Slf4j
@Service
public class OptiService extends BaseService {
	@Autowired
	OptiMapper optiMapper;
	@Autowired
	PoiExcelParser<HmiMchnVo> poiExcelParser;

	public List<OptiPumpVo> getOptiPump() {
		return optiMapper.getOptiPump();
	}

	public List<OptiCntrDeniphoVo> getCntrDeniphoVo_4(String startDate, String endDate, String flag) throws ParseException {
		return optiMapper.getCntrDeniphoVo_4(mapMaker(startDate, endDate, flag));
	}
	public List<OptiCntrDeniphoVo> getCntrDeniphoVo(String startDate, String endDate, String flag) throws ParseException {
		List<OptiCntrDeniphoVo> optiCntrDeniphoVos_1 = optiMapper.getCntrDeniphoVo_1(mapMaker(startDate, endDate, flag));
		List<OptiCntrDeniphoVo> optiCntrDeniphoVos_2 = optiMapper.getCntrDeniphoVo_2(mapMaker(startDate, endDate, flag));
		List<OptiCntrDeniphoVo> optiCntrDeniphoVos_3 = optiMapper.getCntrDeniphoVo_3(mapMaker(startDate, endDate, flag));
		List<OptiCntrDeniphoVo> optiCntrDeniphoVos_4 = optiMapper.getCntrDeniphoVo_4(mapMaker(startDate, endDate, flag));
		for (int i = 0; i < optiCntrDeniphoVos_4.size(); i++) {
			OptiCntrDeniphoVo vo = optiCntrDeniphoVos_4.get(i);
			if(optiCntrDeniphoVos_2.size()>i) {
				OptiCntrDeniphoVo tempVo = optiCntrDeniphoVos_2.get(i);
//				if (tempVo != null && vo.update_time.equals(tempVo.update_time)) {
					vo.nh4_n_cncn = tempVo.nh4_n_cncn;
					vo.nh4_n_clss = tempVo.nh4_n_clss;
					vo.no3_n_cncn = tempVo.no3_n_cncn;
					vo.no3_n_clss = tempVo.no3_n_clss;
//				}
			}
			if(optiCntrDeniphoVos_3.size()>i) {
				OptiCntrDeniphoVo tempVo = optiCntrDeniphoVos_3.get(i);
//				if (tempVo != null && vo.update_time.equals(tempVo.update_time)) {
					vo.fi301_ai_fl = tempVo.fi301_ai_fl;
					vo.fi701_ai_fl = tempVo.fi701_ai_fl;
					vo.lt101_ai_lev = tempVo.lt101_ai_lev;
//				}
			}
			if(optiCntrDeniphoVos_1.size()>i) {
				OptiCntrDeniphoVo tempVo = optiCntrDeniphoVos_1.get(i);
//				if (tempVo != null && vo.update_time.equals(tempVo.update_time)) {
				vo.fi402_ai_fl = tempVo.fi402_ai_fl;
				vo.do401c_ai_do = tempVo.do401c_ai_do;
//					vo.m405a_ai_wh = tempVo.m405a_ai_wh;
//					vo.m405b_ai_wh = tempVo.m405b_ai_wh;
//				}
			}
		}
		return optiCntrDeniphoVos_4;
	}

	public List<OptiWattVo> getOptiWatt(String startDate, String endDate, String flag) throws ParseException {
		return optiMapper.getOptiWatt(mapMaker(startDate, endDate, flag));
	}
	public List<HashMap<String, Object>> getOnlyPumpWatt(String startDate, String endDate, String flag) throws ParseException {
		return optiMapper.getOnlyPumpWatt(mapMaker(startDate, endDate, flag));
	}

	public List<Map<String, Object>> getPsbrStat(String startDate, String endDate, String flag) throws ParseException {
		return optiMapper.getPsbrStat(mapMaker(startDate, endDate, flag));
	}

	public OptiDeniVo getOptiDenipho() {
		return optiMapper.getOptiDenipho();
	}
	public List<OptiDeniVo> getOptiCntrAll() {
		return optiMapper.getOptiCntrAll();
	}

	public OptiDeniVo getOptiPsbr() {
		return optiMapper.getOptiPsbr();
	}

	public List<OptiRtrnVo> getOptiRtrns(String startDate, String endDate, String flag) throws ParseException {
		return optiMapper.getOptiRtrns(mapMaker(startDate, endDate, flag));
	}

	public List<OptiUseMlssVo> getOptiUseMlss() {
		return optiMapper.getOptiUseMlss();
	}
	public int updateDenipho(String dateStr) throws ParseException {
		Date date = ISO8601Utils.parse(dateStr, new ParsePosition(0));
		List<DeniphoVo> deniphoVos = optiMapper.getDenipho(date);
		int res = 0;
		for (DeniphoVo deniphoVo : deniphoVos) {
			res += optiMapper.updateDenipho(deniphoVo);
		}
		return res;
	}

	public List<OptiCntrCndtVo> getOptiCntrCndts(String endDate) throws ParseException {
		HashMap<String, Object> params = new HashMap<>();
		Date end = ISO8601Utils.parse(endDate, new ParsePosition(0));
		Calendar calendar = GregorianCalendar.getInstance();
		calendar.setTime(end);
		calendar.set(GregorianCalendar.DAY_OF_MONTH, 1);
		Date start = calendar.getTime();
		params.put(START_DATE, start);
		params.put(END_DATE, end);
		return optiMapper.getOptiCntrCndts(params);
	}
	public List<OptiCntrCndtVo> getOptiCntrCndts(String startDate, String endDate) throws ParseException {
		HashMap<String, Object> params = new HashMap<>();
		Date end = ISO8601Utils.parse(endDate, new ParsePosition(0));
		Date start = ISO8601Utils.parse(startDate, new ParsePosition(0));
		params.put(START_DATE, start);
		params.put(END_DATE, end);
		return optiMapper.getOptiCntrCndts(params);
	}

	public List<HmiMchnVo> getOptiSample(String startDate, String endDate, String flag) throws ParseException {
		return optiMapper.getHmiSample(mapMaker(startDate, endDate, flag));
	}

	public List<Map<String, Object>> getPacInpt(String startDate, String endDate, String flag) throws ParseException {
		return optiMapper.getPacInpt(mapMaker(startDate, endDate, flag));
	}
	public List<Map<String, Object>> getMlssAvg(String startDate, String endDate, String flag, String dateType) throws ParseException {
		HashMap<String, Object> map = (HashMap<String, Object>) mapMaker(startDate, endDate, flag);
		map.put("dateType", dateType);
		return optiMapper.getMlssAvg(map);
	}

	public List<OptiCntrPacPumpVo> getOptiCntrPacPump() {
		return optiMapper.getOptiCntrPacPump();
	}

	public OptiMchnDataVo getMchnData(String startDate, String endDate) throws ParseException {
		Date start = ISO8601Utils.parse(startDate, new ParsePosition(0));
		Date end = ISO8601Utils.parse(endDate, new ParsePosition(0));
		Map<String, Object> hashMap = new HashMap<>();
		hashMap.put(START_DATE, start);
		hashMap.put(END_DATE, end);
		OptiMchnDataVo vo = optiMapper.getMchnData(hashMap);
		Map<String, BigDecimal> hm = optiMapper.getAiWh(hashMap);
		if(vo !=null) {
			vo.setAi_wh_avg(0);
			if (hm != null && hm.containsKey("last_ai_wh") && hm.containsKey("first_ai_wh")) {
				vo.setAi_wh_avg(hm.get("last_ai_wh").subtract(hm.get("first_ai_wh")).doubleValue());
			}
		}
		return vo;
	}

	public int setMchnHmiExcelData(@NotNull MultipartFile xlsxFile) throws IOException, InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
		Map<String, Integer> map = new HashMap<>();
		map.put("update_time", 0);
		map.put("lt101_ai_lev", 1);
		map.put("fi102_ai_fl", 2);
		map.put("fi301_ai_fl", 7);
		map.put("ftn101_ai_fl", 8);
		map.put("ftn102_ai_fl", 9);
		map.put("lt201_ai_lev", 10);
		map.put("fi201_ai_fl", 11);
		map.put("fte101_ai_fl", 12);
		map.put("fi1001_ai_fl", 13);
		map.put("fi402_ai_fl", 14);

		return poiExcelParser.insertData(HmiMchnVo.class, poiExcelParser.getWorkBook(xlsxFile), map, 2, (insertObjs, sheetName) -> {
//			log.debug("insertObjs : " + insertObjs.size());
			return optiMapper.insertHmi(insertObjs);
		});
	}

	public Integer setMchnOptiExcelData(MultipartFile xlsxFile) throws InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException, IOException {
		Workbook workbook = poiExcelParser.getWorkBook(xlsxFile);
		HashMap<String, Integer> map = new HashMap<>();
		map.put("update_time", 0);
		map.put("lt101_ai_lev", 12);
		map.put("fi102_ai_fl", 18);
		map.put("lt201_ai_lev", 30);
		map.put("fi301_ai_fl", 25);
		map.put("ftn101_ai_fl", 32);
		map.put("ftn102_ai_fl", 27);
		map.put("fi201_ai_fl", 34);
		map.put("fte101_ai_fl", 35);
		map.put("fi1001_ai_fl", 42);
		map.put("fi402_ai_fl", 43);
		return poiExcelParser.insertData(HmiMchnVo.class, workbook, map, 2, (insertObjs, sheetName) -> {
//			log.debug("insertObjs : " + insertObjs.size());
			return optiMapper.insertOptiHmi(insertObjs);
		});
	}

	public List<DpthOpenVo> getDpthOpenVo(){
		return optiMapper.getDpthOpenVo();
	}

	public OptiCntrDeniphoVo lastDeniphoVo(){
		return optiMapper.lastDeniphoVo();
	}
	public List<OptiDeniVo> setOptiCntrAll(List<OptiDeniVo> vos) {
		int row = optiMapper.setOptiCntrAll(vos);
		return row>0?vos:null;
	}

	public List<Map<String, Object>> getOptiMonthCndts(String dateStr) throws ParseException {
		Calendar startDate = GregorianCalendar.getInstance();
		startDate.setTime(ISO8601Utils.parse(dateStr, new ParsePosition(0)));
		Calendar endDate = GregorianCalendar.getInstance();
		endDate.setTime(ISO8601Utils.parse(dateStr, new ParsePosition(0)));
		startDate.set(Calendar.MONTH, startDate.get(Calendar.MONTH)-1);
		startDate.set(Calendar.DATE, 1);
		endDate.set(Calendar.DATE,1);
		HashMap<String, Object> hashMap = new HashMap<>();
		hashMap.put(START_DATE, startDate.getTime());
		hashMap.put(END_DATE, endDate.getTime());
		hashMap.put(FLAG, "avg");
		return optiMapper.getOptiMonthCndts(hashMap);
	}

	public OptiCntrCndtVo getOptiCntrCndt(String startDate) throws ParseException {
		HashMap<String, Object> params = new HashMap<>();
		Date start = ISO8601Utils.parse(startDate, new ParsePosition(0));
		start.setDate(start.getDate()-1);
		Date end = ISO8601Utils.parse(startDate, new ParsePosition(0));
		params.put(START_DATE, start);
		params.put(END_DATE, end);
		return optiMapper.getOptiCntrCndt(params);
	}

    public List<Map<String, Object>> getIntlPacInpt(String startDate, String endDate, String flag) throws ParseException
	{
		return optiMapper.getIntlPacInpt(mapMaker(startDate, endDate, flag));
	}


	public List<Map<String, Object>> getIntlDeniphoTrend(String endDate, String hours) throws ParseException
	{
		return optiMapper.getIntlDeniphoTrend(endDate, hours);
	}

	public List<Map<String, Object>> getIntlPsbrTrend(String endDate, String hours) throws ParseException {
		return optiMapper.getIntlPsbrTrend(endDate, hours);
	}
	public List<Map<String,Double>> getDrvnListData(String selectDate, String time) {
		return optiMapper.getDrvnListData(selectDate, time);

	}


	public List<Map<String,Object>> getIntlBlwrOpr(String kind, String flag) {
		return optiMapper.getIntlBlwrOpr(kind, flag);
	}
	public List<Map<String,Object>> getDeniphoCntrPanelData(String selectDate, String time) {
        List<Map<String, Object>> curData = optiMapper.getDeniphoCntrPanelData(selectDate, time);
		double blwVal = optiMapper.getBlwValLast();
		return cntrPanelMake(curData, "denipho", blwVal);

	}
	public List<Map<String, Object>> cntrPanelMake(List<Map<String, Object>> curData, String type, double blwrVal){
		List<Map<String, Object>> returnList = new ArrayList<>();
		for(Map<String, Object> map : curData){
			Map<String, Object> returnMap = new HashMap<>();
			String date = (String) map.get("recd_dt");
			BigDecimal bod = (BigDecimal) map.get("bod");
			BigDecimal mlss = (BigDecimal) map.get("mlss");
			BigDecimal do_stay = (BigDecimal) map.get("do_stay");
			BigDecimal nh4 = (BigDecimal) map.get("nh4");
			double orp402a_ai_orp = bod.doubleValue();
			double mlss403a_ai_mlss = mlss.doubleValue();
			double do401c_ai_do = do_stay.doubleValue();
			double nh4_dnsty = nh4.doubleValue();
			double oxygRqrm = orp402a_ai_orp + mlss403a_ai_mlss + do401c_ai_do + nh4_dnsty;
//			double actOxyRqr = oxygRqrm * 0.93;
			double rqrAirVlm = oxygRqrm * 0.93 / 0.07 / 24;

			double orp402a_result = rqrAirVlm * (orp402a_ai_orp / oxygRqrm);
			double mlss403a_result = rqrAirVlm * (mlss403a_ai_mlss / oxygRqrm);
			double do401c_result = rqrAirVlm * (do401c_ai_do / oxygRqrm);
			double nh4_result = rqrAirVlm * (nh4_dnsty / oxygRqrm);
			double sum = orp402a_result + mlss403a_result + do401c_result + nh4_result;
			double optSum = sum;
			
//			if(type.equals("denipho")){
//				optSum = (1170 / 75) * blwrVal;
//			}else{
//				optSum = sum * 0.8;
//			}
			returnMap.put("date", date);
			returnMap.put("bod", orp402a_result);
			returnMap.put("mlss", mlss403a_result);
			returnMap.put("doStay", do401c_result);
			returnMap.put("nh4", nh4_result);
			returnMap.put("sum", sum);
			returnMap.put("optSum", optSum);

			returnList.add(returnMap);

		}

		return returnList;
	}
	public List<Map<String,Object>> getPsbrCntrPanelData(String selectDate, String time) {
		List<Map<String, Object>> curData = optiMapper.getPsbrCntrPanelData(selectDate, time);
		return cntrPanelMake(curData,"psbr",0);
	}

	public void postIntlBlwrOpr(IntlBlwrVo intlBlwrVo) {
		optiMapper.postIntlBlwrOpr(intlBlwrVo);
	}

    public List<Map<String,Object>> getMsrmInfoData() {
		return optiMapper.getMsrmInfoData();
    }

	public List<Map<String,Object>> getOptiCntrDataDenipho() {
		return optiMapper.getOptiCntrDataDenipho();
	}

	public void postOptiCntrDataDenipho(OptiCntrDataDeniphoVo optiCntrDataDeniphoVo) { optiMapper.postOptiCntrDataDenipho(optiCntrDataDeniphoVo);
	}

	public void updateOptiCntrDataDenipho(OptiCntrDataDeniphoVo optiCntrDataDeniphoVo) { optiMapper.updateOptiCntrDataDenipho(optiCntrDataDeniphoVo);
	}

	public List<Map<String,Object>> getOptiCntrDataMlss() {
		return optiMapper.getOptiCntrDataMlss();
	}

	public void postOptiCntrDataMlss(OptiCntrDataMlssVo optiCntrDataMlssVo) { optiMapper.postOptiCntrDataMlss(optiCntrDataMlssVo);
	}

	public void updateOptiCntrDataMlss(OptiCntrDataMlssVo optiCntrDataMlssVo) { optiMapper.updateOptiCntrDataMlss(optiCntrDataMlssVo);
	}

	public List<Map<String,Object>> getOptiCntrDataPac() {
		return optiMapper.getOptiCntrDataPac();
	}

	public void postOptiCntrDataPac(OptiCntrDataPacVo optiCntrDataPacVo) { optiMapper.postOptiCntrDataPac(optiCntrDataPacVo);
	}
	public void updateOptiCntrDataPac(OptiCntrDataPacVo optiCntrDataPacVo) { optiMapper.updateOptiCntrDataPac(optiCntrDataPacVo);
	}


	public List<Map<String,Object>> getOptiCntrDataPsbr() {
		return optiMapper.getOptiCntrDataPsbr();
	}

	public void postOptiCntrDataPsbr(OptiCntrDataPsbrVo optiCntrDataPsbrVo) { optiMapper.postOptiCntrDataPsbr(optiCntrDataPsbrVo);
	}
	public void updateOptiCntrDataPsbr(OptiCntrDataPsbrVo optiCntrDataPsbrVo) { optiMapper.updateOptiCntrDataPsbr(optiCntrDataPsbrVo);
	}
	public List<Map<String,Object>> getOptiCntrDataPump() {
		return optiMapper.getOptiCntrDataPump();
	}

	public void postOptiCntrDataPump(OptiCntrDataPumpVo optiCntrDataPumpVo) { optiMapper.postOptiCntrDataPump(optiCntrDataPumpVo);
	}

	public void updateOptiCntrDataPump(OptiCntrDataPumpVo optiCntrDataPumpVo) { optiMapper.updateOptiCntrDataPump(optiCntrDataPumpVo);
	}

	public List<Map<String,Object>> getOptiCntrDataPumpOrdr() {
		return optiMapper.getOptiCntrDataPumpOrdr();
	}
	public List<Map<String,Object>> getOptiCntrDataPastDenipho() {
		return optiMapper.getOptiCntrDataPastDenipho();
	}
	public List<Map<String,Object>> getOptiPumpStdData() {
		return optiMapper.getOptiPumpStdData();
	}
	public List<Map<String,Object>> getOptiDeniphoSettingData() {
		return optiMapper.getOptiDeniphoSettingData();
	}
	public List<Map<String,Object>> getOptiPumpSettingData() {
		return optiMapper.getOptiPumpSettingData();
	}
	public List<Map<String,Object>> getOptiDeniphoUseFclty() {
		return optiMapper.getOptiDeniphoUseFclty();
	}

	public List<Map<String,Object>> getThirtyMinuteMoveAvg() {
		return optiMapper.getThirtyMinuteMoveAvg();
	}
}
