package kr.co.mindone.intelligent.prediction.vo;

import java.util.Date;

public class PreInflowVO {
    public float fi102_ai_fl, FI804_AI_FL, rain_fall, snow_fall;
    public Date update_time;
    public int prcs_anly_infl_Id;
    public String P_FI102_AI_FL, P_FI101_AI_FL, flag;

    public Date getUpdate_time() {
        return update_time;
    }

    public void setUpdate_time(Date update_time) {
        this.update_time = update_time;
    }

}
