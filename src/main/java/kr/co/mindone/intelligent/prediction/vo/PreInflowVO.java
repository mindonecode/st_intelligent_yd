package kr.co.mindone.intelligent.prediction.vo;

import java.util.Date;

public class PreInflowVO {
    public float fi102_ai_fl, FI804_AI_FL, rain_fall, snow_fall, fi201_ai_fl, lt201_ai_lev, fte101_ai_fl, fi101_ai_fl, fi301_ai_fl;
    public Date update_time;
    public int prcs_anly_infl_Id;
    public String p_fi102_ai_fl, p_fi101_ai_fl, flag;

    public Date getUpdate_time() {
        return update_time;
    }

    public void setUpdate_time(Date update_time) {
        this.update_time = update_time;
    }

}
