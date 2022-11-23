package kr.co.mindone.intelligent.prediction.mapper;


import kr.co.mindone.intelligent.prediction.vo.PreDeniphoRgstVO;
import kr.co.mindone.intelligent.prediction.vo.PrePsbrRgstVO;
import kr.co.mindone.intelligent.prediction.vo.PreRgstDataVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Mapper
public interface PreRgstDataMapper {
    List<PreRgstDataVO> getPreRgstData(String startDate, String endDate, String orderParam);

    List<PreRgstDataVO> getRgstSelectData(String startDate, String endDate, String flag);

    List<PreRgstDataVO> getRgstNormalizaion(String startDate, String endDate, String flag);

    HashMap<String, Object> getRgstDeNiPhoMainIngr(PreRgstDataVO rgstDataVO);

    HashMap<String, Object> getRgstPSBRMainIngr(PreRgstDataVO rgstDataVO);

    HashMap<String, Object> rgstDgnsClstAnly(HashMap<String, Object> clstMap);

    List<PreRgstDataVO> getPrdcRgstSelectData(String startDate, String endDate, String prdcStartDate, String prdcEndDate, String flag);

    List<PreRgstDataVO> getPrdcRgstNormalizaion(String startDate, String endDate, String prdcStartDate, String prdcEndDate, String flag);

    int insertRgstExcel(List<PreRgstDataVO> insertObjs);
    int insertDeniphoExcel(List<PreDeniphoRgstVO> insertObjs);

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

    List<Map<String, Object>> getFnlcCntr();

    List<PrePsbrRgstVO> getPrdcPsbrSelectData(String startDate, String endDate, String startPrdcDate, String endPrdcDate);

    List<PreDeniphoRgstVO> getPrdcDeniphoSelectData(String startDate, String endDate, String startPrdcDate, String endPrdcDate);

    List<PrePsbrRgstVO> getPrdcPsbrNormalizaion(String startDate, String endDate, String startPrdcDate, String endPrdcDate);

    List<PreDeniphoRgstVO> getPrdcDeniphoNormalizaion(String startDate, String endDate, String startPrdcDate, String endPrdcDate);

    Map<String, Object> getPrdcPsbrMtrx(PrePsbrRgstVO psbrNormalizaion);

    Map<String, Object> getPrdcDeniphoMtrx(PreDeniphoRgstVO deniphoNormalizaion);

    Map<String, Object> getPrdcDeniphoCmnt(Map<String, Object> deniphoMtrxMap);

    Map<String, Object> getPrdcPsbrCmnt(Map<String, Object> psbrMtrxMap);
}
