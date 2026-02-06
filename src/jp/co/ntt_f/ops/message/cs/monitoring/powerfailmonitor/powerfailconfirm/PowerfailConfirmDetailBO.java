package jp.co.ntt_f.ops.message.cs.monitoring.powerfailmonitor.powerfailconfirm;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 停電確認詳細情報です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/16 v2_2-18 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/16 松宮 亜希 初版
 */
public class PowerfailConfirmDetailBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailConfirmDetailBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 発生警報ＩＤ
     */
    private long genId = NullValueConstants.LONG_NULL;

    /**
     * (発生または復旧)警報ＩＤです。
     */
    private long alarmID = NullValueConstants.LONG_NULL;

    /**
     * 発生･復旧フラグです。
     */
    private int genRestFlg = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PowerfailConfirmDetailBO() {
        super();
    }

    /**
     * <p>[概 要] 発生警報ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生警報ＩＤ
     */
    public long getGenId() {
        return genId;
    }

    /**
     * <p>[概 要] 発生警報ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenId 発生警報ＩＤ
     */
    public void setGenId(long newGenId) {
        genId = newGenId;
    }

    /**
     * <p>[概 要] (発生または復旧)警報ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return (発生または復旧)警報ＩＤ
     */
    public long getAlarmID() {
        return alarmID;
    }

    /**
     * <p>[概 要] (発生または復旧)警報ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmID (発生または復旧)警報ＩＤ
     */
    public void setAlarmID(long newAlarmID) {
        alarmID = newAlarmID;
    }


    /**
     * <p>[概 要] 発生・復旧フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return : GenRestFlg 発生・復旧フラグ
     */
    public int getGenRestFlg() {
        return genRestFlg;
    }

    /**
     * <p>[概 要] 発生・復旧フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 発生："1"、復旧："0"。</p>
     * @param newGenRestFlg 発生・復旧フラグ
     */
    public void setGenRestFlg(int newGenRestFlg) {
        genRestFlg = newGenRestFlg;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        // 発生警報ＩＤ
        sb.append("genId = ");
        sb.append(genId);
        // (発生または復旧)警報ＩＤ
        sb.append(", alarmID = ");
        sb.append(alarmID);
        // 発生･復旧フラグ
        sb.append(", genRestFlg = ");
        sb.append(genRestFlg);

        return sb.toString();
    }
}

/*
 * $Log: PowerfailConfirmDetailBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
