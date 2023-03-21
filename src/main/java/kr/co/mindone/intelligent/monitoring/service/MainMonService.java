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

    private String dateFommeterTool(String nowDate, int mCnt){

        LocalDate localDate = LocalDate.parse(nowDate, DateTimeFormatter.ISO_DATE);

        return localDate.minusDays(mCnt-1).toString();
    }

    public HashMap<String, Object> getInltSdmnData(String nowDate) {
        HashMap<String, Object> inltSdmnMap = new HashMap<>();
        inltSdmnMap.put("wtgPmdayData", mainMonMapper.wtgPmdayData(nowDate, nowDate));
        inltSdmnMap.put("ttpmpPowerData15", mainMonMapper.ttpmpPowerData(dateFommeterTool(nowDate, 16), dateFommeterTool(nowDate, 2)));
        inltSdmnMap.put("ttpmpPowerData30", mainMonMapper.ttpmpPowerData(dateFommeterTool(nowDate, 31), dateFommeterTool(nowDate, 2)));

        return inltSdmnMap;
    }

    public HashMap<String, Object> getDstrTankData(String nowDate) {
        HashMap<String, Object> dstrTankMap = new HashMap<>();
        dstrTankMap.put("pumpWtrDpthData", mainMonMapper.getPumpWtrDpth());
        dstrTankMap.put("flowTankInflData",mainMonMapper.getFlowTankInflData(dateFommeterTool(nowDate, 16), dateFommeterTool(nowDate, 2)));
        dstrTankMap.put("depthWaterData", mainMonMapper.getDepthWaterData());
        return dstrTankMap;

    }

    public HashMap<String, Object> getFlowCntrTankData(String nowDate) {
        HashMap<String, Object> flowCntrTankMap = new HashMap<>();

        flowCntrTankMap.put("flowTankInflData", mainMonMapper.getFlowTankInflData(dateFommeterTool(nowDate, 31), dateFommeterTool(nowDate, 2)));
        flowCntrTankMap.put("inflVlmData", mainMonMapper.getinflVlmData(dateFommeterTool(nowDate, 16), dateFommeterTool(nowDate, 2)));

        return flowCntrTankMap;
    }

    public HashMap<String, Object> getPrmrClrfData(String nowDate) {
        HashMap<String, Object> prmrClrfMap = new HashMap<>();

        prmrClrfMap.put("flowTankInflData", mainMonMapper.getFlowTankInflData(dateFommeterTool(nowDate, 31), dateFommeterTool(nowDate, 2)));
        prmrClrfMap.put("bypassData", mainMonMapper.getBypassData(dateFommeterTool(nowDate, 16), dateFommeterTool(nowDate, 2)));

        return prmrClrfMap;

    }

    public HashMap<String, Object> getPumpWtrDepth(String nowDate) {
        HashMap<String, Object> pumpWtrDepthMap = new HashMap<>();

        pumpWtrDepthMap.put("pumpWtrDpthData", mainMonMapper.getPumpWtrDpth());

        return pumpWtrDepthMap;
    }

    public HashMap<String, Object> getMainChartData(String nowDate) {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("tmsData", mainMonMapper.getTmsData());
        hashMap.put("dailyInflowData", mainMonMapper.getDailyInflow(dateFommeterTool(nowDate, 16), dateFommeterTool(nowDate, 2)));
        hashMap.put("enrgyCnsmpData", mainMonMapper.getEnrgyCnsmp(dateFommeterTool(nowDate, 2), dateFommeterTool(nowDate, 2)));
        hashMap.put("prcsEfcData", mainMonMapper.getPrcsEfc());
        hashMap.put("avgThrghData", mainMonMapper.getAvgThrghData(dateFommeterTool(nowDate, 8), dateFommeterTool(nowDate, 2)));

        return hashMap;
    }
}
