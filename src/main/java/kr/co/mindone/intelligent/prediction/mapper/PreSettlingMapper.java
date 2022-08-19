package kr.co.mindone.intelligent.prediction.mapper;

import kr.co.mindone.intelligent.prediction.vo.PreSettling;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface PreSettlingMapper {
    List<PreSettling> getSettlingData(String select_date);

    void setSettlingData(PreSettling preSettling);

    List<PreSettling> settlingFind(String startDate, String endDate, String orderParam);
}
