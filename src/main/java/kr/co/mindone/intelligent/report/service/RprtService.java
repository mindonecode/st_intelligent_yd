package kr.co.mindone.intelligent.report.service;

import kr.co.mindone.intelligent.report.mapper.RprtMapper;
import kr.co.mindone.intelligent.report.vo.RprtVo;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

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
}
