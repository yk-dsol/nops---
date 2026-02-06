package jp.co.ntt_f.ops.client.monitoring.monitoring.common;

import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ConfirmedFlgConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmInfo;
import jp.co.ntt_f.ops.common.constants.BkeiFlgConstants;
import jp.co.ntt_f.ops.common.constants.EnsikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.HoudenFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoKakuninFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ManyMaskFlgConstants;
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
import jp.co.ntt_f.ops.common.constants.MikakuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.TushinCFlgConstants;
import jp.co.ntt_f.ops.message.cs.common.AlarmDetailBO;


/**
 * <p>[概 要] 警報確認一覧、警報確認詳細画面に表示する警報を判定するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/21 CWK2-0157 PT2 対応。</p>
 * <p>[履 歴] 2007/01/17 v2_2-18 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 * @author 2006/06/21 梶村 健太 CWK2-0157 PT2 バグ修正
 * @author 2007/01/17 金 鍾煥 v2_2-18 変更
 */
public final class ConfirmAlarmDispJuge {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConfirmAlarmDispJuge.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private ConfirmAlarmDispJuge() {
    }

    /**
     * <p>[概 要] 表示対象の警報か判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfo 警報キャッシュの警報情報
     * @param heHuFlg 発生復旧フラグ
     * @return true:表示対象 false:表示対象外
     */
    public static boolean isDispAlarm(AlarmInfo alarmInfo, int heHuFlg) {
        Parameters params = new Parameters();
        // M系･簡易RE識別フラグ設定
        params.setMbFlg(alarmInfo.getMbFlg());
        // 警報種別CD設定
        params.setKeihousbtCd(alarmInfo.getKeihousbtCd());
        // 最新警報マスク中フラグ設定
        params.setKeihoMskcFlg(alarmInfo.getNewestKeihoMskcFlg());
        // 最新停電マスク中フラグ設定
        params.setTidenmskcFlg(alarmInfo.getNewestTidenmskcFlg());
        // 最新多発マスク中フラグ設定
        params.setManyMaskFlg(alarmInfo.getNewestManyMaskFlg());
        // 最新遠隔試験中フラグ設定
        params.setEnsikenFlg(alarmInfo.getNewestEnsikenFlg());
        // 最新放電中マスクフラグ設定
        params.setHoudenFlg(alarmInfo.getNewestHoudenFlg());
        // 最新通信異常マスク中フラグ設定
        params.setTushincFlg(alarmInfo.getNewestTushincFlg());
        // 最新B系マスク中フラグ設定
        params.setBkeiFlg(alarmInfo.getNewestBkeiFlg());
        // 警報確認フラグ設定処理
        if (heHuFlg == HeHuFlgConstants.GENERATING) {
            // 対象警報が発生の場合
            // 警報確認フラグ(発生)設定
            params.setKeihoKakuninFlg(alarmInfo.getGenKeihoKakuninFlg());
            // 配信対象区分(発生)設定
            params.setMikakuFlg(alarmInfo.getGenMikakuFlg());
            // 確認済みフラグ(発生)設定
            params.setConfirmedFlg(alarmInfo.getGenConfirmedFlg());
        } else {
            // 対象警報が復旧の場合
            // 警報確認フラグ(復旧)設定
            params.setKeihoKakuninFlg(alarmInfo.getRestKeihoKakuninFlg());
            // 配信対象区分(復旧)設定
            params.setMikakuFlg(alarmInfo.getRestMikakuFlg());
            // 確認済みフラグ(復旧)設定
            params.setConfirmedFlg(alarmInfo.getRestConfirmedFlg());
        }

        return isDispAlarm(params);
    }

    /**
     * <p>[概 要] 表示対象の警報か判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmDetailBO 警報個別オブジェクト
     * @return true:表示対象 false:表示対象外
     */
    public static boolean isDispAlarm(AlarmDetailBO alarmDetailBO) {
        Parameters params = new Parameters();
        // M系･簡易RE識別フラグ設定
        params.setMbFlg(alarmDetailBO.getMbFlg());
        /// 警報種別CD設定
        params.setKeihousbtCd(alarmDetailBO.getKeihousbtCd());
        // 警報マスク中フラグ設定
        params.setKeihoMskcFlg(alarmDetailBO.getKeihoMskcFlg());
        // 停電マスク中フラグ設定
        params.setTidenmskcFlg(alarmDetailBO.getTidenmskcFlg());
        // 多発マスク中フラグ設定
        params.setManyMaskFlg(alarmDetailBO.getManyMaskFlg());
        // 遠隔試験中フラグ設定
        params.setEnsikenFlg(alarmDetailBO.getEnsikenFlg());
        // 放電中マスクフラグ設定
        params.setHoudenFlg(alarmDetailBO.getHoudenFlg());
        // 通信異常マスク中フラグ設定
        params.setTushincFlg(alarmDetailBO.getTushincFlg());
        // B系マスク中フラグ設定
        params.setBkeiFlg(alarmDetailBO.getBkeiFlg());
        // 警報確認フラグ設定
        params.setKeihoKakuninFlg(alarmDetailBO.getKeihoKakuninFlg());
        // 配信対象区分
        params.setMikakuFlg(alarmDetailBO.getMikakuFlg());
        // 確認済みフラグ設定(未確認を固定で設定)
        params.setConfirmedFlg(ConfirmedFlgConstants.UNCONFIRMED);

        return isDispAlarm(params);
    }

