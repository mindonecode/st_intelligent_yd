package kr.co.mindone.intelligent.report.service;

import kr.co.mindone.intelligent.report.mapper.RprtMapper;
import kr.co.mindone.intelligent.report.vo.RprtVo;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;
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

    public HashMap<String, Object> getRprtData(String startDate, String endDate, String type) {
        HashMap<String, Object> rprtMap = new HashMap<>();

        rprtMap.put("rprtTagData", rprtMapper.getRprtData(startDate, endDate));
        rprtMap.put("rprtSigmaData", rprtMapper.getRprtSigmaData(endDate));

        HashMap<String, Object> rprtChartAllMap = new HashMap<>();
        rprtChartAllMap.put("chartDataInfl",rprtMapper.getRprtChartDataInfl(startDate, endDate, type));
        rprtChartAllMap.put("chartDataNewEqp",rprtMapper.getRprtChartDataNewEqp(startDate, endDate, type));
        rprtChartAllMap.put("chartDataWotVol",rprtMapper.getRprtChartDataWotVol(startDate, endDate, type));
        rprtChartAllMap.put("chartDataFrstSdmt",rprtMapper.getRprtChartDataFrstSdmt(startDate, endDate, type));
        rprtChartAllMap.put("chartDataFluxEqlt",rprtMapper.getRprtChartDataFluxEqlt(startDate, endDate, type));
        rprtChartAllMap.put("chartDataPacInpt",rprtMapper.getRprtChartDataPacInpt(startDate, endDate, type));

        rprtMap.put("rprtChartMap",rprtChartAllMap);

        Instant startTime = Instant.now();
        HashMap<String, Object> rprtCurMap = new HashMap<>();
        rprtCurMap.put("rprtCurInfl", rprtMapper.getRprtCurInfl(startDate, endDate));
        rprtCurMap.put("rprtCurNewEqp", rprtMapper.getRprtCurNewEqp(startDate, endDate));
        rprtCurMap.put("rprtCurWotVol", rprtMapper.getRprtCurWotVol(startDate, endDate));
        rprtCurMap.put("rprtCurFrstSdmt", rprtMapper.getRprtCurFrstSdmt(startDate, endDate));
        rprtCurMap.put("rprtCurFluxEqlt", rprtMapper.getRprtCurFluxEqlt(startDate, endDate));
        rprtCurMap.put("rprtCurPacInpt", rprtMapper.getRprtCurPacInpt(startDate, endDate));
        rprtMap.put("rprtCurData", rprtCurMap);
        Instant endTime = Instant.now();

        Duration duration = Duration.between(startTime, endTime); // 시작 시간과 종료 시간의 차이 계산
        long millis = duration.toMillis(); // 밀리초 단위로 변환

        System.out.println("동작 시간: " + millis + "ms");

//        rprtMap.put("rprtWithCurData", rprtMapper.getRprtCurData(startDate, endDate));


        return rprtMap;
    }
}
