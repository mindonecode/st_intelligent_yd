package kr.co.mindone.intelligent.prediction.mapper;

import kr.co.mindone.intelligent.prediction.vo.PreBlowVol;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface PreBlowMapper {
    PreBlowVol lastData();

    List<PreBlowVol> getPreBlowData(String select_date);

    void savePreBlowInfo(PreBlowVol preBlowVol);
}
