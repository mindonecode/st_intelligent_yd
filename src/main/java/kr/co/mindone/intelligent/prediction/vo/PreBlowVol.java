package kr.co.mindone.intelligent.prediction.vo;

import java.util.Date;

public class PreBlowVol {
    public double fi1001_ai_fl, fi402_ai_fl, fi401a_ai_fl, fi401b_ai_fl, fi401ac_ai_fl, fi401d_ai_fl, do401a_ai_do, do401b_ai_do, do401c_ai_do, do401d_ai_do, orp402a_ai_orp, orp402b_ai_orp,orp402c_ai_orp, mlss403a_ai_mlss,mlss403b_ai_mlss;
    public Date date_time;
    public int flag;
    public String p_fi1001_ai_fl, p_fi402_ai_fl;

    @Override
    public String toString() {
        return "PreBlowVol{" +
                "fi1001_ai_fl=" + fi1001_ai_fl +
                ", fi402_ai_fl=" + fi402_ai_fl +
                ", fi401a_ai_fl=" + fi401a_ai_fl +
                ", fi401b_ai_fl=" + fi401b_ai_fl +
                ", fi401ac_ai_fl=" + fi401ac_ai_fl +
                ", fi401d_ai_fl=" + fi401d_ai_fl +
                ", do401a_ai_do=" + do401a_ai_do +
                ", do401b_ai_do=" + do401b_ai_do +
                ", do401c_ai_do=" + do401c_ai_do +
                ", do401d_ai_do=" + do401d_ai_do +
                ", orp402a_ai_orp=" + orp402a_ai_orp +
                ", orp402b_ai_orp=" + orp402b_ai_orp +
                ", orp402c_ai_orp=" + orp402c_ai_orp +
                ", mlss403a_ai_mlss=" + mlss403a_ai_mlss +
                ", mlss403b_ai_mlss=" + mlss403b_ai_mlss +
                ", date_time=" + date_time +
                ", flag=" + flag +
                ", p_fi1001_ai_fl='" + p_fi1001_ai_fl + '\'' +
                ", p_fi402_ai_fl='" + p_fi402_ai_fl + '\'' +
                '}';
    }
}
