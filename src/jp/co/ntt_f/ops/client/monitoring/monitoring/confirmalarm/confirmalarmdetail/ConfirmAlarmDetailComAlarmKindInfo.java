package jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail;

import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.CommonAlarmTermKindInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.FunctionNumCheck;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;

/**
 * <p>[概 要] 警報確認詳細用の警報・端子種別設定情報です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/25 CWK2-0182 PT 対応。 </p>
 * <p>[履 歴] 2006/4/18  CWK2-0100 SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 * @author 2006/4/18 橋本 浩一 CWK2-0100 SI4 バグ修正
 */
public final class ConfirmAlarmDetailComAlarmKindInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConfirmAlarmDetailComAlarmKindInfo.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * このクラスの唯一のインスタンスです。
     */
    private  static ConfirmAlarmDetailComAlarmKindInfo thisInstance =
        new ConfirmAlarmDetailComAlarmKindInfo();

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
    private ConfirmAlarmDetailComAlarmKindInfo() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    public static ConfirmAlarmDetailComAlarmKindInfo getInstance() {
        return thisInstance;
    }

    /**
     * <p>[概 要] 警報確認詳細用の特定作業表示有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return 警報確認詳細用の特定作業表示
     */
    public boolean isTokuteiOnFlg() {

        // お客様端末の場合trueを返す。
        return clientInfo.isCustomerUser();
    }

    /**
     * <p>[概 要] 警報確認詳細用のＲＥ状態（試験中）表示有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return 警報確認詳細用のＲＥ状態（試験中）表示有無
     */
    public boolean isReTestingFlg() {

        // お客様端末かつRE試験中設定有無が無しの場合trueを返す。
        return clientInfo.isCustomerUser() && !comAlarmTermInfo.isReTestingFlg();
    }

    /**
     * <p>[概 要] 警報確認詳細用の設備状態（試験中）表示有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return 警報確認詳細用の設備状態（試験中）表示有無
     */
    public boolean isSikenFlg() {

        // お客様端末かつDT設定有無が無の場合trueを返す。
        return clientInfo.isCustomerUser() && !comAlarmTermInfo.isDtFlg();
    }

    /**
     * <p>[概 要] 警報確認詳細用の設備状態（対応有り）表示有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return 警報確認詳細用の設備状態（対応有り）表示有無
     */
    public boolean isTaiocyuFlg() {

        // お客様端末の場合trueを返す。
        return clientInfo.isCustomerUser();
    }

    /**
     * <p>[概 要] 警報確認詳細用の設備状態（新設中）表示有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return 警報確認詳細用の設備状態（新設中）表示有無
     */
    public boolean isSinsetuFlg() {

        // お客様端末の場合trueを返す。
        return clientInfo.isCustomerUser();
    }

    /**
     * <p>[概 要] 警報確認詳細用のSMJ設定有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return 警報確認詳細用のSMJ設定有無
     */
    private boolean isSmjFlg() {

        // お客様端末かつSMJ設定有無が無の場合trueを返す。
        return clientInfo.isCustomerUser() && !comAlarmTermInfo.isSmjFlg();
    }

    /**
     * <p>[概 要] 警報確認詳細用のMJ設定有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return 警報確認詳細用のMJ設定有無
     */
    private boolean isMjFlg() {

        // お客様端末かつMJ設定有無が無の場合trueを返す。
        return clientInfo.isCustomerUser() && !comAlarmTermInfo.isMjFlg();
    }

    /**
     * <p>[概 要] 警報確認詳細用のMN設定有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return 警報確認詳細用のMN設定有無
     */
    private boolean isMnFlg() {

        // お客様端末かつMN設定有無が無しの場合trueを返す。
        return clientInfo.isCustomerUser() && !comAlarmTermInfo.isMnFlg();
    }

    /**
     * <p>[概 要] 警報確認詳細用のST設定有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return 警報確認詳細用のST設定有無
     */
    private boolean isStFlg() {

        // お客様端末かつMN設定有無が無しの場合trueを返す。
        return clientInfo.isCustomerUser() && !comAlarmTermInfo.isStFlg();
    }

    /**
     * <p>[概 要] 警報確認詳細用の通信異常設定有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return 警報確認詳細用の通信異常設定有無
     */
    private boolean isCommTroubleFlg() {

        // お客様端末かつ通信異常設定有無が無しの場合trueを返す。
        return clientInfo.isCustomerUser() && !comAlarmTermInfo.isCommTroubleFlg();
    }

    /**
     * <p>[概 要] 警報確認詳細用の停電設定有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return 警報確認詳細用の停電設定有無
     */
    private boolean isPowerFailureFlg() {

        // お客様端末かつ停電設定有無が無しの場合trueを返す。
        return clientInfo.isCustomerUser() && !comAlarmTermInfo.isPowerFailureFlg();
    }

    /**
     * <p>[概 要] 警報確認詳細用の対応分類表示有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return 警報確認詳細用の対応分類表示有無
     */
    public boolean isTaioubunruiFlg() {

        // お客様端末の場合trueを返す。
        return clientInfo.isCustomerUser();
    }

    /**
     * <p>[概 要] 警報確認詳細用の診断表示有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @return 警報確認詳細用の診断表示有無
     */
    public boolean isShindanFlg() {

        // CWK2-0100 SI4 修正開始
        // // お客様端末かつ診断情報表示機能使用可否が否の場合trueを返す。
        // return clientInfo.isCustomerUser()
        //     && !(functionNumCheck.isCheckupInformationCheck() && comAlarmTermInfo.isDiFlg());
        if (!comAlarmTermInfo.isDiFlg()) {
            // お客様端末かつDI設定有無が無でない場合trueを返す。
            return clientInfo.isCustomerUser();
        } else {
            // お客様端末かつ診断情報表示機能使用可否が否の場合trueを返す。
            return clientInfo.isCustomerUser()
                && !(functionNumCheck.isCheckupInformationCheck() && comAlarmTermInfo.isDiFlg());
        }
        // CWK2-0100 SI4 修正終了
    }

    /**
     * <p>[概 要] 警報確認詳細用の警報種別・警報内容表示有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 返却が true の場合は表示無しです。</p>
     * @param keihousbtCd 警報種別CD
     * @return 警報確認詳細用の警報種別・警報内容表示有無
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
 * $Log: ConfirmAlarmDetailComAlarmKindInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */