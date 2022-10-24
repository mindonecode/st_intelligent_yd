package kr.co.mindone.intelligent.prediction.service;


import com.google.gson.internal.bind.util.ISO8601Utils;
import kr.co.mindone.intelligent.common.base.BaseService;
import kr.co.mindone.intelligent.prediction.mapper.PreInflowMapper;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import kr.co.mindone.intelligent.prediction.vo.PreInflowVO;

import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.TimeZone;

@Service
@Slf4j
@AllArgsConstructor
public class PreInflowService extends BaseService {
    PreInflowMapper preInflowMapper;

    public List<PreInflowVO> getInflow(String time, String flag) throws ParseException {
        //log.debug("service time" + time);
        Date date = ISO8601Utils.parse(time, new ParsePosition(0));
        HashMap <String, Object> hashMap = new HashMap<>();
        hashMap.put("time", date);
        hashMap.put("flag", flag);
        return preInflowMapper.getInflow(hashMap);
    }
    public List<PreInflowVO> getInflowAll(String startDate, String endDate, String flag) throws ParseException {
        return preInflowMapper.getInflowAll(mapMaker(startDate, endDate, flag));
    }
    public PreInflowVO getLastInflow(String flag) {
        return preInflowMapper.getLastInflow(flag);
    }

    public int setInflow(PreInflowVO preInflowVO)  {
        return preInflowMapper.setInflow(preInflowVO);
    }

    public List<PreInflowVO> inflowFind(String startDate, String endDate) {
        return preInflowMapper.inflowFind(startDate, endDate);
    }
}
