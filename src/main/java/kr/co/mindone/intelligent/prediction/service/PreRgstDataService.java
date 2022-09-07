package kr.co.mindone.intelligent.prediction.service;

import kr.co.mindone.intelligent.prediction.mapper.PreRgstDataMapper;
import kr.co.mindone.intelligent.prediction.vo.PreRgstDataVO;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@AllArgsConstructor
public class PreRgstDataService {
    PreRgstDataMapper preRgstDataMapper;
    public List<PreRgstDataVO> getPreRgstData(String startDate, String endDate, String orderParam) {
        List<PreRgstDataVO> list = preRgstDataMapper.getPreRgstData(startDate, endDate, orderParam);
        return list;
    }

    public List<PreRgstDataVO> getRgstSelectData(String startDate, String endDate, String flag) {
        List<PreRgstDataVO> list = preRgstDataMapper.getRgstSelectData(startDate, endDate, flag);
        return list;
    }
}
