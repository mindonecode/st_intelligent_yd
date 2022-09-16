package kr.co.mindone.intelligent.prediction.service;

import kr.co.mindone.intelligent.prediction.mapper.PreRgstDataMapper;
import kr.co.mindone.intelligent.prediction.vo.PreRgstDataVO;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@Slf4j
@AllArgsConstructor
public class PreRgstDataService {
    PreRgstDataMapper preRgstDataMapper;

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
}
