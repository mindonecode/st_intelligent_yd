package kr.co.mindone.intelligent.optimization.service;

import com.google.gson.internal.bind.util.ISO8601Utils;
import kr.co.mindone.intelligent.common.util.PoiExcelParser;
import kr.co.mindone.intelligent.monitoring.vo.MonPacInptVo;
import kr.co.mindone.intelligent.optimization.mapper.OptiMapper;
import kr.co.mindone.intelligent.optimization.vo.*;
import kr.co.mindone.intelligent.prediction.mapper.PreInflowMapper;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Workbook;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

@Slf4j
@Service
@AllArgsConstructor
public class OptiService {
	OptiMapper optiMapper;
	PreInflowMapper preInflowMapper;
	PoiExcelParser poiExcelParser;

	public List<OptiPumpVo> getOptiPump() {
		return optiMapper.getOptiPump();
	}

	public List<OptiWattVo> getOptiWatt(String startDate, String endDate, String flag) throws ParseException {
		HashMap<String, Object> params = new HashMap<>();
		Date start = ISO8601Utils.parse(startDate, new ParsePosition(0));
		Date end = ISO8601Utils.parse(endDate, new ParsePosition(0));
		params.put("startDate", start);
		params.put("endDate", end);
		params.put("flag", flag);
		return optiMapper.getOptiWatt(params);
	}

	public List<AnlyPsbrStatVo> getPsbrStat(String startDate, String endDate, String flag) throws ParseException {
		return optiMapper.getPsbrStat(mapMaker(startDate, endDate, flag));
	}

	public OptiDeniVo getOptiDenipho() {
		return optiMapper.getOptiDenipho();
	}

	public OptiPsbrVo getOptiPsbr() {
		return optiMapper.getOptiPsbr();
	}

	public List<OptiRtrnVo> getOptiRtrns(String startDate, String endDate, String flag) throws ParseException {
		return optiMapper.getOptiRtrns(mapMaker(startDate, endDate, flag));
	}

	public List<OptiUseMlssVo> getOptiUseMlss() {
		return optiMapper.getOptiUseMlss();
	}

	public OptiCntrCndtVo getOptiCntrCndt() {
		return optiMapper.getOptiCntrCndt();
	}

	public List<OptiCntrCndtVo> getOptiCntrCndts(String startDate, String endDate) throws ParseException {
		HashMap<String, Object> params = new HashMap<>();
		Date start = ISO8601Utils.parse(startDate, new ParsePosition(0));
		Date end = ISO8601Utils.parse(endDate, new ParsePosition(0));
		params.put("startDate", start);
		params.put("endDate", end);
		return optiMapper.getOptiCntrCndts(params);
	}
	public List<HmiMchnVo> getOptiSample(String startDate, String endDate, String flag) throws ParseException {
		return optiMapper.getHmiSample(mapMaker(startDate, endDate, flag));
	}
	public List<MonPacInptVo> getPacInpt(String startDate, String endDate, String flag) throws ParseException {
		return optiMapper.getPacInpt(mapMaker(startDate, endDate, flag));
	}

	public List<OptiCntrPacPumpVo> getOptiCntrPacPump() {
		return optiMapper.getOptiCntrPacPump();
	}

	public OptiMchnDataVo getMchnData(String startDate, String endDate) throws ParseException {
		Date start = ISO8601Utils.parse(startDate, new ParsePosition(0));
		Date end = ISO8601Utils.parse(endDate, new ParsePosition(0));
		HashMap<String, Object> hashMap = new HashMap<>();
		hashMap.put("startDate", start);
		hashMap.put("endDate", end);
		return optiMapper.getMchnData(hashMap);
	}

	public int setMchnHmiExcelData(@NotNull MultipartFile xlsxFile) throws IOException, InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
		Workbook workbook = poiExcelParser.getWorkBook(xlsxFile);
		HashMap<String, Integer> map = new HashMap<>();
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

		return poiExcelParser.insertData(workbook, map, 2, new OptiServiceInterface() {
			public <T> int callBackInsert(List<HmiMchnVo> insertObjs) {
				log.debug("insertObjs : "+insertObjs.size());
				return optiMapper.insertHmi(insertObjs);
			}
		});
	}

	private HashMap<String, Object> mapMaker(String startDate, String endDate, String flag) throws ParseException {
		Date start = ISO8601Utils.parse(startDate, new ParsePosition(0));
		Date end = ISO8601Utils.parse(endDate, new ParsePosition(0));
		HashMap<String, Object> hashMap = new HashMap<>();
		hashMap.put("startDate", start);
		hashMap.put("endDate", end);
		hashMap.put("flag", flag);
		return hashMap;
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
		return poiExcelParser.insertData(workbook, map, 2, new OptiServiceInterface() {
			public <T> int callBackInsert(List<HmiMchnVo> insertObjs) {
				return optiMapper.insertOptiHmi(insertObjs);
			}
		});
	}
}
