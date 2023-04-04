package kr.co.mindone.intelligent.common.base;

import com.google.gson.internal.bind.util.ISO8601Utils;
import org.apache.commons.math3.stat.inference.OneWayAnova;

import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class BaseService extends OneWayAnova {
	public static final String DATE = "date";
	public static final String FLAG = "flag";
	public static final String START_DATE = "startDate";
	public static final String END_DATE = "endDate";
	public static final String UPDATE_TIME = "update_time";
	public static final String PATH = "C:\\giscmd\\";
	protected Map<String, Object> mapMaker(String startDate, String endDate, String flag) throws ParseException {
		Date start = ISO8601Utils.parse(startDate, new ParsePosition(0));
		Date end = ISO8601Utils.parse(endDate, new ParsePosition(0));
		HashMap<String, Object> hashMap = new HashMap<>();
		hashMap.put("startDate", start);
		hashMap.put("endDate", end);
		hashMap.put("flag", flag);
		return hashMap;
	}
}
