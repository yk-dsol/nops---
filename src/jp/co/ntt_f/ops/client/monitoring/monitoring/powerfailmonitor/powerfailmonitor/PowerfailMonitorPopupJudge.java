package jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitor;

/**
 * <p>[概 要] 停電監視画面ポップアップ要否を判定するユーティリティクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/16 v2_2-18 新規</p>
 * <p>[履 歴] 2007/03/02 CW22-0128 SI 修正</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/16 原口 雅則 初版
 * @author 2007/03/02 浅野 智博 CW22-0128 SI バグ修正
 */
final class PowerfailMonitorPopupJudge {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMonitorPopupJudge.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 停電監視画面ポップアップ要否判定フラグです。
     */
    private boolean powerfailMonitorPopupFlg = false;

    // CW22-0128SI 追加開始
    /**
     * 非同期停電ビル警報受信通知の有無フラグです。
     */
    private boolean asyncPowerfailEventFlg = false;
    // CW22-0128SI 追加終了

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static PowerfailMonitorPopupJudge instance = new PowerfailMonitorPopupJudge();

    /**
     * <p>[概 要] このクラスの唯一のインスタンスを返します。</p>
     * <p>[詳 細] 特に有りません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 唯一のインスタンス
     */
    static PowerfailMonitorPopupJudge getInstance() {
        return instance;
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private PowerfailMonitorPopupJudge() {
    }

    /**
     * <p>[概 要] 停電監視画面ポップアップ要否判定フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newConfirmAlarmDetailPopupFlg 停電監視画面ポップアップ要否判定フラグ
     */
    void setPowerfailMonitorPopupFlg(boolean newConfirmAlarmDetailPopupFlg) {
        this.powerfailMonitorPopupFlg = newConfirmAlarmDetailPopupFlg;
    }

    /**
     * <p>[概 要] 停電監視画面ポップアップ要否判定フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電監視画面ポップアップ要否判定フラグ
     */
    boolean isPowerfailMonitorPopupFlg() {
        return this.powerfailMonitorPopupFlg;
    }

    /**
     * <p>[概 要] 非同期停電ビル警報受信通知の有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/03/02 CW22-0128 SI 対応により追加。</p>
     * @param newAsyncPowerfailEventFlg 非同期停電ビル警報受信通知の有無フラグ
     */
    void setAsyncPowerfailEventFlg(boolean newAsyncPowerfailEventFlg) {
        this.asyncPowerfailEventFlg = newAsyncPowerfailEventFlg;
    }

    /**
     * <p>[概 要] 非同期停電ビル警報受信通知の有無フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/03/02 CW22-0128 SI 対応により追加。</p>
     * @return 非同期停電ビル警報受信通知の有無フラグ
     */
    boolean isAsyncPowerfailEventFlg() {
        return this.asyncPowerfailEventFlg;
    }
}

/*
 * $Log: PowerfailMonitorPopupJudge.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
