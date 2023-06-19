package kr.co.mindone.intelligent.manage.mapper;

import kr.co.mindone.intelligent.manage.vo.AlarmVo;
import kr.co.mindone.intelligent.manage.vo.WorkingVo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface AlarmMapper {

    List<AlarmVo> getAllAlarmHistory();
    List<AlarmVo> getAlrmHistoryForPopup();
    List<AlarmVo> getSearchAlrmHistory(AlarmVo alarmVo);
    void updateAlrm(AlarmVo alarmVo);


    List<WorkingVo> getWorkingHistory(String cmmn_cd);

    void postWorkingUpdate(WorkingVo workingVo);

	void postWorkingDelete(WorkingVo workingVo);

	void postWorking(WorkingVo workingVo);

    List<AlarmVo> getAlrmHistoryForPopupInterval(String select_date);
}
