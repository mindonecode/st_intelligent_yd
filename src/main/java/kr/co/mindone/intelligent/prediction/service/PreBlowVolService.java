package kr.co.mindone.intelligent.prediction.service;

import kr.co.mindone.intelligent.prediction.mapper.PreBlowMapper;
import kr.co.mindone.intelligent.prediction.vo.PreBlowVol;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@AllArgsConstructor
public class PreBlowVolService {
    PreBlowMapper preBlowMapper;

    public List<PreBlowVol> getPreBlowData(String select_date) {
        return preBlowMapper.getPreBlowData(select_date);
    }

    public PreBlowVol lastData() {
//        log.debug("lastData service");
        return preBlowMapper.lastData();
    }


    public void savePreBlowInfo(PreBlowVol preBlowVol) {
        preBlowMapper.savePreBlowInfo(preBlowVol);
    }
}
