package jp.co.ntt_f.ops.switchsiteclient.base.ServerAccess;

public class GekijinConstants
{
  private static final String rcsid = "$Id: GekijinConstants.java,v 1.1 2017/06/29 09:00:37 y-tuchiya Exp $";
  public static final String FLG_EAST = "1";
  public static final String FLG_WEST = "2";
  public static final int FUNCTION_TYPE_CHANGE = 1;
  public static final int FUNCTION_TYPE_RECOVER = 2;
  public static final int FUNCTION_TYPE_UTIL = 3;
  public static final int LOG_FLG_OK = 0;
  public static final int LOG_FLG_NG = 1;
  public static final int GEKIJIN_FLG_NORMAL_OPERATION = 0;
  public static final int GEKIJIN_FLG_GEKIJIN_OPERATION = 1;
  public static final int GEKIJIN_FLG_CHANGE_HIKITORICHU = 2;
  public static final int GEKIJIN_FLG_CHANGE_HIKIWATASICHU = 3;
  public static final int GEKIJIN_FLG_RECOVER_HIKIWATASICHU = 4;
  public static final int GEKIJIN_FLG_RECOVER_HIKITORICHU = 5;
  public static final int KIRIKAE_NOT_RUNNING = 0;
  public static final int KIRIKAE_RUNNING = 1;
  public static final int SERVER_TYPE_MONITORING = 1;
  public static final int SERVER_TYPE_MEDIATION = 2;
  public static final int SERVER_TYPE_MEASUREMENT = 3;
  public static final int SERVER_TYPE_PUBLISH = 4;
  public static final int SERVER_TYPE_OPERATION = 5;
  public static final int SERVER_TYPE_SYSMONITOR = 6;
  public static final int SERVER_TYPE_NW = 7;
  public static final int CHANGE_SYSTEM_NW_MONITOR_START = 0;
  public static final int RECOVER_SYSTEM_NW_MONITOR_START = 1;
  public static final int CHANGE_SYSTEM_NW_MONITOR_STOP = 2;
  public static final int RECOVER_SYSTEM_NW_MONITOR_STOP = 3;
  public static final String SU_INFO_STR_SEPARATE = ":";
}

/* Location:           C:\EclipseSet4.6_V01\workspace\nops\lib\gekijin_client.jar
 * Qualified Name:     jp.co.ntt_f.ops.sysutil.dr.GekijinConstants
 * Java Class Version: 1.4 (48.0)
 * JD-Core Version:    0.7.1
 */