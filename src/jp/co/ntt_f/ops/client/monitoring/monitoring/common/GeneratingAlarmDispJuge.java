package jp.co.ntt_f.ops.client.monitoring.monitoring.common;

import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.UdgenScrDispFlgConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmInfo;
import jp.co.ntt_f.ops.common.constants.HoudenFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ManyMaskFlgConstants;
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.TushinCFlgConstants;
import jp.co.ntt_f.ops.message.cs.common.AlarmDetailBO;


/**
 * <p>[概 要] 発生系画面に表示する警報を判定するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 */
public final class GeneratingAlarmDispJuge {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GeneratingAlarmDispJuge.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private GeneratingAlarmDispJuge() {
    }

    /**
     * <p>[概 要] 表示対象の警報か判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfo 警報キャッシュの警報情報
     * @return true:表示対象 false:表示対象外
     */
    public static boolean isDispAlarm(AlarmInfo alarmInfo) {
        Parameters params = new Parameters();
        // M系･簡易RE識別フラグ設定
        params.setMbFlg(alarmInfo.getMbFlg());
        /// 警報種別CD設定
        params.setKeihousbtCd(alarmInfo.getKeihousbtCd());
        // 停電マスク中フラグ設定
        params.setTidenmskcFlg(alarmInfo.getNewestTidenmskcFlg());
        // 多発マスク中フラグ設定
        params.setManyMaskFlg(alarmInfo.getNewestManyMaskFlg());
        // 放電中マスクフラグ設定
        params.setHoudenFlg(alarmInfo.getNewestHoudenFlg());
        // 通信異常マスク中フラグ設定
        params.setTushincFlg(alarmInfo.getNewestTushincFlg());
        // 最新B系マスク中フラグ設定
        params.setBkeiFlg(alarmInfo.getNewestBkeiFlg());

        // 多発警報マスク発生保持警報判定処理
        if (alarmInfo.getNewestManyMaskFlg() == ManyMaskFlgConstants.MANY_MASK
                && alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {
            // 多発警報マスク設定がされている警報で、
            // かつ発生中画面表示フラグが"表示する"の場合は、発生保持警報なので表示対象とする
            return true;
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
        // 停電マスク中フラグ設定
        params.setTidenmskcFlg(alarmDetailBO.getTidenmskcFlg());
        // 多発マスク中フラグ設定
        params.setManyMaskFlg(alarmDetailBO.getManyMaskFlg());
        // 放電中マスクフラグ設定
        params.setHoudenFlg(alarmDetailBO.getHoudenFlg());
        // 通信異常マスク中フラグ設定
        params.setTushincFlg(alarmDetailBO.getTushincFlg());
        // B系マスク中フラグ設定
        params.setBkeiFlg(alarmDetailBO.getBkeiFlg());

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
        //----------------------------------------------------------------
        // 消去法で表示対象の警報を抽出する。
        // 表示対象外の条件に該当するものは直ちにリターンし、falseを返す。
        // それ以外の警報はメソッド最後のリターン文でtrueを返す。
        //----------------------------------------------------------------


        // 警報情報.M系･簡易RE識別フラグ判定処理
        // M系、簡易RE(B系)で表示判定処理を分岐する
        if (params.getMbFlg() == MbFlgConstants.M) {
            //--------------------------
            // M系の場合の表示判定処理
            //--------------------------

            // 警報種別判定処理
            switch (params.getKeihousbtCd()) {
                case KeihouSbtCdConstants.SMJ:
                    // 警報種別がSMJの場合

                    // SMJは全て表示対象。 ブレーク後、メソッド最後のリターン文でtrueを返す
                    break;

                case KeihouSbtCdConstants.COMM_TROUBLE:
                    // 警報種別が通信異常の場合

                    // 通信異常マスクフラグ判定
                    if (params.getTushincFlg() != TushinCFlgConstants.NORMAL) {
                        // 通常以外の場合

                        // 表示対象外
                        return false;
                    }

                    // 表示対象
                    break;

                case KeihouSbtCdConstants.MJ:
                    // 警報種別がMJの場合
                    // MJ、停電、MNは同様の処理なのでフォールスルー
                case KeihouSbtCdConstants.POWER_FAILURE:
                    // 警報種別が停電の場合
                    // MJ、停電、MNは同様の処理なのでフォールスルー
                case KeihouSbtCdConstants.MN:
                    // 警報種別がMNの場合

                    // 停電マスク中フラグ判定
                    if (params.getTidenmskcFlg() == TidenMskcFlgConstants.BEFORE_JUDGE) {
                        // 判断前の場合

                        // 表示対象外
                        return false;
                    }
                    // 多発警報マスク中フラグ判定
                    if (params.getManyMaskFlg() != ManyMaskFlgConstants.NOT_MANY_MASK) {
                        // 通常以外の場合

                        // 表示対象外
                        return false;
                    }
                    // 放電中マスクフラグ判定
                    if (params.getHoudenFlg() != HoudenFlgConstants.GENERAL) {
                        // 通常以外の場合

                        // 表示対象外
                        return false;
                    }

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

                    // 停電マスク中フラグ判定
                    if (params.getTidenmskcFlg() == TidenMskcFlgConstants.BEFORE_JUDGE) {
                        // 判断前の場合

                        // 表示対象外
                        return false;
                    }
                    // 多発警報マスク中フラグ判定
                    if (params.getManyMaskFlg() != ManyMaskFlgConstants.NOT_MANY_MASK) {
                        // 通常以外の場合

                        // 表示対象外
                        return false;
                    }
                    // 放電中マスクフラグ判定
                    if (params.getHoudenFlg() != HoudenFlgConstants.GENERAL) {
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
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 大畑 康一
     */
    private static class Parameters {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: GeneratingAlarmDispJuge.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * M系･簡易RE識別フラグです。
         */
        private int mbFlg = NullValueConstants.INT_NULL;

        /**
         * 警報種別CDです。
         */
        private int keihousbtCd = NullValueConstants.INT_NULL;

        /**
         * 停電マスク中フラグです。
         */
        private int tidenmskcFlg = NullValueConstants.INT_NULL;

        /**
         * 多発警報マスク中フラグです。
         */
        private int manyMaskFlg = NullValueConstants.INT_NULL;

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
        public int getTushincFlg() {
            return tushincFlg;
        }

        /**
         * <p>[概 要] 通信異常マスク中フラグを設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newTushincFlg 通信異常マスク中フラグ
         */
        public void setTushincFlg(int newTushincFlg) {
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

    }

}

/*
 * $Log: GeneratingAlarmDispJuge.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */