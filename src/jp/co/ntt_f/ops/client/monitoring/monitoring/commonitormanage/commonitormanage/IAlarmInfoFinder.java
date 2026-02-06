package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage;

/**
 * <p>[概 要] 警報情報の抽出条件を記述するためのインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西村 正英
 */
public interface IAlarmInfoFinder {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IAlarmInfoFinder.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] 指定された警報情報が抽出条件に一致するかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfo 警報情報
     * @return 抽出条件に一致する場合は true、そうでなければ false
     */
    boolean isTargetAlarmInfo(AlarmInfo alarmInfo);

}

/*
 * $Log: IAlarmInfoFinder.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */