package kr.co.mindone.intelligent.prediction.mapper;


import kr.co.mindone.intelligent.prediction.vo.PreRgstDataVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface PreRgstDataMapper {
    List<PreRgstDataVO> getPreRgstData(String startDate, String endDate, String orderParam);


    List<PreRgstDataVO> getRgstSelectData(String startDate, String endDate, String flag);

    List<PreRgstDataVO> getRgstNormalizaion(String startDate, String endDate, String flag);

    Map<String, Object> getRgstDeNiPhoMainIngr(PreRgstDataVO rgstDataVO);

    Map<String, Object> getRgstPSBRMainIngr(PreRgstDataVO rgstDataVO);

    Map<String, Object> rgstDgnsClstAnly(Map<String, Object> clstMap);

    List<PreRgstDataVO> getPrdcRgstSelectData(String startDate, String endDate, String prdcStartDate, String prdcEndDate, String flag);

    List<PreRgstDataVO> getPrdcRgstNormalizaion(String startDate, String endDate, String prdcStartDate, String prdcEndDate, String flag);

    int insertRgstExcel(List<PreRgstDataVO> insertObjs);
}
