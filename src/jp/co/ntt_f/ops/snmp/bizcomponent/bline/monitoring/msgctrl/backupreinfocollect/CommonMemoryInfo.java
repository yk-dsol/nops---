package jp.co.ntt_f.ops.snmp.bizcomponent.bline.monitoring.msgctrl.backupreinfocollect;

import java.util.Date;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] 発生中警報情報を保有します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 */
public final class CommonMemoryInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommonMemoryInfo.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * このオブジェクトをコンテキストやマップに格納する際のキーです。
     */
    public static final String BINDING_KEY = "COMMONMEMORY_INFO";

    /**
     * 簡易REIDです。
     */
    private String kannireId;

    /**
     * OIDです。
     */
    private String oid;

    /**
     * 発生/復旧区分です。
     */
    private int haFuKbn = NullValueConstants.INT_NULL;

    /**
     * 取得日時です。
     */
    private Date getdate;

    /**
     * 送信フラグです。
     */
    private int sendflg = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] 簡易REIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易REID
     */
    public String getKannireId() {
        return kannireId;
    }

    /**
     * <p>[概 要] 簡易REIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] パッケージ外からの設定は禁止します。</p>
     * @param newKannireId 簡易REID
     */
    void setKannireId(String newKannireId) {
        kannireId = newKannireId;
    }

    /**
     * <p>[概 要] OIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return OID
     */
    public String getOid() {
        return oid;
    }

    /**
     * <p>[概 要] OIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] パッケージ外からの設定は禁止します。</p>
     * @param newOid OID
     */
    void setOid(String newOid) {
        oid = newOid;
    }

    /**
     * <p>[概 要] 発生/復旧区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生/復旧区分
     */
    public int getHaFuKbn() {
        return haFuKbn;
    }

    /**
     * <p>[概 要] 発生/復旧区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] パッケージ外からの設定は禁止します。</p>
     * @param newHaFuKbn 発生/復旧区分
     */
    void setHaFuKbn(int newHaFuKbn) {
        haFuKbn = newHaFuKbn;
    }

    /**
     * <p>[概 要] 取得日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 取得日時
     */
    public Date getGetdate() {
        return getdate;
    }

    /**
     * <p>[概 要] 取得日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] パッケージ外からの設定は禁止します。</p>
     * @param newGetdate 取得日時
     */
    void setGetdate(Date newGetdate) {
        getdate = newGetdate;
    }

    /**
     * <p>[概 要] 送信フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 送信フラグ
     */
    public int getSendflg() {
        return sendflg;
    }

    /**
     * <p>[概 要] 送信フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] パッケージ外からの設定は禁止します。</p>
     * @param newSendflg 送信フラグ
     */
    void setSendflg(int newSendflg) {
        sendflg = newSendflg;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("EquipInfoGetBO = [");
        sb.append("kannireId = ");
        sb.append(kannireId);
        sb.append(", oid = ");
        sb.append(oid);
        sb.append(", haFuKbn = ");
        sb.append(haFuKbn);
        sb.append(", getdate = ");
        sb.append(getdate);
        sb.append(", sendflg = ");
        sb.append(sendflg);
        sb.append("]");

        return sb.toString();

    }

}

/*
 * $Log: CommonMemoryInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
