package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttnlist;

import java.util.Date;
// IV-V1-2-3 追加開始
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
// IV-V1-2-3 追加終了
import jp.co.ntt_f.ops.base.util.misc.Formatter;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.CommonAlarmTermKindInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.TextHelper;
import jp.co.ntt_f.ops.common.constants.KeihoDtSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.ntt_f.ops.common.constants.TokuteiFlgConstants;

/**
 * <p>[概 要] ビル状況一覧機能で使用する警報情報を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2005/xx/xx 初版。
 *            2006/05/18 CWK2-0015 PT2(CWK2-0292 SI4) 対応。
 *            2006/09/26 CWK2-0119 MA 対応。
 *            2006/12/20 v2_2-15 変更。
 *            2007/04/6  CW22-0255SI バグ修正
 *            2007/09/18 v3_1-99 変更
 *            2026/02/09 IV-V1-2-3 変更</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 服部 真一
 * @author 2006/05/18 原口 雅則 CWK2-0015 PT2(CWK2-0292 SI4) バグ修正
 * @author 2006/09/26 原口 雅則 CWK2-0119 MA  バグ修正
 * @author 2006/12/20 鄭林琳 v2_2-15 変更
 * @author 2007/04/6  田中 久夫 CW22-0255SI バグ修正
 * @author 2007/09/18 方 頴慧 v3_1-99 変更
 * @author 2026/02/09 石井 大樹 IV-V1-2-3 変更
 **/
