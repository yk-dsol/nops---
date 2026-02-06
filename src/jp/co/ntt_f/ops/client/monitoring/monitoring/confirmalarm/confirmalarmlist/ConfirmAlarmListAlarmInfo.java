package jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmlist;

import java.util.Date;
import jp.co.ntt_f.ops.base.util.misc.Formatter;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.CommonAlarmTermKindInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.UnconfirmedArmInfo;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;

/**
 * <p>[概 要] 警報確認一覧機能で使用する警報情報を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/4/14 CWK2-0104 SI4 対応。
 *            2006/12/27 v2_2-02 変更。
 *            2007/04/17 CW22-0282SI 変更
 *            2007/11/03 v3_1-23 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 服部 真一
 * @author 2006/4/14 梶村 健太 CWK2-0104 SI4 対応
 * @author 2006/12/27 方頴慧 v2_2-02 変更
 * @author 2007/03/28 方頴慧 CW22-0212 SI バグ修正
 * @author 2007/04/17 方頴慧 CW22-0282 SI 変更
 * @author 2007/11/03 方頴慧　v3_1-23 変更
 */
public final class ConfirmAlarmListAlarmInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConfirmAlarmListAlarmInfo.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * サービスセンタ名称の文字列長です。
     */
    private static final int LEN_SC_NM = 20;

    /**
     * ビルランク記号の文字列長です。
     */
    private static final int LEN_BILRANK_NM = 2;

    /**
     * ビル名称の文字列長です。
     */
    private static final int LEN_BILNM_NM = 24;

    /**
     * ビル読み仮名の文字列長です。
     */
    private static final int LEN_BILYOMI_NM = 60;

    /**
     * 監視資産管理会社名称の文字列長です。
     */
    private static final int LEN_BILSISNKAI_NM = 42;

    /**
     * 入局状態です。
     */
    private static final String TEXT_ENTER_STAT = "●";

    /**
     * 警報件数の最大表示桁数です。
     */
    private static final int NUM_MAX_BEAMS = 6;

    /**
     * 警報件数の小数点以下桁数です。
     */
    private static final int NUM_BELOW_DECIMAL = 0;

    /**
     * 故障警報件数が0件です。
     */
    public static final int NUM_ZERO_AFFAIR = 0;
    //v2_2-02 削除開始
    /**
     * 入局無し0件です。
     */
    //public static final int NUM_ZERO_ENTER = 0;
    //v2_2-02 削除終了
    /**
     * ビル情報のビルIDです。
     */
    private String billId;

    /**
     * ビル情報のブロック支店CDです。
     */
    private int sitenCd = NullValueConstants.INT_NULL;

    /**
     * ビル情報のブロック支店名称です。
     */
    private String sitenNm;

    /**
     * ビル情報の県域支店CDです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;

    /**
     * ビル情報の県域支店名称です。
     */
    private String eigyoNm;

    /**
     * ビル情報のサービスセンタCDです。
     */
    private int scCd = NullValueConstants.INT_NULL;

    /**
     * ビル情報のサービスセンタ名称です。
     */
    private String scNm;

    /**
     * ビル情報のビルランクCDです。
     */
    private int blrankCd = NullValueConstants.INT_NULL;

    /**
     * ビル情報のビルランク記号です。
     */
    private String billRk;

    /**
     * ビル情報のビル名称です。
     */
    private String billNm;

    /**
     * ビル情報のビル読み仮名です。
     */
    private String billKnm;

    /**
     * ビル情報の監視資産管理会社CDです。
     */
    private int kSisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * ビル情報の監視資産管理会社名称です。
     */
    private String kSisnkaiNm;
    //v2_2-02 削除開始
    /**
     * ビル情報の入局状態です。
     */
    //private int enterStat = NullValueConstants.INT_NULL;

    /**
     * ビル情報の特定作業中フラグです。
     */
    //private int tokuteiOnFlg = NullValueConstants.INT_NULL;
    //v2_2-02 削除終了
    /**
     * ビル情報の未確認警報情報です。
     */
    private UnconfirmedArmInfo unconfirmedArmInfo = null;

    /**
     * 未確認警報情報のSMJ(発生)件数です。
     */
    private int smjGenCnt = 0;

    /**
     * 未確認警報情報のSMJ(復旧)件数です。
     */
    private int smjRestCnt = 0;

    /**
     * 未確認警報情報のMJ(発生)件数です。
     */
    private int mjGenCnt = 0;

    /**
     * 未確認警報情報のMJ(復旧)件数です。
     */
    private int mjRestCnt = 0;

    /**
     * 未確認警報情報のMN(発生)件数です。
     */
    private int mnGenCnt = 0;

    /**
     * 未確認警報情報のMN(復旧)件数です。
     */
    private int mnRestCnt = 0;

    /**
     * 未確認警報情報のST(発生)件数です。
     */
    private int stGenCnt = 0;

    /**
     * 未確認警報情報のST(復旧)件数です。
     */
    private int stRestCnt = 0;

    /**
     * 未確認警報情報の通信異常(発生)件数です。
     */
    private int commtrblGenCnt = 0;

    /**
     * 未確認警報情報の通信異常(復旧)件数です。
     */
    private int commtrblRestCnt = 0;

    /**
     * 未確認警報情報の停電(発生)件数です。
     */
    private int powerfailGenCnt = 0;

    /**
     * 未確認警報情報の停電(復旧)件数です。
     */
    private int powerfailRestCnt = 0;

    /**
     * 未確認警報情報の警報発生日時です。
     */
    private Date unconfirmAlarmGenDt;

    /**
     * 共通の警報・端子種別設定情報です。
     */
    private CommonAlarmTermKindInfo comAlarmTermInfo = CommonAlarmTermKindInfo.getInstance();

    /**
     * 端末共通情報です。
     */
    private ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();

    /**
     * 色種別です
     */
    private int colorCd = NullValueConstants.INT_NULL;

    /**
     * 警報種別です
     */
    private int alarmKindCd = NullValueConstants.INT_NULL;
    //v3_1-23 追加開始
    /**
     * SMJ警報種別です
     */
    private int smjAlarmStateCd = NullValueConstants.INT_NULL;

    /**
     * ビル情報の確認警報更新フラグです。
     */
    private int confirmUpdFlg = NullValueConstants.INT_NULL;

    /**
     * 対応分類付与警報数です。
     */
    private int taiouKindCnt = NullValueConstants.INT_NULL;

    //v3_1-23 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ConfirmAlarmListAlarmInfo() {
    }

    /**
     * <p>[概 要] ビル情報のビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報のビルID
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビル情報のビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビル情報のビルID
     */
    public void setBillId(String newBillId) {
        billId = newBillId;
    }

    /**
     * <p>[概 要] ビル情報のブロック支店CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報のブロック支店CD
     */
    public int getSitenCd() {
        return sitenCd;
    }

    /**
     * <p>[概 要] ビル情報のブロック支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd ビル情報のブロック支店CD
     */
    public void setSitenCd(int newSitenCd) {
        sitenCd = newSitenCd;
    }

    /**
     * <p>[概 要] ビル情報のブロック支店名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報のブロック支店名称
     */
    public String getSitenNm() {
        return sitenNm;
    }

    /**
     * <p>[概 要] ビル情報のブロック支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenNm ビル情報のブロック支店名称
     */
    public void setSitenNm(String newSitenNm) {
        sitenNm = newSitenNm;
    }

    /**
     * <p>[概 要] ビル情報の県域支店CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報の県域支店CD
     */
    public int getEigyoCd() {
        return eigyoCd;
    }

    /**
     * <p>[概 要] ビル情報の県域支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd ビル情報の県域支店CD
     */
    public void setEigyoCd(int newEigyoCd) {
        eigyoCd = newEigyoCd;
    }

    /**
     * <p>[概 要] ビル情報の県域支店名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報の県域支店名称
     */
    public String getEigyoNm() {
        return eigyoNm;
    }

    /**
     * <p>[概 要] ビル情報の県域支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoNm ビル情報の県域支店名称
     */
    public void setEigyoNm(String newEigyoNm) {
        eigyoNm = newEigyoNm;
    }

    /**
     * <p>[概 要] ビル情報のサービスセンタCDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報のサービスセンタCD
     */
    public int getScCd() {
        return scCd;
    }

    /**
     * <p>[概 要] ビル情報のサービスセンタCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCd ビル情報のサービスセンタCD
     */
    public void setScCd(int newScCd) {
        scCd = newScCd;
    }

    /**
     * <p>[概 要] ビル情報のサービスセンタ名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報のサービスセンタ名称
     */
    public String getScNm() {
        return scNm;
    }

    /**
     * <p>[概 要] ビル情報のサービスセンタ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScNm ビル情報のサービスセンタ名称
     */
    public void setScNm(String newScNm) {
        scNm = newScNm;
    }

    /**
     * <p>[概 要] テーブル表示用サービスセンタ名称を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集したサービスセンタ名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ名称
     */
    public String getTableScNm() {

        if (this.scNm == null) {

            // サービスセンタ名称がnullの場合は"？"でパディングして返す
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_SC_NM);
        }
        return scNm;
    }

    /**
     * <p>[概 要] ビル情報のビルランクCDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報のビルランクCD
     */
    public int getBlrankCd() {
        return blrankCd;
    }

    /**
     * <p>[概 要] ビル情報のビルランクCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlrankCd ビル情報のビルランクCD
     */
    public void setBlrankCd(int newBlrankCd) {
        blrankCd = newBlrankCd;
    }

    /**
     * <p>[概 要] ビル情報のビルランク記号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報のビルランク記号
     */
    public String getBillRk() {
        return billRk;
    }

    /**
     * <p>[概 要] ビル情報のビルランク記号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillRk ビル情報のビルランク記号
     */
    public void setBillRk(String newBillRk) {
        billRk = newBillRk;
    }

    /**
     * <p>[概 要] テーブル表示用ビルランク記号を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集したビルランク記号を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランク記号
     */
    public String getTableBillRk() {

        if (this.billRk == null) {

            // ビルランク記号がnullの場合は"？"でパディングして返す
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_BILRANK_NM);
        }
        return billRk;
    }

    /**
     * <p>[概 要] ビル情報のビル名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報のビル名称
     */
    public String getBillNm() {
        return billNm;
    }

    /**
     * <p>[概 要] ビル情報のビル名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillNm ビル情報のビル名称
     */
    public void setBillNm(String newBillNm) {
        billNm = newBillNm;
    }

    /**
     * <p>[概 要] テーブル表示用ビル名称を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集したビル名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称
     */
    public String getTableBillNm() {

        if (this.billNm == null) {

            // ビル名称がnullの場合は"？"でパディングして返す
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_BILNM_NM);
        }
        return billNm;
    }

    /**
     * <p>[概 要] ビル情報のビル読み仮名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報のビル読み仮名
     */
    public String getBillKnm() {
        return billKnm;
    }

    /**
     * <p>[概 要] ビル情報のビル読み仮名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillKnm ビル情報のビル読み仮名
     */
    public void setBillKnm(String newBillKnm) {
        billKnm = newBillKnm;
    }

    /**
     * <p>[概 要] テーブル表示用ビル読み仮名を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集したビル読み仮名を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル読み仮名
     */
    public String getTableBillKnm() {

        if (this.billKnm == null) {

            // ビル読み仮名がnullの場合は"－"でパディングして返す
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_HYPHEN, LEN_BILYOMI_NM);
        }
        return billKnm;
    }

    /**
     * <p>[概 要] ビル情報の監視資産管理会社CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報の監視資産管理会社CD
     */
    public int getKSisnkaiCd() {
        return kSisnkaiCd;
    }

    /**
     * <p>[概 要] ビル情報の監視資産管理会社CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiCd ビル情報の監視資産管理会社CD
     */
    public void setKSisnkaiCd(int newSisnkaiCd) {
        kSisnkaiCd = newSisnkaiCd;
    }

    /**
     * <p>[概 要] ビル情報の監視資産管理会社名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報の監視資産管理会社名称
     */
    public String getKSisnkaiNm() {
        return kSisnkaiNm;
    }

    /**
     * <p>[概 要] ビル情報の監視資産管理会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiNm ビル情報の監視資産管理会社名称
     */
    public void setKSisnkaiNm(String newSisnkaiNm) {
        kSisnkaiNm = newSisnkaiNm;
    }

    /**
     * <p>[概 要] テーブル表示用監視資産管理会社名称を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した監視資産管理会社名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視資産管理会社名称
     */
    public String getTableKSisnkaiNm() {

        if (this.kSisnkaiNm == null) {

            // 監視資産管理会社名称がnullの場合は"？"でパディングして返す
            return StringUtil.rightPadding(PaddingCharConstants.DOUBLE_PADDING_CHAR,
                    PaddingCharConstants.DOUBLE_QUEST, LEN_BILSISNKAI_NM);
        }
        // 全角ハイフンで一文字開ける
        return PaddingCharConstants.DOUBLE_PADDING_CHAR + kSisnkaiNm;
    }
    //v2_2-02 削除開始
    ///**
    //* <p>[概 要] ビル情報の入局状態を取得します。</p>
    //* <p>[詳 細] 特にありません。</p>
    //* <p>[備 考] 特にありません。</p>
    //* @return ビル情報の入局状態
    //*/
    //public int getEnterStat() {
    //    return enterStat;
    //}

    ///**
    // * <p>[概 要] ビル情報の入局状態を設定します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param newEnterStat ビル情報の入局状態
    // */
    //public void setEnterStat(int newEnterStat) {
    //
    //    // ＲＥ試験中設定が無し且つお客様端末の場合
    //    if (clientInfo.isCustomerUser() && !comAlarmTermInfo.isReTestingFlg()) {
    //
    //        enterStat = NUM_ZERO_ENTER;
    //    } else {
    //
    //        enterStat = newEnterStat;
    //    }
    //}

    ///**
    // * <p>[概 要] テーブル表示用入局状態を返します。</p>
    // * <p>[詳 細] 画面上のテーブル表示用に編集した入局状態を返します。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @return 入局状態
    // */
    //public String getTableEnterStat() {
    //
    //    if (this.enterStat <= NUM_ZERO_ENTER) {
    //
    //        // 入局状態0件以下の場合は空文字を返す。
    //        return "";
    //    }
    //    return TEXT_ENTER_STAT;
    //}

    ///**
    // * <p>[概 要] ビル情報の特定作業中フラグを取得します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @return ビル情報の特定作業中フラグ
    // */
    //public int getTokuteiOnFlg() {
    //    return tokuteiOnFlg;
    //}

    ///**
    // * <p>[概 要] ビル情報の特定作業中フラグを設定します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param newTokuteiOnFlg ビル情報の特定作業中フラグ
    // */
    //public void setTokuteiOnFlg(int newTokuteiOnFlg) {
    //
    //    // お客様端末の場合
    //    if (clientInfo.isCustomerUser()) {
    //
    //        // 特定作業なしを設定
    //        tokuteiOnFlg = TokuteiFlgConstants.FLAG_OFF;
    //    } else {
    //
    //        tokuteiOnFlg = newTokuteiOnFlg;
    //    }
    //}
    //v2_2-02 削除終了

    /**
     * <p>[概 要] ビル情報の未確認警報情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報の未確認警報情報
     */
    public UnconfirmedArmInfo getUnconfirmedArmInfo() {
        return unconfirmedArmInfo;
    }

    /**
     * <p>[概 要] ビル情報の未確認警報情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUnconfirmedArmInfo ビル情報の未確認警報情報
     */
    public void setUnconfirmedArmInfo(UnconfirmedArmInfo newUnconfirmedArmInfo) {
        unconfirmedArmInfo = newUnconfirmedArmInfo;
    }

    /**
     * <p>[概 要] 未確認警報情報のSMJ(発生)件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 未確認警報情報のSMJ(発生)件数
     */
    public int getSmjGenCnt() {

        if (smjGenCnt < NUM_ZERO_AFFAIR) {

            return NUM_ZERO_AFFAIR;
        }
        return smjGenCnt;
    }

    /**
     * <p>[概 要] 未確認警報情報のSMJ(発生)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSmjGenCnt 未確認警報情報のSMJ(発生)件数
     */
    public void setSmjGenCnt(int newSmjGenCnt) {

        // CWK2-0104 SI4 修正開始
        // ＳＭＪ設定が無し且つ監視端末の場合
        //if (!comAlarmTermInfo.isSmjFlg()
        //        && (clientInfo.isCustomerUser() || clientInfo.isMonitoringTerminalUser())) {
        // CW22-0212 SI 修正開始
        //if (!comAlarmTermInfo.isSmjFlg() && clientInfo.isMonitoringTerminalUser()) {
        //// CWK2-0104 SI4 修正終了
        //
        //    // SMJ(発生)件数に0件を設定
        //    smjGenCnt = NUM_ZERO_AFFAIR;
        //} else {
        //
        //    smjGenCnt = newSmjGenCnt;
        //}
        smjGenCnt = newSmjGenCnt;
        // CW22-0212 SI 修正終了

    }

    /**
     * <p>[概 要] テーブル表示用SMJ(発生)を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集したSMJ(発生)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル表示用SMJ(発生)件数
     */
    public String getTableSmjGenCnt() {

        if (this.smjGenCnt <= NUM_ZERO_AFFAIR) {

            // SMJ(発生)件数が0件以下の場合は空文字を返す
            return "";
        }
        return (Formatter.formatNumber(String.valueOf(this.smjGenCnt),
                NUM_MAX_BEAMS, NUM_BELOW_DECIMAL)).trim();
    }

    /**
     * <p>[概 要] 未確認警報情報のSMJ(復旧)件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 未確認警報情報のSMJ(復旧)件数
     */
    public int getSmjRestCnt() {

        if (smjRestCnt < NUM_ZERO_AFFAIR) {

            return NUM_ZERO_AFFAIR;
        }
        return smjRestCnt;
    }

    /**
     * <p>[概 要] 未確認警報情報のSMJ(復旧)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSmjRestCnt 未確認警報情報のSMJ(復旧)件数
     */
    public void setSmjRestCnt(int newSmjRestCnt) {

        // CWK2-0104 SI4 修正開始
        // ＳＭＪ設定が無し且つ監視端末の場合
        //if (!comAlarmTermInfo.isSmjFlg()
        //        && (clientInfo.isCustomerUser() || clientInfo.isMonitoringTerminalUser())) {
        // CW22-0212 SI 修正開始
        //if (!comAlarmTermInfo.isSmjFlg() && clientInfo.isMonitoringTerminalUser()) {
        //// CWK2-0104 SI4 修正終了
        //
        //    smjRestCnt = NUM_ZERO_AFFAIR;
        //} else {
        //
        //   smjRestCnt = newSmjRestCnt;
        //}
        smjRestCnt = newSmjRestCnt;
        // CW22-0212 SI 修正終了

    }

    /**
     * <p>[概 要] テーブル表示用SMJ(復旧)を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集したSMJ(復旧)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル表示用SMJ(復旧)件数
     */
    public String getTableSmjRestCnt() {

        if (this.smjRestCnt <= NUM_ZERO_AFFAIR) {

            // SMJ(復旧)件数が0件以下の場合は空文字を返す
            return "";
        }
        return (Formatter.formatNumber(String.valueOf(this.smjRestCnt),
                NUM_MAX_BEAMS, NUM_BELOW_DECIMAL)).trim();
    }

    /**
     * <p>[概 要] 未確認警報情報のMJ(発生)件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 未確認警報情報のMJ(発生)件数
     */
    public int getMjGenCnt() {

        if (mjGenCnt < NUM_ZERO_AFFAIR) {

            return NUM_ZERO_AFFAIR;
        }
        return mjGenCnt;
    }

    /**
     * <p>[概 要] 未確認警報情報のMJ(発生)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMjGenCnt 未確認警報情報のMJ(発生)件数
     */
    public void setMjGenCnt(int newMjGenCnt) {

        // CWK2-0104 SI4 修正開始
        // ＭＪ設定が無し且つ監視端末の場合
        //if (!comAlarmTermInfo.isMjFlg()
        //        && (clientInfo.isCustomerUser() || clientInfo.isMonitoringTerminalUser())) {
        // CW22-0212 SI 修正開始
        //if (!comAlarmTermInfo.isMjFlg() && clientInfo.isMonitoringTerminalUser()) {
        //// CWK2-0104 SI4 修正終了
        //
        //    mjGenCnt = NUM_ZERO_AFFAIR;
        //} else {
        //
        //    mjGenCnt = newMjGenCnt;
        //}
        mjGenCnt = newMjGenCnt;
        // CW22-0212 SI 修正終了
    }

    /**
     * <p>[概 要] テーブル表示用MJ(発生)を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集したMJ(発生)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル表示用MJ(発生)件数
     */
    public String getTableMjGenCnt() {

        if (this.mjGenCnt <= NUM_ZERO_AFFAIR) {

            // MJ(発生)件数が0件以下の場合は空文字を返す
            return "";
        }
        return (Formatter.formatNumber(String.valueOf(this.mjGenCnt),
                NUM_MAX_BEAMS, NUM_BELOW_DECIMAL)).trim();
    }

    /**
     * <p>[概 要] 未確認警報情報のMJ(復旧)件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 未確認警報情報のMJ(復旧)件数
     */
    public int getMjRestCnt() {

        if (mjRestCnt < NUM_ZERO_AFFAIR) {

            return NUM_ZERO_AFFAIR;
        }
        return mjRestCnt;
    }

    /**
     * <p>[概 要] 未確認警報情報のMJ(復旧)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMjRestCnt 未確認警報情報のMJ(復旧)件数
     */
    public void setMjRestCnt(int newMjRestCnt) {

        // CWK2-0104 SI4 修正開始
        // ＭＪ設定が無し且つ監視端末の場合
        //if (!comAlarmTermInfo.isMjFlg()
        //        && (clientInfo.isCustomerUser() || clientInfo.isMonitoringTerminalUser())) {
        // CW22-0212 SI 修正開始
        //if (!comAlarmTermInfo.isMjFlg() && clientInfo.isMonitoringTerminalUser()) {
        //// CWK2-0104 SI4 修正終了
        //
        //    mjRestCnt = NUM_ZERO_AFFAIR;
        //} else {
        //
        //    mjRestCnt = newMjRestCnt;
        //}
        mjRestCnt = newMjRestCnt;
        // CW22-0212 SI 修正終了
    }

    /**
     * <p>[概 要] テーブル表示用MJ(復旧)を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集したMJ(復旧)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル表示用MJ(復旧)件数
     */
    public String getTableMjRestCnt() {

        if (this.mjRestCnt <= NUM_ZERO_AFFAIR) {

            // MJ(復旧)件数が0件以下の場合は空文字を返す
            return "";
        }
        return (Formatter.formatNumber(String.valueOf(this.mjRestCnt),
                NUM_MAX_BEAMS, NUM_BELOW_DECIMAL)).trim();
    }

    /**
     * <p>[概 要] 未確認警報情報のMN(発生)件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 未確認警報情報のMN(発生)件数
     */
    public int getMnGenCnt() {

        if (mnGenCnt < NUM_ZERO_AFFAIR) {

            return NUM_ZERO_AFFAIR;
        }
        return mnGenCnt;
    }

    /**
     * <p>[概 要] 未確認警報情報のMN(発生)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMnGenCnt 未確認警報情報のMN(発生)件数
     */
    public void setMnGenCnt(int newMnGenCnt) {

        // CWK2-0104 SI4 修正開始
        // ＭＮ設定が無し且つ監視端末の場合
        //if (!comAlarmTermInfo.isMnFlg()
        //        && (clientInfo.isCustomerUser() || clientInfo.isMonitoringTerminalUser())) {
        // CW22-0212 SI 修正開始
        //if (!comAlarmTermInfo.isMnFlg() && clientInfo.isMonitoringTerminalUser()) {
        //// CWK2-0104 SI4 修正終了
        //
        //    mnGenCnt = NUM_ZERO_AFFAIR;
        //} else {
        //
        //    mnGenCnt = newMnGenCnt;
        //}
        mnGenCnt = newMnGenCnt;
        // CW22-0212 SI 修正終了
    }

    /**
     * <p>[概 要] テーブル表示用MN(発生)を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集したMN(発生)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル表示用MN(発生)件数
     */
    public String getTableMnGenCnt() {

        if (this.mnGenCnt <= NUM_ZERO_AFFAIR) {

            // MN(発生)件数が0件以下の場合は空文字を返す
            return "";
        }
        return (Formatter.formatNumber(String.valueOf(this.mnGenCnt),
                NUM_MAX_BEAMS, NUM_BELOW_DECIMAL)).trim();
    }

    /**
     * <p>[概 要] 未確認警報情報のMN(復旧)件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 未確認警報情報のMN(復旧)件数
     */
    public int getMnRestCnt() {

        if (mnRestCnt < NUM_ZERO_AFFAIR) {

            return NUM_ZERO_AFFAIR;
        }
        return mnRestCnt;
    }

    /**
     * <p>[概 要] 未確認警報情報のMN(復旧)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMnRestCnt 未確認警報情報のMN(復旧)件数
     */
    public void setMnRestCnt(int newMnRestCnt) {

        // CWK2-0104 SI4 修正開始
        // ＭＮ設定が無し且つ監視端末の場合
        //if (!comAlarmTermInfo.isMnFlg()
        //        && (clientInfo.isCustomerUser() || clientInfo.isMonitoringTerminalUser())) {
        // CW22-0212 SI 修正開始
        //if (!comAlarmTermInfo.isMnFlg() && clientInfo.isMonitoringTerminalUser()) {
        //// CWK2-0104 SI4 修正終了
        //
        //    mnRestCnt = NUM_ZERO_AFFAIR;
        //} else {
        //
        //    mnRestCnt = newMnRestCnt;
        //}
        mnRestCnt = newMnRestCnt;
        // CW22-0212 SI 修正終了
    }

    /**
     * <p>[概 要] テーブル表示用MN(復旧)を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集したMN(復旧)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル表示用MN(復旧)件数
     */
    public String getTableMnRestCnt() {

        if (this.mnRestCnt <= NUM_ZERO_AFFAIR) {

            // MN(復旧)件数が0件以下の場合は空文字を返す
            return "";
        }
        return (Formatter.formatNumber(String.valueOf(this.mnRestCnt),
                NUM_MAX_BEAMS, NUM_BELOW_DECIMAL)).trim();
    }

    /**
     * <p>[概 要] 未確認警報情報のST(発生)件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 未確認警報情報のST(発生)件数
     */
    public int getStGenCnt() {

        if (stGenCnt < NUM_ZERO_AFFAIR) {

            return NUM_ZERO_AFFAIR;
        }
        return stGenCnt;
    }

    /**
     * <p>[概 要] 未確認警報情報のST(発生)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStGenCnt 未確認警報情報のST(発生)件数
     */
    public void setStGenCnt(int newStGenCnt) {

        // CWK2-0104 SI4 修正開始
        // ＳＴ設定が無し且つ監視端末の場合
        //if (!comAlarmTermInfo.isStFlg()
        //        && (clientInfo.isCustomerUser() || clientInfo.isMonitoringTerminalUser())) {
        // CW22-0212 SI 修正開始
        //if (!comAlarmTermInfo.isStFlg() && clientInfo.isMonitoringTerminalUser()) {
        //// CWK2-0104 SI4 修正終了
        //
        //    stGenCnt = NUM_ZERO_AFFAIR;
        //} else {
        //
        //    stGenCnt = newStGenCnt;
        //}
        stGenCnt = newStGenCnt;
        // CW22-0212 SI 修正終了
    }

    /**
     * <p>[概 要] テーブル表示用ST(発生)を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集したST(発生)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル表示用ST(発生)件数
     */
    public String getTableStGenCnt() {

        if (this.stGenCnt <= NUM_ZERO_AFFAIR) {

            // ST(発生)件数が0件以下の場合は空文字を返す
            return "";
        }
        return (Formatter.formatNumber(String.valueOf(this.stGenCnt),
                NUM_MAX_BEAMS, NUM_BELOW_DECIMAL)).trim();
    }

    /**
     * <p>[概 要] 未確認警報情報のST(復旧)件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 未確認警報情報のST(復旧)件数
     */
    public int getStRestCnt() {

        if (stRestCnt < NUM_ZERO_AFFAIR) {

            return NUM_ZERO_AFFAIR;
        }
        return stRestCnt;
    }

    /**
     * <p>[概 要] 未確認警報情報のST(復旧)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStRestCnt 未確認警報情報のST(復旧)件数
     */
    public void setStRestCnt(int newStRestCnt) {

        // CWK2-0104 SI4 修正開始
        // ＳＴ設定が無し且つ監視端末の場合
        //if (!comAlarmTermInfo.isStFlg()
        //        && (clientInfo.isCustomerUser() || clientInfo.isMonitoringTerminalUser())) {
        // CW22-0212 SI 修正開始
        //if (!comAlarmTermInfo.isStFlg() && clientInfo.isMonitoringTerminalUser()) {
        //// CWK2-0104 SI4 修正終了
        //
        //    stRestCnt = NUM_ZERO_AFFAIR;
        //} else {
        //
        //    stRestCnt = newStRestCnt;
        //}
        stRestCnt = newStRestCnt;
        // CW22-0212 SI 修正終了
    }

    /**
     * <p>[概 要] テーブル表示用ST(復旧)を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集したST(復旧)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル表示用ST(復旧)件数
     */
    public String getTableStRestCnt() {

        if (this.stRestCnt <= NUM_ZERO_AFFAIR) {

            // ST(復旧)件数が0件以下の場合は空文字を返す
            return "";
        }
        return (Formatter.formatNumber(String.valueOf(this.stRestCnt),
                NUM_MAX_BEAMS, NUM_BELOW_DECIMAL)).trim();
    }

    /**
     * <p>[概 要] 未確認警報情報の通信異常(発生)件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 未確認警報情報の通信異常(発生)件数
     */
    public int getCommtrblGenCnt() {

        if (commtrblGenCnt < NUM_ZERO_AFFAIR) {

            return NUM_ZERO_AFFAIR;
        }
        return commtrblGenCnt;
    }

    /**
     * <p>[概 要] 未確認警報情報の通信異常(発生)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCommtrblGenCnt 未確認警報情報の通信異常(発生)件数
     */
    public void setCommtrblGenCnt(int newCommtrblGenCnt) {

        // 通信異常設定有無が無し且つ監視端末またはお客様端末の場合
        // CW22-0212 SI 修正開始
        //if (!comAlarmTermInfo.isCommTroubleFlg()
        //        && (clientInfo.isCustomerUser() || clientInfo.isMonitoringTerminalUser())) {
        //
        //    commtrblGenCnt = NUM_ZERO_AFFAIR;
        //} else {
        //
        //    commtrblGenCnt = newCommtrblGenCnt;
        //}
        commtrblGenCnt = newCommtrblGenCnt;
        // CW22-0212 SI 修正終了
    }

    /**
     * <p>[概 要] テーブル表示用通信異常(発生)を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した通信異常(発生)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル表示用通信異常(発生)件数
     */
    public String getTableCommtrblGenCnt() {

        if (this.commtrblGenCnt <= NUM_ZERO_AFFAIR) {

            // 通信異常(発生)件数が0件以下の場合は空文字を返す
            return "";
        }
        return (Formatter.formatNumber(String.valueOf(this.commtrblGenCnt),
                NUM_MAX_BEAMS, NUM_BELOW_DECIMAL)).trim();
    }

    /**
     * <p>[概 要] 未確認警報情報の通信異常(復旧)件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 未確認警報情報の通信異常(復旧)件数
     */
    public int getCommtrblRestCnt() {

        if (commtrblRestCnt < NUM_ZERO_AFFAIR) {

            return NUM_ZERO_AFFAIR;
        }
        return commtrblRestCnt;
    }

    /**
     * <p>[概 要] 未確認警報情報の通信異常(復旧)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCommtrblRestCnt 未確認警報情報の通信異常(復旧)件数
     */
    public void setCommtrblRestCnt(int newCommtrblRestCnt) {

        // 通信異常設定有無が無し且つ監視端末またはお客様端末の場合
        // CW22-0212 SI 修正開始
        //if (!comAlarmTermInfo.isCommTroubleFlg()
        //        && (clientInfo.isCustomerUser() || clientInfo.isMonitoringTerminalUser())) {
        //
        //    commtrblRestCnt = NUM_ZERO_AFFAIR;
        //} else {
        //
        //    commtrblRestCnt = newCommtrblRestCnt;
        //}
        commtrblRestCnt = newCommtrblRestCnt;
        // CW22-0212 SI 修正終了
    }

    /**
     * <p>[概 要] テーブル表示用通信異常(復旧)を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した通信異常(復旧)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル表示用通信異常(復旧)件数
     */
    public String getTableCommtrblRestCnt() {

        if (this.commtrblRestCnt <= NUM_ZERO_AFFAIR) {

            // 通信異常(復旧)件数が0件以下の場合は空文字を返す
            return "";
        }
        return (Formatter.formatNumber(String.valueOf(this.commtrblRestCnt),
                NUM_MAX_BEAMS, NUM_BELOW_DECIMAL)).trim();
    }
    //v2_2-02 削除開始
    ///**
    // * <p>[概 要] 未確認警報情報の停電(発生)件数を取得します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @return 未確認警報情報の停電(発生)件数
    // */
    //public int getPowerfailGenCnt() {
    //
    //    if (powerfailGenCnt < NUM_ZERO_AFFAIR) {
    //
    //        return NUM_ZERO_AFFAIR;
    //    }
    //    return powerfailGenCnt;
    //}

    ///**
    // * <p>[概 要] 未確認警報情報の停電(発生)件数を設定します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param newPowerfailGenCnt 未確認警報情報の停電(発生)件数
    // */
    //public void setPowerfailGenCnt(int newPowerfailGenCnt) {
    //
    //    // 停電設定有無が無し且つ監視端末またはお客様端末の場合
    //    if (!comAlarmTermInfo.isPowerFailureFlg()
    //            && (clientInfo.isCustomerUser() || clientInfo.isMonitoringTerminalUser())) {
    //
    //        powerfailGenCnt = NUM_ZERO_AFFAIR;
    //    } else {
    //
    //        powerfailGenCnt = newPowerfailGenCnt;
    //    }
    //}

    ///**
    // * <p>[概 要] テーブル表示用停電(発生)を返します。</p>
    // * <p>[詳 細] 画面上のテーブル表示用に編集した停電(発生)を返します。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @return テーブル表示用停電(発生)件数
    // */
    //public String getTablePowerfailGenCnt() {
    //
    //    if (this.powerfailGenCnt <= NUM_ZERO_AFFAIR) {
    //
    //        // 停電(発生)件数が0件以下の場合は空文字を返す
    //        return "";
    //    }
    //    return String.valueOf(this.powerfailGenCnt);
    //}

    ///**
    // * <p>[概 要] 未確認警報情報の停電(復旧)件数を取得します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @return 未確認警報情報の停電(復旧)件数
    // */
    //public int getPowerfailRestCnt() {
    //
    //    if (powerfailRestCnt < NUM_ZERO_AFFAIR) {
    //
    //        return NUM_ZERO_AFFAIR;
    //    }
    //    return powerfailRestCnt;
    //}

    ///**
    // * <p>[概 要] 未確認警報情報の停電(復旧)件数を設定します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param newPowerfailRestCnt 未確認警報情報の停電(復旧)件数
    // */
    //public void setPowerfailRestCnt(int newPowerfailRestCnt) {
    //
    //    // 停電設定有無が無し且つ監視端末またはお客様端末の場合
    //    if (!comAlarmTermInfo.isPowerFailureFlg()
    //            && (clientInfo.isCustomerUser() || clientInfo.isMonitoringTerminalUser())) {
    //
    //        powerfailRestCnt = NUM_ZERO_AFFAIR;
    //    } else {
    //
    //        powerfailRestCnt = newPowerfailRestCnt;
    //    }
    //}

    ///**
    // * <p>[概 要] テーブル表示用停電(復旧)を返します。</p>
    // * <p>[詳 細] 画面上のテーブル表示用に編集した停電(復旧)を返します。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @return テーブル表示用停電(復旧)件数
    // */
    //public String getTablePowerfailRestCnt() {
    //
    //    if (this.powerfailRestCnt <= NUM_ZERO_AFFAIR) {
    //
    //        // 停電(復旧)件数が0件以下の場合は空文字を返す
    //        return "";
    //    }
    //    return String.valueOf(this.powerfailRestCnt);
    //}
    //v2_2-02 削除終了
    /**
     * <p>[概 要] 未確認警報情報の警報発生日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 未確認警報情報の警報発生日時
     */
    public Date getUnconfirmAlarmGenDt() {
        return unconfirmAlarmGenDt;
    }

    /**
     * <p>[概 要] 未確認警報情報の警報発生日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUnconfirmAlarmGenDt 未確認警報情報の警報発生日時
     */
    public void setUnconfirmAlarmGenDt(Date newUnconfirmAlarmGenDt) {
        unconfirmAlarmGenDt = newUnconfirmAlarmGenDt;
    }
    //v2_2-02 追加開始

   /**
    * <p>[概 要] 色種別を設定します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    *
    */

    public void setColorCd() {
        //v3_1-23 変更開始
        //if (this.getSmjGenCnt() >0) {
        //    //未確認警報情報のＳＭＪ（発生)
        //      colorCd = ConfirmAlarmListConstants.SMJ_BUIL;
        //
        //  } else if (this.getMjGenCnt() >0){
        //
        //      //未確認警報情報のＭＪ（発生）
        //      colorCd = ConfirmAlarmListConstants.MJ_BUIL;
        //
        //  } else if (this.getCommtrblGenCnt() > 0) {
        //
        //      //未確認警報情報の通信異常（発生）
        //      colorCd = ConfirmAlarmListConstants.COMM_TRBL_BUIL;
        //
        //  } else if (this.getMnGenCnt()>0){
        //
        //      //未確認警報情報のＭＮ（発生）
        //      colorCd = ConfirmAlarmListConstants.MN_BUIL;
        //
        //  } else if (this.getStGenCnt() > 0){
        //
        //      //未確認警報情報のＳＴ（発生）
        //      colorCd = ConfirmAlarmListConstants.ST_BUIL;
        //
        //  } else if (this.getSmjRestCnt() >0){
        //
        //      //未確認警報情報のＳＭＪ（復旧）
        //      colorCd = ConfirmAlarmListConstants.SMJ_BUIL_REST;
        //
        //  } else if (this.getMjRestCnt()>0){
        //
        //      //未確認警報情報のＭＪ（復旧）
        //      colorCd = ConfirmAlarmListConstants.MJ_BUIL_REST;
        //
        //  } else if (this.getCommtrblRestCnt()>0){
        //
        //      //未確認警報情報の通信異常（復旧)
        //      colorCd = ConfirmAlarmListConstants.COMM_TRBL_BUIL_REST;
        //
        //  } else if (this.getMnRestCnt()>0){
        //
        //      //未確認警報情報のＭＮ（復旧）
        //      colorCd = ConfirmAlarmListConstants.MN_BUIL_REST;
        //  } else {
        //
        //      //未確認警報情報のＳＴ（復旧）
        //      colorCd = ConfirmAlarmListConstants.ST_BUIL_REST;
        //  }
        if (this.getSmjGenCnt() > 0) {
              //未確認警報情報のＳＭＪ（発生)
             colorCd = ConfirmAlarmListConstants.SMJ_BUIL;

        } else if (this.getSmjRestCnt() > 0) {
              //未確認警報情報のＳＭＪ（復旧）
             colorCd = ConfirmAlarmListConstants.SMJ_BUIL_REST;

        } else if (this.getMjGenCnt() > 0) {
             //未確認警報情報のＭＪ（発生）
             colorCd = ConfirmAlarmListConstants.MJ_BUIL;

        } else if (this.getCommtrblGenCnt() > 0) {
             //未確認警報情報の通信異常（発生)
             colorCd = ConfirmAlarmListConstants.COMM_TRBL_BUIL;

        } else if (this.getMnGenCnt() > 0) {
             //未確認警報情報のＭＮ（発生）
             colorCd = ConfirmAlarmListConstants.MN_BUIL;

        } else if (this.getStGenCnt() > 0) {
             //未確認警報情報のＳＴ（発生）
             colorCd = ConfirmAlarmListConstants.ST_BUIL;

        } else if (this.getMjRestCnt() > 0) {
             //未確認警報情報のＭＪ（復旧）
             colorCd = ConfirmAlarmListConstants.MJ_BUIL_REST;

        } else if (this.getCommtrblRestCnt() > 0) {
             //未確認警報情報の通信異常（復旧)
             colorCd = ConfirmAlarmListConstants.COMM_TRBL_BUIL_REST;

        } else if (this.getMnRestCnt() > 0) {
            //未確認警報情報のＭＮ（復旧）
            colorCd = ConfirmAlarmListConstants.MN_BUIL_REST;
        } else {
            //未確認警報情報のＳＴ（復旧）
            colorCd = ConfirmAlarmListConstants.ST_BUIL_REST;
        }
        //v3_1-23 変更終了
    }

    /**
     * <p>[概 要] 色種別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 色種別CD
     */
    public int getColorCd() {
        return colorCd;
    }

    /**
     * <p>[概 要] 発生警報が存在しているか判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 存在している場合true
     */
    public boolean isExistsGen() {
        //v3_1-23 修正開始
        //if ((smjGenCnt + mjGenCnt + mnGenCnt + stGenCnt + commtrblGenCnt)
        //        == 0) {
        //    return false;
        //}
        //return true;
        if (colorCd < ConfirmAlarmListConstants.MJ_BUIL_REST
                && colorCd != ConfirmAlarmListConstants.SMJ_BUIL_REST) {
            //警報状態：発生
            return true;
        }
        //警報状態：復旧
        return false;
        //v3_1-23 修正終了
    }
    /**
     * <p>[概 要] 警報種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     */

    public void setAlarmKindCd() {
        //CW22-0282SI 修正開始
        //if ((smjGenCnt + smjRestCnt) > 0) {
        //    //未確認警報情報のＳＭＪ
        //    alarmKindCd = ConfirmAlarmListConstants.SMJ_KIND;
        //
        //} else if ((mjGenCnt + mjRestCnt) > 0) {
        //    //未確認警報情報のＭＪ
        //    alarmKindCd = ConfirmAlarmListConstants.MJ_KIND;
        //
        //} else if ((commtrblGenCnt + commtrblRestCnt) > 0) {
        //    //未確認警報情報の通信異常
        //    alarmKindCd = ConfirmAlarmListConstants.COMM_TRBL_KIND;
        //
        //} else if ((mnGenCnt + mnRestCnt) > 0) {
        //    //未確認警報情報のＭＮ
        //    alarmKindCd = ConfirmAlarmListConstants.MN_KIND;
        //
        //} else if ((stGenCnt + stRestCnt) > 0) {
        //    //未確認警報情報のＳＴ
        //    alarmKindCd = ConfirmAlarmListConstants.ST_KIND;
        //
        //v3_1-23 修正開始
        //if (smjGenCnt > 0) {
        //    //未確認警報情報のＳＭＪ(発生)
        //    alarmKindCd = ConfirmAlarmListConstants.SMJ_KIND;
        //    return ;
        //
        //} else if (mjGenCnt > 0) {
        //    //未確認警報情報のＭＪ(発生)
        //    alarmKindCd = ConfirmAlarmListConstants.MJ_KIND;
        //    return ;
        //
        //} else if (commtrblGenCnt > 0) {
        //    //未確認警報情報の通信異常(発生)
        //    alarmKindCd = ConfirmAlarmListConstants.COMM_TRBL_KIND;
        //    return ;
        //
        //} else if (mnGenCnt > 0) {
        //    //未確認警報情報のＭＮ(発生)
        //    alarmKindCd = ConfirmAlarmListConstants.MN_KIND;
        //    return ;
        //
        //} else if (stGenCnt > 0) {
        //    //未確認警報情報のＳＴ(発生)
        //    alarmKindCd = ConfirmAlarmListConstants.ST_KIND;
        //    return ;
        //
        //} else if (smjRestCnt >0) {
        //    //未確認警報情報のＳＭＪ(復旧)
        //    alarmKindCd = ConfirmAlarmListConstants.SMJ_KIND_REST;
        //    return ;
        //
        //} else if (mjRestCnt >0) {
        //    //未確認警報情報のＭＪ(復旧)
        //    alarmKindCd = ConfirmAlarmListConstants.MJ_KIND_REST;
        //    return ;
        //
        //} else if (commtrblRestCnt >0) {
        //
        //    //未確認警報情報の通信異常(復旧)
        //    alarmKindCd = ConfirmAlarmListConstants.COMM_TRBL_KIND_REST;
        //    return ;
        //} else if (mnRestCnt >0) {
        //
        //    //未確認警報情報のMN(復旧)
        //    alarmKindCd = ConfirmAlarmListConstants.MN_KIND_REST;
        //    return ;
        //
        //} else if (stRestCnt >0) {
        //
        //    //未確認警報情報のST(復旧)
        //    alarmKindCd = ConfirmAlarmListConstants.ST_KIND_REST;
        //
        //}
        //CW22-0282SI 修正終了
        //表示色がＳＭＪ発生、また復旧場合
        if (colorCd == ConfirmAlarmListConstants.SMJ_BUIL
                || colorCd == ConfirmAlarmListConstants.SMJ_BUIL_REST) {
          //警報種別ＳＭＪを設定
            alarmKindCd = KeihouSbtCdConstants.SMJ;
            return;
          //表示色がＭＪ発生、また復旧場合
        } else if (colorCd == ConfirmAlarmListConstants.MJ_BUIL
                || colorCd == ConfirmAlarmListConstants.MJ_BUIL_REST) {
          //警報種別ＭＪを設定
            alarmKindCd = KeihouSbtCdConstants.MJ;
            return;
         //表示色が通信異常発生、また復旧場合
        } else if (colorCd == ConfirmAlarmListConstants.COMM_TRBL_BUIL
                || colorCd == ConfirmAlarmListConstants.COMM_TRBL_BUIL_REST) {
          //警報種別通信異常を設定
            alarmKindCd = KeihouSbtCdConstants.COMM_TROUBLE;
            return;
        //表示色がＭＮ発生、また復旧場合
        } else if (colorCd == ConfirmAlarmListConstants.MN_BUIL
                || colorCd == ConfirmAlarmListConstants.MN_BUIL_REST) {
            //警報種別ＭＮを設定
            alarmKindCd = KeihouSbtCdConstants.MN;
            return;
        //表示色がＳＴ発生、また復旧場合
        } else if (colorCd == ConfirmAlarmListConstants.ST_BUIL
                || colorCd == ConfirmAlarmListConstants.ST_BUIL_REST) {
            //警報種別ＳＴを設定
            alarmKindCd = KeihouSbtCdConstants.ST;
        }
        //v3_1-23 修正終了
    }
    /**
     * <p>[概 要] 警報種別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 色種別CD
     */
    public int getAlarmKindCd() {
        return alarmKindCd;
    }
    //v2_2-02 追加終了
    /**
     * <p>[概 要] ＳＭＪ警報種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v3_1-23 追加</p>
     */
    public void setSmjAlarmStateCd() {

        if (colorCd == ConfirmAlarmListConstants.SMJ_BUIL) {
            //未確認警報情報のＳＭＪ(発生)
            smjAlarmStateCd = ConfirmAlarmListConstants.SMJ_STATE;
            return;

        } else if (colorCd == ConfirmAlarmListConstants.SMJ_BUIL_REST) {
            //未確認警報情報のＳＭＪ(復旧)
            smjAlarmStateCd = ConfirmAlarmListConstants.SMJ_STATE_REST;
            return;
        }
    }

    /**
     * <p>[概 要] SMJ警報種別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v3_1-23 追加</p>
     * @return SMJ警報種別CD
     */
    public int getSmjAlarmStateCd() {
        return smjAlarmStateCd;
    }

    /**
     * <p>[概 要] 対応分類付与警報数取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v3_1-23 追加</p>
     * @return ビ対応分類付与警報数
     */
    public int getTaiouKindCnt() {
        return taiouKindCnt;
    }

    /**
     * <p>[概 要] 対応分類付与警報数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v3_1-23 追加</p>
     * @param newtaiouKindCnt 対応分類付与警報数
     */
    public void setTaiouKindCnt(int newtaiouKindCnt) {
      //お客様端末場合、対応分類付与警報数更新しない
        if (clientInfo.isCustomerUser()) {
            taiouKindCnt = 0;
        } else {
            taiouKindCnt = newtaiouKindCnt;
        }
    }

    /**
     * <p>[概 要] ビル情報の確認警報更新フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v3_1-23 追加</p>
     * @return ビル情報の確認警報更新フラグ
     */
    public int getConfirmUpdFlg() {
        return confirmUpdFlg;
    }

    /**
     * <p>[概 要] ビル情報の確認警報更新フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v3_1-23 追加</p>
     * @param newconfirmUpdFlg ビル情報の確認警報更新フラグ
     */
        public void setConfirmUpdFlg(int newconfirmUpdFlg) {
            confirmUpdFlg = newconfirmUpdFlg;
        }


    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        // ビルＩＤ
        sb.append("billId = ");
        sb.append(billId);
        // ブロック支店ＣＤ
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        // ブロック支店名称
        sb.append(", sitenNm = ");
        sb.append(sitenNm);
        // 県域支店ＣＤ
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        // 県域支店名称
        sb.append(", eigyoNm = ");
        sb.append(eigyoNm);
        // サービスセンタＣＤ
        sb.append(", scCd = ");
        sb.append(scCd);
        // サービスセンタ名称
        sb.append(", scNm = ");
        sb.append(scNm);
        // ビルランクＣＤ
        sb.append(", blrankCd = ");
        sb.append(blrankCd);
        // ビルランク記号
        sb.append(", billRk = ");
        sb.append(billRk);
        // ビル名称
        sb.append(", billNm = ");
        sb.append(billNm);
        // ビル読み仮名
        sb.append(", billKnm = ");
        sb.append(billKnm);
        // 監視資産管理会社ＣＤ
        sb.append(", kSisnkaiCd = ");
        sb.append(kSisnkaiCd);
        // 監視資産管理会社名称
        sb.append(", kSisnkaiNm = ");
        sb.append(kSisnkaiNm);
        //v2_2-02 削除開始
        //// 入局状態
        //sb.append(", enterStat = ");
        //sb.append(enterStat);
        //// 特定作業中フラグ
        //sb.append(", tokuteiOnFlg = ");
        //sb.append(tokuteiOnFlg);
        //v2_2-02 削除終了
        // 未確認警報情報
        sb.append(", unconfirmedArmInfo = ");
        sb.append(unconfirmedArmInfo);
        // ＳＭＪ発生
        sb.append(", smjGenCnt = ");
        sb.append(smjGenCnt);
        // ＳＭＪ復旧
        sb.append(", smjRestCnt = ");
        sb.append(smjRestCnt);
        // ＭＪ発生
        sb.append(", mjGenCnt = ");
        sb.append(mjGenCnt);
        // ＭＪ復旧
        sb.append(", mjRestCnt = ");
        sb.append(mjRestCnt);
        // ＭＮ発生
        sb.append(", mnGenCnt = ");
        sb.append(mnGenCnt);
        // ＭＮ復旧
        sb.append(", mnRestCnt = ");
        sb.append(mnRestCnt);
        // ＳＴ発生
        sb.append(", stGenCnt = ");
        sb.append(stGenCnt);
        // ＳＴ復旧
        sb.append(", stRestCnt = ");
        sb.append(stRestCnt);
        // 通信異常発生
        sb.append(", commtrblGenCnt = ");
        sb.append(commtrblGenCnt);
        // 通信異常復旧
        sb.append(", commtrblRestCnt = ");
        sb.append(commtrblRestCnt);
        //v2_2-02 削除開始
        // 停電発生
        //sb.append(", powerfailGenCnt = ");
        //sb.append(powerfailGenCnt);
        //// 停電復旧
        //sb.append(", powerfailRestCnt = ");
        //sb.append(powerfailRestCnt);
        //v2_2-02 削除終了
        //v3_1-23 追加開始
        // 確認警報更新フラグ
        sb.append(", confirmUpdFlg = ");
        sb.append(confirmUpdFlg);
        // 対応分類付与警報数
        sb.append(", taiouKindCnt = ");
        sb.append(taiouKindCnt);
        //v3_1-23 追加終了
        // 警報発生日時（未確認警報情報）
        sb.append(", unconfirmAlarmGenDt = ");
        sb.append(unconfirmAlarmGenDt);

        return sb.toString();
    }
}

/*
 * $Log: ConfirmAlarmListAlarmInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */