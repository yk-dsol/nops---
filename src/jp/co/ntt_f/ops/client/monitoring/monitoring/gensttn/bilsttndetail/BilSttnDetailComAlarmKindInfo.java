package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttndetail;

import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.CommonAlarmTermKindInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.FunctionNumCheck;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;

/**
 * <p>[概 要] ビル状況詳細用の警報・端子種別設定情報です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/22 CWK2-0017 PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 辻本 雅章
 * @author 2006/05/22 原口 雅則 CWK2-0017 PT2 バグ修正
 */
final class BilSttnDetailComAlarmKindInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BilSttnDetailComAlarmKindInfo.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * このクラスの唯一のインスタンスです。
     */
    private  static BilSttnDetailComAlarmKindInfo thisInstance = new BilSttnDetailComAlarmKindInfo();

    /**
     * 共通の警報・端子種別設定情報を取得します。
     */
    private CommonAlarmTermKindInfo comAlarmTermInfo = CommonAlarmTermKindInfo.getInstance();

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
    private BilSttnDetailComAlarmKindInfo() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    static BilSttnDetailComAlarmKindInfo getInstance() {
        return thisInstance;
    }

    /**
     * <p>[概 要] ビル状況詳細用の共有警報（通信異常）表示有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return ビル状況詳細用の共有警報（通信異常）表示有無
     */
    boolean isCommTroubleKyoyuFlg() {
        // お客様端末かつ通信異常設定有無が無しの場合trueを返す。
        return clientInfo.isCustomerUser() && !comAlarmTermInfo.isCommTroubleFlg();
    }

    /**
     * <p>[概 要] ビル状況詳細用の共有警報（停電）表示有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return ビル状況詳細用の共有警報（停電）表示有無
     */
    boolean isPowerFailureKyoyuFlg() {

        // お客様端末かつ停電設定有無が無しの場合trueを返す。
        return clientInfo.isCustomerUser() && !comAlarmTermInfo.isPowerFailureFlg();
    }

    /**
     * <p>[概 要] ビル状況詳細用の共有警報（ＥＮＧ運転）表示有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return ビル状況詳細用の共有警報（ＥＮＧ運転）表示有無
     */
    boolean isEngineOperationKyoyuFlg() {
        // お客様端末かつエンジン運転設定有無が無しの場合trueを返す。
        return clientInfo.isCustomerUser() && !comAlarmTermInfo.isEngineOperationFlg();
    }

    /**
     * <p>[概 要] ビル状況詳細用の共有警報（ＥＮＧ故障）表示有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return ビル状況詳細用の共有警報（ＥＮＧ故障）表示有無
     */
    boolean isEngineTroubleFlgKyoyuFlg() {

        // お客様端末かつエンジン故障設定有無が無しの場合trueを返す。
        return clientInfo.isCustomerUser() && !comAlarmTermInfo.isEngineTroubleFlg();
    }

    /**
     * <p>[概 要] ビル状況詳細用の共有警報（Ｂ系）表示有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return ビル状況詳細用の共有警報（Ｂ系）表示有無
     */
    boolean isMbKyoyuFlg() {
        // お客様端末の場合trueを返す。
        return clientInfo.isCustomerUser();
    }

    /**
     * <p>[概 要] ビル状況詳細用のビル状態（入局中）表示有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return ビル状況詳細用のビル状態（入局中）表示有無
     */
    boolean isNyukyokuFlg() {
        // お客様端末かつRE試験中設定有無が無しの場合trueを返す。
        return clientInfo.isCustomerUser() && !comAlarmTermInfo.isReTestingFlg();
    }

    /**
     * <p>[概 要] ビル状況詳細用のビル状態（特定作業）表示有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return ビル状況詳細用のビル状態（特定作業）表示有無
     */
    boolean isTokuteiSagyouFlg() {
        // お客様端末の場合trueを返す。
        return clientInfo.isCustomerUser();
    }

    /**
     * <p>[概 要] ビル状況詳細用のビル状態（試験中）表示有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return ビル状況詳細用のビル状態（試験中）表示有無
     */
    boolean isTestingFlg() {
        // お客様端末かつRE試験中設定有無が無しの場合trueを返す。
        return clientInfo.isCustomerUser() && !comAlarmTermInfo.isReTestingFlg();
    }

    /**
     * <p>[概 要] ビル状況詳細用の設備状態（試験中）表示有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return ビル状況詳細用の設備状態（試験中）表示有無
     */
    boolean isSikenFlg() {
        // お客様端末かつDT設定有無が無の場合trueを返す。
        return clientInfo.isCustomerUser() && !comAlarmTermInfo.isDtFlg();
    }
    /**
     * <p>[概 要] ビル状況詳細用の設備状態（対応有り）表示有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return ビル状況詳細用の設備状態（対応有り）表示有無
     */
    boolean isTaiocyuFlg() {
        // お客様端末の場合trueを返す。
        return clientInfo.isCustomerUser();
    }

    /**
     * <p>[概 要] ビル状況詳細用の設備状態（新設中）表示有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return ビル状況詳細用の設備状態（新設中）表示有無
     */
    boolean isSinsetuFlg() {

        // お客様端末の場合trueを返す。
        return clientInfo.isCustomerUser();
    }

    /**
     * <p>[概 要] ビル状況詳細用のSMJ設定有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return ビル状況詳細用のSMJ設定有無
     */
    private boolean isSmjFlg() {

        // CWK2-0017 PT2 修正開始
        //// お客様端末かつSMJ設定有無が無の場合trueを返す。
        //return clientInfo.isCustomerUser() && !comAlarmTermInfo.isSmjFlg();
        // SMJ設定有無は常に表示有りを返す
        return false;
        // CWK2-0017 PT2 修正終了
    }

    /**
     * <p>[概 要] ビル状況詳細用のMJ設定有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return ビル状況詳細用のMJ設定有無
     */
    private boolean isMjFlg() {

        // CWK2-0017 PT2 修正開始
        //// お客様端末かつMJ設定有無が無の場合trueを返す。
        //return clientInfo.isCustomerUser() && !comAlarmTermInfo.isMjFlg();
        // MJ設定有無は常に表示有りを返す
        return false;
        // CWK2-0017 PT2 修正終了
    }

    /**
     * <p>[概 要] ビル状況詳細用のMN設定有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return ビル状況詳細用のMN設定有無
     */
    private boolean isMnFlg() {

        // CWK2-0017 PT2 修正開始
        //// お客様端末かつMN設定有無が無しの場合trueを返す。
        //return clientInfo.isCustomerUser() && !comAlarmTermInfo.isMnFlg();
        // MN設定有無は常に表示有りを返す
        return false;
        // CWK2-0017 PT2 修正終了
    }

    /**
     * <p>[概 要] 発生状況一覧用の通信異常設定有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return 発生状況一覧用の通信異常設定有無
     */
    private boolean isCommTroubleFlg() {

        // お客様端末かつ通信異常設定有無が無しの場合trueを返す。
        return clientInfo.isCustomerUser() && !comAlarmTermInfo.isCommTroubleFlg();
    }

    /**
     * <p>[概 要] 発生状況一覧用の停電設定有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return 発生状況一覧用の停電設定有無
     */
    private boolean isPowerFailureFlg() {

        // お客様端末かつ停電設定有無が無しの場合trueを返す。
        return clientInfo.isCustomerUser() && !comAlarmTermInfo.isPowerFailureFlg();
    }

    /**
     * <p>[概 要] ビル状況詳細用の対応分類表示有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return ビル状況詳細用の対応分類表示有無
     */
    boolean isTaioubunruiFlg() {
        // お客様端末の場合trueを返す。
        return clientInfo.isCustomerUser();
    }

    /**
     * <p>[概 要] ビル状況詳細用の診断表示有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return ビル状況詳細用の診断表示有無
     */
    boolean isShindanFlg() {
        // お客様端末かつDI設定が無の場合trueを返す。
        return clientInfo.isCustomerUser()
            && !(comAlarmTermInfo.isDiFlg() && functionNumCheck.isCheckupInformationCheck());
    }

    /**
     * <p>[概 要] ビル状況詳細用のマスク情報（停電）表示有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return ビル状況詳細用のマスク情報（停電）表示有無
     */
    boolean isPowerFailureMskFlg() {

        // お客様端末かつ停電設定有無が無しの場合trueを返す。
        return clientInfo.isCustomerUser() && !comAlarmTermInfo.isPowerFailureFlg();
    }

    /**
     * <p>[概 要] ビル状況詳細用のマスク情報（多発）表示有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return ビル状況詳細用のマスク情報（多発）表示有無
     */
    boolean isManyMskFlg() {

        // お客様端末かつ警報確認機能使用可否が否の場合trueを返す。
        return clientInfo.isCustomerUser() && !functionNumCheck.isAlarmConfirmCheck();
    }

    /**
     * <p>[概 要] ビル状況詳細用のマスク情報（遠試）表示有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return ビル状況詳細用のマスク情報（遠試）表示有無
     */
    boolean isEnsikenMskFlg() {

        // お客様端末かつDT設定有無が無の場合trueを返す。
        return clientInfo.isCustomerUser() && !comAlarmTermInfo.isDtFlg();
    }

    /**
     * <p>[概 要] ビル状況詳細用の警報種別・警報内容表示有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @param keihousbtCd 警報種別CD
     * @return ビル状況詳細用の警報種別・警報内容表示有無
     */
    boolean isGenComAlarmKindInfo(int keihousbtCd) {

        // 警報種別CDを判定
        switch (keihousbtCd) {

        // 警報種別CDが「SMJ」の場合
        case KeihouSbtCdConstants.SMJ:

            return this.isSmjFlg();
        // 警報種別CDが「MJ」の場合
        case KeihouSbtCdConstants.MJ:

            return this.isMjFlg();
        // 警報種別CDが「MN」の場合
        case KeihouSbtCdConstants.MN:

            return this.isMnFlg();
        // 警報種別CDが「通信異常」の場合
        case KeihouSbtCdConstants.COMM_TROUBLE:

            return this.isCommTroubleFlg();
        // 警報種別CDが「停電」の場合
        case KeihouSbtCdConstants.POWER_FAILURE:

            return this.isPowerFailureFlg();

        default:
            break;
        }

        // 表示無し
        return true;
    }
}

/*
 * $Log: BilSttnDetailComAlarmKindInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */