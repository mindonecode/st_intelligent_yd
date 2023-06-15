package kr.co.mindone.intelligent.report.mapper;

import kr.co.mindone.intelligent.report.vo.RprtVo;
import org.apache.ibatis.annotations.Mapper;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Mapper
public interface RprtMapper {
    List<RprtVo> getReportChartData(String startDate, String endDate, String type);

    List<RprtVo> getReportData(String startDate, String endDate);

    Map<String, Double> getRprtData(String startDate, String endDate);

    Map<String, BigDecimal> getRprtSigmaData(String endDate);

    List<Map<String, Double>> getRprtChartData(String startDate, String endDate, String type);

    List<Map<String, Object>> getRprtChartDataInfl(String startDate, String endDate, String type);

    List<Map<String, Object>> getRprtChartDataNewEqp(String startDate, String endDate, String type);

    List<Map<String, Object>> getRprtChartDataWotVol(String startDate, String endDate, String type);

    List<Map<String, Object>> getRprtChartDataFrstSdmt(String startDate, String endDate, String type);

    List<Map<String, Object>> getRprtChartDataFluxEqlt(String startDate, String endDate, String type);

    List<Map<String, Object>> getRprtChartDataPacInpt(String startDate, String endDate, String type);

    List<Map<String, BigDecimal>> getRprtCurInfl(String startDate, String endDate);

    List<Map<String, BigDecimal>> getRprtCurNewEqp(String startDate, String endDate);

    List<Map<String, BigDecimal>> getRprtCurWotVol(String startDate, String endDate);

    List<Map<String, BigDecimal>> getRprtCurFrstSdmt(String startDate, String endDate);

    List<Map<String, BigDecimal>> getRprtCurFluxEqlt(String startDate, String endDate);

    List<Map<String, BigDecimal>> getRprtCurPacInpt(String startDate, String endDate);

    List<Map<String, Double>> getRprtCurData(String startDate, String endDate);
}
