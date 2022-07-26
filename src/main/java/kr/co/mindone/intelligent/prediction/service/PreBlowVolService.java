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

    public PreBlowVol lastData() {
        return preBlowMapper.lastData();
    }
}
