package utils;

import java.util.Date;

public class CommonUtils {
	
	public static final int IMPLICIT_WAIT_TIME=10;
	public static final int PAGELOAD_TIMEOUT=25;
	public static final int EXPLICITWAIT_BASIC_TIME=30;
	public String getEmailWithTimeStamp() {
		Date date = new Date();
		return "vinay" + date.toString().replace(" ", "_").replace(":", "_") + "@qafox.com";

	}
}
