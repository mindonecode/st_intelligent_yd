package kr.co.mindone.intelligent.prediction.mapper;


import kr.co.mindone.intelligent.prediction.vo.PreRgstDataVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface PreRgstDataMapper {
    List<PreRgstDataVO> getPreRgstData(String startDate, String endDate, String orderParam);

    List<PreRgstDataVO> getPrdcRgstData(String startDate, String endDate, String flag);
}
