package kr.co.mindone.intelligent.prediction.service;

import kr.co.mindone.intelligent.common.util.PoiExcelParser;
import kr.co.mindone.intelligent.optimization.vo.HmiMchnVo;
import kr.co.mindone.intelligent.prediction.mapper.PreRgstDataMapper;
import kr.co.mindone.intelligent.prediction.vo.PreRgstDataVO;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Workbook;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.*;
import java.util.stream.Collectors;

@Service
@Slf4j
@AllArgsConstructor
public class PreRgstDataService {
    PreRgstDataMapper preRgstDataMapper;

    PoiExcelParser<PreRgstDataVO> poiExcelParser;
    public List<PreRgstDataVO> getPreRgstData(String startDate, String endDate, String orderParam) {
        List<PreRgstDataVO> list = preRgstDataMapper.getPreRgstData(startDate, endDate, orderParam);
        return list;
    }

    public List<PreRgstDataVO> getRgstSelectData(String startDate, String endDate, String flag) {
        List<PreRgstDataVO> list = preRgstDataMapper.getRgstSelectData(startDate, endDate, flag);
        return list;
    }

    public List<Map> getRgstNormalizaion(String startDate, String endDate, String flag, String kind) {
        List<PreRgstDataVO> rgstNormalizaionList = preRgstDataMapper.getRgstNormalizaion(startDate, endDate, flag);
        Map<String, Object> normalMap = new HashMap<>();
        Map<String, Object> clstAnlyMap = new HashMap<>();
        List<Map> normalList = new LinkedList<>();
        List<Map> clstAnlyList = new LinkedList<>();
        if (flag.equals("DeNiPho")) {
            for (PreRgstDataVO rgstDataVO : rgstNormalizaionList) {
                normalMap = preRgstDataMapper.getRgstDeNiPhoMainIngr(rgstDataVO);
                normalList.add(normalMap);
            }
        } else {
            for (PreRgstDataVO rgstDataVO : rgstNormalizaionList) {
                normalMap = preRgstDataMapper.getRgstPSBRMainIngr(rgstDataVO);
                normalList.add(normalMap);
            }
        }
        if (kind.equals("clstAnly")) {
            for (Map<String, Object> clstMap : normalList) {
                clstAnlyMap = preRgstDataMapper.rgstDgnsClstAnly(clstMap);
                clstAnlyList.add(clstAnlyMap);
            }
        }
        normalList = normalList.stream().sorted((o1, o2) -> o1.get("date").toString().compareTo(o2.get("date").toString())).collect(Collectors.toList());
        clstAnlyList = clstAnlyList.stream().sorted((o1, o2) -> o1.get("date").toString().compareTo(o2.get("date").toString())).collect(Collectors.toList());
        if (kind.equals("normal")) {
            return normalList;
        } else {
            return clstAnlyList;
        }

    }

    public Map<String, Object> rgstDgnsClstAnly(Map<String, Object> clstMap) {
        Map<String, Object> map = new HashMap<String, Object>();
        map = preRgstDataMapper.rgstDgnsClstAnly(clstMap);


        return map;
    }

    public List<PreRgstDataVO> getPrdcRgstSelectData(String startDate, String endDate, String prdcStartDate, String prdcEndDate, String flag) {
        List<PreRgstDataVO> list = preRgstDataMapper.getPrdcRgstSelectData(startDate, endDate, prdcStartDate, prdcEndDate, flag);
        return list;
    }

    public List<Map> getPrdcRgstNormalizaion(String startDate, String endDate, String prdcStartDate, String prdcEndDate, String flag, String kind) {
        List<PreRgstDataVO> rgstNormalizaionList = preRgstDataMapper.getPrdcRgstNormalizaion(startDate, endDate,prdcStartDate,prdcEndDate, flag);
        Map<String, Object> normalMap = new HashMap<>();
        Map<String, Object> clstAnlyMap = new HashMap<>();
        List<Map> normalList = new LinkedList<>();
        List<Map> clstAnlyList = new LinkedList<>();
        if (flag.equals("DeNiPho")) {
            for (PreRgstDataVO rgstDataVO : rgstNormalizaionList) {
                normalMap = preRgstDataMapper.getRgstDeNiPhoMainIngr(rgstDataVO);
                normalList.add(normalMap);
            }
        } else {
            for (PreRgstDataVO rgstDataVO : rgstNormalizaionList) {
                normalMap = preRgstDataMapper.getRgstPSBRMainIngr(rgstDataVO);
                normalList.add(normalMap);
            }
        }
        if (kind.equals("clstAnly")) {
            for (Map<String, Object> clstMap : normalList) {
                clstAnlyMap = preRgstDataMapper.rgstDgnsClstAnly(clstMap);
                clstAnlyList.add(clstAnlyMap);
            }
        }
        normalList = normalList.stream().sorted((o1, o2) -> o1.get("date").toString().compareTo(o2.get("date").toString())).collect(Collectors.toList());
        clstAnlyList = clstAnlyList.stream().sorted((o1, o2) -> o1.get("date").toString().compareTo(o2.get("date").toString())).collect(Collectors.toList());
        if (kind.equals("normal")) {
            return normalList;
        } else {
            return clstAnlyList;
        }

    }

    public int setRgstExcelData(@NotNull MultipartFile xlsxFile) throws IOException, InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
        Workbook workbook = poiExcelParser.getWorkBook(xlsxFile);
        HashMap<String, Integer> map = new HashMap<>();
        map.put("date",0);
        map.put("inlt_rain_fall",1);
        map.put("inlt_infl_flow",2);
        map.put("inlt_bod",3);
        map.put("inlt_toc",4);
        map.put("inlt_ss",5);
        map.put("inlt_tn",6);
        map.put("inlt_tp",7);
        map.put("inlt_esch_coli",8);
        map.put("rctn_drvn_fctr_bod_vlmt_load",9);
        map.put("rctn_drvn_fctr_srt",10);
        map.put("rctn_drvn_fctr_bnc_rate",11);
        map.put("rctn_drvn_fctr_wtr_tmpr",12);
        map.put("rctn_drvn_fctr_do",13);
        map.put("rctn_drvn_fctr_svi",14);
        map.put("rctn_drvn_fctr_mlss",15);
        map.put("rctn_drvn_fctr_for_artn_air_vlm",16);
        map.put("otlt_bod",17);
        map.put("otlt_toc",18);
        map.put("otlt_ss",19);
        map.put("otlt_tn",20);
        map.put("otlt_tp",21);
        map.put("otlt_esch_coli",22);
        map.put("sldg_drwn_rtrn_cncn",23);
        map.put("sldg_drwn_rtrn_vlm",24);
        map.put("sldg_drwn_srpl_sldg_pull_out",25);
        return poiExcelParser.insertData(PreRgstDataVO.class, workbook, map, 3, (insertObjs, sheetName) -> {
            for (PreRgstDataVO insertObj : insertObjs) {
                insertObj.flag=sheetName.split("_")[1];
            }
            log.debug("insertObjs : " + insertObjs.size());
            return preRgstDataMapper.insertRgstExcel(insertObjs);
        });

    }
}
