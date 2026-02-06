package jp.co.ntt_f.ops.client.monitoring.monitoring.common;

import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.common.constants.FunctionNumConstants;

/**
 * <p>[概 要] 端末共通情報．機能番号に対するユーティリティクラスです。</p>
 * <p>[詳 細] 機能に対応する機能番号を検索し使用可否を返却します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 安田 貴彦
 */
public final class FunctionNumCheck {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FunctionNumCheck.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 警報発生状況一覧機能であることを示します。
     */
    public static final int ALARM_GENSTTN = 101;

    /**
     * 対応状況管理機能であることを示します。
     */
    public static final int SUPPORT_INFO = 103;

    /**
     * 連絡・情報配信機能であることを示します。
     */
    public static final int CONTACT_LIST = 108;

    /**
     * 地図情報表示機能であることを示します。
     */
    public static final int MAP_SYS = 109;

    /**
     * イベント履歴機能であることを示します。
     */
    public static final int EVENT_HISTORY = 110;

    /**
     * 監視端末設定機能であることを示します。
     */
    public static final int SETUP_TERMINAL = 111;

    /**
     * 監視対象設定機能であることを示します。
     */
    public static final int SETUP_AREA = 112;

    /**
     * アラーム設定機能であることを示します。
     */
    public static final int ALARM_SET = 113;

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static FunctionNumCheck thisInstance = new FunctionNumCheck();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からのインスタンス化を禁止します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private FunctionNumCheck() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    public static FunctionNumCheck getInstance() {
        return thisInstance;
    }

    /**
     * <p>[概 要] 機能番号の検索結果を返却します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionNum 機能番号
     * @return true:存在するfalse:存在しない
     */
    private boolean srchFunctionNum(int newFunctionNum) {
        // 端末共通情報を取得
        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
        // 端末共通情報．機能番号を取得
        int[] functionNum = clientInfo.getFunctionNo();
        // 指定された機能番号が存在しているか検索
        for (int i = 0; i < functionNum.length; i++) {
            if (functionNum[i] == newFunctionNum) {
                return true;
            }
        }
        return false;
    }

    /**
     * <p>[概 要] 警報発生状況一覧機能の使用可否を返却します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return true:使用可 false:使用不可
     */
    public boolean isAlarmGenSttnCheck() {
        // 警報発生状況一覧機能の検索結果を返却
        return srchFunctionNum(ALARM_GENSTTN);
    }

    /**
     * <p>[概 要] 警報確認機能の使用可否を返却します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return true:使用可 false:使用不可
     */
    public boolean isAlarmConfirmCheck() {
        // 警報確認機能の検索結果を返却
        return srchFunctionNum(FunctionNumConstants.ALARM_CONFIRM);
    }

    /**
     * <p>[概 要] 対応状況管理機能の使用可否を返却します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return true:使用可 false:使用不可
     */
    public boolean isSupportInfoCheck() {
        // 対応状況管理機能の検索結果を返却
        return srchFunctionNum(SUPPORT_INFO);
    }

    /**
     * <p>[概 要] 定間隔計測機能の使用可否を返却します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return true:使用可 false:使用不可
     */
    public boolean isRegularIntervalsCheck() {
        // 定間隔計測機能の検索結果を返却
        return srchFunctionNum(FunctionNumConstants.REGULAR_INTERVALS);
    }

    /**
     * <p>[概 要] 運転状態設定機能の使用可否を返却します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return true:使用可 false:使用不可
     */
    public boolean isOperationSituationCheck() {
        // 運転状態設定機能の検索結果を返却
        return srchFunctionNum(FunctionNumConstants.OPERATION_SITUATION);
    }

    /**
     * <p>[概 要] 遠隔制御機能の使用可否を返却します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return true:使用可 false:使用不可
     */
    public boolean isRemoteControlCheck() {
        // 遠隔制御機能の検索結果を返却
        return srchFunctionNum(FunctionNumConstants.REMOTE_CONTROL);
    }

    /**
     * <p>[概 要] 診断情報表示機能の使用可否を返却します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return true:使用可 false:使用不可
     */
    public boolean isCheckupInformationCheck() {
        // 診断情報表示機能の検索結果を返却
        return srchFunctionNum(FunctionNumConstants.CHECKUP_INFORMATION);
    }

    /**
     * <p>[概 要] 連絡・情報配信機能の使用可否を返却します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return true:使用可 false:使用不可
     */
    public boolean isContactListCheck() {
        // 連絡・情報配信機能の検索結果を返却
        return srchFunctionNum(CONTACT_LIST);
    }

    /**
     * <p>[概 要] 地図情報表示機能の使用可否を返却します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return true:使用可 false:使用不可
     */
    public boolean isMapSysCheck() {
        // 地図情報表示機能の検索結果を返却
        return srchFunctionNum(MAP_SYS);
    }

    /**
     * <p>[概 要] イベント履歴機能の使用可否を返却します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return true:使用可 false:使用不可
     */
    public boolean isEventHistoryCheck() {
        // イベント履歴機能の検索結果を返却
        return srchFunctionNum(EVENT_HISTORY);
    }

    /**
     * <p>[概 要] 監視端末設定機能の使用可否を返却します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return true:使用可 false:使用不可
     */
    public boolean isSetupTerminalCheck() {
        // 監視端末設定機能の検索結果を返却
        return srchFunctionNum(SETUP_TERMINAL);
    }

    /**
     * <p>[概 要] 監視対象設定機能の使用可否を返却します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return true:使用可 false:使用不可
     */
    public boolean isSetupMonitorAreaCheck() {
        // 監視対象設定機能の検索結果を返却
        return srchFunctionNum(SETUP_AREA);
    }

    /**
     * <p>[概 要] アラーム設定機能の使用可否を返却します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return true:使用可 false:使用不可
     */
    public boolean isAlarmSetCheck() {
        // アラーム設定機能の検索結果を返却
        return srchFunctionNum(ALARM_SET);
    }

}

/*
 * $Log: FunctionNumCheck.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */