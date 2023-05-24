package kr.co.mindone.intelligent.monitoring.vo;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class RainFallVo {
	private double rgn_area_cd;
	private double rn1;
	private String hour_time;
	private double fi102_ai_fl;
	private double fi301_ai_fl;
}
