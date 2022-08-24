package kr.co.mindone.intelligent.prediction.service;

import kr.co.mindone.intelligent.prediction.mapper.PreSettlingMapper;
import kr.co.mindone.intelligent.prediction.vo.PreSettling;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@AllArgsConstructor
public class PreSettlingService {
    PreSettlingMapper preSettlingMapper;

    public List<PreSettling> getSettlingData(String select_date) {
        List<PreSettling> list = preSettlingMapper.getSettlingData(select_date);
        return list;
    }

    public void setSettlingData(PreSettling preSettling) {
        preSettlingMapper.setSettlingData(preSettling);
    }

    public List<PreSettling> settlingFind(String startDate, String endDate, String orderParam) {
        List<PreSettling> list = preSettlingMapper.settlingFind(startDate, endDate, orderParam);
        return list;
    }
}