    /**
     * <p>[概 要] 表示対象の警報か判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param params メソッドパラメータ
     * @return true:表示対象 false:表示対象外
     */
    private static boolean isDispAlarm(Parameters params) {
        //------------------------------------------------------------------
        // 警報確認詳細の表示対象とする警報には
        // 多数の表示条件があるので消去法で表示対象の警報を抽出する。
        // 表示対象外の条件に該当するものは直ちにリターンし、falseを返す。
        // それ以外の警報は表示対象としメソッド最後のリターン文でtrueを返す。
        //------------------------------------------------------------------

        // 警報確認フラグ・配信対象区分判定
        if (params.getKeihoKakuninFlg() != KeihoKakuninFlgConstants.FLAG_ON
                || params.getMikakuFlg() == MikakuFlgConstants.CONFIRMED
                || params.getConfirmedFlg() == ConfirmedFlgConstants.CONFIRMED) {
            // 警報確認有り以外、または配信対象区分確認した、または確認済みの場合、表示対象外
            return false;
        }

        // 警報情報.M系･簡易RE識別フラグ判定処理
        // M系、簡易RE(B系)で表示判定処理を分岐する
        if (params.getMbFlg() == MbFlgConstants.M) {
            //--------------------------
            // M系の場合の表示判定処理
            //--------------------------

            // 警報種別判定処理
            switch (params.getKeihousbtCd()) {
                // CWK2-0157 PT2 修正開始
                //case KeihouSbtCdConstants.SMJ:
                //    // 警報種別がSMJの場合
                //
                //    // SMJは全て表示対象。 ブレーク後、メソッド最後のリターン文でtrueを返す
                //    break;
                //
                //case KeihouSbtCdConstants.COMM_TROUBLE:
                //    // 警報種別が通信異常の場合
                //
                //    // 通信異常マスクフラグ判定
                //    if (params.getTushincFlg() != TushinCFlgConstants.NORMAL) {
                //        // 通常以外の場合
                //
                //        // 表示対象外
                //        return false;
                //    }
                //
                //    // 表示対象
                //    break;

                case KeihouSbtCdConstants.SMJ:
                    // 警報種別がSMJの場合
                    // SMJ、通信異常、MJ、停電、MN、STは同様の処理なのでフォールスルー
                case KeihouSbtCdConstants.COMM_TROUBLE:
                    // 警報種別が通信異常の場合
                    // SMJ、通信異常、MJ、停電、MN、STは同様の処理なのでフォールスルー
                // CWK2-0157 PT2 修正終了
                case KeihouSbtCdConstants.MJ:
                    // 警報種別がMJの場合
                    // SMJ、通信異常、MJ、停電、MN、STは同様の処理なのでフォールスルー
                //v2_2-18 削除開始
                // case KeihouSbtCdConstants.POWER_FAILURE:
                //    // 警報種別が停電の場合
                //    // SMJ、通信異常、MJ、停電、MN、STは同様の処理なのでフォールスルー
                //v2_2-18 変更終了
                case KeihouSbtCdConstants.MN:
                    // 警報種別がMNの場合
                    // SMJ、通信異常、MJ、停電、MN、STは同様の処理なのでフォールスルー
                case KeihouSbtCdConstants.ST:
                    // 警報種別がSTの場合

                    // 警報マスク中フラグ判定
                    if (params.getKeihoMskcFlg() != KeihoMskcFlgConstants.NOMAL) {
                        // 通常以外の場合

                        // 表示対象外
                        return false;
                    }
                    // 停電マスク中フラグ判定
                    if (params.getTidenmskcFlg() != TidenMskcFlgConstants.FLG_GENERAL) {
                        // マスク無し以外の場合

                        // 表示対象外
                        return false;
                    }
                    // 多発警報マスク中フラグ判定
                    if (params.getManyMaskFlg() != ManyMaskFlgConstants.NOT_MANY_MASK) {
                        // 通常以外の場合

                        // 表示対象外
                        return false;
                    }
                    // 遠隔試験中フラグ判定
                    if (params.getEnsikenFlg() != EnsikenFlgConstants.FLG_NON_TEST) {
                        // 遠隔試験外以外の場合

                        // 表示対象外
                        return false;
                    }
                    // 放電中マスクフラグ判定
                    if (params.getHoudenFlg() != HoudenFlgConstants.GENERAL) {
                        // 通常以外の場合

                        // 表示対象外
                        return false;
                    }
                    // CWK2-0157 PT2 追加開始
                    // 通信異常マスクフラグ判定
                    if (params.getTushincFlg() != TushinCFlgConstants.NORMAL) {
                        // 通常以外の場合

                        // 表示対象外
                        return false;
                    }
                    // CWK2-0157 PT2 追加終了

                    // 上記条件に該当しなかったものは表示対象
                    break;

                default:
                    // 前述の条件に該当しないものは表示対象外
                    return false;
            }

        } else if (params.getMbFlg() == MbFlgConstants.BKUPRE) {
            //----------------------------------
            // 簡易RE(B系)の場合の表示判定処理
            //----------------------------------

            // 警報種別判定処理
            switch (params.getKeihousbtCd()) {

                case KeihouSbtCdConstants.COMM_TROUBLE:
                    // 警報種別が通信異常の場合

                    // B系の場合は通信異常マスクも関係ないので、
                    // 通信異常は全て表示対象とする
                    break;

                case KeihouSbtCdConstants.MJ:
                    // 警報種別がMJの場合
                    // MJ、MNは同様の処理なのでフォールスルーさせる
                case KeihouSbtCdConstants.MN:
                    // 警報種別がMNの場合

                    // 警報マスク中フラグ判定
                    if (params.getKeihoMskcFlg() != KeihoMskcFlgConstants.NOMAL) {
                        // 通常以外の場合

                        // 表示対象外
                        return false;
                    }
                    // 停電マスク中フラグ判定
                    if (params.getTidenmskcFlg() != TidenMskcFlgConstants.FLG_GENERAL) {
                        // マスク無し以外の場合

                        // 表示対象外
                        return false;
                    }
                    // 多発警報マスク中フラグ判定
                    if (params.getManyMaskFlg() != ManyMaskFlgConstants.NOT_MANY_MASK) {
                        // 通常以外の場合

                        // 表示対象外
                        return false;
                    }
                    // 遠隔試験中フラグ判定
                    if (params.getEnsikenFlg() != EnsikenFlgConstants.FLG_NON_TEST) {
                        // 遠隔試験外以外の場合

                        // 表示対象外
                        return false;
                    }
                    // 放電中マスクフラグ判定
                    if (params.getHoudenFlg() != HoudenFlgConstants.GENERAL) {
                        // 通常以外の場合

                        // 表示対象外
                        return false;
                    }
                    // B系マスクフラグ判定
                    if (params.getBkeiFlg() != BkeiFlgConstants.FLG_GENERAL) {
                        // 通常以外の場合

                        // 表示対象外
                        return false;
                    }

                    // 表示対象
                    break;

                default:

                    // 前述の条件に該当しないものは表示対象外
                    return false;
            }

        }

        // 全ての条件で除外されなかった警報をtrueで返す
        return true;
    }

