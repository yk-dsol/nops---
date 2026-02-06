package jp.co.ntt_f.ops.snmp.bizcomponent.mline.monitoring.msgctrl.snmpinfocollect;

import java.util.Date;


/**
 * <p>[概 要] 監視装置ＩＤの情報を保有します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/11 CWK2-0005 SP 対応。
 *            2007/02/08 CWK2-0055S後 対応。</p>
 * <p>Copyright(c) 2005, 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 * @author 2006/04/11 伴 宏瑛 CWK2-0005 SP バグ修正
 * @author 2007/02/08 中村 哲也 CWK2-0055S後 対応
 */
public final class CommonMemorySotiInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommonMemorySotiInfo.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * このオブジェクトをコンテキストやマップに格納する際のキーです。
     */
    public static final String BINDING_KEY = "COMMONMEMORYSOTI_INFO";

    /**
     * 通信処理結果フラグです。
     */
    // CWK2-0055S後 修正開始
    // private int commFlg;
    private String commFlg;
    // CWK2-0055S後 修正終了

    /**
     * 日報取得日時です。
     */
    private Date dayReptDate;

    /**
     * 定時送信日時です。
     */
    private Date fixtimeDate;

    // CWK2-0005 SP 追加開始
    /**
     * 要求中フラグです。
     */
    private boolean reqFlg;
    // CWK2-0005 SP 追加終了


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CommonMemorySotiInfo() {
        // CWK2-0005 SP 追加行
        reqFlg = false;
    }

    /**
     * <p>[概 要] 通信処理結果フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信処理結果フラグ
     */
    // CWK2-0055S後 修正開始
    // public int getCommFlg() {
    //     return commFlg;
    // }
    public String getCommFlg() {
        return commFlg;
    }
    // CWK2-0055S後 修正終了

    /**
     * <p>[概 要] 通信処理結果フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] パッケージ外からの設定は禁止します。</p>
     * @param newCommFlg 通信処理結果フラグ
     */
    // CWK2-0055S後 修正開始
    // void setCommFlg(int newCommFlg) {
    //     commFlg = newCommFlg;
    // }
    void setCommFlg(String newCommFlg) {
        commFlg = newCommFlg;
    }
    // CWK2-0055S後 修正終了

    /**
     * <p>[概 要] 日報取得日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 日報取得日時
     */
    public Date getDayReptDate() {
        return dayReptDate;
    }


    /**
     * <p>[概 要] 日報取得日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] パッケージ外からの設定は禁止します。</p>
     * @param newdayReptDate 監視上限発生・復旧フラグ
     */
    void setDayReptDate(Date newdayReptDate) {
        this.dayReptDate = newdayReptDate;
    }

    /**
     * <p>[概 要] 定時送信日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定時送信日時
     */
    public Date getFixtimeDate() {
        return fixtimeDate;
    }


    /**
     * <p>[概 要] 定時送信日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] パッケージ外からの設定は禁止します。</p>
     * @param newfixtimeDate 定時送信日時
     */
    void setFixtimeDate(Date newfixtimeDate) {
        this.fixtimeDate = newfixtimeDate;
    }

    // CWK2-0005 SP 追加開始
    /**
     * <p>[概 要] 要求中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求中フラグ
     */
    public boolean getReqFlg() {
        return reqFlg;
    }


    /**
     * <p>[概 要] 要求中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReqFlg 要求中フラグ
     */
    public void setReqFlg(boolean newReqFlg) {
        this.reqFlg = newReqFlg;
    }
    // CWK2-0005 SP 追加終了



    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("commonMemorySotiInfo = [");
        sb.append("commFlg = ");
        sb.append(commFlg);
        sb.append(", dayReptDate = ");
        sb.append(dayReptDate);
        sb.append(", fixtimeDate = ");
        sb.append(fixtimeDate);
        // CWK2-0005 SP 追加開始
        sb.append(", reqFlg = ");
        sb.append(reqFlg);
        // CWK2-0005 SP 追加終了
        sb.append("]");

        return new String(sb);

    }

}

/*
 * $Log: CommonMemorySotiInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
