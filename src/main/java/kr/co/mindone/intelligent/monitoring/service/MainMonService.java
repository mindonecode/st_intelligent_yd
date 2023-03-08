package kr.co.mindone.intelligent.monitoring.service;

import kr.co.mindone.intelligent.monitoring.mapper.MainMonMapper;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;

@Service
@Slf4j
@AllArgsConstructor
public class MainMonService {
    MainMonMapper mainMonMapper;

    public HashMap<String, Object> getInflMntrData(String nowDate) {
        LocalDate localDate = LocalDate.parse(nowDate, DateTimeFormatter.ISO_DATE);
        LocalDate localDateD15 = localDate.minusDays(14);
        LocalDate localDateD30 = localDate.minusDays(29);
        String d15Date = localDateD15.toString();
        String d30Date = localDateD30.toString();

        HashMap<String, Object> inflMntrMap = new HashMap<>();

        inflMntrMap.put("wtgPmdayData", mainMonMapper.wtgPmdayData(nowDate, nowDate));
        inflMntrMap.put("ttpmpPowerData15", mainMonMapper.ttpmpPowerData(d15Date, nowDate));
        inflMntrMap.put("ttpmpPowerData30", mainMonMapper.ttpmpPowerData(d30Date, nowDate));

        return inflMntrMap;
    }

    public HashMap<String, Object> getDstrTankData(String nowDate) {
        LocalDate localDate = LocalDate.parse(nowDate, DateTimeFormatter.ISO_DATE);
        LocalDate localDateD15 = localDate.minusDays(14);
        String d15Date = localDateD15.toString();

        HashMap<String, Object> dstrTankMap = new HashMap<>();
        dstrTankMap.put("get1stClrfInflData",mainMonMapper.get1stClrfInflData(d15Date, nowDate));
        dstrTankMap.put("getFlowAdjsTankInflData",mainMonMapper.getFlowAdjsTankInflData(d15Date, nowDate));

        return dstrTankMap;

    }
}
