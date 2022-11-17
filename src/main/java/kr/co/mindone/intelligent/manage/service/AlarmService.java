package kr.co.mindone.intelligent.manage.service;

import kr.co.mindone.intelligent.manage.mapper.AlarmMapper;
import kr.co.mindone.intelligent.manage.mapper.UserMapper;
import kr.co.mindone.intelligent.manage.vo.AlarmVo;
import kr.co.mindone.intelligent.manage.vo.CodeInfo;
import kr.co.mindone.intelligent.user.vo.UserInfo;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@AllArgsConstructor
public class AlarmService {

    AlarmMapper alarmMapper;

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


}
