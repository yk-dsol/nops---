package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.systemalarmtest;

import java.sql.Timestamp;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] システム警報試管理エラー CD 更新格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/5/24 CWK2-0131 SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 * @author 2006/5/24 野崎 啓史 CWK2-0131 SI4 バグ修正
 */
final class SystemAlarmTestManageErrorCdUpdBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmTestManageErrorCdUpdBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 時計情報です。
     */
    private Timestamp time;

    /**
     * センタ接続装置 ID です。
     */
    private String centerDivId;

    /**
     * 現用フラグです。
     */
    private int genyouFlg = NullValueConstants.INT_NULL;

    /**
     * エラー CD です。
     */
    private String errorCd;

    /**
     * 状態種別フラグです。
     */
    private int jyotaisbtFlg = NullValueConstants.INT_NULL;

    /**
     * レコード更新者です。
     */
    private String recUpdateId;

    // CWK2-0131SI4 追加開始
    /**
     * 旧Ｂ系結果確認待ち時間です。
     */
    private int waitTime = NullValueConstants.INT_NULL;
    // CWK2-0131SI4 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SystemAlarmTestManageErrorCdUpdBO() {
    }

    /**
     * <p>[概 要] 時計情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時計情報
     */
    public Timestamp getTime() {
        return time;
    }

    /**
     * <p>[概 要] 時計情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTime 時計情報
     */
    public void setTime(Timestamp newTime) {
        time = newTime;
    }

    /**
     * <p>[概 要] センタ接続装置 ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return センタ接続装置 ID
     */
    public String getCenterDivId() {
        return centerDivId;
    }

    /**
     * <p>[概 要] センタ接続装置 ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCenterDivId センタ接続装置 ID
     */
    public void setCenterDivId(String newCenterDivId) {
        centerDivId = newCenterDivId;
    }

    /**
     * <p>[概 要] 現用フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 現用フラグ
     */
    public int getGenyouFlg() {
        return genyouFlg;
    }

    /**
     * <p>[概 要] 現用フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenyouFlg 現用フラグ
     */
    public void setGenyouFlg(int newGenyouFlg) {
        genyouFlg = newGenyouFlg;
    }

    /**
     * <p>[概 要] エラー CD を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エラー CD
     */
    public String getErrorCd() {
        return errorCd;
    }

    /**
     * <p>[概 要] エラー CD を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newErrorCd エラー CD
     */
    public void setErrorCd(String newErrorCd) {
        errorCd = newErrorCd;
    }

    /**
     * <p>[概 要] 状態種別フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 状態種別フラグ
     */
    public int getJyotaisbtFlg() {
        return jyotaisbtFlg;
    }

    /**
     * <p>[概 要] 状態種別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJyotaisbtFlg 状態種別フラグ
     */
    public void setJyotaisbtFlg(int newJyotaisbtFlg) {
        jyotaisbtFlg = newJyotaisbtFlg;
    }

    /**
     * <p>[概 要] レコード更新者を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコード更新者
     */
    public String getRecUpdateId() {
        return recUpdateId;
    }

    /**
     * <p>[概 要] レコード更新者を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecUpdateId レコード更新者
     */
    public void setRecUpdateId(String newRecUpdateId) {
        recUpdateId = newRecUpdateId;
    }

    /**
     * <p>[概 要] 旧Ｂ系結果確認待ち時間を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0131 SI4 対応により追加。</p>
     * @return 旧Ｂ系結果確認待ち時間
     */
    public int getWaitTime() {
        return waitTime;
    }

    /**
     * <p>[概 要] 旧Ｂ系結果確認待ち時間を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0131 SI4 対応により追加。</p>
     * @param newWaitTime 旧Ｂ系結果確認待ち時間
     */
    public void setWaitTime(int newWaitTime) {
        waitTime = newWaitTime;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("centerDivId = ");
        sb.append(centerDivId);
        sb.append(", genyouFlg = ");
        sb.append(genyouFlg);
        sb.append(", errorCd = ");
        sb.append(errorCd);
        sb.append(", time = ");
        sb.append(time);
        sb.append(", jyotaisbtFlg = ");
        sb.append(jyotaisbtFlg);
        sb.append(", recUpdateId = ");
        sb.append(recUpdateId);
        // CWK2-0131SI4 追加開始
        sb.append(", waitTime");
        sb.append(waitTime);
        // CWK2-0131SI4 追加終了

        return sb.toString();
    }
}

/*
 * $Log: SystemAlarmTestManageErrorCdUpdBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
