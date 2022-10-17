package kr.co.mindone.intelligent.prediction.mapper;


import kr.co.mindone.intelligent.prediction.vo.PreRgstDataVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.HashMap;
import java.util.List;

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
}
