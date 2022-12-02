package kr.co.mindone.intelligent.monitoring.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;

@ApiModel(value = "하수처리시설 진동센서 테이블", description = "prcs_anly_vbrt Domain Class")
public class MonVbrtVo {

        @ApiModelProperty(value = "하수처리시설 진동센서 아이디")
        public int prcs_anly_vbrt_id;
        @ApiModelProperty(value = "하수처리시설 진동 시간")
        public Date update_time;
        @ApiModelProperty(value = "태그정보 Flag")
        public String flag;
        @ApiModelProperty(value = "PSBR반응조 송풍기A 진동값")
        public double m1002a_ai_kx;
        @ApiModelProperty(value = "PSBR반응조 송풍기B 진동값")
        public double m1002b_ai_kx;
        @ApiModelProperty(value = "PSBR반응조 잉여슬러지펌프A 진동값")
        public double m1007a_ai_kx;
        @ApiModelProperty(value = "PSBR반응조 잉여슬럼지펌프B 진동값")
        public double m1007b_ai_kx;
        @ApiModelProperty(value = "분뇨종합처리기 감속기A 진동값")
        public double m1201a_ai_kx;
        @ApiModelProperty(value = "분뇨종합처리기 감속기B 진동값")
        public double m1201b_ai_kx;
        @ApiModelProperty(value = "분뇨처리 송풍기A 진동값")
        public double m1207a_ai_kx;
        @ApiModelProperty(value = "분뇨처리 송풍기B 진동값")
        public double m1207b_ai_kx;
        @ApiModelProperty(value = "DeNiPho 송풍기A 진동값")
        public double m405a_ai_kx;
        @ApiModelProperty(value = "DeNiPho 송풍기A 진동값")
        public double m405b_ai_kx;
        @ApiModelProperty(value = "최종침전지 반송슬러지 펌프A 진동값")
        public double m505a_ai_kx;
        @ApiModelProperty(value = "최종침전지 반송슬러지 펌프B 진동값")
        public double m505b_ai_kx;
        @ApiModelProperty(value = "슬러지 탈수기A 진동값")
        public double m805a_ai_kx;
        @ApiModelProperty(value = "슬러지 탈수기b 진동값")
        public double m805b_ai_kx;
        @ApiModelProperty(value = "슬러지 농축기A 진동값")
        public double m820a_ai_kx;
        @ApiModelProperty(value = "슬러지 농축기B 진동값")
        public double m820b_ai_kx;
        public double m1002a_ai_pvy;
        public double m1002a_ai_pvz;
        public double m1002a_ai_rax;
        public double m1002a_ai_ray;
        public double m1002a_ai_raz;
        public double m1002b_ai_pvx;
        public double m1002b_ai_pvy;
        public double m1002b_ai_pvz;
        public double m1002b_ai_rax;
        public double m1002b_ai_ray;
        public double m1002b_ai_raz;
        public double m1007a_ai_pvx;
        public double m1007a_ai_pvy;
        public double m1007a_ai_pvz;
        public double m1007a_ai_rax;
        public double m1007a_ai_ray;
        public double m1007a_ai_raz;
        public double m1007b_ai_pvx;
        public double m1007b_ai_pvy;
        public double m1007b_ai_pvz;
        public double m1007b_ai_rax;
        public double m1007b_ai_ray;
        public double m1007b_ai_raz;
        public double m1201a_ai_pvx;
        public double m1201a_ai_pvy;
        public double m1201a_ai_pvz;
        public double m1201a_ai_rax;
        public double m1201a_ai_ray;
        public double m1201a_ai_raz;
        public double m1201b_ai_pvx;
        public double m1201b_ai_pvy;
        public double m1201b_ai_pvz;
        public double m1201b_ai_rax;
        public double m1201b_ai_ray;
        public double m1201b_ai_raz;
        public double m1207a_ai_pvx;
        public double m1207a_ai_pvy;
        public double m1207a_ai_pvz;
        public double m1207a_ai_rax;
        public double m1207a_ai_ray;
        public double m1207a_ai_raz;
        public double m1207b_ai_pvx;
        public double m1207b_ai_pvy;
        public double m1207b_ai_pvz;
        public double m1207b_ai_rax;
        public double m1207b_ai_ray;
        public double m1207b_ai_raz;
        public double m405a_ai_pvx;
        public double m405a_ai_pvy;
        public double m405a_ai_pvz;
        public double m405a_ai_rax;
        public double m405a_ai_ray;
        public double m405a_ai_raz;
        public double m405b_ai_pvx;
        public double m405b_ai_pvy;
        public double m405b_ai_pvz;
        public double m405b_ai_rax;
        public double m405b_ai_ray;
        public double m405b_ai_raz;
        public double m505a_ai_pvx;
        public double m505a_ai_pvy;
        public double m505a_ai_pvz;
        public double m505a_ai_rax;
        public double m505a_ai_ray;
        public double m505a_ai_raz;
        public double m505b_ai_pvx;
        public double m505b_ai_pvy;
        public double m505b_ai_pvz;
        public double m505b_ai_rax;
        public double m505b_ai_ray;
        public double m505b_ai_raz;
        public double m805a_ai_pvx;
        public double m805a_ai_pvy;
        public double m805a_ai_pvz;
        public double m805a_ai_rax;
        public double m805a_ai_ray;
        public double m805a_ai_raz;
        public double m805b_ai_pvx;
        public double m805b_ai_pvy;
        public double m805b_ai_pvz;
        public double m805b_ai_rax;
        public double m805b_ai_ray;
        public double m805b_ai_raz;
        public double m820a_ai_pvx;
        public double m820a_ai_pvy;
        public double m820a_ai_pvz;
        public double m820a_ai_rax;
        public double m820a_ai_ray;
        public double m820a_ai_raz;
        public double m820b_ai_pvx;
        public double m820b_ai_pvy;
        public double m820b_ai_pvz;
        public double m820b_ai_rax;
        public double m820b_ai_ray;
        public double m820b_ai_raz;

}
