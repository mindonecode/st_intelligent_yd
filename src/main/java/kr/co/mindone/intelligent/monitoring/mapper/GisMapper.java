package kr.co.mindone.intelligent.monitoring.mapper;

import kr.co.mindone.intelligent.monitoring.vo.GisCustomerVo;
import kr.co.mindone.intelligent.monitoring.vo.GisManholeVo;
import kr.co.mindone.intelligent.monitoring.vo.GisPipeVo;
import org.apache.ibatis.annotations.Mapper;

import java.util.HashMap;
import java.util.List;

@Mapper
public interface GisMapper {

    List<GisManholeVo> getGisManHole();
    List<GisPipeVo> getGisPipe();
    List<GisCustomerVo> getGisCustomer();

    void inputGisManholeInfo(List<HashMap<String,Object>> list);
    void inputGisPipeInfo(List<HashMap<String,Object>> list);
    void inputGisCustomerInfo(List<HashMap<String,Object>> list);


}
