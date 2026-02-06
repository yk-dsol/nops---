package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.alarmreevaluation;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 時間しきい値警報タイマ管理削除格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 梅崎 聡
 */
final class TimeThrhldAlarmTimerManageDeleteBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TimeThrhldAlarmTimerManageDeleteBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 地気IDです。
     */
    private String chikiId;

    /**
     * 設定値識別CDです。
     */
    private int setteisbtCd = NullValueConstants.INT_NULL;;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TimeThrhldAlarmTimerManageDeleteBO() {
    }

    /**
     * <p>[概 要] 地気IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 地気ID
     */
    public String getChikiId() {
        return chikiId;
    }

    /**
     * <p>[概 要] 設定値識別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定値識別CD
     */
    public int getSetteisbtCd() {
        return setteisbtCd;
    }

    /**
     * <p>[概 要] 地気IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newChikiId 地気ID
     */
    public void setChikiId(String newChikiId) {
        chikiId = newChikiId;
    }

    /**
     * <p>[概 要] 設定値識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetteisbtCd 設定値識別CD
     */
    public void setSetteisbtCd(int newSetteisbtCd) {
        setteisbtCd = newSetteisbtCd;
    }

    /**
     * <p>[概 要] 文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("chikiId = ");
        sb.append(chikiId);
        sb.append(", setteisbtCd = ");
        sb.append(setteisbtCd);

        return sb.toString();
    }
}

/*
 * $Log: TimeThrhldAlarmTimerManageDeleteBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
