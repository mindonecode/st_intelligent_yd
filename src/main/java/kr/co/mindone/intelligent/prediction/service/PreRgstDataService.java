package kr.co.mindone.intelligent.prediction.service;

import kr.co.mindone.intelligent.prediction.mapper.PreRgstDataMapper;
import kr.co.mindone.intelligent.prediction.vo.PreRgstDataVO;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

    public List<Map<String, String>> getRgstNormalizaion(String startDate, String endDate, String flag) {
        List<PreRgstDataVO> rgstNormalizaionList = preRgstDataMapper.getRgstNormalizaion(startDate, endDate, flag);
        Map<String, String> map = new HashMap<String,String>();
        List list = new ArrayList<Object>();
        if(flag.equals("DeNiPho")){
            for(PreRgstDataVO rgstDataVO : rgstNormalizaionList) {
                map = preRgstDataMapper.getRgstDeNiPhoMainIngr(rgstDataVO);
                list.add(map);
            }

        } else{
            for(PreRgstDataVO rgstDataVO : rgstNormalizaionList) {
                map = preRgstDataMapper.getRgstPSBRMainIngr(rgstDataVO);
                list.add(map);
            }

        }
        return list;
    }

    public Map<String, Object> rgstDgnsClstAnly(Map<String, Object> clstMap) {
        Map<String, Object> map = new HashMap<String,Object>();
        map = preRgstDataMapper.rgstDgnsClstAnly(clstMap);


        return map;
    }

    public List<PreRgstDataVO> getPrdcRgstData(String startDate, String endDate,String flag) {
        List<PreRgstDataVO> list = preRgstDataMapper.getPrdcRgstData(startDate, endDate, flag);
        return list;
    }

}
