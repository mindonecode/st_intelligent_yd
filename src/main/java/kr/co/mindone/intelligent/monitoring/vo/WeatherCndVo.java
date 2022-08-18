package kr.co.mindone.intelligent.monitoring.vo;

import java.util.Date;

/**
 * 기상청 초단기실황
 */
public class WeatherCndVo {
	/**기상청 초단기실황 ID*/
	public int wthr_cnd_id;

	/**지역 코드*/
	public String rgn_area_cd, /**기온*/t1h, /**1시간 강수량 mm*/rn1,
	/**습도 %*/reh, /**풍향 deg*/vec, /**풍속 m/s*/wsd, /**강수형태*/pty;

	/**수집시간.*/
	public Date clct_dt;
}
