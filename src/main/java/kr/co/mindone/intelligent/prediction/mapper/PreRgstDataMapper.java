package kr.co.mindone.intelligent.prediction.mapper;


import kr.co.mindone.intelligent.prediction.vo.PreDeniphoRgstVO;
import kr.co.mindone.intelligent.prediction.vo.PreEffiRgstVO;
import kr.co.mindone.intelligent.prediction.vo.PrePsbrRgstVO;
import kr.co.mindone.intelligent.prediction.vo.PreUtilizationVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface PreRgstDataMapper {
    int insertEffiExcelSheet1(List<PreEffiRgstVO> insertObjs);
    int insertEffiExcelSheet2(List<PreEffiRgstVO> insertObjs);

    int insertDeniphoExcelSheet1(List<PreDeniphoRgstVO> insertObjs);

    int insertDeniphoExcelSheet2(List<PreDeniphoRgstVO> insertObjs);

    int insertPsbrExcelSheet1(List<PrePsbrRgstVO> insertObjs);

    int insertPsbrExcelSheet2(List<PrePsbrRgstVO> insertObjs);

    List<PrePsbrRgstVO> getPsbrSelectData(String startDate, String endDate);

    List<PreDeniphoRgstVO> getDeniphoSelectData(String startDate, String endDate);

    List<PrePsbrRgstVO> getPsbrNormalizaion(String startDate, String endDate);

    List<PreDeniphoRgstVO> getDeniphoNormalizaion(String startDate, String endDate);

    Map<String, Object> getPsbrMtrx(PrePsbrRgstVO psbrNormalizaion);

    Map<String, Object> getDeniphoMtrx(PreDeniphoRgstVO deniphoNormalizaion);

    Map<String, Object> getDeniphoCmnt(Map<String, Object> deniphoMtrxMap);

    Map<String, Object> getPsbrCmnt(Map<String, Object> psbrMtrxMap);

    Map<String, Object> getFnlcCntr(String dgnsType);

    List<PrePsbrRgstVO> getPrdcPsbrSelectData(String startDate, String endDate, String startPrdcDate, String endPrdcDate);

    List<PreDeniphoRgstVO> getPrdcDeniphoSelectData(String startDate, String endDate, String startPrdcDate, String endPrdcDate);

    List<PrePsbrRgstVO> getPrdcPsbrNormalizaion(String startDate, String endDate, String startPrdcDate, String endPrdcDate);

    List<PreDeniphoRgstVO> getPrdcDeniphoNormalizaion(String startDate, String endDate, String startPrdcDate, String endPrdcDate);


    List<PreUtilizationVO> getOnedayUtilization(String todayDate);

    List<PreUtilizationVO> getAvgWeekUtilization(String startDate);

}
