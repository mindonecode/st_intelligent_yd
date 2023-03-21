package kr.co.mindone.intelligent.report.mapper;

import kr.co.mindone.intelligent.report.vo.RprtVo;
import org.apache.ibatis.annotations.Mapper;

import java.util.HashMap;
import java.util.List;

@Mapper
public interface RprtMapper {
    List<RprtVo> getReportChartData(String startDate, String endDate, String type);

    List<RprtVo> getReportData(String startDate, String endDate);

    HashMap<String, Double> getRprtData(String startDate, String endDate);

    HashMap<String, Double> getRprtSigmaData(String endDate);

    List<HashMap<String, Double>> getRprtChartData(String startDate, String endDate, String type);

    List<HashMap<String, Object>> getRprtChartDataInfl(String startDate, String endDate, String type);

    List<HashMap<String, Object>> getRprtChartDataNewEqp(String startDate, String endDate, String type);

    List<HashMap<String, Object>> getRprtChartDataWotVol(String startDate, String endDate, String type);

    List<HashMap<String, Object>> getRprtChartDataFrstSdmt(String startDate, String endDate, String type);

    List<HashMap<String, Object>> getRprtChartDataFluxEqlt(String startDate, String endDate, String type);

    List<HashMap<String, Object>> getRprtChartDataPacInpt(String startDate, String endDate, String type);

    List<HashMap<String, Double>> getRprtCurInfl(String startDate, String endDate);

    List<HashMap<String, Double>> getRprtCurNewEqp(String startDate, String endDate);

    List<HashMap<String, Double>> getRprtCurWotVol(String startDate, String endDate);

    List<HashMap<String, Double>> getRprtCurFrstSdmt(String startDate, String endDate);

    List<HashMap<String, Double>> getRprtCurFluxEqlt(String startDate, String endDate);

    List<HashMap<String, Double>> getRprtCurPacInpt(String startDate, String endDate);

    List<HashMap<String, Double>> getRprtCurData(String startDate, String endDate);
}
