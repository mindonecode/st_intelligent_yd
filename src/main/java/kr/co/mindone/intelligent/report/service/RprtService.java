package kr.co.mindone.intelligent.report.service;

import kr.co.mindone.intelligent.report.mapper.RprtMapper;
import kr.co.mindone.intelligent.report.vo.RprtVo;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;

@Slf4j
@Service
@AllArgsConstructor
public class RprtService {
    RprtMapper rprtMapper;

    public List<RprtVo> getReportData(String startDate, String endDate) {
        return rprtMapper.getReportData(startDate,endDate);
    }

    public List<RprtVo> getReportChartData(String startDate, String endDate, String type) {
        return rprtMapper.getReportChartData(startDate,endDate,type);
    }

    public Map<String, Object> getRprtData(String startDate, String endDate, String type) {
        Map<String, Object> rprtMap = new HashMap<>();
        Map<String, BigDecimal> rprtSigmaData = rprtMapper.getRprtSigmaData(endDate);
        rprtMap.put("rprtTagData", rprtMapper.getRprtData(startDate, endDate));
        rprtMap.put("rprtSigmaData", rprtSigmaData);

        Map<String, Object> rprtChartAllMap = new HashMap<>();
        rprtChartAllMap.put("chartDataInfl",rprtMapper.getRprtChartDataInfl(startDate, endDate, type));
        rprtChartAllMap.put("chartDataNewEqp",rprtMapper.getRprtChartDataNewEqp(startDate, endDate, type));
        rprtChartAllMap.put("chartDataWotVol",rprtMapper.getRprtChartDataWotVol(startDate, endDate, type));
        rprtChartAllMap.put("chartDataFrstSdmt",rprtMapper.getRprtChartDataFrstSdmt(startDate, endDate, type));
        rprtChartAllMap.put("chartDataFluxEqlt",rprtMapper.getRprtChartDataFluxEqlt(startDate, endDate, type));
        rprtChartAllMap.put("chartDataPacInpt",rprtMapper.getRprtChartDataPacInpt(startDate, endDate, type));

        rprtMap.put("rprtChartMap",rprtChartAllMap);

        Map<String, List<Map<String,BigDecimal>>> rprtCurMap = new HashMap<>();
        rprtCurMap.put("rprtCurInfl", rprtMapper.getRprtCurInfl(startDate, endDate));
        rprtCurMap.put("rprtCurNewEqp", rprtMapper.getRprtCurNewEqp(startDate, endDate));
        rprtCurMap.put("rprtCurWotVol", rprtMapper.getRprtCurWotVol(startDate, endDate));
        rprtCurMap.put("rprtCurFrstSdmt", rprtMapper.getRprtCurFrstSdmt(startDate, endDate));
        rprtCurMap.put("rprtCurFluxEqlt", rprtMapper.getRprtCurFluxEqlt(startDate, endDate));
        rprtCurMap.put("rprtCurPacInpt", rprtMapper.getRprtCurPacInpt(startDate, endDate));
//        rprtMap.put("rprtCurData", rprtCurMap);
        List<Map<String, BigDecimal>> mergeCurList = mergeListElements(rprtCurMap);
        List<String> keyList = extractUniquePrefixes(rprtSigmaData);

        Map<String, Integer> abnrData = abnrList(mergeCurList, rprtSigmaData, keyList);

        rprtMap.put("getAbnrData", abnrData);
        return rprtMap;
    }
    public List<Map<String, BigDecimal>> mergeListElements(Map<String, List<Map<String, BigDecimal>>> map) {
        List<Map<String, BigDecimal>> mergedList = new ArrayList<>();

        // 모든 요소의 값을 병합하여 mergedList에 추가
        for (Object value : map.values()) {
            if (value instanceof List) {
                List<?> list = (List<?>) value;
                for (Object obj : list) {
                    if (obj instanceof Map) {
                        @SuppressWarnings("unchecked")
                        Map<String, BigDecimal> mapValue = (Map<String, BigDecimal>) obj;
                        mergedList.add(mapValue);
                    }
                }
            }
        }

        return mergedList;
    }

    public List<String> extractUniquePrefixes(Map<String, BigDecimal> map) {
        Set<String> prefixSet = new HashSet<>();

        for (String key : map.keySet()) {
            int lastIndex = key.lastIndexOf('_');
            if (lastIndex != -1) {
                String prefix = key.substring(0, lastIndex);
                prefixSet.add(prefix);
            }
        }

        return new ArrayList<>(prefixSet);
    }
    public Map<String, Double> retrunVal(Double avg, Double sigma){
        Map<String, Double> retrunMap = new HashMap<>();
        retrunMap.put("upper", avg + sigma*3);
        retrunMap.put("lower", avg - sigma*3);

        return retrunMap;
    }
    public Map<String, Integer> abnrList(List<Map<String, BigDecimal>> curList, Map<String, BigDecimal> sigmaData, List<String> keyList) {
        Map<String, Integer> returnMap = new HashMap<>();
        for (String key : keyList) {
            int count = 0;
            try {
                BigDecimal avgBigDecimal = sigmaData.get(key.concat("_avg"));
                BigDecimal sigmaBigDecimal = sigmaData.get(key.concat("_stddev"));

                if (avgBigDecimal != null && sigmaBigDecimal != null) {
                    double avg = avgBigDecimal.doubleValue();
                    double sigma = sigmaBigDecimal.doubleValue();

                    double upper = avg + sigma * 3;
                    double lower = avg - sigma * 3;

                    for (Map<String, BigDecimal> cur : curList) {
                        BigDecimal valueBigDecimal = cur.get(key);
                        if (valueBigDecimal != null) {
                            double value = valueBigDecimal.doubleValue();
                            if (value < lower || value > upper) {
                                count++;
                            }
                        }
                    }
                    returnMap.put(key, count);
                }
            } catch (NullPointerException | ClassCastException e) {
                System.out.println(e);
            }
        }
        return returnMap;
    }
}
