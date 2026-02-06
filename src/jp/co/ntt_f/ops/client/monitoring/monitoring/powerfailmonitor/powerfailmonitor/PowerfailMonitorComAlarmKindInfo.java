package jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitor;

import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.CommonAlarmTermKindInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.FunctionNumCheck;

/**
 * <p>[概 要] 停電監視用の警報・端子種別設定情報です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/24 v2_2-18 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/24 浅野 智博 v2_2-18 追加
 */
final class PowerfailMonitorComAlarmKindInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMonitorComAlarmKindInfo.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * このクラスの唯一のインスタンスです。
     */
    private  static PowerfailMonitorComAlarmKindInfo thisInstance =
        new PowerfailMonitorComAlarmKindInfo();

    /**
     * 共通の警報・端子種別設定情報を取得します。
     */
    private CommonAlarmTermKindInfo comAlarmTermInfo =
        CommonAlarmTermKindInfo.getInstance();

    /**
     * 端末共通情報を取得します。
     */
    private ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();

    /**
     * 端末共通情報．機能番号を取得します。
     */
    private FunctionNumCheck functionNumCheck = FunctionNumCheck.getInstance();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private PowerfailMonitorComAlarmKindInfo() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    public static PowerfailMonitorComAlarmKindInfo getInstance() {
        return thisInstance;
    }

    /**
     * <p>[概 要] 停電監視用の特定作業表示有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return 停電監視用の特定作業表示
     */
    public boolean isTokuteiOnFlg() {

        // お客様端末の場合trueを返す。
        return clientInfo.isCustomerUser();
    }

    /**
     * <p>[概 要] 停電監視用のＲＥ状態（試験中）表示有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return 停電監視用のＲＥ状態（試験中）表示有無
     */
    public boolean isReTestingFlg() {

        // お客様端末かつRE試験中設定有無が無しの場合trueを返す。
        return clientInfo.isCustomerUser() && !comAlarmTermInfo.isReTestingFlg();
    }

    /**
     * <p>[概 要] 停電監視用の停電設定有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return 停電監視用の停電設定有無
     */
    public boolean isPowerFailureFlg() {

        // お客様端末かつ停電設定有無が無しの場合trueを返す。
        return clientInfo.isCustomerUser() && !comAlarmTermInfo.isPowerFailureFlg();
    }

    /**
     * <p>[概 要] 停電監視用の対応分類表示有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return 停電監視用の対応分類表示有無
     */
    public boolean isTaioubunruiFlg() {

        // お客様端末の場合trueを返す。
        return clientInfo.isCustomerUser();
    }

    /**
     * <p>[概 要] 停電監視の確認権限有無を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は権限無しです。</p>
     * @return 停電監視用の確認権限有無。
     */
    public boolean isTermConfirmFlg() {

        // 警報確認機能が使用不可の場合
        if (!functionNumCheck.isAlarmConfirmCheck()) {
            return true;
        }

        // 監視端末・統制措置端末以外は権限ありで返却
        if (!clientInfo.isMonitoringTerminalUser()
                && !clientInfo.isRegulationTerminalUser()) {
            return false;
        }

        // 監視端末・統制措置端末は停電の確認権限を元に設定を返却
        return !comAlarmTermInfo.isPowerFailureFlg();
    }

    /**
     * <p>[概 要] 停電監視のエンジン運転設定有無を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は権限無しです。</p>
     * @return 停電監視用の確認権限有無。
     */
    public boolean isEngineOperationFlg() {

        // エンジン運転設定有無を返却
        return clientInfo.isCustomerUser()
            && comAlarmTermInfo.isEngineOperationFlg();
    }

    /**
     * <p>[概 要] 停電監視のエンジン故障設定有無を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は権限無しです。</p>
     * @return 停電監視用の確認権限有無。
     */
    public boolean isEngineTroubleFlg() {

        // エンジン故障設定有無を返却
        return clientInfo.isCustomerUser()
            && comAlarmTermInfo.isEngineTroubleFlg();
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

        // 共通の警報・端子種別設定情報
        sb.append("comAlarmTermInfo = {");
        sb.append(comAlarmTermInfo);
        // 端末共通情報
        sb.append("}, clientInfo = {");
        sb.append(clientInfo);
        sb.append("}");

        return sb.toString();
    }
}

/*
 * $Log: PowerfailMonitorComAlarmKindInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
