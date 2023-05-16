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
    void PostWorkingList(List<WorkingVo> workingVo);

    void PostWorkingListForUpdate(List<WorkingVo> workingVo);

	void PostWorkingDelete(WorkingVo workingVo);
}
