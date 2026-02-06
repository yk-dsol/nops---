package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common;

import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.CommonAlarmTermKindInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.FunctionNumCheck;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;

/**
 * <p>[概 要] 発生状況一覧用の警報・端子種別設定情報です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/22 CWK2-0022 PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 服部 真一
 * @author 2006/05/22 原口 雅則 CWK2-0022 PT2 バグ修正
 */
public final class GenSttnListComAlarmKindInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GenSttnListComAlarmKindInfo.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * このクラスの唯一のインスタンスです。
     */
    private  static GenSttnListComAlarmKindInfo thisInstance = new GenSttnListComAlarmKindInfo();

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
    private GenSttnListComAlarmKindInfo() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    public static GenSttnListComAlarmKindInfo getInstance() {
        return thisInstance;
    }

    /**
     * <p>[概 要] 発生状況一覧用の特定作業表示有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return 発生状況一覧用の特定作業表示
     */
    public boolean isTokuteiOnFlg() {

        // お客様端末の場合trueを返す。
        return clientInfo.isCustomerUser();
    }

    /**
     * <p>[概 要] 発生状況一覧用のＲＥ状態（試験中）表示有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return 発生状況一覧用のＲＥ状態（試験中）表示有無
     */
    public boolean isReTestingFlg() {

        // お客様端末かつRE試験中設定有無が無しの場合trueを返す。
        return clientInfo.isCustomerUser() && !comAlarmTermInfo.isReTestingFlg();
    }

    /**
     * <p>[概 要] 発生状況一覧用の設備状態（試験中）表示有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return 発生状況一覧用の設備状態（試験中）表示有無
     */
    public boolean isSikenFlg() {

        // お客様端末かつDT設定有無が無の場合trueを返す。
        return clientInfo.isCustomerUser() && !comAlarmTermInfo.isDtFlg();
    }

    /**
     * <p>[概 要] 発生状況一覧用の設備状態（対応有り）表示有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return 発生状況一覧用の設備状態（対応有り）表示有無
     */
    public boolean isTaiocyuFlg() {

        // お客様端末の場合trueを返す。
        return clientInfo.isCustomerUser();
    }

    /**
     * <p>[概 要] 発生状況一覧用の設備状態（新設中）表示有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return 発生状況一覧用の設備状態（新設中）表示有無
     */
    public boolean isSinsetuFlg() {

        // お客様端末の場合trueを返す。
        return clientInfo.isCustomerUser();
    }

    /**
     * <p>[概 要] 発生状況一覧用のSMJ設定有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return 発生状況一覧用のSMJ設定有無
     */
    private boolean isSmjFlg() {

        // CWK2-0022 PT2 修正開始
        //// お客様端末かつSMJ設定有無が無の場合trueを返す。
        //return clientInfo.isCustomerUser() && !comAlarmTermInfo.isSmjFlg();
        // SMJ設定有無は常に表示有りを返す
        return false;
        // CWK2-0022 PT2 修正終了
    }

    /**
     * <p>[概 要] 発生状況一覧用のMJ設定有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return 発生状況一覧用のMJ設定有無
     */
    private boolean isMjFlg() {

        // CWK2-0022 PT2 修正開始
        //// お客様端末かつMJ設定有無が無の場合trueを返す。
        //return clientInfo.isCustomerUser() && !comAlarmTermInfo.isMjFlg();
        // MJ設定有無は常に表示有りを返す
        return false;
        // CWK2-0022 PT2 修正終了
    }

    /**
     * <p>[概 要] 発生状況一覧用のMN設定有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return 発生状況一覧用のMN設定有無
     */
    private boolean isMnFlg() {

        // CWK2-0022 PT2 修正開始
        //// お客様端末かつMN設定有無が無しの場合trueを返す。
        //return clientInfo.isCustomerUser() && !comAlarmTermInfo.isMnFlg();
        // MN設定有無は常に表示有りを返す
        return false;
        // CWK2-0022 PT2 修正終了
    }

    /**
     * <p>[概 要] 発生状況一覧用のST設定有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return 発生状況一覧用のST設定有無
     */
    private boolean isStFlg() {

        // お客様端末かつMN設定有無が無しの場合trueを返す。
        return clientInfo.isCustomerUser() && !comAlarmTermInfo.isStFlg();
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
     * <p>[概 要] 発生状況一覧用の対応分類表示有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return 発生状況一覧用の対応分類表示有無
     */
    public boolean isTaioubunruiFlg() {

        // お客様端末の場合trueを返す。
        return clientInfo.isCustomerUser();
    }

    /**
     * <p>[概 要] 発生状況一覧用の診断表示有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return 発生状況一覧用の診断表示有無
     */
    public boolean isShindanFlg() {

        // お客様端末かつ診断情報表示機能使用可否が否の場合trueを返す。
        return clientInfo.isCustomerUser()
            && !(functionNumCheck.isCheckupInformationCheck() && comAlarmTermInfo.isDiFlg());
    }

    /**
     * <p>[概 要] 発生状況一覧用のマスク情報（停電）表示有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return 発生状況一覧用のマスク情報（停電）表示有無
     */
    public boolean isPowerFailureMskFlg() {

        // お客様端末かつ停電設定有無が無しの場合trueを返す。
        return clientInfo.isCustomerUser() && !comAlarmTermInfo.isPowerFailureFlg();
    }

    /**
     * <p>[概 要] 発生状況一覧用のマスク情報（多発）表示有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return 発生状況一覧用のマスク情報（多発）表示有無
     */
    public boolean isManyMskFlg() {

        // お客様端末かつ警報確認機能使用可否が否の場合trueを返す。
        return clientInfo.isCustomerUser() && !functionNumCheck.isAlarmConfirmCheck();
    }

    /**
     * <p>[概 要] 発生状況一覧用のマスク情報（遠試）表示有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return 発生状況一覧用のマスク情報（遠試）表示有無
     */
    public boolean isEnsikenMskFlg() {

        // お客様端末かつ警報確認機能使用可否が否の場合trueを返す。
        return clientInfo.isCustomerUser() && !comAlarmTermInfo.isDtFlg();
    }

    /**
     * <p>[概 要] 発生状況一覧用の警報種別・警報内容表示有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @param keihousbtCd 警報種別CD
     * @return 発生状況一覧用の警報種別・警報内容表示有無
     */
    public boolean isGenComAlarmKindInfo(int keihousbtCd) {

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
        // 警報種別CDが「ST」の場合
        case KeihouSbtCdConstants.ST:

            return this.isStFlg();
        // 警報種別CDが「通信異常」の場合
        case KeihouSbtCdConstants.COMM_TROUBLE:

            return this.isCommTroubleFlg();
        // 警報種別CDが「停電」の場合
        case KeihouSbtCdConstants.POWER_FAILURE:

            return this.isPowerFailureFlg();

        default:

            break;
        }

        // 表示有り
        return false;
    }
}

/*
 * $Log: GenSttnListComAlarmKindInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */