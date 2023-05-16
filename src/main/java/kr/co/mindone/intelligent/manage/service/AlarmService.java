package kr.co.mindone.intelligent.manage.service;

import kr.co.mindone.intelligent.manage.mapper.AlarmMapper;
import kr.co.mindone.intelligent.manage.vo.AlarmVo;
import kr.co.mindone.intelligent.manage.vo.WorkingVo;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@AllArgsConstructor
public class AlarmService {

    AlarmMapper alarmMapper;

    //alarm
    public List<AlarmVo> getAlrmHistory() {
        return alarmMapper.getAllAlarmHistory();
    }
    public List<AlarmVo> getSearchAlrmHistory(AlarmVo alarmVo) {
        return alarmMapper.getSearchAlrmHistory(alarmVo);
    }

    public List<AlarmVo> getAlrmHistoryForPopup() {
        return alarmMapper.getAlrmHistoryForPopup();
    }

    public void updateAlrm(AlarmVo alarmVo) {
        alarmMapper.updateAlrm(alarmVo);
    }



    //working
    public List<WorkingVo> getworkingHistory(String cmmn_cd) {
        return alarmMapper.getWorkingHistory(cmmn_cd);
    }

    public void PostWorkingList(List<WorkingVo> workingVoList) {
        alarmMapper.PostWorkingList(workingVoList);
    }

    public void PostWorkingListForUpdate(List<WorkingVo> workingVoList) {
        alarmMapper.PostWorkingListForUpdate(workingVoList);
    }

	public void PostWorkingDelete(WorkingVo workingVo) {alarmMapper.PostWorkingDelete(workingVo);
	}
}