    /**
     * <p>[概 要] メソッド間の受け渡しに使用するパラメータ内部クラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 大畑 康一
     */
    private static class Parameters {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: ConfirmAlarmDispJuge.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * M系･簡易RE識別フラグです。
         */
        private int mbFlg = NullValueConstants.INT_NULL;

        /**
         * 警報種別CDです。
         */
        private int keihousbtCd = NullValueConstants.INT_NULL;

        /**
         * 警報マスク中フラグです。
         */
        private int keihoMskcFlg = NullValueConstants.INT_NULL;

        /**
         * 停電マスク中フラグです。
         */
        private int tidenmskcFlg = NullValueConstants.INT_NULL;

        /**
         * 多発警報マスク中フラグです。
         */
        private int manyMaskFlg = NullValueConstants.INT_NULL;

        /**
         * 遠隔試験中フラグです。
         */
        private int ensikenFlg = NullValueConstants.INT_NULL;

        /**
         * 放電マスク中フラグです。
         */
        private int houdenFlg = NullValueConstants.INT_NULL;

        /**
         * 通信異常マスク中フラグです。
         */
        private int tushincFlg = NullValueConstants.INT_NULL;

        /**
         * B系マスク中フラグです。
         */
        private int bkeiFlg = NullValueConstants.INT_NULL;

        /**
         * 警報確認フラグです。
         */
        private int keihoKakuninFlg = NullValueConstants.INT_NULL;

        /**
         * 配信対象区分です。
         */
        private int mikakuFlg = NullValueConstants.INT_NULL;

        /**
         * 確認済みフラグです。
         */
        private int confirmedFlg = NullValueConstants.INT_NULL;

        /**
         * <p>[概 要] M系･簡易RE識別フラグを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return M系･簡易RE識別フラグ
         */
        int getMbFlg() {
            return mbFlg;
        }

        /**
         * <p>[概 要] M系･簡易RE識別フラグを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newMbFlg M系･簡易RE識別フラグ
         */
        void setMbFlg(int newMbFlg) {
            mbFlg = newMbFlg;
        }

        /**
         * <p>[概 要] 警報種別CDを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 警報種別CD
         */
        int getKeihousbtCd() {
            return keihousbtCd;
        }

        /**
         * <p>[概 要] 警報種別CDを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newKeihousbtCd 警報種別CD
         */
        void setKeihousbtCd(int newKeihousbtCd) {
            keihousbtCd = newKeihousbtCd;
        }

        /**
         * <p>[概 要] 警報マスク中フラグを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 警報マスク中フラグ
         */
        int getKeihoMskcFlg() {
            return keihoMskcFlg;
        }

        /**
         * <p>[概 要] 警報マスク中フラグを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newKeihoMskcFlg 警報マスク中フラグ
         */
        void setKeihoMskcFlg(int newKeihoMskcFlg) {
            keihoMskcFlg = newKeihoMskcFlg;
        }

        /**
         * <p>[概 要] 停電マスク中フラグを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 停電マスク中フラグ
         */
        int getTidenmskcFlg() {
            return tidenmskcFlg;
        }

        /**
         * <p>[概 要] 停電マスク中フラグを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newTidenmskcFlg 停電マスク中フラグ
         */
        void setTidenmskcFlg(int newTidenmskcFlg) {
            tidenmskcFlg = newTidenmskcFlg;
        }

        /**
         * <p>[概 要] 多発警報マスク中フラグを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 多発警報マスク中フラグ
         */
        int getManyMaskFlg() {
            return manyMaskFlg;
        }

        /**
         * <p>[概 要] 多発警報マスク中フラグを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newManyMaskFlg 多発警報マスク中フラグ
         */
        void setManyMaskFlg(int newManyMaskFlg) {
            manyMaskFlg = newManyMaskFlg;
        }

        /**
         * <p>[概 要] 遠隔試験中フラグを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 遠隔試験中フラグ
         */
        int getEnsikenFlg() {
            return ensikenFlg;
        }

        /**
         * <p>[概 要] 遠隔試験中フラグを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newEnsikenFlg 遠隔試験中フラグ
         */
        void setEnsikenFlg(int newEnsikenFlg) {
            ensikenFlg = newEnsikenFlg;
        }

        /**
         * <p>[概 要] 放電マスク中フラグを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 放電マスク中フラグ
         */
        int getHoudenFlg() {
            return houdenFlg;
        }

        /**
         * <p>[概 要] 放電マスク中フラグを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newHhoudenFlg 放電マスク中フラグ
         */
        void setHoudenFlg(int newHhoudenFlg) {
            houdenFlg = newHhoudenFlg;
        }

        /**
         * <p>[概 要] 通信異常マスク中フラグを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 通信異常マスク中フラグ
         */
        int getTushincFlg() {
            return tushincFlg;
        }

        /**
         * <p>[概 要] 通信異常マスク中フラグを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newTushincFlg 通信異常マスク中フラグ
         */
        void setTushincFlg(int newTushincFlg) {
            tushincFlg = newTushincFlg;
        }

        /**
         * <p>[概 要] B系マスク中フラグを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return B系マスク中フラグ
         */
        int getBkeiFlg() {
            return bkeiFlg;
        }

        /**
         * <p>[概 要] B系マスク中フラグを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newBkeiFlg B系マスク中フラグ
         */
        void setBkeiFlg(int newBkeiFlg) {
            bkeiFlg = newBkeiFlg;
        }

        /**
         * <p>[概 要] 警報確認フラグを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 警報確認フラグ
         */
        int getKeihoKakuninFlg() {
            return keihoKakuninFlg;
        }

        /**
         * <p>[概 要] 警報確認フラグを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newKeihoKakuninFlg 警報確認フラグ
         */
        void setKeihoKakuninFlg(int newKeihoKakuninFlg) {
            keihoKakuninFlg = newKeihoKakuninFlg;
        }

        /**
         * <p>[概 要] 配信対象区分を取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 配信対象区分
         */
        int getMikakuFlg() {
            return mikakuFlg;
        }

        /**
         * <p>[概 要] 配信対象区分を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newMikakuFlg 配信対象区分
         */
        void setMikakuFlg(int newMikakuFlg) {
            mikakuFlg = newMikakuFlg;
        }

        /**
         * <p>[概 要] 確認済みフラグを取得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 確認済みフラグ
         */
        int getConfirmedFlg() {
            return confirmedFlg;
        }

        /**
         * <p>[概 要] 確認済みフラグを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newConfirmedFlg 確認済みフラグ
         */
        void setConfirmedFlg(int newConfirmedFlg) {
            confirmedFlg = newConfirmedFlg;
        }

    }

}

/*
 * $Log: ConfirmAlarmDispJuge.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */