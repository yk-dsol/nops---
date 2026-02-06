package jp.co.ntt_f.ops.client.monitoring.monitoring.common;

import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.AutoRestConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.GenRestDistingConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.PowerfailInfo;
import jp.co.ntt_f.ops.common.constants.GykFlgConstants;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.MikakuFlgConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;

/**
 * <p>[概 要] 停電ビル管理情報の削除操作の判定をします。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスは static メソッドのみ提供しますが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/03/12 CW22-0127SI 新規</p>
 * <p>[履 歴] 2007/04/02 CW22-0239SI バグ対応</p>
 * <p>[履 歴] 2007/04/13 CW22-0204SI バグ対応</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/03/12 金 鍾煥 初版
 * @author 2007/04/02 原口 雅則 CW22-0239SI バグ対応
 * @author 2007/04/13 原口 雅則 CW22-0204SI バグ対応
 */
public final class PowerfailJudge {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailJudge.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private PowerfailJudge() {
    }

    /**
     * <p>[概 要] ビル停電管理情報削除判定処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param powerfailInfo ビル停電管理情報
     * @param bAuthority 警報確認権限
     * @param iKansiFlg 個別監視フラグ
     * @return true:削除対象　false:削除対象外
     */
    public static boolean isRemovablePowerfailInfo (PowerfailInfo powerfailInfo, boolean bAuthority, int iKansiFlg) {

        //------------------------------------------------------------------
        // ビル停電管理情報削除の条件に該当するものは直ちにリターンし、trueを返す。
        // それ以外は削除対象外としメソッド最後のリターン文でfalseを返す。
        //------------------------------------------------------------------

        // ①自動復旧識別フラグが「復旧あり」の場合（自動復旧が関連しない場合については②以下で判定する）
        // 初回発生確認フラグ、最新発生確認フラグが共に確認済みの場合
        if (powerfailInfo.getAutoRestFlg() == AutoRestConstants.AUTOREST_EXIST) {
            // CW22-0239SI 追加開始
            // 初回復旧確認フラグ、最新復旧確認フラグのいずれかが未確認の場合は消去しない
            if ((powerfailInfo.getFirstRestFlg() == MikakuFlgConstants.NOT_CONFIRMED)
                    || (powerfailInfo.getLatestRestFlg() == MikakuFlgConstants.NOT_CONFIRMED)) {
                return false;
            }
            // CW22-0239SI 追加終了
            return ((powerfailInfo.getFirstGenFlg() == MikakuFlgConstants.CONFIRMED)
                    && (powerfailInfo.getLatestGenFlg() == MikakuFlgConstants.CONFIRMED));
        }

        // ②監視端末の場合
        if (ClientCommonInfo.getInstance().isMonitoringTerminalUser()) {

            // 警報・端子種別設定判定
            if (bAuthority) {

                // 設定有の場合
                return false;
            } else {

                // 設定無の場合
                // 発生・復旧成立の場合
                if (powerfailInfo.getHanteiHeHuFlg() == GenRestDistingConstants.GEN_AND_REST) {

                    return true;
                }
            }
        }

        // ③統制措置端末の場合
        if (ClientCommonInfo.getInstance().isRegulationTerminalUser()) {

            // 個別監視フラグ判定
            if (iKansiFlg == KansiFlagConstants.BASIC) {

                // 基本監視の場合
                // ビル停電管理情報の全ての確認フラグが確認済みの場合
                if (powerfailInfo.isConfirmed()) {
                    return true;
                }
            } else if (iKansiFlg == KansiFlagConstants.INDIVIDUAL) {

                //　個別監視の場合
                // 警報・端子種別設定判定
                if (bAuthority) {

                    // 設定有の場合
                    return false;
                } else {

                    // 設定無の場合
                    // 発生・復旧成立の場合
                    if (powerfailInfo.getHanteiHeHuFlg() == GenRestDistingConstants.GEN_AND_REST) {

                        return true;
                    }
                }
            }
        }

        // ④災害対策用端末の場合
        if (ClientCommonInfo.getInstance().getUserKbnCd() == UserDivCdConstants.RESCUE_TERMINAL_USER) {

            // ビル停電管理情報の全ての確認フラグが確認済みの場合
            if (powerfailInfo.isConfirmed()) {
                return true;
            }
        }

        // ⑤情報表示端末の場合
        if (ClientCommonInfo.getInstance().getUserKbnCd() == UserDivCdConstants.INFO_TERMINAL_USER) {

            // ビル停電管理情報の全ての確認フラグが確認済みの場合
            if (powerfailInfo.isConfirmed()) {
                return true;
            }
        }

        // ⑥お客様監視端末の場合
        if (ClientCommonInfo.getInstance().getUserKbnCd() == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER) {

            // 業拡装置フラグ判定
            if (powerfailInfo.getGyksotiFlg() == GykFlgConstants.FLAG_OFF) {

                // ＢＬ設備の場合
                // ビル停電管理情報の全ての確認フラグが確認済みの場合
                if (powerfailInfo.isConfirmed()) {
                    return true;
                }
            } else if (powerfailInfo.getGyksotiFlg() == GykFlgConstants.FLAG_ON) {

                // 業拡設備の場合
                return false;
            }
        }

        // ⑦お客様端末の場合
        if (ClientCommonInfo.getInstance().isCustomerUser()) {

            // ビル停電管理情報の全ての確認フラグが確認済みの場合
            if (powerfailInfo.isConfirmed()) {
                return true;
            }
        }

        // ここまで判定にひっかからなかった場合削除対象外とする
        return false;
    }

    /**
     * <p>[概 要] ビル停電管理情報削除判定処理（非同期電文）です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CW22-0204SI対応より追加。</p>
     * @param powerfailInfo ビル停電管理情報
     * @param bAuthority 警報確認権限
     * @param iKansiFlg 個別監視フラグ
     * @return true:削除対象　false:削除対象外
     */
    public static boolean isRemovablePowerfailInfoForAsync (
            PowerfailInfo powerfailInfo, boolean bAuthority, int iKansiFlg) {

        // 非同期電文の場合のみであるため自動復旧識別フラグの考慮は要らない。

        // お客様監視端末の場合かつ業拡装置の場合
        if ((ClientCommonInfo.getInstance().getUserKbnCd() == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER)
                && (powerfailInfo.getGyksotiFlg() == GykFlgConstants.FLAG_ON)) {
            // 業拡設備の場合
            // ビル停電管理情報の全ての確認フラグが確認済みの場合
            return powerfailInfo.isConfirmed();
        }
        // 上記以外の場合は既存ロジックで判断する
        return isRemovablePowerfailInfo(powerfailInfo, bAuthority, iKansiFlg);
    }
}

/*
 * $Log: PowerfailJudge.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */