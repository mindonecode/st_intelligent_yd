package kr.co.mindone.intelligent.report.mapper;

import kr.co.mindone.intelligent.report.vo.RprtVo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface RprtMapper {
    List<RprtVo> getReportChartData(String startDate, String endDate, String type);

    List<RprtVo> getReportData(String startDate, String endDate);

}
