package kr.co.mindone.intelligent.monitoring.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;

/**
 * 기상청 초단기실황
 */
@ApiModel(value = "기상청 초단기실황", description = "godt_wthr_cnd Domain Class")
public class WeatherCndVo {
	/**기상청 초단기실황 ID*/
	@ApiModelProperty(value = "기상청 초단기실황 아이디")
	public int wthr_cnd_id;
	/**지역 코드*/
	@ApiModelProperty(value = "지역 코드")
	public String rgn_area_cd;
	/**기온*/
	@ApiModelProperty(value = "기온")
	public String t1h;
	/**1시간 강수량 mm*/
	@ApiModelProperty(value = "1시간 강수량 mm")
	public String rn1;
	/**습도 %*/
	@ApiModelProperty(value = "습도")
	public String reh;
	/**풍향 deg*/
	@ApiModelProperty(value = "풍향 (deg)")
	public String vec;
	/**풍속 m/s*/
	@ApiModelProperty(value = "풍속 (m/s)")
	public String wsd;
	/**강수형태*/
	@ApiModelProperty(value = "강수형태")
	public String pty;

	/**수집시간.*/
	@ApiModelProperty(value = "수집시간")
	public Date clct_dt;
	/**nh4 수온.*/
	@ApiModelProperty(value = "nh4 수온")
	public float nh4_n_clss;
}
