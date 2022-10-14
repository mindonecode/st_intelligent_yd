package kr.co.mindone.intelligent.prediction.service;

import kr.co.mindone.intelligent.prediction.mapper.PreRgstDataMapper;
import kr.co.mindone.intelligent.prediction.vo.PreRgstDataVO;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@AllArgsConstructor
public class PreRgstDataService {
    PreRgstDataMapper preRgstDataMapper;

    public List<PreRgstDataVO> getPreRgstData(String startDate, String endDate, String orderParam) {
        return preRgstDataMapper.getPreRgstData(startDate, endDate, orderParam);
    }

    public List<PreRgstDataVO> getRgstSelectData(String startDate, String endDate, String flag) {
        return preRgstDataMapper.getRgstSelectData(startDate, endDate, flag);
    }

    public List<HashMap<String, Object>> getRgstNormalizaion(String startDate, String endDate, String flag, String kind) {
        List<PreRgstDataVO> rgstNormalizaionList = preRgstDataMapper.getRgstNormalizaion(startDate, endDate, flag);
        HashMap<String, Object> normalMap;
        HashMap<String, Object> clstAnlyMap;
        List<HashMap<String, Object>> normalList = new LinkedList<>();
        List<HashMap<String, Object>> clstAnlyList = new LinkedList<>();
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
            for (HashMap<String, Object> clstMap : normalList) {
                clstAnlyMap = preRgstDataMapper.rgstDgnsClstAnly(clstMap);
                clstAnlyList.add(clstAnlyMap);
            }
        }
        normalList = normalList.stream().sorted(Comparator.comparing(o -> o.get("date").toString())).collect(Collectors.toList());
        clstAnlyList = clstAnlyList.stream().sorted(Comparator.comparing(o -> o.get("date").toString())).collect(Collectors.toList());
        if (kind.equals("normal")) {
            return normalList;
        } else {
            return clstAnlyList;
        }

    }

    public HashMap<String, Object> rgstDgnsClstAnly(HashMap<String, Object> clstMap) {
        HashMap<String, Object> map;
        map = preRgstDataMapper.rgstDgnsClstAnly(clstMap);


        return map;
    }

    public List<PreRgstDataVO> getPrdcRgstSelectData(String startDate, String endDate, String prdcStartDate, String prdcEndDate, String flag) {
        return preRgstDataMapper.getPrdcRgstSelectData(startDate, endDate, prdcStartDate, prdcEndDate, flag);
    }

    public List<HashMap<String, Object>> getPrdcRgstNormalizaion(String startDate, String endDate, String prdcStartDate, String prdcEndDate, String flag, String kind) {
        List<PreRgstDataVO> rgstNormalizaionList = preRgstDataMapper.getPrdcRgstNormalizaion(startDate, endDate,prdcStartDate,prdcEndDate, flag);
        HashMap<String, Object> normalMap;
        HashMap<String, Object> clstAnlyMap;
        List<HashMap<String, Object>> normalList = new LinkedList<>();
        List<HashMap<String, Object>> clstAnlyList = new LinkedList<>();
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
            for (HashMap<String, Object> clstMap : normalList) {
                clstAnlyMap = preRgstDataMapper.rgstDgnsClstAnly(clstMap);
                clstAnlyList.add(clstAnlyMap);
            }
        }
        normalList = normalList.stream().sorted(Comparator.comparing(o -> o.get("date").toString())).collect(Collectors.toList());
        clstAnlyList = clstAnlyList.stream().sorted(Comparator.comparing(o -> o.get("date").toString())).collect(Collectors.toList());
        if (kind.equals("normal")) {
            return normalList;
        } else {
            return clstAnlyList;
        }

    }
}
