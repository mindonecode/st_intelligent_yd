package kr.co.mindone.intelligent.prediction.service;


import com.google.gson.internal.bind.util.ISO8601Utils;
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
import java.util.List;
import java.util.TimeZone;

@Service
@Slf4j
@AllArgsConstructor
public class PreInflowService {
    PreInflowMapper preInflowMapper;

    public List<PreInflowVO> getInflow(String time) throws ParseException {
        //log.debug("service time" + time);
        Date date = ISO8601Utils.parse(time, new ParsePosition(0));
        return preInflowMapper.getInflow(date);}

    public int setInflow(PreInflowVO preInflowVO)  {
        return preInflowMapper.setInflow(preInflowVO);
    }

    public List<PreInflowVO> inflowFind(String startDate, String endDate) {
        List<PreInflowVO> list = preInflowMapper.inflowFind(startDate, endDate);
        return list;
    }
}