final class BilSttnListAlarmInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BilSttnListAlarmInfo.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 県域名称の文字列長です。
     */
    private static final int LEN_EIGYO_NM = 10;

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
    private static final int LEN_BILYOMI_NM = 2;

    /**
     * エリア名の文字列長です。
     */
    private static final int LEN_SITEN_NM = 10;

    /**
     * 監視資産管理会社名称の文字列長です。
     */
    //v2_2-15変更行
    //private static final int LEN_BILSISNKAI_NM = 40;
    private static final int LEN_BILSISNKAI_NM = 38;

    /**
     * 分表示の文字列長です。
     */
    private static final int LEN_MINUTE_DISP = 2;

    /**
     * 故障警報件数が0件です。
     */
    public static final int NUM_ZERO_AFFAIR = 0;

    /**
     * ＥＮＧ・蓄電池が0台です。
     */
    public static final int NUM_ZERO_ENGBAT = 0;

    /**
     * 入局状態テキストです。
     */
    private static final String TEXT_ENTER_STAT = "●";

    /**
     * CSV出力用入局状態テキストです。
     */
    private static final String CSV_ENTER_STAT = "有";

    /**
     * 警報マスクテキストです。
     */
    private static final String TEXT_KEIHO_MASK = "●";

    /**
     * CSV出力用警報マスクテキストです。
     */
    private static final String CSV_KEIHO_MASK = "有";

    /**
     * 特定作業中テキストです。
     */
    private static final String TEXT_TOKUTEI_ON = "●";

    /**
     * CSV出力用特定作業中テキストです。
     */
    private static final String CSV_TOKUTEI_ON = "有";

    /**
     * SMJ(B系)テキストです。
     */
    private static final String TEXT_SMJ_BKUP = "■";

    /**
     * MJ(B系)テキストです。
     */
    private static final String TEXT_MJ_BKUP = "■";

    /**
     * MN(B系)テキストです。
     */
    private static final String TEXT_MN_BKUP = "■";

    /**
     * 通信異常(B系)テキストです。
     */
    private static final String TEXT_COMMTRBL_BKUP = "■";

    /**
     * 停電(B系)テキストです。
     */
    private static final String TEXT_POWERFAIL_BKUP = "■";

    /**
     * 充電テキストです。
     */
    private static final String TEXT_ACCUMUCHG_BKUP = "■";

    /**
     * 時間計算エラーテキストです。
     */
    //v3_1-99 修正行
    //public static final String TEXT_CALC_ERR = "算出不能";
    public static final String TEXT_CALC_ERR = "未設定";

    /**
     * 運転時間が0分以下のテキストです。
     */
    public static final String TEXT_OPE_ZERO = "0:00 H";

    /**
     * 警報件数の最大表示桁数です。
     */
    private static final int NUM_MAX_BEAMS = 6;

    /**
     * 警報件数の小数点以下桁数です。
     */
    private static final int NUM_BELOW_DECIMAL = 0;

    /**
     * 入局無し0件です。
     */
    public static final int NUM_ZERO_ENTER = 0;

    /**
     * 警報マスク無しです。
     */
    public static final int NUM_ZERO_KEIHOMSK = 0;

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

    /**
     * ビル情報の入局状態です。
     */
    private int enterStat = NullValueConstants.INT_NULL;

    /**
     * ビル情報の特定作業中フラグです。
     */
    private int tokuteiOnFlg = NullValueConstants.INT_NULL;

    /**
     * エンジン有無です。
     */
    private int engFlag = NullValueConstants.INT_NULL;

    /**
     * ビル情報の簡易RE有無です。
     */
    private boolean bkupREFlag = false;

    /**
     * ビル情報の警報マスク設定フラグです。
     */
    private int keihoMskSetupFlg = NullValueConstants.INT_NULL;

    // IV-V1-2-3 追加開始
    /**
     * ビル特異情報フラグです。
     */
    private int billTokuiFlag = NullValueConstants.INT_NULL;
    // IV-V1-2-3 追加終了

    /**
     * 発生中警報情報のSMJ(M系)件数です。
     */
    private int smjMnCnt = 0;

    /**
     * 発生中警報情報のSMJ(B系)件数です。
     */
    private int smjBCnt = 0;

    /**
     * 発生中警報情報のMJ(M系)件数です。
     */
    private int mjMnCnt = 0;

    /**
     * 発生中警報情報のMJ(B系)件数です。
     */
    private int mjBCnt = 0;

    /**
     * 発生中警報情報のMN(M系)件数です。
     */
    private int mnMnCnt = 0;

    /**
     * 発生中警報情報のMN(B系)件数です。
     */
    private int mnBCnt = 0;

    /**
     * 発生中警報情報の通信異常(M系)件数です。
     */
    private int commTrblMnCnt = 0;

    /**
     * 発生中警報情報の通信異常(B系)件数です。
     */
    private int commTrblBCnt = 0;

    /**
     * 発生中警報情報の通信異常(共有)件数です。
     */
    private int commTrblComCnt = 0;

    /**
     * 発生中警報情報の停電(M系)件数です。
     */
    private int powerFailMnCnt = 0;

    /**
     * 発生中警報情報の停電(B系)件数です。
     */
    private int powerFailBCnt = 0;

    /**
     * 発生中警報情報の停電(共有)件数です。
     */
    private int powerFailComCnt = 0;

    /**
     * 発生中警報情報のB系(共有)件数です。
     */
    private int bcComCnt = 0;

    /**
     * 発生中警報情報のENG(運転)件数です。
     */
    private int engOpeCnt = 0;

    /**
     * 発生中警報情報のENG(故障)件数です。
     */
    private int engTrblCnt = 0;

    /**
     * 発生中警報情報のENG(運転)(共有)件数です。
     */
    private int engOpeComCnt = 0;

    /**
     * 発生中警報情報のENG(故障)(共有)件数です。
     */
    private int engTrblComCnt = 0;

    /**
     * 発生中警報情報の蓄電放電中件数です。
     */
    private int accumuDischgCnt = 0;

    /**
     * 発生中警報情報の蓄電池充電中件数です。
     */
    private int accumuChgCnt = 0;

    /**
     * 発生中警報情報の警報発生日時です。
     */
    private Date udgenAlarmGenDt;

    /**
     * 発生中警報情報の停電(M系)発生日時です。
     */
    private Date powerFailMnGenDt;

    /**
     * 停電(M系)発生日時の警報日時識別です。
     */
    private int genKeihoDtSbt = NullValueConstants.INT_NULL;

    /**
     * 発生中警報情報のMJ(B系)(共有)件数です。
     */
    private int mjBComCnt = 0;

    /**
     * 発生中警報情報のMN(B系)(共有)件数です。
     */
    private int mnBComCnt = 0;

    /**
     * 発生中警報情報の通信異常(B系)(共有)件数です。
     */
    private int commTrblBComCnt = 0;

    /**
     * 設備運転状態情報のENG台数です。
     */
    private int engCnt = 0;

    /**
     * 設備運転状態情報の蓄電池台数です。
     */
    private int batCnt = 0;

    /**
     * 現在時間のミリ秒です。
     */
    private long presentMilliSecond = NullValueConstants.LONG_NULL;

    /**
     * 運転中エンジンの運転可能残時間です。
     */
    private int engUntenImTm = NullValueConstants.INT_NULL;

    /**
     * 運転中エンジンの警報発生日時です。
     */
    private Date engAlarmGenDt;

    /**
     * 運転中エンジンの警報日時識別です。
     */
    private int engUntenKeihoDtSbt = NullValueConstants.INT_NULL;

    /**
     * 放電中蓄電池(-48V)の運転可能残時間です。
     */
    private int bat48VUntenImTm = NullValueConstants.INT_NULL;

    /**
     * 放電中蓄電池(-48V)の警報発生日時です。
     */
    private Date bat48VAlarmGenDt;

    /**
     * 放電中蓄電池(-48V)の警報日時識別です。
     */
    private int bat48VUntenKeihoDtSbt = NullValueConstants.INT_NULL;

    /**
     * 蓄電池(-48V)の放電中件数です。
     */
    private int bat48VAccumuDischgCnt = 0;

    /**
     * 放電中蓄電池(その他)の運転可能残時間です。
     */
    private int batOtherUntenImTm = NullValueConstants.INT_NULL;

    /**
     * 放電中蓄電池(その他)の警報発生日時です。
     */
    private Date batOtherAlarmGenDt;

    /**
     * 放電中蓄電池(その他)の警報日時識別です。
     */
    private int batOtherUntenKeihoDtSbt = NullValueConstants.INT_NULL;

    /**
     * 蓄電池(その他)の放電中件数です。
     */
    private int batOtherAccumuDischgCnt = 0;

    /**
     * 共通の警報・端子種別設定情報です。
     */
    private CommonAlarmTermKindInfo comAlarmTermInfo = CommonAlarmTermKindInfo.getInstance();

    /**
     * 端末共通情報です。
     */
    private ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    BilSttnListAlarmInfo() {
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
     * <p>[概 要] テーブル表示用ブロック支店名称を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集したブロック支店名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店名称
     */
    public String getTableSitenNm() {

        if (this.sitenNm == null) {

            // サービスセンタ名称がnullの場合は"？"でパディングして返す
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_SITEN_NM);
        }
        return sitenNm;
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
     * <p>[概 要] テーブル表示用県域支店名称を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した県域支店名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店名称
     */
    public String getTableEigyoNm() {

        if (this.eigyoNm == null) {

            // サービスセンタ名称がnullの場合は"？"でパディングして返す
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_EIGYO_NM);
        }
        return eigyoNm;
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
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_BILSISNKAI_NM);
        }
        // 全角ハイフンで一文字開ける
        return kSisnkaiNm;
    }

    /**
     * <p>[概 要] ビル情報の入局状態を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報の入局状態
     */
    public int getEnterStat() {
        return enterStat;
    }

    /**
     * <p>[概 要] ビル情報の入局状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEnterStat ビル情報の入局状態
     */
    public void setEnterStat(int newEnterStat) {

        // ＲＥ試験中設定が無し且つお客様端末の場合
        if (clientInfo.isCustomerUser() && !comAlarmTermInfo.isReTestingFlg()) {

            enterStat = NUM_ZERO_ENTER;
        } else {

            enterStat = newEnterStat;
        }
    }

    /**
     * <p>[概 要] テーブル表示用入局状態を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した入局状態を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 入局状態
     */
    public String getTableEnterStat() {

        // 入局状態0件以下の場合
        if (this.enterStat <= NUM_ZERO_ENTER) {

            // 空文字を返す
            return "";
        }
        return TEXT_ENTER_STAT;
    }

    /**
     * <p>[概 要] CSV出力用入局状態を返します。</p>
     * <p>[詳 細] 画面上のCSV出力用に編集した入局状態を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 入局状態
     */
    public String getCsvEnterStat() {

        // 入局状態0件以下の場合
        if (this.enterStat <= NUM_ZERO_ENTER) {

            // 空文字を返す
            return "";
        }
        return CSV_ENTER_STAT;
    }

    /**
     * <p>[概 要] ビル情報の特定作業中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報の特定作業中フラグ
     */
    public int getTokuteiOnFlg() {
        return tokuteiOnFlg;
    }

    /**
     * <p>[概 要] ビル情報の特定作業中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTokuteiOnFlg ビル情報の特定作業中フラグ
     */
    public void setTokuteiOnFlg(int newTokuteiOnFlg) {

        // お客様端末の場合
        if (clientInfo.isCustomerUser()) {

            // 特定作業なしを設定
            tokuteiOnFlg = TokuteiFlgConstants.FLAG_OFF;
        } else {

            tokuteiOnFlg = newTokuteiOnFlg;
        }
    }

    /**
     * <p>[概 要] テーブル表示用特定作業中フラグを返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した特定作業中フラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 特定作業中フラグ
     */
    public String getTableTokuteiOnFlg() {

        if (this.tokuteiOnFlg == TokuteiFlgConstants.FLAG_ON) {

            // 特定作業有りの場合は特定作業中テキストを返す。
            return TEXT_TOKUTEI_ON;
        }
        return "";
    }

    /**
     * <p>[概 要] CSV出力用特定作業中フラグを返します。</p>
     * <p>[詳 細] 画面上のCSV出力用に編集した特定作業中フラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 特定作業中フラグ
     */
    public String getCsvTokuteiOnFlg() {

        if (this.tokuteiOnFlg == TokuteiFlgConstants.FLAG_ON) {

            // 特定作業有りの場合は特定作業中テキストを返す。
            return CSV_TOKUTEI_ON;
        }
        return "";
    }

    /**
     * <p>[概 要] ビル情報の簡易RE有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報の簡易RE有無
     */
    public boolean isBkupREFlag() {
        return bkupREFlag;
    }

    /**
     * <p>[概 要] ビル情報の簡易RE有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBkupREFlag ビル情報の簡易RE有無
     */
    public void setBkupREFlag(boolean newBkupREFlag) {
        bkupREFlag = newBkupREFlag;
    }

    /**
     * <p>[概 要] ビル情報の警報マスク設定フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報の警報マスク設定フラグ
     */
    public int getKeihoMskSetupFlg() {
        return keihoMskSetupFlg;
    }

    /**
     * <p>[概 要] ビル情報の警報マスク設定フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoMskSetupFlg ビル情報の警報マスク設定フラグ
     */
    public void setKeihoMskSetupFlg(int newKeihoMskSetupFlg) {

        // お客様端末の場合
        if (clientInfo.isCustomerUser()) {

            // 警報マスク無しを設定
            keihoMskSetupFlg = NUM_ZERO_KEIHOMSK;
        } else {

            keihoMskSetupFlg = newKeihoMskSetupFlg;
        }
    }

    /**
     * <p>[概 要] テーブル表示用警報マスク設定フラグを返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した警報マスク設定フラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報マスク設定フラグ
     */
    public String getTableKeihoMskSetupFlg() {

        if (this.keihoMskSetupFlg <= 0) {

            // 警報マスク0件以下は空文字を返す
            return "";
        }
        return TEXT_KEIHO_MASK;
    }

    /**
     * <p>[概 要] CSV出力用警報マスク設定フラグを返します。</p>
     * <p>[詳 細] 画面上のCSV出力用に編集した警報マスク設定フラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報マスク設定フラグ
     */
    public String getCsvKeihoMskSetupFlg() {

        if (this.keihoMskSetupFlg <= 0) {

            // 警報マスク0件以下は空文字を返す
            return "";
        }
        return CSV_KEIHO_MASK;
    }

    // IV-V1-2-3 追加開始
    /**
     * <p>[概 要] ビル特異情報フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル特異情報フラグ
     */
    int getBillTokuiFlg() {
        return this.billTokuiFlag;
    }

    /**
     * <p>[概 要] ビル特異情報フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillTokuiFlag ビル特異情報フラグ
     */
    void setBillTokuiFlg(int newBillTokuiFlag) {
        this.billTokuiFlag = newBillTokuiFlag;
    }
    // IV-V1-2-3 追加終了

    /**
     * <p>[概 要] 発生中警報情報のSMJ(M系)件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報情報のSMJ(M系)件数
     */
    public int getSmjMnCnt() {

        if (smjMnCnt < NUM_ZERO_AFFAIR) {

            return NUM_ZERO_AFFAIR;
        }
        return smjMnCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報のSMJ(M系)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSmjMnCnt 発生中警報情報のSMJ(M系)件数
     */
    public void setSmjMnCnt(int newSmjMnCnt) {

        // CWK2-0015 PT2(CWK2-0292 SI4) 修正開始
        //// SMJ設定が無し且つお客様端末の場合
        //if (!comAlarmTermInfo.isSmjFlg() && clientInfo.isCustomerUser()) {
        //
        //    // SMJ(M系)件数に0件を設定
        //    smjMnCnt = NUM_ZERO_AFFAIR;
        //} else {
        //
        //    smjMnCnt = newSmjMnCnt;
        //}
        smjMnCnt = newSmjMnCnt;
        // CWK2-0015 PT2(CWK2-0292 SI4) 修正終了
    }

    /**
     * <p>[概 要] テーブル表示用SMJ(M系)を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集したSMJ(M系)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SMJ(M系)
     */
    public String getTableSmjMnCnt() {

        if (this.smjMnCnt <= NUM_ZERO_AFFAIR) {

            // SMJ(M系)件数が0件以下の場合は空文字を返す
            return "";
        }
        return (Formatter.formatNumber(String.valueOf(this.smjMnCnt),
                NUM_MAX_BEAMS, NUM_BELOW_DECIMAL)).trim();
    }

    /**
     * <p>[概 要] 発生中警報情報のSMJ(B系)件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報情報のSMJ(B系)件数
     */
    public int getSmjBCnt() {

        if (smjBCnt < NUM_ZERO_AFFAIR) {

            return NUM_ZERO_AFFAIR;
        }
        return smjBCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報のSMJ(B系)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSmjBCnt 発生中警報情報のSMJ(B系)件数
     */
    public void setSmjBCnt(int newSmjBCnt) {

        // CWK2-0015 PT2(CWK2-0292 SI4) 修正開始
        //// SMJ設定が無し且つお客様端末の場合
        //// または簡易REが無しの場合
        //if ((!comAlarmTermInfo.isSmjFlg() && clientInfo.isCustomerUser())
        //        || !this.isBkupREFlag()) {
        // お客様端末の場合 または簡易ＲＥが無しの場合
        if (clientInfo.isCustomerUser() || !this.isBkupREFlag()) {
        // CWK2-0015 PT2(CWK2-0292 SI4) 修正終了

            // SMJ(B系)件数に0件を設定
            smjBCnt = NUM_ZERO_AFFAIR;
        } else {

            smjBCnt = newSmjBCnt;
        }
    }

    /**
     * <p>[概 要] テーブル表示用SMJ(B系)を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集したSMJ(B系)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SMJ(B系)
     */
    public String getTableSmjBCnt() {

        // SMJ(B系)件数が0件以下の場合
        if (this.smjBCnt <= NUM_ZERO_AFFAIR) {

            // SMJ(B系)件数が0件以下の場合は空文字を返す
            return "";
        }
        return TEXT_SMJ_BKUP;
    }

    /**
     * <p>[概 要] 発生中警報情報のMJ(M系)件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報情報のMJ(M系)件数
     */
    public int getMjMnCnt() {

        if (mjMnCnt < NUM_ZERO_AFFAIR) {

            return NUM_ZERO_AFFAIR;
        }
        return mjMnCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報のMJ(M系)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMjMnCnt 発生中警報情報のMJ(M系)件数
     */
    public void setMjMnCnt(int newMjMnCnt) {

        // CWK2-0015 PT2(CWK2-0292 SI4) 修正開始
        //// MJ設定が無し且つお客様端末の場合
        //if (!comAlarmTermInfo.isMjFlg() && clientInfo.isCustomerUser()) {
        //
        //    // MJ(M系)件数に0件を設定
        //    mjMnCnt = NUM_ZERO_AFFAIR;
        //} else {
        //
        //    mjMnCnt = newMjMnCnt;
        //}
        mjMnCnt = newMjMnCnt;
        // CWK2-0015 PT2(CWK2-0292 SI4) 修正終了
    }

    /**
     * <p>[概 要] テーブル表示用MJ(M系)を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集したMJ(M系)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MJ(M系)
     */
    public String getTableMjMnCnt() {

        if (this.mjMnCnt <= NUM_ZERO_AFFAIR) {

            // MJ(M系)件数が0件以下の場合は空文字を返す
            return "";
        }
        return (Formatter.formatNumber(String.valueOf(this.mjMnCnt),
                NUM_MAX_BEAMS, NUM_BELOW_DECIMAL)).trim();
    }

    /**
     * <p>[概 要] 発生中警報情報のMJ(B系)件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報情報のMJ(B系)件数
     */
    public int getMjBCnt() {

        if (mjBCnt < NUM_ZERO_AFFAIR) {

            return NUM_ZERO_AFFAIR;
        }
        return mjBCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報のMJ(B系)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMjBCnt 発生中警報情報のMJ(B系)件数
     */
    public void setMjBCnt(int newMjBCnt) {

        // CWK2-0015 PT2(CWK2-0292 SI4) 修正開始
        //// MJ設定が無し且つお客様端末の場合
        //// または簡易REが無しの場合
        //if ((!comAlarmTermInfo.isMjFlg() && clientInfo.isCustomerUser())
        //        || !this.isBkupREFlag()) {
        // お客様端末の場合 または簡易ＲＥが無しの場合
        if (clientInfo.isCustomerUser() || !this.isBkupREFlag()) {
        // CWK2-0015 PT2(CWK2-0292 SI4) 修正終了

            // MJ(B系)件数に0件を設定
            mjBCnt = NUM_ZERO_AFFAIR;
        } else {

            mjBCnt = newMjBCnt;
        }
    }

    /**
     * <p>[概 要] テーブル表示用MJ(B系)を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集したMJ(B系)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MJ(B系)
     */
    public String getTableMjBCnt() {

        // MJ(B系)件数が0件以下の場合
        if (this.mjBCnt <= NUM_ZERO_AFFAIR) {

            // MJ(B系)件数が0件以下の場合は空文字を返す
            return "";
        }
        return TEXT_MJ_BKUP;
    }

    /**
     * <p>[概 要] 発生中警報情報のMN(M系)件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報情報のMN(M系)件数
     */
    public int getMnMnCnt() {

        if (mnMnCnt < NUM_ZERO_AFFAIR) {

            return NUM_ZERO_AFFAIR;
        }
        return mnMnCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報のMN(M系)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMnMnCnt 発生中警報情報のMN(M系)件数
     */
    public void setMnMnCnt(int newMnMnCnt) {

        // CWK2-0015 PT2(CWK2-0292 SI4) 修正開始
        //// MN設定が無し且つお客様端末の場合
        //if (!comAlarmTermInfo.isMnFlg() && clientInfo.isCustomerUser()) {
        //
        //    // MN(M系)件数に0件を設定
        //    mnMnCnt = NUM_ZERO_AFFAIR;
        //} else {
        //
        //    mnMnCnt = newMnMnCnt;
        //}
        mnMnCnt = newMnMnCnt;
        // CWK2-0015 PT2(CWK2-0292 SI4) 修正終了
    }

    /**
     * <p>[概 要] テーブル表示用MN(M系)を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集したMN(M系)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MN(M系)
     */
    public String getTableMnMnCnt() {

        if (this.mnMnCnt <= NUM_ZERO_AFFAIR) {

            // MN(M系)件数が0件以下の場合は空文字を返す
            return "";
        }
        return (Formatter.formatNumber(String.valueOf(this.mnMnCnt),
                NUM_MAX_BEAMS, NUM_BELOW_DECIMAL)).trim();
    }

    /**
     * <p>[概 要] 発生中警報情報のMN(B系)件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報情報のMN(B系)件数
     */
    public int getMnBCnt() {

        if (mnBCnt < NUM_ZERO_AFFAIR) {

            return NUM_ZERO_AFFAIR;
        }
        return mnBCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報のMN(B系)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMnBCnt 発生中警報情報のMN(B系)件数
     */
    public void setMnBCnt(int newMnBCnt) {

        // CWK2-0015 PT2(CWK2-0292 SI4) 修正開始
        //// MN設定が無し且つお客様端末の場合
        //// または簡易REが無しの場合
        //if ((!comAlarmTermInfo.isMnFlg() && clientInfo.isCustomerUser())
        //        || !this.isBkupREFlag()) {
        // お客様端末の場合 または簡易ＲＥが無しの場合
        if (clientInfo.isCustomerUser() || !this.isBkupREFlag()) {
        // CWK2-0015 PT2(CWK2-0292 SI4) 修正終了

            // MN(B系)件数に0件を設定
            mnBCnt = NUM_ZERO_AFFAIR;
        } else {

            mnBCnt = newMnBCnt;
        }
    }

    /**
     * <p>[概 要] テーブル表示用MN(B系)を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集したMN(B系)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MN(B系)
     */
    public String getTableMnBCnt() {

        // MN(B系)件数が0件以下の場合
        if (this.mnBCnt <= NUM_ZERO_AFFAIR) {

            // MN(B系)件数が0件以下の場合は空文字を返す
            return "";
        }
        return TEXT_MN_BKUP;
    }

    /**
     * <p>[概 要] 発生中警報情報の通信異常(M系)件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報情報の通信異常(M系)件数
     */
    public int getCommTrblMnCnt() {

        if (commTrblMnCnt < NUM_ZERO_AFFAIR) {

            return NUM_ZERO_AFFAIR;
        }
        return commTrblMnCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報の通信異常(M系)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCommTrblMnCnt 発生中警報情報の通信異常(M系)件数
     */
    public void setCommTrblMnCnt(int newCommTrblMnCnt) {

        // 通信異常設定が無し且つお客様端末の場合
        if (!comAlarmTermInfo.isCommTroubleFlg() && clientInfo.isCustomerUser()) {

            // 通信異常(M系)件数に0件を設定
            commTrblMnCnt = NUM_ZERO_AFFAIR;
        } else {

            commTrblMnCnt = newCommTrblMnCnt;
        }
    }

    /**
     * <p>[概 要] テーブル表示用通信異常(M系)を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した通信異常(M系)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信異常(M系)
     */
    public String getTableCommTrblMnCnt() {

        if (this.commTrblMnCnt <= NUM_ZERO_AFFAIR) {

            // 通信異常(M系)件数が0件以下の場合は空文字を返す
            return "";
        }
        return (Formatter.formatNumber(String.valueOf(this.commTrblMnCnt),
                NUM_MAX_BEAMS, NUM_BELOW_DECIMAL)).trim();
    }

    /**
     * <p>[概 要] 発生中警報情報の通信異常(B系)件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報情報の通信異常(B系)件数
     */
    public int getCommTrblBCnt() {

        if (commTrblBCnt < NUM_ZERO_AFFAIR) {

            return NUM_ZERO_AFFAIR;
        }
        return commTrblBCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報の通信異常(B系)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCommTrblBCnt 発生中警報情報の通信異常(B系)件数
     */
    public void setCommTrblBCnt(int newCommTrblBCnt) {

        // 通信異常設定が無し且つお客様端末の場合
        // または簡易REが無しの場合
        if ((!comAlarmTermInfo.isCommTroubleFlg() && clientInfo.isCustomerUser())
                || !this.isBkupREFlag()) {

            // 通信異常(B系)件数に0件を設定
            commTrblBCnt = NUM_ZERO_AFFAIR;
        } else {

            commTrblBCnt = newCommTrblBCnt;
        }
    }

    /**
     * <p>[概 要] テーブル表示用通信異常(B系)を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した通信異常(B系)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信異常(B系)
     */
    public String getTableCommTrblBCnt() {

        // 通信異常(B系)件数が0件以下の場合
        if (this.commTrblBCnt <= NUM_ZERO_AFFAIR) {

            // 通信異常(B系)件数が0件以下の場合は空文字を返す
            return "";
        }
        return TEXT_COMMTRBL_BKUP;
    }

    /**
     * <p>[概 要] 発生中警報情報の通信異常(共有)件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報情報の通信異常(共有)件数
     */
    public int getCommTrblComCnt() {

        if (commTrblComCnt < NUM_ZERO_AFFAIR) {

            return NUM_ZERO_AFFAIR;
        }
        return commTrblComCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報の通信異常(共有)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCommTrblComCnt 発生中警報情報の通信異常(共有)件数
     */
    public void setCommTrblComCnt(int newCommTrblComCnt) {

        // 通信異常設定が無し且つお客様端末の場合
        if (!comAlarmTermInfo.isCommTroubleFlg() && clientInfo.isCustomerUser()) {

            // 通信異常(共有)件数に0件を設定
            commTrblComCnt = NUM_ZERO_AFFAIR;
        } else {

            commTrblComCnt = newCommTrblComCnt;
        }
    }

    /**
     * <p>[概 要] 発生中警報情報の停電(M系)件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報情報の停電(M系)件数
     */
    public int getPowerFailMnCnt() {

        if (powerFailMnCnt < NUM_ZERO_AFFAIR) {

            return NUM_ZERO_AFFAIR;
        }
        return powerFailMnCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報の停電(M系)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPowerFailMnCnt 発生中警報情報の停電(M系)件数
     */
    public void setPowerFailMnCnt(int newPowerFailMnCnt) {

        // 停電設定が無し且つお客様端末の場合
        if (!comAlarmTermInfo.isPowerFailureFlg() && clientInfo.isCustomerUser()) {

            // 停電(M系)件数に0件を設定
            powerFailMnCnt = NUM_ZERO_AFFAIR;
        } else {

            powerFailMnCnt = newPowerFailMnCnt;
        }
    }

    /**
     * <p>[概 要] テーブル表示用停電(M系)を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した停電(M系)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電(M系)
     */
    public String getTablePowerFailMnCnt() {

        if (this.powerFailMnCnt <= NUM_ZERO_AFFAIR) {

            // 停電(M系)件数が0件以下の場合は空文字を返す
            return "";
        }
        return (String.valueOf(this.powerFailMnCnt));
    }

    /**
     * <p>[概 要] 発生中警報情報の停電(B系)件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報情報の停電(B系)件数
     */
    public int getPowerFailBCnt() {

        if (powerFailBCnt < NUM_ZERO_AFFAIR) {

            return NUM_ZERO_AFFAIR;
        }
        return powerFailBCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報の停電(B系)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPowerFailBCnt 発生中警報情報の停電(B系)件数
     */
    public void setPowerFailBCnt(int newPowerFailBCnt) {

        // 停電設定が無し且つお客様端末の場合
        // または簡易REが無しの場合
        if ((!comAlarmTermInfo.isPowerFailureFlg() && clientInfo.isCustomerUser())
                || !this.isBkupREFlag()) {

            // 停電(B系)件数に0件を設定
            powerFailBCnt = NUM_ZERO_AFFAIR;
        } else {

            powerFailBCnt = newPowerFailBCnt;
        }
    }

    /**
     * <p>[概 要] テーブル表示用停電(B系)を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した停電(B系)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電(B系)
     */
    public String getTablePowerFailBCnt() {

        // 停電(B系)件数が0件以下の場合
        if (this.powerFailBCnt <= NUM_ZERO_AFFAIR) {

            // 停電(B系)件数が0件以下の場合は空文字を返す
            return "";
        }
        return TEXT_POWERFAIL_BKUP;
    }

    /**
     * <p>[概 要] 発生中警報情報の停電(共有)件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報情報の停電(共有)件数
     */
    public int getPowerFailComCnt() {

        if (powerFailComCnt < NUM_ZERO_AFFAIR) {

            return NUM_ZERO_AFFAIR;
        }
        return powerFailComCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報の停電(共有)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPowerFailComCnt 発生中警報情報の停電(共有)件数
     */
    public void setPowerFailComCnt(int newPowerFailComCnt) {

        // 停電設定が無し且つお客様端末の場合
        if (!comAlarmTermInfo.isPowerFailureFlg() && clientInfo.isCustomerUser()) {

            // 停電(共有)件数に0件を設定
            powerFailComCnt = NUM_ZERO_AFFAIR;
        } else {

            powerFailComCnt = newPowerFailComCnt;
        }
    }

    /**
     * <p>[概 要] 発生中警報情報のB系(共有)件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報情報のB系(共有)件数
     */
    public int getBcComCnt() {

        if (bcComCnt < NUM_ZERO_AFFAIR) {

            return NUM_ZERO_AFFAIR;
        }
        return bcComCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報のB系(共有)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBcComCnt 発生中警報情報のB系(共有)件数
     */
    public void setBcComCnt(int newBcComCnt) {
        bcComCnt = newBcComCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報のENG(運転)件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報情報のENG(運転)件数
     */
    public int getEngOpeCnt() {

        if (engOpeCnt < NUM_ZERO_AFFAIR) {

            return NUM_ZERO_AFFAIR;
        }
        return engOpeCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報のENG(運転)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngOpeCnt 発生中警報情報のENG(運転)件数
     */
    public void setEngOpeCnt(int newEngOpeCnt) {

        // ENG運転設定が無し且つお客様端末の場合
        if (!comAlarmTermInfo.isEngineOperationFlg() && clientInfo.isCustomerUser()) {

            // ENG(運転)件数に0件を設定
            engOpeCnt = NUM_ZERO_ENGBAT;
        } else {

            engOpeCnt = newEngOpeCnt;
        }
    }

    /**
     * <p>[概 要] テーブル表示用ENG(運転)件数を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集したENG(運転)件数を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ENG(運転)件数
     */
    public String getTableEngOpeCnt() {

        if (engOpeCnt <= NUM_ZERO_ENGBAT) {

            // ENG(運転)件数が0件以下の場合は空文字を返す
            return "";
        }
        return String.valueOf(engOpeCnt);
    }

    /**
     * <p>[概 要] 発生中警報情報のENG(故障)件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報情報のENG(故障)件数
     */
    public int getEngTrblCnt() {

        if (engTrblCnt < NUM_ZERO_AFFAIR) {

            return NUM_ZERO_AFFAIR;
        }
        return engTrblCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報のENG(故障)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngTrblCnt 発生中警報情報のENG(故障)件数
     */
    public void setEngTrblCnt(int newEngTrblCnt) {

        // ENG故障設定が無し且つお客様端末の場合
        if (!comAlarmTermInfo.isEngineTroubleFlg() && clientInfo.isCustomerUser()) {

            // ENG(故障)件数に0件を設定
            engTrblCnt = NUM_ZERO_ENGBAT;
        } else {

            engTrblCnt = newEngTrblCnt;
        }
    }

    /**
     * <p>[概 要] テーブル表示用ENG(故障)件数を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集したENG(故障)件数を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ENG(故障)件数
     */
    public String getTableEngTrblCnt() {

        if (engTrblCnt <= NUM_ZERO_ENGBAT) {

            // ENG(故障)件数が0件以下の場合は空文字を返す
            return "";
        }
        return String.valueOf(engTrblCnt);
    }

    /**
     * <p>[概 要] 発生中警報情報のENG(運転)(共有)件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報情報のENG(運転)(共有)件数
     */
    public int getEngOpeComCnt() {

        if (engOpeComCnt < NUM_ZERO_AFFAIR) {

            return NUM_ZERO_AFFAIR;
        }
        return engOpeComCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報のENG(運転)(共有)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngOpeComCnt 発生中警報情報のENG(運転)(共有)件数
     */
    public void setEngOpeComCnt(int newEngOpeComCnt) {

        // ENG運転設定が無し且つお客様端末の場合
        if (!comAlarmTermInfo.isEngineOperationFlg() && clientInfo.isCustomerUser()) {

            // ENG(運転)(共有)件数に0件を設定
            engOpeComCnt = NUM_ZERO_ENGBAT;
        } else {

            engOpeComCnt = newEngOpeComCnt;
        }
    }

    /**
     * <p>[概 要] 発生中警報情報のENG(故障)(共有)件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報情報のENG(故障)(共有)件数
     */
    public int getEngTrblComCnt() {

        if (engTrblComCnt < NUM_ZERO_AFFAIR) {

            return NUM_ZERO_AFFAIR;
        }
        return engTrblComCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報のENG(故障)(共有)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngTrblComCnt 発生中警報情報のENG(故障)(共有)件数
     */
    public void setEngTrblComCnt(int newEngTrblComCnt) {

        // ENG故障設定が無し且つお客様端末の場合
        if (!comAlarmTermInfo.isEngineTroubleFlg() && clientInfo.isCustomerUser()) {

           // ENG(故障)(共有)件数に0件を設定
            engTrblComCnt = NUM_ZERO_ENGBAT;
        } else {

            engTrblComCnt = newEngTrblComCnt;
        }
    }

    /**
     * <p>[概 要] 発生中警報情報の蓄電池充電中件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報情報の蓄電池充電中件数
     */
    public int getAccumuChgCnt() {

        if (accumuChgCnt < NUM_ZERO_AFFAIR) {

            return NUM_ZERO_AFFAIR;
        }
        return accumuChgCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報の蓄電池充電中件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAccumuChgCnt 発生中警報情報の蓄電池充電中件数
     */
    public void setAccumuChgCnt(int newAccumuChgCnt) {

        // 蓄電充電設定が無し且つお客様端末の場合
        if (!comAlarmTermInfo.isBatteryChargeFlg() && clientInfo.isCustomerUser()) {

            // 蓄電池充電中件数に0件を設定
            accumuChgCnt = NUM_ZERO_AFFAIR;
        } else {

            accumuChgCnt = newAccumuChgCnt;
        }
    }

    /**
     * <p>[概 要] テーブル表示用蓄電池充電中件数を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した蓄電池充電中件数を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 蓄電池充電中件数
     */
    public String getTableAccumuChgCnt() {

        if (accumuChgCnt <= NUM_ZERO_AFFAIR) {

            // 蓄電池充電中件数が0件以下の場合は空文字を返す
            return "";
        }
        return TEXT_ACCUMUCHG_BKUP;
    }

    /**
     * <p>[概 要] 発生中警報情報の蓄電放電中件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報情報の蓄電放電中件数
     */
    public int getAccumuDischgCnt() {

        if (accumuDischgCnt < NUM_ZERO_AFFAIR) {

            return NUM_ZERO_AFFAIR;
        }
        return accumuDischgCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報の蓄電放電中件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAccumuDischgCnt 発生中警報情報の蓄電放電中件数
     */
    public void setAccumuDischgCnt(int newAccumuDischgCnt) {

        // 蓄電放電設定が無し且つお客様端末の場合
        if (!comAlarmTermInfo.isBatteryDischargeFlg() && clientInfo.isCustomerUser()) {

            // 蓄電放電中件数に0件を設定
            accumuDischgCnt = NUM_ZERO_AFFAIR;
        } else {

            accumuDischgCnt = newAccumuDischgCnt;
        }
    }

    /**
     * <p>[概 要] 発生中警報情報の警報発生日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報情報の警報発生日時
     */
    public Date getUdgenAlarmGenDt() {
        return udgenAlarmGenDt;
    }

    /**
     * <p>[概 要] 発生中警報情報の警報発生日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmGenDt 発生中警報情報の警報発生日時
     */
    public void setUdgenAlarmGenDt(Date newAlarmGenDt) {
        udgenAlarmGenDt = newAlarmGenDt;
    }

    /**
     * <p>[概 要] 発生中警報情報の停電(M系)発生日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報情報の停電(M系)発生日時
     */
    public Date getPowerFailMnGenDt() {
        return powerFailMnGenDt;
    }

    /**
     * <p>[概 要] 発生中警報情報の停電(M系)発生日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPowerFailMnGenDt 発生中警報情報の停電(M系)発生日時
     */
    public void setPowerFailMnGenDt(Date newPowerFailMnGenDt) {

        // 停電設定が無し且つお客様端末の場合
        if (!comAlarmTermInfo.isPowerFailureFlg() && clientInfo.isCustomerUser()) {

            powerFailMnGenDt = null;
        } else {

            powerFailMnGenDt = newPowerFailMnGenDt;
        }
    }

    /**
     * <p>[概 要] テーブル表示用停電(M系)発生日時を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した停電(M系)発生日時を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電(M系)発生日時
     */
    public String getTablePowerFailMnGenDt() {

        if (this.powerFailMnGenDt == null) {

            // 停電(M系)発生日時がnullの場合は空文字を返す
            return "";
        }
        // 警報日時識別が初期情報(0)の場合
        if (genKeihoDtSbt == KeihoDtSbtFlgConstants.INIT_INFO) {

            // 日付にカッコを付けて返す。
            //v2_2-15変更行
            //return "(" + TextHelper.formatDate(this.powerFailMnGenDt) + ")";
            return "(" + TextHelper.formatDate2(this.powerFailMnGenDt) + ")";
        }
        //v2_2-15変更行
        //return TextHelper.formatDate(this.powerFailMnGenDt);
        return TextHelper.formatDate2(this.powerFailMnGenDt);
    }

    /**
     * <p>[概 要] 発生中警報情報の通信異常(B系)(共有)件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報情報の通信異常(B系)(共有)件数
     */
    public int getCommTrblBComCnt() {

        if (commTrblBComCnt < NUM_ZERO_AFFAIR) {

            return commTrblBComCnt;
        }
        return commTrblBComCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報の通信異常(B系)(共有)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCommTrblBComCnt 発生中警報情報の通信異常(B系)(共有)件数
     */
    public void setCommTrblBComCnt(int newCommTrblBComCnt) {

        // 通信異常設定が無し且つお客様端末の場合
        if ((!comAlarmTermInfo.isCommTroubleFlg() && clientInfo.isCustomerUser())) {

            commTrblBComCnt = NUM_ZERO_AFFAIR;
        } else {

            commTrblBComCnt = newCommTrblBComCnt;
        }
    }

    /**
     * <p>[概 要] 発生中警報情報のMJ(B系)(共有)件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報情報のMJ(B系)(共有)件数
     */
    public int getMjBComCnt() {

        if (mjBComCnt < NUM_ZERO_AFFAIR) {

            return NUM_ZERO_AFFAIR;
        }
        return mjBComCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報のMJ(B系)(共有)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMjBComCnt 発生中警報情報のMJ(B系)(共有)件数
     */
    public void setMjBComCnt(int newMjBComCnt) {

        // CWK2-0015 PT2(CWK2-0292 SI4) 修正開始
        //// MJ設定が無し且つお客様端末の場合
        //if (!comAlarmTermInfo.isMjFlg() && clientInfo.isCustomerUser()) {
        // お客様端末の場合
        if (clientInfo.isCustomerUser()) {
        // CWK2-0015 PT2(CWK2-0292 SI4) 修正終了

            // MJ(B系)(共有)に0件を設定
            mjBComCnt = NUM_ZERO_AFFAIR;
        } else {

            mjBComCnt = newMjBComCnt;
        }
    }

    /**
     * <p>[概 要] 発生中警報情報のMN(B系)(共有)件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報情報のMN(B系)(共有)件数
     */
    public int getMnBComCnt() {

        if (mnBComCnt < NUM_ZERO_AFFAIR) {

            return NUM_ZERO_AFFAIR;
        }
        return mnBComCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報のMN(B系)(共有)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMnBComCnt 発生中警報情報のMN(B系)(共有)件数
     */
    public void setMnBComCnt(int newMnBComCnt) {

        // CWK2-0015 PT2(CWK2-0292 SI4) 修正開始
        //// MN設定が無し且つお客様端末の場合
        //if ((!comAlarmTermInfo.isMnFlg() && clientInfo.isCustomerUser())) {
        // お客様端末の場合
        if (clientInfo.isCustomerUser()) {
        // CWK2-0015 PT2(CWK2-0292 SI4) 修正終了

            // MN(B系)(共有)に0件を設定
            mnBComCnt = NUM_ZERO_AFFAIR;
        } else {

            mnBComCnt = newMnBComCnt;
        }
    }

    /**
     * <p>[概 要] ENG台数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ENG台数
     */
    public int getEngCnt() {

        if (engCnt < 0) {

            return 0;
        }
        return engCnt;
    }

    /**
     * <p>[概 要] ENG台数を1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void incEngCnt() {
        engCnt++;
    }

    /**
     * <p>[概 要] 蓄電池台数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 蓄電池台数
     */
    public int getBatCnt() {

        if (batCnt < 0) {

            return 0;
        }
        return batCnt;
    }

    /**
     * <p>[概 要] 蓄電池台数を1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>

     */
    public void incBatCnt() {
        batCnt++;
    }

    /**
     * <p>[概 要] テーブル表示用ENG台数を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集したENG台数を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ENG台数
     */
    public String getTableEngCnt() {

        // ENG台数が0件より上の場合
        if (this.engCnt > NUM_ZERO_ENGBAT) {

            return String.valueOf(this.engCnt);
        }
        return "";
    }

    /**
     * <p>[概 要] 現在時間のミリ秒を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPresentMilliSecond 現在時間のミリ秒
     */
    public void setPresentMilliSecond(long newPresentMilliSecond) {
        presentMilliSecond = newPresentMilliSecond;
    }

    /**
     * <p>[概 要] 放電中蓄電池(-48V)の運転可能残時間を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 放電中蓄電池(-48V)の運転可能残時間
     */
    public int getBat48VUntenImTm() {
        return bat48VUntenImTm;
    }

    /**
     * <p>[概 要] 放電中蓄電池(-48V)の運転可能残時間を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBat48VUntenImTm 放電中蓄電池(-48V)の運転可能残時間
     */
    public void setBat48VUntenImTm(int newBat48VUntenImTm) {
        this.bat48VUntenImTm = newBat48VUntenImTm;
    }

    /**
     * <p>[概 要] 放電中蓄電池(その他)の運転可能残時間を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 放電中蓄電池(その他)の運転可能残時間
     */
    public int getBatOtherUntenImTm() {
        return batOtherUntenImTm;
    }

    /**
     * <p>[概 要] 放電中蓄電池(その他)の運転可能残時間を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBatOtherUntenImTm 放電中蓄電池(その他)の運転可能残時間
     */
    public void setBatOtherUntenImTm(int newBatOtherUntenImTm) {
        this.batOtherUntenImTm = newBatOtherUntenImTm;
    }

    /**
     * <p>[概 要] 運転中エンジンの運転可能残時間を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転中エンジンの運転可能残時間
     */
    public int getEngUntenImTm() {
        return engUntenImTm;
    }

    /**
     * <p>[概 要] 運転中エンジンの運転可能残時間を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngUntenImTm 運転中エンジンの運転可能残時間
     */
    public void setEngUntenImTm(int newEngUntenImTm) {
        this.engUntenImTm = newEngUntenImTm;
    }

    /**
     * <p>[概 要] 運転中エンジンの警報発生日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngAlarmGenDt 運転中エンジンの警報発生日時
     */
    public void setEngAlarmGenDt(Date newEngAlarmGenDt) {
        engAlarmGenDt = newEngAlarmGenDt;
    }

    /**
     * <p>[概 要] 放電中蓄電池(-48V)の警報発生日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBat48VAlarmGenDt 放電中蓄電池(-48V)の警報発生日時
     */
    public void setBat48VAlarmGenDt(Date newBat48VAlarmGenDt) {
        bat48VAlarmGenDt = newBat48VAlarmGenDt;
    }

    /**
     * <p>[概 要] 放電中蓄電池(その他)の運転可能残時間を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBatOtherAlarmGenDt 放電中蓄電池(その他)の運転可能残時間
     */
    public void setBatOtherAlarmGenDt(Date newBatOtherAlarmGenDt) {
        batOtherAlarmGenDt = newBatOtherAlarmGenDt;
    }

    /**
     * <p>[概 要] 停電(M系)発生日時の警報日時識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenKeihoDtSbt 停電(M系)発生日時の警報日時識別
     */
    public void setGenKeihoDtSbt(int newGenKeihoDtSbt) {
        genKeihoDtSbt = newGenKeihoDtSbt;
    }

    /**
     * <p>[概 要] 停電(M系)発生日時の警報日時識別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電(M系)発生日時の警報日時識別
     */
    public int getGenKeihoDtSbt() {
        return genKeihoDtSbt;
    }

    /**
     * <p>[概 要] 放電中蓄電池(-48V)の警報日時識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBat48VUntenKeihoDtSbt 放電中蓄電池(-48V)の警報日時識別
     */
    public void setBat48VUntenKeihoDtSbt(int newBat48VUntenKeihoDtSbt) {
        bat48VUntenKeihoDtSbt = newBat48VUntenKeihoDtSbt;
    }

    /**
     * <p>[概 要] 放電中蓄電池(その他)の警報日時識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBatOtherUntenKeihoDtSbt 放電中蓄電池(その他)の警報日時識別
     */
    public void setBatOtherUntenKeihoDtSbt(int newBatOtherUntenKeihoDtSbt) {
        batOtherUntenKeihoDtSbt = newBatOtherUntenKeihoDtSbt;
    }

    /**
     * <p>[概 要] 運転中エンジンの警報日時識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngUntenKeihoDtSbt 運転中エンジンの警報日時識別
     */
    public void setEngUntenKeihoDtSbt(int newEngUntenKeihoDtSbt) {
        engUntenKeihoDtSbt = newEngUntenKeihoDtSbt;
    }

    /**
     * <p>[概 要] 蓄電池(-48V)の放電中件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void incBat48VAccumuDischgCnt() {
        bat48VAccumuDischgCnt++;
    }

    /**
     * <p>[概 要] 蓄電池(その他)の放電中件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void incBatOtherAccumuDischgCnt() {
        batOtherAccumuDischgCnt++;
    }

    /**
     * <p>[概 要] 蓄電池(-48V)の放電中件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CWK2-0119 MA 対応により追加
     * @return 蓄電池(-48V)の放電中件数
     */
    public int getBat48VAccumuDischgCnt() {
        return bat48VAccumuDischgCnt;
    }

    /**
     * <p>[概 要] 蓄電池(その他)の放電中件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CWK2-0119 MA 対応により追加
     * @return 蓄電池(その他)の放電中件数
     */
    public int getBatOtherAccumuDischgCnt() {
        return batOtherAccumuDischgCnt;
    }

    /**
     * <p>[概 要] エンジン有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン有無
     */
    public int getEngFlag() {
        return this.engFlag;
    }

    /**
     * <p>[概 要] エンジン有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngFlag エンジン有無
     */
    public void setEngFlag(int newEngFlag) {
        this.engFlag = newEngFlag;
    }

    /**
     * <p>[概 要] テーブル表示用停電(M系)経過時間を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した停電(M系)経過時間を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電(M系)経過時間
     */
    public String getTablePowerFailMnTm() {

        // 停電(M系)発生日時がnullの場合
        if (this.powerFailMnGenDt == null) {

            // 空文字を返す
            return "";
        // 停電(M系)経過時間の警報日時識別が初期情報の場合
        } else if (this.genKeihoDtSbt == KeihoDtSbtFlgConstants.INIT_INFO) {

            // 「算出不能」テキストを返す
            return TEXT_CALC_ERR;
        } else {

            try {

                // 現在時刻から停電(M系)発生日時を引く
                long hhmmss = presentMilliSecond - powerFailMnGenDt.getTime();
                long hh = hhmmss / (60 * 60 * 1000);
                hhmmss = hhmmss - (hh * 60 * 60 * 1000);
                long mm = Math.round(hhmmss / (60 * 1000));
                if (hh > 999L || mm < 0) {

                    throw new Exception();
                }
                // 停電(M系)経過時間を初期化
                StringBuffer powerFailMnTm = new StringBuffer();

                powerFailMnTm.append(hh);
                powerFailMnTm.append(":");
                powerFailMnTm.append(StringUtil.leftPadding(String.valueOf(mm), "0", LEN_MINUTE_DISP));
                powerFailMnTm.append(" H");

                return powerFailMnTm.toString();
            } catch (Exception e) {

                // 「算出不能」テキストを返す
                return TEXT_CALC_ERR;
            }
        }
    }

    /**
     * <p>[概 要] テーブル表示用ENG運転可能残時間を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集したENG運転可能残時間を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CW22-0255SI バグ修正</p>
     * @return ENG運転可能残時間
     */
    public String getTableEngOpeEnableTm() {

        // ENG(運転)件数が0件以下の場合
        if (this.engOpeCnt <= 0) {

            // 空文字を設定
            return "";
        }
        //CW22-0255SI 削除開始
        //// 運転中エンジンの運転可能時間がnullの場合
        //// または運転中エンジンの警報日時識別が初期情報の場合
        //} else if (this.engUntenImTm == NullValueConstants.INT_NULL
        //        || engUntenKeihoDtSbt == KeihoDtSbtFlgConstants.INIT_INFO) {

        //    // 「算出不能」テキストを返す
        //    return TEXT_CALC_ERR;



        ////運転中エンジンの運転可能時間がマイナスの場合
        //} else if (this.engUntenImTm <= 0) {

        //    // 「0:00 H」テキストを返す
        //    return TEXT_OPE_ZERO;
        //}
        //CW22-0255SI 削除終了

        // ENG運転可能時間を返す
        //CW22-0255SI 修正開始
        //return chgHhMmTime(this.getEngBatOpeImTm(this.engAlarmGenDt,
        //                                          this.presentMilliSecond,
        //                                          this.engUntenImTm));
        //v3_1-99 修正開始
        //return chgHhMmTime(this.getEngBatOpeImTm(this.engAlarmGenDt,
        //                                           this.engUntenKeihoDtSbt,
        //                                           this.presentMilliSecond,
        //                                           this.engUntenImTm));
        return chgHhMmTime(this.engUntenImTm);
        //v3_1-99 修正終了

        //CW22-0255SI 修正終了
    }

    /**
     * <p>[概 要] テーブル表示用放電残時間(V48系)を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した放電残時間(V48系)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CW22-0255SI バグ修正</p>
     * @return 放電残時間(V48系)
     */
    public String getTableDischargeRemainderTmV48() {

        // 蓄電池放電中件数が0件以下の場合
        // または蓄電池(-48)の放電中件数が0件以下の場合
        if (this.accumuDischgCnt <= 0
                || this.bat48VAccumuDischgCnt <= 0) {

            // 空文字を返す
            return "";
        }
        //CW22-0255SI 削除開始
        //// 放電中蓄電池(-48V)の放電残時間がnullの場合
        //// または放電中蓄電池(-48V)の警報日時識別が初期情報の場合
        //} else if (this.bat48VUntenImTm == NullValueConstants.INT_NULL
        //        || this.bat48VUntenKeihoDtSbt == KeihoDtSbtFlgConstants.INIT_INFO) {

        //    // 「算出不能」テキストを返す
        //    return TEXT_CALC_ERR;


        //// 放電中蓄電池(-48V)の放電残時間がマイナスの場合
        //} else if (this.bat48VUntenImTm < 0) {

        //    // 「0:00 H」テキストを返す
        //    return TEXT_OPE_ZERO;
        //}
        //CW22-0255SI 削除終了

        //CW22-0255SI 修正開始
        // 放電残時間(V48系)を返す
        //return chgHhMmTime(this.getEngBatOpeImTm(this.bat48VAlarmGenDt,
        //                                          this.presentMilliSecond,
        //                                         this.bat48VUntenImTm));
        //v3_1-99 修正開始
        //return chgHhMmTime(this.getEngBatOpeImTm(this.bat48VAlarmGenDt,
        //                                           this.bat48VUntenKeihoDtSbt,
        //                                           this.presentMilliSecond,
        //                                           this.bat48VUntenImTm));
        return chgHhMmTime(this.bat48VUntenImTm);
        //v3_1-99 修正終了
        //CW22-0255SI 修正終了
    }

    /**
     * <p>[概 要] テーブル表示用放電残時間(その他)を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した放電残時間(その他)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CW22-0255SI バグ修正</p>
     * @return 放電残時間(その他)
     */
    public String getTableDischargeRemainderTmOther() {

        // 蓄電池放電中件数が0件以下の場合
        // または蓄電池(その他)の放電中件数が0件以下の場合
        if (this.accumuDischgCnt <= 0
                || this.batOtherAccumuDischgCnt <= 0) {

            // 空文字を返す
            return "";
        }
        //CW22-0255SI 削除開始
        // 放電中蓄電池(その他)の放電残時間がnullの場合
        // または放電中蓄電池(その他)の警報日時識別が初期情報の場合
        //} else if (this.batOtherUntenImTm == NullValueConstants.INT_NULL
        //        || this.batOtherUntenKeihoDtSbt == KeihoDtSbtFlgConstants.INIT_INFO) {

            // 「算出不能」テキストを返す
        //   return TEXT_CALC_ERR;


        //// 放電中蓄電池(その他)の放電残時間がマイナスの場合
        //} else if (this.batOtherUntenImTm <= 0) {

        //    // 「0:00 H」テキストを返す
        //    return TEXT_OPE_ZERO;
        //}
        //CW22-0255SI 削除終了

        //CW22-0255SI 修正開始
        // 放電残時間(その他)を「hh:mm H」の型へ変換
        //return chgHhMmTime(this.getEngBatOpeImTm(this.batOtherAlarmGenDt,
        //                                          this.presentMilliSecond,
        //                                          this.batOtherUntenImTm));
        //v3_1-99 修正開始
        //return chgHhMmTime(this.getEngBatOpeImTm(this.batOtherAlarmGenDt,
        //                                           this.batOtherUntenKeihoDtSbt,
        //                                           this.presentMilliSecond,
        //                                           this.batOtherUntenImTm));
        return chgHhMmTime(this.batOtherUntenImTm);
        //v3_1-99 修正終了

        //CW22-0255SI 修正終了
    }

    /**
     * <p>[概 要] ENG・蓄電池の運転可能残時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CW22-0255SI バグ修正
     *            v3_1-99 削除</p>
     * @param alarmGenDt 警報発生日時
     * @param keihoDtSbt 警報日時識別
     * @param nowDateGetTime 現在時刻のlong値
     * @param untenImTm 運転可能初期時間
     * @return ENG・蓄電池の運転可能残時間
     */
    //CW22-0255SI 修正開始
    //public int getEngBatOpeImTm(Date alarmGenDt,
    //                             long nowDateGetTime,
    //                             int untenImTm) {
    //public int getEngBatOpeImTm(Date alarmGenDt,
    //                             int keihoDtSbt,
    //                             long nowDateGetTime,
    //                             int untenImTm) {
    ////CW22-0255SI 修正終了
    //
    //    // 運転可能初期時間がnullの場合
    //    if (untenImTm == NullValueConstants.INT_NULL) {
    //
    //        // nullを返す
    //        return untenImTm;
    //    }
    //
    //    //CW22-0255SI 追加開始
    //    //警報日時がnullの場合
    //    //あるいは警報日時識別が変化情報でない場合
    //    //あるいは現在時刻のlong値が論理的null値の場合
    //    if (alarmGenDt == null
    //            || keihoDtSbt != KeihoDtSbtFlgConstants.CHG_INFO
    //            || nowDateGetTime == NullValueConstants.LONG_NULL) {
    //
    //        // 論理的null値を返す
    //        return NullValueConstants.INT_NULL;
    //    }
    //    //CW22-0255SI 追加終了
    //
    //    // 現在時刻から警報発生日時を引く
    //    long longEngOpeHour = nowDateGetTime - alarmGenDt.getTime();
    //    // 経過時間(分)を算出
    //    int intEngOpeMinute = Math.round(longEngOpeHour / (60 * 1000));
    //
    //    // 運転可能初期時間から経過時間(分)を引く
    //    return untenImTm - intEngOpeMinute;
    //}

    /**
     * <p>[概 要] 取得した時間（分）を「hh:mm H」の型へ変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param untenImTm 運転可能残時間
     * @return hh:mm H型の運転可能残時間
     */
    private String chgHhMmTime (int untenImTm) {

        // 運転可能時間がnullの場合
        if (untenImTm == NullValueConstants.INT_NULL) {

            // 「算出不能」テキストを返す
            return TEXT_CALC_ERR;
        // 運転可能時間が0分以下の場合
        } else if (untenImTm <= 0) {

            // 「0:00 H」テキストを返す
            return TEXT_OPE_ZERO;
        }
        try {

            // 分を時間で割る
            int intHour = untenImTm / 60;
            int intMinute = untenImTm % 60;

            // 「hh:mm H」の型を初期化
            StringBuffer hhmmH = new StringBuffer();
            // 文字変換
            hhmmH.append(intHour);
            hhmmH.append(":");
            hhmmH.append(StringUtil.leftPadding(String.valueOf(intMinute), "0", LEN_MINUTE_DISP));
            hhmmH.append(" H");

            return hhmmH.toString();
        } catch (Exception e) {

            // 「算出不能」テキストを返す
            return TEXT_CALC_ERR;
        }
    }

    // IV-V1-2-3 追加開始
    /**
    * <p>[概 要] 「運転可能残時間（分）」を画面と同じ形式（hh:mm H）へ変換します。</p>
    * <p>[備 考] 列表示（getTableDischargeRemainderTmXxx）とツールチップ表の表示を統一するために使用します。</p>
    * @param untenImTm 運転可能残時間（分）
    * @return hh:mm H 形式
    */
    String formatHhMmH(int untenImTm) {
        return chgHhMmTime(untenImTm);
    }
    
    /**
     * 「蓄電池状態＞最短保持時間」ツールチップ表示用の明細（資産管理会社単位）です。
     * Key：資産管理会社CD（昇順ソート）
     */
    private final Map<Integer, BatteryMinHoldTimeDetail> batMinHoldTimeDetailBySisnkaiCd = new TreeMap<>();

    /**
     * 「蓄電池状態＞最短保持時間」ツールチップ表示用の明細（資産管理会社単位）です。
     */
    static final class BatteryMinHoldTimeDetail {
        private final int sisnkaiCd;
        private final String sisnkaiNm;
        /** -48V の最短保持時間（分）。未設定は INT_NULL */
        private final int minHoldTime48VMin;
        /** その他 の最短保持時間（分）。未設定は INT_NULL */
        private final int minHoldTimeOtherMin;

        BatteryMinHoldTimeDetail(int sisnkaiCd, String sisnkaiNm, int minHoldTime48VMin, int minHoldTimeOtherMin) {
            this.sisnkaiCd = sisnkaiCd;
            this.sisnkaiNm = sisnkaiNm;
            this.minHoldTime48VMin = minHoldTime48VMin;
            this.minHoldTimeOtherMin = minHoldTimeOtherMin;
        }

        int getSisnkaiCd() { return sisnkaiCd; }
        String getSisnkaiNm() { return sisnkaiNm; }
        int getMinHoldTime48VMin() { return minHoldTime48VMin; }
        int getMinHoldTimeOtherMin() { return minHoldTimeOtherMin; }
    }

    /**
     * 「蓄電池状態＞最短保持時間」ツールチップ表示用明細を追加します。
     * 資産管理会社CDの昇順で保持されます。
     */
    void putBatMinHoldTimeDetail(int sisnkaiCd, String sisnkaiNm, int minHoldTime48VMin, int minHoldTimeOtherMin) {
        batMinHoldTimeDetailBySisnkaiCd.put(
                Integer.valueOf(sisnkaiCd),
                new BatteryMinHoldTimeDetail(sisnkaiCd, sisnkaiNm, minHoldTime48VMin, minHoldTimeOtherMin));
    }

    /**
     * 「蓄電池状態＞最短保持時間」ツールチップ表示用明細を返します（資産管理会社CD昇順）。
     */
    Map<Integer, BatteryMinHoldTimeDetail> getBatMinHoldTimeDetailBySisnkaiCd() {
        return Collections.unmodifiableMap(batMinHoldTimeDetailBySisnkaiCd);
    }
    // IV-V1-2-3 追加終了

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
        // 入局状態
        sb.append(", enterStat = ");
        sb.append(enterStat);
        // 特定作業中フラグ
        sb.append(", tokuteiOnFlg = ");
        sb.append(tokuteiOnFlg);
        // エンジン有無
        sb.append(", engFlag = ");
        sb.append(engFlag);
        // 簡易RE有無
        sb.append(", bkupREFlag = ");
        sb.append(bkupREFlag);
        // 警報マスク設定フラグ
        sb.append(", keihoMskSetupFlg = ");
        sb.append(keihoMskSetupFlg);
        // SMJ(M系)件数
        sb.append(", smjMnCnt = ");
        sb.append(smjMnCnt);
        // SMJ(B系)件数
        sb.append(", smjBCnt = ");
        sb.append(smjBCnt);
        // MJ(M系)件数
        sb.append(", mjMnCnt = ");
        sb.append(mjMnCnt);
        // MJ(B系)件数
        sb.append(", mjBCnt = ");
        sb.append(mjBCnt);
        // MN(M系)件数
        sb.append(", mnMnCnt = ");
        sb.append(mnMnCnt);
        // MN(B系)件数
        sb.append(", mnBCnt = ");
        sb.append(mnBCnt);
        // 通信異常(M系)件数
        sb.append(", commTrblMnCnt = ");
        sb.append(commTrblMnCnt);
        // 通信異常(B系)件数
        sb.append(", commTrblBCnt = ");
        sb.append(commTrblBCnt);
        // 通信異常(共有)件数
        sb.append(", commTrblComCnt = ");
        sb.append(commTrblComCnt);
        // 停電(M系)件数
        sb.append(", powerFailMnCnt = ");
        sb.append(powerFailMnCnt);
        // 停電(B系)件数
        sb.append(", powerFailBCnt = ");
        sb.append(powerFailBCnt);
        // 停電(共有)件数
        sb.append(", powerFailComCnt = ");
        sb.append(powerFailComCnt);
        // B系(共有)件数
        sb.append(", bcComCnt = ");
        sb.append(bcComCnt);
        // ENG(運転)件数
        sb.append(", engOpeCnt = ");
        sb.append(engOpeCnt);
        // ENG(故障)件数
        sb.append(", engTrblCnt = ");
        sb.append(engTrblCnt);
        // ENG(運転)(共有)件数
        sb.append(", engOpeComCnt = ");
        sb.append(engOpeComCnt);
        // ENG(故障)(共有)件数
        sb.append(", engTrblComCnt = ");
        sb.append(engTrblComCnt);
        // 蓄電放電中件数
        sb.append(", accumuDischgCnt = ");
        sb.append(accumuDischgCnt);
        // 蓄電池充電中件数
        sb.append(", accumuChgCnt = ");
        sb.append(accumuChgCnt);
        // 発生中警報情報の警報発生日時
        sb.append(", udgenAlarmGenDt = ");
        sb.append(udgenAlarmGenDt);
        // 停電(M系)発生日時
        sb.append(", powerFailMnGenDt = ");
        sb.append(powerFailMnGenDt);
        // 停電(M系)発生日時の警報日時識別(発生)
        sb.append(", genKeihoDtSbt = ");
        sb.append(genKeihoDtSbt);
        // ENG台数
        sb.append(", engCnt = ");
        sb.append(engCnt);
        // 現在時間のミリ秒
        sb.append(", presentMilliSecond = ");
        sb.append(presentMilliSecond);
        // 運転中エンジンの運転可能初期時間
        sb.append(", engUntenImTm = ");
        sb.append(engUntenImTm);
        // 運転中エンジンの警報日時識別
        sb.append(", engUntenKeihoDtSbt = ");
        sb.append(engUntenKeihoDtSbt);
        // 放電中蓄電池(-48V)の運転可能初期時間
        sb.append(", bat48VUntenImTm = ");
        sb.append(bat48VUntenImTm);
        // 放電中蓄電池(-48V)の警報日時識別
        sb.append(", bat48VUntenKeihoDtSbt = ");
        sb.append(bat48VUntenKeihoDtSbt);
        // 放電中蓄電池(その他)の運転可能初期時間
        sb.append(", batOtherUntenImTm = ");
        sb.append(batOtherUntenImTm);
        // 放電中蓄電池(その他)の警報日時識別
        sb.append(", batOtherUntenKeihoDtSbt = ");
        sb.append(batOtherUntenKeihoDtSbt);
        // 運転中エンジンの警報発生日時
        sb.append(", engAlarmGenDt = ");
        sb.append(engAlarmGenDt);
        // 放電中蓄電池(-48V)の警報発生日時
        sb.append(", bat48VAlarmGenDt = ");
        sb.append(bat48VAlarmGenDt);
        // 放電中蓄電池(その他)の警報発生日時
        sb.append(", batOtherAlarmGenDt = ");
        sb.append(batOtherAlarmGenDt);
        // MJ(B系)(共有)件数
        sb.append(", mjBComCnt = ");
        sb.append(mjBComCnt);
        // MN(B系)(共有)件数
        sb.append(", mnBComCnt = ");
        sb.append(mnBComCnt);
        // 通信異常(B系)(共有)件数
        sb.append(", commTrblBComCnt = ");
        sb.append(commTrblBComCnt);

        return sb.toString();
    }
}

/*
 * $Log: BilSttnListAlarmInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */