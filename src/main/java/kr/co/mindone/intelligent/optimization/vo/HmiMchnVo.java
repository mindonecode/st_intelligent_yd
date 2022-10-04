package kr.co.mindone.intelligent.optimization.vo;

import java.util.Date;

public class HmiMchnVo {
	/**유입펌프 수심*/
	public double lt101_ai_lev;
	/**유입펌프 토출량*/
	public double fi102_ai_fl;
	/**유량조정조 유입량*/
	public double lt201_ai_lev;
	/**최초침전지 유입량*/
	public double fi301_ai_fl;
	/**유량조정조 bypass*/
	public double ftn101_ai_fl;
	/**최초침전지 bypass*/
	public double ftn102_ai_fl;
	/**sbr 처리량*/
	public double fi201_ai_fl;
	/**mbr 처리량*/
	public double fte101_ai_fl;
	/**sbr 송풍량*/
	public double fi1001_ai_fl;
	/**denipho 송풍량*/
	public double fi402_ai_fl;
	/**최적화 데이터인지 실제 데이터인지 비교하는 flag*/
	public String mchn_flag;
	/**유입량 샘플 시간*/
	public Date update_time;
}
