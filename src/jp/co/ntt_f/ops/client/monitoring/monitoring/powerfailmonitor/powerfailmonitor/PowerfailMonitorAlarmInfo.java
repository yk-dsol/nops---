package jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitor;

// CW22-0126SI 追加行
import java.util.ArrayList;
import java.util.Date;
// CW22-0126SI 追加行
import java.util.List;
// IV-V1-2-3 追加開始
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
// IV-V1-2-3 追加終了
import jp.co.ntt_f.ops.base.util.misc.Formatter;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.monitoring.common.constants.BlRankCdConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.CommonAlarmTermKindInfo;
import jp.co.ntt_f.ops.common.constants.EngineFlgConstants;
import jp.co.ntt_f.ops.common.constants.GyoukakuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoDtSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.MikakuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;

/**
 * <p>[概 要] 停電監視機能で使用する警報情報を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2007/01/16 v2_2-18 新規</p>
 * <p>[履 歴] 2007/03/07 CW22-0126 SI 修正
 *            2007/09/18 v3_1-99 変更
 *            2007/12/03 v3_2-365 変更</p>
 *            2026/02/25 IV-V1-2-3 変更
 * <p>Copyright(c) 2007,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/16 浅野 智博 初版
 * @author 2007/03/07 浅野 智博 CW22-0126 SI バグ修正
 * @author 2007/09/18 方 頴慧 v3_1-99 変更
 * @author 2007/12/03 方 頴慧 v3_2-365 変更
 * @author 2026/02/25 石井 大樹 IV-V1-2-3 変更
 */
final class PowerfailMonitorAlarmInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMonitorAlarmInfo.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 業拡(業拡装置有無フラグ)テキストです。
     */
    static final String TEXT_GYOKAKU = "●";

    /**
     * 業拡(業拡装置有無フラグ)テキスト(帳票出力用)です。
     */
    static final String CSV_GYOKAKU = "有り";

    /**
     * 入局状態テキストです。
     */
    static final String TEXT_ENTER_STAT = "●";

    /**
     * 入局状態テキスト(帳票出力用)です。
     */
    static final String CSV_ENTER_STAT = "有り";

    /**
     * 時間計算エラーテキストです。
     */
    static final String TEXT_CALC_ERR = "算出不能";

    /**
     * 運転時間が0分以下のテキストです。
     */
    static final String TEXT_OPE_ZERO = "0:00";

    /**
     * 特定作業有無(有り)のテキストです。
     */
    static final String LABEL_TOKUTEI_ON_FLG_ON = "有り";

    /**
     * 警報日時識別(無効)のテキストです。
     */
    static final String CSV_SIKIBETSU_MUKO = "無効";

    /**
     * 経過時間が上限値以上のテキストです。
     */
    static final String TEXT_KEIKA_OVER = "9999:59";

    /**
     * 停電回数の上限値です。
     */
    static final int KAISU_UPPER_LIMIT = 999999;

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
     * 監視資産管理会社名称の文字列長です。
     */
    private static final int LEN_BILSISNKAI_NM = 40;

    /**
     * 受電形態名称の文字列長です。
     */
    private static final int LEN_RECEIVEDTYPE_NM = 4;

    /**
     * 対応分類名称の文字列長です。
     */
    private static final int LEN_TAIOUBUNRUI_NM = 30;

    /**
     * 発生/復旧日時の日付部分(括弧または半角スペースを含まない)の文字列長です。
     */
    private static final int LEN_GEN_OR_REST_DAYS_NM = 5;

    /**
     * 発生/復旧日時の時刻部分(括弧または半角スペースを含まない)の文字列長です。
     */
    private static final int LEN_GEN_OR_REST_HOURS_NM = 8;

    /**
     * 故障警報件数が0件です。
     */
    private static final int NUM_ZERO_AFFAIR = 0;

    /**
     * ＥＮＧ・蓄電池が0台です。
     */
    private static final int NUM_ZERO_ENGBAT = 0;

    /**
     * 停電回数が上限値以上のテキストです。
     */
    private static final String TEXT_KAISU_OVER = "999,999";

    /**
     * 停電回数の最大表示桁数です。
     */
    private static final int LEN_KAISU = 7;

    /**
     * 停電回数の小数点以下桁数です。
     */
    private static final int NUM_BELOW_DECIMAL = 0;

    /**
     * 経過時間の最大表示桁数です。
     */
    private static final int LEN_KEIKA_TIME = 7;

    /**
     * 入局無し0件です。
     */
    private static final int NUM_ZERO_ENTER = 0;

    /**
     * 印刷(帳票出力)時の記事欄に出力する共通文言(他ビルからのＥＮＧ供給有り)です。
     */
    private static final String MESSAGE_CSV_KIJI = "他ビルからのＥＮＧ供給有り";

    // ------------------------------------------------------------------------
    // その他
    // ------------------------------------------------------------------------
    /**
     * 現在時間のミリ秒です。
     */
    private long presentMilliSecond = NullValueConstants.LONG_NULL;

    // ------------------------------------------------------------------------
    // ビル情報
    // ------------------------------------------------------------------------
    /**
     * ビル情報のビルIDです。
     */
    private String billId = null;

    /**
     * ビル情報のビル名称です。
     */
    private String billNm = null;

    /**
     * ビル情報のビル読み仮名です。
     */
    private String billKnm = null;

    /**
     * ビル情報のビルランクCDです。
     */
    private int blrankCd = NullValueConstants.INT_NULL;

    /**
     * ビル情報のビルランク記号です。
     */
    private String billRk = null;

    /**
     * ビル情報のブロック支店CDです。
     */
    private int sitenCd = NullValueConstants.INT_NULL;

    /**
     * ビル情報の県域支店CDです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;

    /**
     * ビル情報の県域支店名称です。
     */
    private String eigyoNm = null;

    /**
     * ビル情報のサービスセンタCDです。
     */
    private int scCd = NullValueConstants.INT_NULL;

    /**
     * ビル情報のサービスセンタ名称です。
     */
    private String scNm = null;

    /**
     * ビル情報の監視資産管理会社CDです。
     */
    private int kSisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * ビル情報の監視資産管理会社名称です。
     */
    private String kSisnkaiNm = null;

    /**
     * ビル情報の入局状態です。
     */
    private int enterStat = NullValueConstants.INT_NULL;

    /**
     * ビル情報の特定作業中フラグです。
     */
    private int tokuteiOnFlg = NullValueConstants.INT_NULL;

    /**
     * ビル情報のエンジン有無です。
     */
    private int engFlag = NullValueConstants.INT_NULL;

    /**
     * ビル情報の受電形態名称です。
     */
    private String receivedTypeNm = null;

    /**
     * ビル情報の業拡(業拡装置有無フラグ)です。
     */
    private int gyokakuFlg = NullValueConstants.INT_NULL;

    // ------------------------------------------------------------------------
    // 発生中警報情報
    // ------------------------------------------------------------------------
    /**
     * 発生中警報情報を集計したENG(運転)件数です。
     */
    private int engOpeCnt = NullValueConstants.INT_NULL;

    /**
     * 発生中警報情報を集計したENG(故障)件数です。
     */
    private int engTrblCnt = NullValueConstants.INT_NULL;

    /**
     * 発生中警報情報のENG(運転)(共有)件数です。
     */
    private int engOpeComCnt = NullValueConstants.INT_NULL;

    /**
     * 発生中警報情報のENG(故障)(共有)件数です。
     */
    private int engTrblComCnt = NullValueConstants.INT_NULL;

    // ------------------------------------------------------------------------
    // 設備運転状態情報
    // ------------------------------------------------------------------------
    /**
     * 運転中エンジンの最短の運転可能初期時間です。
     */
    private int engUntenImTm = NullValueConstants.INT_NULL;

    /**
     * 放電中蓄電池(-48V)の最短の放電可能初期時間です。
     */
    private int bat48VUntenImTm = NullValueConstants.INT_NULL;

    /**
     * 放電中蓄電池(その他)の最短の放電可能初期時間です。
     */
    private int batOtherUntenImTm = NullValueConstants.INT_NULL;

    /**
     * ENG台数です。
     */
    private int engCnt = NullValueConstants.INT_NULL;

    // ------------------------------------------------------------------------
    // 警報情報
    // ------------------------------------------------------------------------
    /**
     * 運転中エンジンの警報発生日時です。
     */
    private Date engAlarmGenDt = null;

    /**
     * 運転中エンジンの警報日時識別です。
     */
    private int engUntenKeihoDtSbt = NullValueConstants.INT_NULL;

    /**
     * 放電中蓄電池(-48V)の警報発生日時です。
     */
    private Date bat48VAlarmGenDt = null;

    /**
     * 放電中蓄電池(-48V)の警報日時識別です。
     */
    private int bat48VUntenKeihoDtSbt = NullValueConstants.INT_NULL;

    /**
     * 蓄電池(-48V)の放電中台数です。
     */
    private int bat48VAccumuDischgCnt = NullValueConstants.INT_NULL;

    /**
     * 放電中蓄電池(その他)の警報発生日時です。
     */
    private Date batOtherAlarmGenDt = null;

    /**
     * 放電中蓄電池(その他)の警報日時識別です。
     */
    private int batOtherUntenKeihoDtSbt = NullValueConstants.INT_NULL;

    /**
     * 蓄電池(その他)の放電中台数です。
     */
    private int batOtherAccumuDischgCnt = NullValueConstants.INT_NULL;

    // ------------------------------------------------------------------------
    // ビル停電管理情報
    // ------------------------------------------------------------------------
    /**
     * 監視装置IDです。
     */
    private String sotiId = null;

    /**
     * 設置フロアCDです。
     */
    private int floorCd = NullValueConstants.INT_NULL;

    /**
     * 監視設備資産管理会社CDです。
     */
    private int sSisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * 監視資産管理事業所CDです。
     */
    private int sisnjgshCd = NullValueConstants.INT_NULL;

    /**
     * 設備I/F種別CDです。
     */
    private int sotiIfCd = NullValueConstants.INT_NULL;

    /**
     * 警報識別CDです。
     */
    private int keihoSibtCd = NullValueConstants.INT_NULL;

    /**
     * 対応分類CDです。
     */
    private int taioubunruiCd = NullValueConstants.INT_NULL;

    /**
     * 対応分類名称です。
     */
    private String taioubunruiNm = null;

    /**
     * Ｍ系異常フラグです。
     */
    private int mTroublecFlg = NullValueConstants.INT_NULL;

    /**
     * 初回発生警報IDです。
     */
    private long firstGenId = NullValueConstants.LONG_NULL;

    /**
     * 初回発生日時です。
     */
    private Date firstGenDate = null;

    /**
     * 初回発生日時識別です。
     */
    private int firstGenDateSbt = NullValueConstants.INT_NULL;

    /**
     * 初回発生確認フラグです。
     */
    private int firstGenKakuninFlg = NullValueConstants.INT_NULL;

    /**
     * 初回復旧警報IDです。
     */
    private long firstRestId = NullValueConstants.LONG_NULL;

    /**
     * 初回復旧確認フラグです。
     */
    private int firstRestKakuninFlg = NullValueConstants.INT_NULL;

    /**
     * 停電回数です。
     */
    private int teidenNum = NullValueConstants.INT_NULL;

    /**
     * 発生・復旧識別フラグです。
     */
    private int heHuFlg = NullValueConstants.INT_NULL;

    /**
     * 最新発生警報IDです。
     */
    private long latestGenId = NullValueConstants.LONG_NULL;

    /**
     * 最新発生日時です。
     */
    private Date latestGenDate = null;

    /**
     * 最新発生日時識別です。
     */
    private int latestGenDateSbt = NullValueConstants.INT_NULL;

    /**
     * 最新発生確認フラグです。
     */
    private int latestGenKakuninFlg = NullValueConstants.INT_NULL;

    /**
     * 最新復旧警報IDです。
     */
    private long latestRestId = NullValueConstants.LONG_NULL;

    /**
     * 最新復旧日時です。
     */
    private Date latestRestDate = null;

    /**
     * 最新復旧日時識別です。
     */
    private int latestRestDateSbt = NullValueConstants.INT_NULL;

    /**
     * 最新復旧確認フラグです。
     */
    private int latestRestKakuninFlg = NullValueConstants.INT_NULL;

    /**
     * 累積経過時間(秒)です。
     */
    private int totalSec = NullValueConstants.INT_NULL;

    /**
     * 累積日時識別です。
     */
    private int totalDtSbt = NullValueConstants.INT_NULL;

    /**
     * 停電管理情報の業拡装置フラグです。
     */
    private int gyksotiFlg = NullValueConstants.INT_NULL;

    // CW22-0126SI 追加開始
    /**
     * 未確認停電警報情報のリストです。
     */
    private List unconfirmAlarmInfoList = new ArrayList();
    // CW22-0126SI 追加終了
    //v3_2-365 追加開始
    /**
     * 停電特異情報有無フラグです。
     */
    private int tokuinfoFlg = NullValueConstants.INT_NULL;
    //v3_2-365 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    PowerfailMonitorAlarmInfo() {
    }

    // ------------------------------------------------------------------------
    // ビル情報
    // ------------------------------------------------------------------------
    /**
     * <p>[概 要] ビル情報のビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報のビルID
     */
    String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビル情報のビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビル情報のビルID
     */
    void setBillId(String newBillId) {
        billId = newBillId;
    }

    /**
     * <p>[概 要] ビル情報のビル名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報のビル名称
     */
    String getBillNm() {
        return billNm;
    }

    /**
     * <p>[概 要] ビル情報のビル名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillNm ビル情報のビル名称
     */
    void setBillNm(String newBillNm) {
        billNm = newBillNm;
    }

    /**
     * <p>[概 要] テーブル表示用ビル名称を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集したビル名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称
     */
    String getTableBillNm() {
        if (getBillNm() == null) {
            // ビル名称がnullの場合は"？"でパディングして返す
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_BILNM_NM);
        }
        return getBillNm();
    }

    /**
     * <p>[概 要] ビル情報のビル読み仮名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報のビル読み仮名
     */
    String getBillKnm() {
        return billKnm;
    }

    /**
     * <p>[概 要] ビル情報のビル読み仮名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillKnm ビル情報のビル読み仮名
     */
    void setBillKnm(String newBillKnm) {
        billKnm = newBillKnm;
    }

    /**
     * <p>[概 要] テーブル表示用ビル読み仮名を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集したビル読み仮名を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル読み仮名
     */
    String getTableBillKnm() {
        if (getBillKnm() == null) {
            // ビル読み仮名がnullの場合は"－"でパディングして返す
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_HYPHEN, LEN_BILYOMI_NM);
        }
        return getBillKnm();
    }

    /**
     * <p>[概 要] ビル情報のビルランクCDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報のビルランクCD
     */
    int getBlrankCd() {
        return blrankCd;
    }

    /**
     * <p>[概 要] ビル情報のビルランクCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlrankCd ビル情報のビルランクCD
     */
    void setBlrankCd(int newBlrankCd) {
        blrankCd = newBlrankCd;
    }

    /**
     * <p>[概 要] ビル情報のビルランク記号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報のビルランク記号
     */
    String getBillRk() {
        return billRk;
    }

    /**
     * <p>[概 要] ビル情報のビルランク記号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillRk ビル情報のビルランク記号
     */
    void setBillRk(String newBillRk) {
        billRk = newBillRk;
    }

    /**
     * <p>[概 要] テーブル表示用ビルランク記号を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集したビルランク記号を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランク記号
     */
    String getTableBillRk() {
        if (getBillRk() == null) {
            // ビルランク記号がnullの場合は"？"でパディングして返す
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_BILRANK_NM);
        }
        return getBillRk();
    }

    /**
     * <p>[概 要] 帳票出力用ビルランク名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランク記号
     */
    String getCsvBillRk() {

        switch (blrankCd) {
            case BlRankCdConstants.BILRANK_SAIMAIN:
                    return "最重要";
            case BlRankCdConstants.BILRANK_MAIN:
                    return "重要";
            case BlRankCdConstants.BILRANK_STAN:
                    return "一般";
            default:
                // ビルランク記号がnull、または不明な記号の場合は"？"を返す
                return PaddingCharConstants.DOUBLE_QUEST;
        }
    }

    /**
     * <p>[概 要] ビル情報のブロック支店CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報のブロック支店CD
     */
    int getSitenCd() {
        return sitenCd;
    }

    /**
     * <p>[概 要] ビル情報のブロック支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd ビル情報のブロック支店CD
     */
    void setSitenCd(int newSitenCd) {
        sitenCd = newSitenCd;
    }

    /**
     * <p>[概 要] ビル情報の県域支店CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報の県域支店CD
     */
    int getEigyoCd() {
        return eigyoCd;
    }

    /**
     * <p>[概 要] ビル情報の県域支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd ビル情報の県域支店CD
     */
    void setEigyoCd(int newEigyoCd) {
        eigyoCd = newEigyoCd;
    }

    /**
     * <p>[概 要] ビル情報の県域支店名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報の県域支店名称
     */
    String getEigyoNm() {
        return eigyoNm;
    }

    /**
     * <p>[概 要] ビル情報の県域支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoNm ビル情報の県域支店名称
     */
    void setEigyoNm(String newEigyoNm) {
        eigyoNm = newEigyoNm;
    }

    /**
     * <p>[概 要] テーブル表示用県域支店名称を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した県域支店名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店名称
     */
    String getTableEigyoNm() {
        if (getEigyoNm() == null) {
            // 県域支店名称がnullの場合は"？"でパディングして返す
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_EIGYO_NM);
        }
        return getEigyoNm();
    }

    /**
     * <p>[概 要] ビル情報のサービスセンタCDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報のサービスセンタCD
     */
    int getScCd() {
        return scCd;
    }

    /**
     * <p>[概 要] ビル情報のサービスセンタCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCd ビル情報のサービスセンタCD
     */
    void setScCd(int newScCd) {
        scCd = newScCd;
    }

    /**
     * <p>[概 要] ビル情報のサービスセンタ名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報のサービスセンタ名称
     */
    String getScNm() {
        return scNm;
    }

    /**
     * <p>[概 要] ビル情報のサービスセンタ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScNm ビル情報のサービスセンタ名称
     */
    void setScNm(String newScNm) {
        scNm = newScNm;
    }

    /**
     * <p>[概 要] テーブル表示用サービスセンタ名称を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集したサービスセンタ名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ名称
     */
    String getTableScNm() {
        if (getScNm() == null) {
            // サービスセンタ名称がnullの場合は"？"でパディングして返す
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_SC_NM);
        }
        return getScNm();
    }

    /**
     * <p>[概 要] ビル情報の監視資産管理会社CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報の監視資産管理会社CD
     */
    int getKSisnkaiCd() {
        return kSisnkaiCd;
    }

    /**
     * <p>[概 要] ビル情報の監視資産管理会社CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiCd ビル情報の監視資産管理会社CD
     */
    void setKSisnkaiCd(int newSisnkaiCd) {
        kSisnkaiCd = newSisnkaiCd;
    }

    /**
     * <p>[概 要] ビル情報の監視資産管理会社名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報の監視資産管理会社名称
     */
    String getKSisnkaiNm() {
        return kSisnkaiNm;
    }

    /**
     * <p>[概 要] ビル情報の監視資産管理会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiNm ビル情報の監視資産管理会社名称
     */
    void setKSisnkaiNm(String newSisnkaiNm) {
        kSisnkaiNm = newSisnkaiNm;
    }

    /**
     * <p>[概 要] テーブル表示用監視資産管理会社名称を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した監視資産管理会社名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視資産管理会社名称
     */
    String getTableKSisnkaiNm() {
        if (getKSisnkaiNm() == null) {
            // 監視資産管理会社名称がnullの場合は"？"でパディングして返す
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_BILSISNKAI_NM);
        }
        return getKSisnkaiNm();
    }

    /**
     * <p>[概 要] ビル情報の入局状態を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報の入局状態
     */
    int getEnterStat() {
        return enterStat;
    }

    /**
     * <p>[概 要] ビル情報の入局状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEnterStat ビル情報の入局状態
     */
    void setEnterStat(int newEnterStat) {
        enterStat = newEnterStat;
    }

    /**
     * <p>[概 要] テーブル表示用入局状態を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した入局状態を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 入局状態
     */
    String getTableEnterStat() {
        if (getEnterStat() <= NUM_ZERO_ENTER) {
            // 入局状態0件以下の場合は空文字を返す
            return "";
        }
        // 入局中の場合はテーブル表示用入局中テキストを返す
        return TEXT_ENTER_STAT;
    }

    /**
     * <p>[概 要] テーブル表示用入局状態を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した入局状態を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 入局状態
     */
    String getCsvEnterStat() {
        if (getEnterStat() <= NUM_ZERO_ENTER) {
            // 入局状態0件以下の場合は空文字を返す
            return "";
        }
        // 入局中の場合はテーブル帳票出力用入局中テキストを返す
        return CSV_ENTER_STAT;
    }

    /**
     * <p>[概 要] 特定作業中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 特定作業中フラグ
     */
    int getTokuteiOnFlg() {
        return tokuteiOnFlg;
    }

    /**
     * <p>[概 要] 特定作業中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTokuteiOnFlg 特定作業中フラグ
     */
    void setTokuteiOnFlg(int newTokuteiOnFlg) {
        tokuteiOnFlg = newTokuteiOnFlg;
    }

    /**
     * <p>[概 要] 帳票出力用特定作業中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 特定作業中フラグ
     */
    String getCsvTokuteiOnFlg() {
        if (0 < getTokuteiOnFlg()) {
            // 特定作業中の場合
            return LABEL_TOKUTEI_ON_FLG_ON;
        }
        // それ以外の場合
        return "";
    }

    /**
     * <p>[概 要] エンジン有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン有無
     */
    int getEngFlag() {
        return this.engFlag;
    }

    /**
     * <p>[概 要] エンジン有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngFlag エンジン有無
     */
    void setEngFlag(int newEngFlag) {
        this.engFlag = newEngFlag;
    }

    /**
     * <p>[概 要] 受電形態名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受電形態名称
     */
    String getReceivedTypeNm() {
        return receivedTypeNm;
    }

    /**
     * <p>[概 要] 受電形態名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReceivedTypeNm 受電形態名称
     */
    void setReceivedTypeNm(String newReceivedTypeNm) {
        receivedTypeNm = newReceivedTypeNm;
    }

    /**
     * <p>[概 要] テーブル表示用受電形態名称を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した受電形態名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受電形態名称
     */
    String getTableReceivedTypeNm() {

        if (getReceivedTypeNm() == null) {
            // 受電形態名称がnullの場合は"？"でパディングして返す
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_RECEIVEDTYPE_NM);
        }
        return receivedTypeNm;
    }

    /**
     * <p>[概 要] ビル情報の業拡(業拡装置有無フラグ)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 業拡(業拡装置有無フラグ)
     */
    int getGyokakuFlg() {
        return gyokakuFlg;
    }

    /**
     * <p>[概 要] ビル情報の業拡(業拡有無フラグ)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGyokakuFlg 業拡(業拡有無フラグ)
     */
    void setGyokakuFlg(int newGyokakuFlg) {
        gyokakuFlg = newGyokakuFlg;
    }

    /**
     * <p>[概 要] テーブル表示用業拡(業拡装置有無フラグ)を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した業拡を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 業拡(業拡装置有無フラグ)
     */
    String getTableGyokakuFlg() {
        if (getGyokakuFlg() == GyoukakuFlgConstants.FLAG_ON) {
            // 業拡が有りの場合はテーブル表示用業拡テキストを返す
            return TEXT_GYOKAKU;
        }
        // 業拡が無しの場合は空文字列を返す
        return "";
    }

    /**
     * <p>[概 要] 帳票出力用業拡(業拡装置有無フラグ)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 業拡(業拡装置有無フラグ)
     */
    String getCsvGyokakuFlg() {
        if (getGyokakuFlg() == GyoukakuFlgConstants.FLAG_ON) {
            // 業拡が有りの場合は帳票出力用業拡テキストを返す
            return CSV_GYOKAKU;
        }
        // 業拡が無しの場合は空文字列を返す
        return "";
    }

    // ------------------------------------------------------------------------
    // 発生中警報情報
    // ------------------------------------------------------------------------
    /**
     * <p>[概 要] ENG(運転)件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ENG(運転)件数
     */
    int getEngOpeCnt() {
        return engOpeCnt;
    }

    /**
     * <p>[概 要] ENG(運転)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngOpeCnt ENG(運転)件数
     */
    void setEngOpeCnt(int newEngOpeCnt) {
        engOpeCnt = newEngOpeCnt;
    }

    /**
     * <p>[概 要] テーブル表示用ENG(運転)件数を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集したENG(運転)件数を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ENG(運転)件数
     */
    String getTableEngOpeCnt() {
        if (getEngOpeCnt() <= NUM_ZERO_AFFAIR) {
            // ENG(運転)件数が0件以下の場合は空文字を返す
            return "";
        }
        return String.valueOf(getEngOpeCnt());
    }

    /**
     * <p>[概 要] 帳票出力用ENG(運転)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ENG(運転)件数
     */
    String getCsvEngOpeCnt() {
        if (getEngOpeCnt() <= NUM_ZERO_AFFAIR) {
            // ENG(運転)件数が0件以下の場合は空文字を返す
            return "0";
        }
        return String.valueOf(getEngOpeCnt());
    }

    /**
     * <p>[概 要] ENG(故障)件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  ENG(故障)件数
     */
    int getEngTrblCnt() {
        return engTrblCnt;
    }

    /**
     * <p>[概 要] ENG(故障)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngTrblCnt ENG(故障)件数
     */
    void setEngTrblCnt(int newEngTrblCnt) {
        engTrblCnt = newEngTrblCnt;
    }

    /**
     * <p>[概 要] テーブル表示用ENG(故障)件数を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集したENG(故障)件数を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ENG(故障)件数
     */
    String getTableEngTrblCnt() {
        if (getEngTrblCnt() <= NUM_ZERO_AFFAIR) {
            // ENG(故障)件数が0件以下の場合は空文字を返す
            return "";
        }
        return String.valueOf(getEngTrblCnt());
    }

    /**
     * <p>[概 要] 帳票出力用ENG(故障)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ENG(故障)件数
     */
    String getCsvEngTrblCnt() {
        if (getEngTrblCnt() <= NUM_ZERO_AFFAIR) {
            // ENG(故障)件数が0件以下の場合は空文字を返す
            return "0";
        }
        return String.valueOf(getEngTrblCnt());
    }

    /**
     * <p>[概 要] 発生中警報情報のENG(運転)(共有)件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報情報のENG(運転)(共有)件数
     */
    int getEngOpeComCnt() {
        return engOpeComCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報のENG(運転)(共有)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngOpeComCnt 発生中警報情報のENG(運転)(共有)件数
     */
    void setEngOpeComCnt(int newEngOpeComCnt) {
        engOpeComCnt = newEngOpeComCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報のENG(故障)(共有)件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報情報のENG(故障)(共有)件数
     */
    int getEngTrblComCnt() {
        return engTrblComCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報のENG(故障)(共有)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngTrblComCnt 発生中警報情報のENG(故障)(共有)件数
     */
    void setEngTrblComCnt(int newEngTrblComCnt) {
        engTrblComCnt = newEngTrblComCnt;
    }

    // ------------------------------------------------------------------------
    // 設備運転状態情報
    // ------------------------------------------------------------------------
    /**
     * <p>[概 要] 運転中エンジンの運転可能初期時間を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転中エンジンの運転可能初期時間(分)
     */
    int getEngUntenImTm() {
        return engUntenImTm;
    }

    /**
     * <p>[概 要] 運転中エンジンの運転可能初期時間を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngUntenImTm 運転中エンジンの運転可能初期時間(分)
     */
    void setEngUntenImTm(int newEngUntenImTm) {
        this.engUntenImTm = newEngUntenImTm;
    }

    /**
     * <p>[概 要] テーブル表示用ENG運転可能残時間を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集したENG運転可能残時間を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ENG運転可能残時間
     */
    String getTableEngOpeEnableTm() {

        // お客様端末、かつ、端子種別に"ENG運転"および"ENG故障"が設定されていない場合は空文字列を返す
        if ((ClientCommonInfo.getInstance()).isCustomerUser()
                && !(PowerfailMonitorComAlarmKindInfo.getInstance()).isEngineOperationFlg()
                && !(PowerfailMonitorComAlarmKindInfo.getInstance()).isEngineTroubleFlg()) {
            return "";
        }
        // 警報が存在しない場合は空文字列を返す
        if (getEngOpeCnt() <= 0) {
            // ENG(運転)件数がゼロ以下の場合
            return "";
        }
        //v3_1-99 変更開始
        //return PowerfailMonitorFormatUtil.chgHhMmTime(
        //        getEngUntenImTm(),
        //        getPresentMilliSecond(),
        //        getEngAlarmGenDt(),
        //        getEngUntenKeihoDtSbt());
        return PowerfailMonitorFormatUtil.chgHhMmTime(getEngUntenImTm());
        //v3_1-99 変更終了
    }

    /**
     * <p>[概 要] 放電中蓄電池(-48V)の放電可能初期時間を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 放電中蓄電池(-48V)の放電可能初期時間(分)
     */
    int getBat48VUntenImTm() {
        return bat48VUntenImTm;
    }

    /**
     * <p>[概 要] 放電中蓄電池(-48V)の放電可能初期時間を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBat48VUntenImTm 放電中蓄電池(-48V)の放電可能初期時間(分)
     */
    void setBat48VUntenImTm(int newBat48VUntenImTm) {
        this.bat48VUntenImTm = newBat48VUntenImTm;
    }

    /**
     * <p>[概 要] テーブル表示用蓄電池放電残時間(-48V)を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した蓄電池放電残時間(-48V)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 放電残時間(-48V)
     */
    String getTableDischargeRemainderTmV48() {

        // お客様端末、かつ、端子種別に"蓄電池放電"が設定されていない場合は空文字列を返す
        if ((ClientCommonInfo.getInstance()).isCustomerUser()
                && !(CommonAlarmTermKindInfo.getInstance()).isBatteryDischargeFlg()) {
            return "";
        }
        // 警報が存在しない場合は空文字列を返す
        if (getBat48VAccumuDischgCnt() <= 0) {
            return "";
        }
        //v3_1-99 変更開始
        // 最短の蓄電池(-48V)放電残時間を返す
        //return PowerfailMonitorFormatUtil.chgHhMmTime(
        //        getBat48VUntenImTm(),
        //        getPresentMilliSecond(),
        //        getBat48VAlarmGenDt(),
        //        getBat48VUntenKeihoDtSbt());
        return PowerfailMonitorFormatUtil.chgHhMmTime(getBat48VUntenImTm());
        //v3_1-99 変更終了
    }

    /**
     * <p>[概 要] 放電中蓄電池(その他)の放電可能初期時間を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 放電中蓄電池(その他)の放電可能初期時間(分)
     */
    int getBatOtherUntenImTm() {
        return batOtherUntenImTm;
    }

    /**
     * <p>[概 要] 放電中蓄電池(その他)の放電可能初期時間を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBatOtherUntenImTm 放電中蓄電池(その他)の放電可能初期時間(分)
     */
    void setBatOtherUntenImTm(int newBatOtherUntenImTm) {
        this.batOtherUntenImTm = newBatOtherUntenImTm;
    }

    /**
     * <p>[概 要] テーブル表示用蓄電池放電残時間(その他)を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した蓄電池放電残時間(その他)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 放電残時間(その他)
     */
    String getTableDischargeRemainderTmOther() {

        // お客様端末、かつ、端子種別に"蓄電池放電"が設定されていない場合は空文字列を返す
        if ((ClientCommonInfo.getInstance()).isCustomerUser()
                && !(CommonAlarmTermKindInfo.getInstance()).isBatteryDischargeFlg()) {
            return "";
        }
        // 警報が存在しない場合は空文字列を返す
        if (getBatOtherAccumuDischgCnt() <= 0) {
            return "";
        }
        //v3_1-99 変更開始
        // 最短の蓄電池(その他)放電残時間を返す
        //return PowerfailMonitorFormatUtil.chgHhMmTime(
        //        getBatOtherUntenImTm(),
        //        getPresentMilliSecond(),
        //        getBatOtherAlarmGenDt(),
        //        getBatOtherUntenKeihoDtSbt());
        return PowerfailMonitorFormatUtil.chgHhMmTime(getBatOtherUntenImTm());
        //v3_1-99 変更終了
    }

    /**
     * <p>[概 要] ENG台数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 設備運転状態情報を集計したENG台数です。</p>
     * @return ENG台数
     */
    int getEngCnt() {
        return engCnt;
    }

    /**
     * <p>[概 要] ENG台数を1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void incEngCnt() {
        // 論理的NULL値の場合は0に初期化
        if (engCnt == NullValueConstants.INT_NULL) {
            engCnt = 0;
        }
        engCnt++;
    }

    /**
     * <p>[概 要] テーブル表示用ENG台数を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集したENG台数を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ENG台数
     */
    String getTableEngCnt() {
        // ENG台数が0件以下の場合は空文字列を返す
        if (getEngCnt() <= NUM_ZERO_ENGBAT) {
            return "";
        }
        return String.valueOf(getEngCnt());
    }

    /**
     * <p>[概 要] 帳票出力用ENG台数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ENG台数
     */
    String getCsvEngCnt() {
        // ENG台数が0件以下の場合はゼロを返す
        if (getEngCnt() <= NUM_ZERO_ENGBAT) {
            return "0";
        }
        return String.valueOf(getEngCnt());
    }

    // ------------------------------------------------------------------------
    // 警報情報
    // ------------------------------------------------------------------------
    /**
     * <p>[概 要] 運転中エンジンの警報発生日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 設備運転状態情報のエンジン・蓄電池CDが
     * 「エンジン」の場合の、警報情報の警報発生日時を取得します。</p>
     * @return 運転中エンジンの警報発生日時
     */
    Date getEngAlarmGenDt() {
        return engAlarmGenDt;
    }

    /**
     * <p>[概 要] 運転中エンジンの警報発生日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 設備運転状態情報のエンジン・蓄電池CDが
     * 「エンジン」の場合の、警報情報の警報発生日時を設定します。</p>
     * @param newEngAlarmGenDt 運転中エンジンの警報発生日時
     */
    void setEngAlarmGenDt(Date newEngAlarmGenDt) {
        engAlarmGenDt = newEngAlarmGenDt;
    }

    /**
     * <p>[概 要] 運転中エンジンの警報日時識別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転中エンジンの警報日時識別
     */
    int getEngUntenKeihoDtSbt() {
        return engUntenKeihoDtSbt;
    }

    /**
     * <p>[概 要] 運転中エンジンの警報日時識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 設備運転状態情報のエンジン・蓄電池CDが
     * 「エンジン」の場合の、警報情報の警報日時識別を設定します。</p>
     * @param newEngUntenKeihoDtSbt 運転中エンジンの警報日時識別
     */
    void setEngUntenKeihoDtSbt(int newEngUntenKeihoDtSbt) {
        engUntenKeihoDtSbt = newEngUntenKeihoDtSbt;
    }

    /**
     * <p>[概 要] 放電中蓄電池(-48V)の警報発生日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 放電中蓄電池(-48V)の警報発生日時
     */
    Date getBat48VAlarmGenDt() {
        return bat48VAlarmGenDt;
    }

    /**
     * <p>[概 要] 放電中蓄電池(-48V)の警報発生日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 設備運転状態情報のエンジン・蓄電池CDが
     * 「蓄電池(-48V)」の場合の、警報情報の警報発生日時を設定します。</p>
     * @param newBat48VAlarmGenDt 放電中蓄電池(-48V)の警報発生日時
     */
    void setBat48VAlarmGenDt(Date newBat48VAlarmGenDt) {
        bat48VAlarmGenDt = newBat48VAlarmGenDt;
    }

    /**
     * <p>[概 要] 放電中蓄電池(-48V)の警報日時識別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 放電中蓄電池(-48V)の警報日時識別
     */
    int getBat48VUntenKeihoDtSbt() {
        return bat48VUntenKeihoDtSbt;
    }

    /**
     * <p>[概 要] 放電中蓄電池(-48V)の警報日時識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 設備運転状態情報のエンジン・蓄電池CDが
     * 「蓄電池(-48V)」の場合の、警報情報の警報日時識別を設定します。</p>
     * @param newBat48VUntenKeihoDtSbt 放電中蓄電池(-48V)の警報日時識別
     */
    void setBat48VUntenKeihoDtSbt(int newBat48VUntenKeihoDtSbt) {
        bat48VUntenKeihoDtSbt = newBat48VUntenKeihoDtSbt;
    }

    /**
     * <p>[概 要] 蓄電池(-48V)の放電中台数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 蓄電池(-48V)の放電中台数
     */
    int getBat48VAccumuDischgCnt() {
        return bat48VAccumuDischgCnt;
    }

    /**
     * <p>[概 要] 蓄電池(-48V)の放電中台数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void incBat48VAccumuDischgCnt() {
        // 論理的NULL値の場合は0に初期化
        if (bat48VAccumuDischgCnt == NullValueConstants.INT_NULL) {
            bat48VAccumuDischgCnt = 0;
        }
        bat48VAccumuDischgCnt++;
    }

    /**
     * <p>[概 要] 放電中蓄電池(その他)の警報発生日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 放電中蓄電池(その他)の警報発生日時
     */
    Date getBatOtherAlarmGenDt() {
        return batOtherAlarmGenDt;
    }

    /**
     * <p>[概 要] 放電中蓄電池(その他)の警報発生日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 設備運転状態情報のエンジン・蓄電池CDが
     * 「蓄電池(その他)」の場合の、警報情報の警報発生日時を設定します。</p>
     * @param newBatOtherAlarmGenDt 放電中蓄電池(その他)の警報発生日時
     */
    void setBatOtherAlarmGenDt(Date newBatOtherAlarmGenDt) {
        batOtherAlarmGenDt = newBatOtherAlarmGenDt;
    }

    /**
     * <p>[概 要] 放電中蓄電池(その他)の警報日時識別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 放電中蓄電池(その他)の警報日時識別
     */
    int getBatOtherUntenKeihoDtSbt() {
        return batOtherUntenKeihoDtSbt;
    }

    /**
     * <p>[概 要] 放電中蓄電池(その他)の警報日時識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 設備運転状態情報のエンジン・蓄電池CDが
     * 「蓄電池(その他)」の場合の、警報情報の警報日時識別を設定します。</p>
     * @param newBatOtherUntenKeihoDtSbt 放電中蓄電池(その他)の警報日時識別
     */
    void setBatOtherUntenKeihoDtSbt(int newBatOtherUntenKeihoDtSbt) {
        batOtherUntenKeihoDtSbt = newBatOtherUntenKeihoDtSbt;
    }

    /**
     * <p>[概 要] 蓄電池(その他)の放電中台数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 蓄電池(その他)の放電中台数
     */
    int getBatOtherAccumuDischgCnt() {
        return batOtherAccumuDischgCnt;
    }

    /**
     * <p>[概 要] 蓄電池(その他)の放電中台数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void incBatOtherAccumuDischgCnt() {
        // 論理的NULL値の場合は0に初期化
        if (batOtherAccumuDischgCnt == NullValueConstants.INT_NULL) {
            batOtherAccumuDischgCnt = 0;
        }
        batOtherAccumuDischgCnt++;
    }

    // ------------------------------------------------------------------------
    // ビル停電管理情報
    // ------------------------------------------------------------------------
    /**
     * <p>[概 要] 監視装置IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID
     */
    void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 設置フロアCDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロアCD
     */
    int getFloorCd() {
        return floorCd;
    }

    /**
     * <p>[概 要] 設置フロアCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorCd 設置フロアCD
     */
    void setFloorCd(int newFloorCd) {
        floorCd = newFloorCd;
    }

    /**
     * <p>[概 要] 設備資産管理会社CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備資産管理会社CD
     */
    int getSSisnkaiCd() {
        return sSisnkaiCd;
    }

    /**
     * <p>[概 要] 設備資産管理会社CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSsisnkaiCd 設備資産管理会社CD
     */
    void setSSisnkaiCd(int newSsisnkaiCd) {
        sSisnkaiCd = newSsisnkaiCd;
    }

    /**
     * <p>[概 要] 資産管理事業所CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所CD
     */
    int getSisnjgshCd() {
        return sisnjgshCd;
    }

    /**
     * <p>[概 要] 資産管理事業所CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshCd 資産管理事業所CD
     */
    void setSisnjgshCd(int newSisnjgshCd) {
        sisnjgshCd = newSisnjgshCd;
    }

    /**
     * <p>[概 要] 設備I/F種別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備I/F種別CD
     */
    int getSotiIfCd() {
        return sotiIfCd;
    }

    /**
     * <p>[概 要] 設備I/F種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiIfCd 設備I/F種別CD
     */
    void setSotiIfCd(int newSotiIfCd) {
        sotiIfCd = newSotiIfCd;
    }

    /**
     * <p>[概 要] 警報識別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別CD
     */
    int getKeihoSibtCd() {
        return keihoSibtCd;
    }

    /**
     * <p>[概 要] 警報識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSibtCd 警報識別CD
     */
    void setKeihoSibtCd(int newKeihoSibtCd) {
        keihoSibtCd = newKeihoSibtCd;
    }

    /**
     * <p>[概 要] 対応分類CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類CD
     */
    int getTaioubunruiCd() {
        return taioubunruiCd;
    }

    /**
     * <p>[概 要] 対応分類CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiCd 対応分類CD
     */
    void setTaioubunruiCd(int newTaioubunruiCd) {
        taioubunruiCd = newTaioubunruiCd;
    }

    /**
     * <p>[概 要] 対応分類名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類名称
     */
    String getTaioubunruiNm() {
        return taioubunruiNm;
    }

    /**
     * <p>[概 要] 対応分類名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiNm 対応分類名称
     */
    void setTaioubunruiNm(String newTaioubunruiNm) {
        taioubunruiNm = newTaioubunruiNm;
    }

    /**
     * <p>[概 要] テーブル表示用対応分類名称を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した対応分類名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類名称
     */
    String getTableTaioubunruiNm() {

        if ((ClientCommonInfo.getInstance()).isCustomerUser()
                || (taioubunruiCd == NullValueConstants.INT_NULL)) {
            // お客様端末の場合、 または対応分類CDが論理的NULL値の場合はnullを返す
            return null;
        }

        if (taioubunruiNm == null) {
            // 対応分類名称がnullの場合は"？"でパディングして返す
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_TAIOUBUNRUI_NM);
        }
        return getTaioubunruiNm();
    }

    /**
     * <p>[概 要] 帳票出力用対応分類名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類名称
     */
    String getCsvTaioubunruiNm() {
        if (getTaioubunruiCd() == NullValueConstants.INT_NULL) {
            // 対応分類CDが論理的NULL値の場合は空文字列を返す
            return "";
        }
        if (getTaioubunruiNm() == null) {
            // 対応分類名称がnullの場合は"？"でパディングして返す
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_TAIOUBUNRUI_NM);
        }
        // 対応分類名称がnullでない場合は帳票出力用対応分類名称を返す
        return getTaioubunruiNm();
    }

    /**
     * <p>[概 要] Ｍ系異常フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｍ系異常フラグ
     */
    int getMTroublecFlg() {
        return mTroublecFlg;
    }

    /**
     * <p>[概 要] Ｍ系異常フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTroublecFlg Ｍ系異常フラグ
     */
    void setMTroublecFlg(int newTroublecFlg) {
        mTroublecFlg = newTroublecFlg;
    }

    /**
     * <p>[概 要] 初回発生警報IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初回発生警報ID
     */
    long getFirstGenId() {
        return firstGenId;
    }

    /**
     * <p>[概 要] 初回発生警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFirstGenId 初回発生警報ID
     */
    void setFirstGenId(long newFirstGenId) {
        firstGenId = newFirstGenId;
    }

    /**
     * <p>[概 要] 初回発生日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初回発生日時
     */
    Date getFirstGenDate() {
        return firstGenDate;
    }

    /**
     * <p>[概 要] 初回発生日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFirstGenDate 初回発生日時
     */
    void setFirstGenDate(Date newFirstGenDate) {
        firstGenDate = newFirstGenDate;
    }

    /**
     * <p>[概 要] テーブル表示用初回発生日時(日付)を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した初回発生日時(日付)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初回発生日時
     */
    String getTableFirstGenDays() {
        return PowerfailMonitorFormatUtil.modifyDaytime(
                    PowerfailMonitorFormatUtil.formatDate(getFirstGenDate()),
                    getFirstGenDateSbt(),
                    LEN_GEN_OR_REST_DAYS_NM);
    }

    /**
     * <p>[概 要] テーブル表示用初回発生日時(時刻)を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した初回発生日時(時刻)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初回発生日時
     */
    String getTableFirstGenHours() {
        return PowerfailMonitorFormatUtil.modifyDaytime(
                    PowerfailMonitorFormatUtil.formatTime(getFirstGenDate()),
                    getFirstGenDateSbt(),
                    LEN_GEN_OR_REST_HOURS_NM);
    }

    /**
     * <p>[概 要] 帳票出力用初回発生日時(日付)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初回発生日時
     */
    String getCsvFirstGenDays() {
        return PowerfailMonitorFormatUtil.formatDate(getFirstGenDate());
    }

    /**
     * <p>[概 要] 帳票出力用初回発生日時(時刻)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初回発生日時
     */
    String getCsvFirstGenHours() {
        return PowerfailMonitorFormatUtil.formatTime(getFirstGenDate());
    }

    /**
     * <p>[概 要] 初回発生日時識別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初回発生日時識別
     */
    int getFirstGenDateSbt() {
        return firstGenDateSbt;
    }

    /**
     * <p>[概 要] 初回発生日時識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFirstGenDateSbt 初回発生日時識別
     */
    void setFirstGenDateSbt(int newFirstGenDateSbt) {
        firstGenDateSbt = newFirstGenDateSbt;
    }

    /**
     * <p>[概 要] 帳票出力用初回発生日時識別を取得します。</p>
     * <p>[詳 細] 初回発生日時識別が初期情報の場合に無効の文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初回発生日時識別
     */
    String getCsvFirstGenDateSbt() {
        if (getFirstGenDateSbt() == KeihoDtSbtFlgConstants.CHG_INFO) {
            // 初回発生日時識別が変化情報の場合は空文字列を返す
            return "";
        }
        // 初回発生日時識別が変化情報でない場合は帳票出力用無効テキストを返す
        return CSV_SIKIBETSU_MUKO;
    }

    /**
     * <p>[概 要] 初回発生確認フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初回発生確認フラグ
     */
    int getFirstGenKakuninFlg() {
        return firstGenKakuninFlg;
    }

    /**
     * <p>[概 要] 初回発生確認フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFirstGenKakuninFlg 初回発生確認フラグ
     */
    void setFirstGenKakuninFlg(int newFirstGenKakuninFlg) {
        firstGenKakuninFlg = newFirstGenKakuninFlg;
    }

    /**
     * <p>[概 要] 初回復旧警報IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初回復旧警報ID
     */
    long getFirstRestId() {
        return firstRestId;
    }

    /**
     * <p>[概 要] 初回復旧警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFirstRestId 初回復旧警報ID
     */
    void setFirstRestId(long newFirstRestId) {
        firstRestId = newFirstRestId;
    }

    /**
     * <p>[概 要] 初回復旧確認フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初回復旧確認フラグ
     */
    int getFirstRestKakuninFlg() {
        return firstRestKakuninFlg;
    }

    /**
     * <p>[概 要] 初回復旧確認フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFirstRestKakuninFlg 初回復旧確認フラグ
     */
    void setFirstRestKakuninFlg(int newFirstRestKakuninFlg) {
        firstRestKakuninFlg = newFirstRestKakuninFlg;
    }

    /**
     * <p>[概 要] 停電回数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電回数
     */
    int getTeidenNum() {
        return teidenNum;
    }

    /**
     * <p>[概 要] 停電回数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTeidenNum 停電回数
     */
    void setTeidenNum(int newTeidenNum) {
        teidenNum = newTeidenNum;
    }

    /**
     * <p>[概 要] テーブル表示用停電回数を取得します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した停電回数を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示用の停電回数
     */
    String getTableTeidenNum() {
        if (getTeidenNum() < 0) {
            // 停電回数がゼロ未満の場合はゼロを返す
            return Formatter.formatNumber("0", LEN_KAISU, NUM_BELOW_DECIMAL);

        } else if (getTeidenNum() > KAISU_UPPER_LIMIT) {
            // 停電回数が上限桁数をオーバーしている場合は最大値(固定値)を返す
            return TEXT_KAISU_OVER;
        }
        // 範囲内の場合はカンマ編集して返す
        return Formatter.formatNumber(String.valueOf(getTeidenNum()), LEN_KAISU, NUM_BELOW_DECIMAL);
    }

    /**
     * <p>[概 要] 帳票用の停電回数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電回数
     */
    String getCsvTeidenNum() {

        if (teidenNum < 0) {
            // 停電回数がゼロ未満の場合はゼロを返す
            return "0";

        } else if (teidenNum > KAISU_UPPER_LIMIT) {
            // 停電回数が上限桁数をオーバーしている場合は最大値(固定値)を返す
            return String.valueOf(KAISU_UPPER_LIMIT).trim();
        }

        return String.valueOf(teidenNum).trim();

    }

    /**
     * <p>[概 要] 発生・復旧識別フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生・復旧識別フラグ
     */
    int getHeHuFlg() {
        return heHuFlg;
    }

    /**
     * <p>[概 要] 発生・復旧識別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHeHuFlg 発生・復旧識別フラグ
     */
    void setHeHuFlg(int newHeHuFlg) {
        heHuFlg = newHeHuFlg;
    }

    /**
     * <p>[概 要] 最新発生警報IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新発生警報ID
     */
    long getLatestGenId() {
        return latestGenId;
    }

    /**
     * <p>[概 要] 最新発生警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newLatestGenId 最新発生警報ID
     */
    void setLatestGenId(long newLatestGenId) {
        latestGenId = newLatestGenId;
    }

    /**
     * <p>[概 要] 最新発生日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新発生日時
     */
    Date getLatestGenDate() {
        return latestGenDate;
    }

    /**
     * <p>[概 要] 最新発生日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newlatestGenDate 最新発生日時
     */
    void setLatestGenDate(Date newlatestGenDate) {
        latestGenDate = newlatestGenDate;
    }

    /**
     * <p>[概 要] テーブル表示用最新発生日時(日付)を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した最新発生日時を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生日時
     */
    String getTableLatestGenDateDays() {
        return PowerfailMonitorFormatUtil.modifyDaytime(
                    PowerfailMonitorFormatUtil.formatDate(getLatestGenDate()),
                    getLatestGenDateSbt(),
                    LEN_GEN_OR_REST_DAYS_NM);
    }

    /**
     * <p>[概 要] テーブル表示用最新発生日時(時刻)を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した最新発生日時を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生日時
     */
    String getTableLatestGenDateHours() {
        return PowerfailMonitorFormatUtil.modifyDaytime(
                    PowerfailMonitorFormatUtil.formatTime(getLatestGenDate()),
                    getLatestGenDateSbt(),
                    LEN_GEN_OR_REST_HOURS_NM);
    }

    /**
     * <p>[概 要] 帳票出力用最新発生日時(日付)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新発生日時(日付)
     */
    String getCsvLatestGenDateDays() {
        return PowerfailMonitorFormatUtil.formatDate(getLatestGenDate());
    }

    /**
     * <p>[概 要] 帳票出力用最新発生日時(時刻)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新発生日時(時刻)
     */
    String getCsvLatestGenDateHours() {
        return PowerfailMonitorFormatUtil.formatTime(getLatestGenDate());
    }

    /**
     * <p>[概 要] 最新発生日時識別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新発生日時識別
     */
    int getLatestGenDateSbt() {
        return latestGenDateSbt;
    }

    /**
     * <p>[概 要] 最新発生日時識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newLatestGenDateSbt 最新発生日時識別
     */
    void setLatestGenDateSbt(int newLatestGenDateSbt) {
        latestGenDateSbt = newLatestGenDateSbt;
    }

    /**
     * <p>[概 要] 帳票出力用最新発生日時識別を取得します。</p>
     * <p>[詳 細] 最新警報発生日時識別が初期情報の場合に無効の文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新警報発生日時識別
     */
    String getCsvLatestGenDateSbt() {
        if (getLatestGenDateSbt() == KeihoDtSbtFlgConstants.CHG_INFO) {
            // 最新警報発生日時識別が変化情報の場合は空文字列を返す
            return "";
        }
        // 最新警報発生日時識別が変化情報でない場合は帳票出力用無効テキストを返す
        return CSV_SIKIBETSU_MUKO;
    }

    /**
     * <p>[概 要] 最新発生確認フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新発生確認フラグ
     */
    int getLatestGenKakuninFlg() {
        return latestGenKakuninFlg;
    }

    /**
     * <p>[概 要] 最新発生確認フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newLatestGenKakuninFlg 最新発生確認フラグ
     */
    void setLatestGenKakuninFlg(int newLatestGenKakuninFlg) {
        latestGenKakuninFlg = newLatestGenKakuninFlg;
    }

    /**
     * <p>[概 要] 最新復旧警報IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新復旧警報ID
     */
    long getLatestRestId() {
        return latestRestId;
    }

    /**
     * <p>[概 要] 最新復旧警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newLatestRestId 最新復旧警報ID
     */
    void setLatestRestId(long newLatestRestId) {
        latestRestId = newLatestRestId;
    }

    /**
     * <p>[概 要] 最新復旧日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新復旧日時
     */
    Date getLatestRestDate() {
        return latestRestDate;
    }

    /**
     * <p>[概 要] 最新復旧日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newLatestRestDate 最新復旧日時
     */
    void setLatestRestDate(Date newLatestRestDate) {
        latestRestDate = newLatestRestDate;
    }

    /**
     * <p>[概 要] テーブル表示用最新復旧日時を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した最新復旧日時を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新復旧日時
     */
    String getTableLatestRestDateDays() {
        return PowerfailMonitorFormatUtil.modifyDaytime(
                    PowerfailMonitorFormatUtil.formatDate(getLatestRestDate()),
                    getLatestRestDateSbt(),
                    LEN_GEN_OR_REST_DAYS_NM);
    }

    /**
     * <p>[概 要] テーブル表示用最新復旧日時を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した最新復旧日時を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新復旧日時
     */
    String getTableLatestRestDateHours() {
        return PowerfailMonitorFormatUtil.modifyDaytime(
                    PowerfailMonitorFormatUtil.formatTime(getLatestRestDate()),
                    getLatestRestDateSbt(),
                    LEN_GEN_OR_REST_HOURS_NM);
    }

    /**
     * <p>[概 要] 帳票出力用最新復旧日時(日付)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新復旧日時(日付)
     */
    String getCsvLatestRestDateDays() {
        return PowerfailMonitorFormatUtil.formatDate(getLatestRestDate());
    }

    /**
     * <p>[概 要] 帳票出力用最新復旧日時(時刻)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新復旧日時(時刻)
     */
    String getCsvLatestRestDateHours() {
        return PowerfailMonitorFormatUtil.formatTime(getLatestRestDate());
    }

    /**
     * <p>[概 要] 最新復旧日時識別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新復旧日時識別
     */
    int getLatestRestDateSbt() {
        return latestRestDateSbt;
    }

    /**
     * <p>[概 要] 最新復旧日時識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newLatestRestDateSbt 最新復旧日時識別
     */
    void setLatestRestDateSbt(int newLatestRestDateSbt) {
        latestRestDateSbt = newLatestRestDateSbt;
    }

    /**
     * <p>[概 要] 帳票出力用最新復旧日時識別を取得します。</p>
     * <p>[詳 細] 最新復旧日時識別が初期情報の場合に無効の文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新復旧日時識別
     */
    String getCsvLatestRestDateSbt() {
        if (getLatestRestDateSbt() == KeihoDtSbtFlgConstants.CHG_INFO) {
            // 警報日時識別（復旧）が変化情報の場合は空文字列を返す
            return "";
        }
        // 警報日時識別（復旧）が変化情報でない場合は帳票出力用無効テキストを返す
        return CSV_SIKIBETSU_MUKO;
    }

    /**
     * <p>[概 要] 最新復旧確認フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新復旧確認フラグ
     */
    int getLatestRestKakuninFlg() {
        return latestRestKakuninFlg;
    }

    /**
     * <p>[概 要] 最新復旧確認フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newLatesrRestKakuninFlg 最新復旧確認フラグ
     */
    void setLatestRestKakuninFlg(int newLatesrRestKakuninFlg) {
        latestRestKakuninFlg = newLatesrRestKakuninFlg;
    }

    /**
     * <p>[概 要] 累積経過時間(秒)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 累積経過時間
     */
    int getTotalSec() {
        return totalSec;
    }

    /**
     * <p>[概 要] 累積経過時間(秒)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTotalSec 累積経過時間
     */
    void setTotalSec(int newTotalSec) {
        totalSec = newTotalSec;
    }

    /**
     * <p>[概 要] テーブル表示用累積経過時間(秒)を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した累積経過時間を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 累積経過時間
     */
    String getTableTotalSec() {

        // 前回までの累積経過秒、最新発生日時、累積日時識別、最新復旧日時、および現在日時から算出
        return PowerfailMonitorFormatUtil.modifyDaytime(
                    PowerfailMonitorFormatUtil.getTotalSec(
                        this.getTotalSec(),
                        getLatestGenDate(),
                        getLatestRestDate(),
                        getPresentMilliSecond()),
                    getTotalDtSbt(),
                    LEN_KEIKA_TIME);
    }

    /**
     * <p>[概 要] 帳票出力用累積経過時間(秒)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 累積経過時間
     */
    String getCsvTotalSec() {

        // 前回までの累積経過秒、最新発生日時、最新発生日時識別、最新復旧日時、および現在日時から算出
        return PowerfailMonitorFormatUtil.getTotalSec(
                this.getTotalSec(),
                getLatestGenDate(),
                getLatestRestDate(),
                getPresentMilliSecond());
    }

    /**
     * <p>[概 要] 累積日時識別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 累積日時識別
     */
    int getTotalDtSbt() {
        return totalDtSbt;
    }

    /**
     * <p>[概 要] 累積日時識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTotalDtSbt 累積日時識別
     */
    void setTotalDtSbt(int newTotalDtSbt) {
        totalDtSbt = newTotalDtSbt;
    }

    /**
     * <p>[概 要] 帳票出力用累積日時識別を取得します。</p>
     * <p>[詳 細] 累積日時識別が初期情報の場合に無効の文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 累積日時識別
     */
    String getCsvTotalDtSbt() {
        if (getTotalDtSbt() == KeihoDtSbtFlgConstants.CHG_INFO) {
            // 累積日時識別が変化情報の場合は空文字列を返す
            return "";
        }
        // 累積日時識別が変化情報でない場合は帳票出力用無効テキストを返す
        return CSV_SIKIBETSU_MUKO;
    }

    /**
     * <p>[概 要] 停電管理情報の業拡装置フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電管理情報の業拡装置フラグ
     */
    int getGyksotiFlg() {
        return gyksotiFlg;
    }

    /**
     * <p>[概 要] 停電管理情報の業拡装置フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGyksotiFlg 停電管理情報の業拡装置フラグ
     */
    void setGyksotiFlg(int newGyksotiFlg) {
        gyksotiFlg = newGyksotiFlg;
    }

    /**
     * <p>[概 要] 停電管理情報の特異情報有無フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v3_2-365 新規。</p>
     * @return 停電管理情報の特異情報有無フラグ
     */
    int getTokuInfoFlg() {
        return tokuinfoFlg;
    }

    /**
     * <p>[概 要] 停電管理情報の特異情報有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v3_2-365 新規。</p>
     * @param newTokuinfoFlg 停電管理情報の特異情報有無フラグ
     */
    void setTokuInfoFlg(int newTokuinfoFlg) {
        tokuinfoFlg = newTokuinfoFlg;
    }

    // ------------------------------------------------------------------------
    // その他
    // ------------------------------------------------------------------------
    /**
     * <p>[概 要] 更新フラグを取得します。</p>
     * <p>[詳 細] 初回発生確認フラグ、初回復旧確認フラグ、最新発生確認フラグ、最新復旧確認フラグの
     * いずれかが「未確認」の場合にtrueを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 更新フラグ
     */
    boolean getUpdateFlg() {

        // --------------------------------------------------------------------
        // 以下のフラグを確認し、１つでも「未確認」のものがあればtrueを返す
        // 未確認の可能性の高いものから調べます
        // --------------------------------------------------------------------
        // 最新復旧確認フラグが未確認の場合
        if (this.getLatestRestKakuninFlg() == MikakuFlgConstants.NOT_CONFIRMED) {
            return true;
        }
        // 最新発生確認フラグが未確認の場合
        if (this.getLatestGenKakuninFlg() == MikakuFlgConstants.NOT_CONFIRMED) {
            return true;
        }
        // 初回復旧確認フラグが未確認の場合
        if (this.getFirstRestKakuninFlg() == MikakuFlgConstants.NOT_CONFIRMED) {
            return true;
        }
        // 初回発生確認フラグが未確認の場合
        if (this.getFirstGenKakuninFlg() == MikakuFlgConstants.NOT_CONFIRMED) {
            return true;
        }

        // 全てのフラグが(初期値 または 確認済み)の場合は false を返す
        return false;
    }

    /**
     * <p>[概 要] 現在時間のミリ秒を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 現在時間のミリ秒
     */
    long getPresentMilliSecond() {
        return presentMilliSecond;
    }

    /**
     * <p>[概 要] 現在時間のミリ秒を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPresentMilliSecond 現在時間のミリ秒
     */
    void setPresentMilliSecond(long newPresentMilliSecond) {
        presentMilliSecond = newPresentMilliSecond;
    }

    /**
     * <p>[概 要] 帳票出力用の記事を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 記事
     */
    String getCsvKiji() {
        // 記事の初期値をセット
        StringBuffer kiji = new StringBuffer();

        // 他ビルからエンジン供給されている場合
        if (getEngFlag() == EngineFlgConstants.NONE_COMMON) {

            // 各ケースに共通の文言をセットしておく
            kiji.append(MESSAGE_CSV_KIJI);

            // エンジン運転中、および故障中の場合
            if (((NUM_ZERO_ENGBAT < getEngOpeCnt()) || (NUM_ZERO_ENGBAT < getEngOpeComCnt()))
                    && ((NUM_ZERO_ENGBAT < getEngTrblCnt()) || (NUM_ZERO_ENGBAT < getEngTrblComCnt()))) {
                kiji.append("：運転中、故障中");

            // エンジン運転中の場合
            } else if ((NUM_ZERO_ENGBAT < getEngOpeCnt()) || (NUM_ZERO_ENGBAT < getEngOpeComCnt())) {
                kiji.append("：運転中");

            // エンジン故障中の場合
            } else if ((NUM_ZERO_ENGBAT < getEngTrblCnt()) || (NUM_ZERO_ENGBAT < getEngTrblComCnt())) {
                kiji.append("：故障中");
            }
        }

        return kiji.toString();
    }

    /**
     * <p>[概 要] テーブル表示用経過時間を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した経過時間("ZZZ9:99")を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 経過時間
     */
    String getTableKeikaTime() {

        // 経過日時識別を判定する
        int keikaDateSbt = KeihoDtSbtFlgConstants.CHG_INFO;
        if ((getLatestGenDateSbt() == KeihoDtSbtFlgConstants.INIT_INFO)
                || (getLatestRestDateSbt() == KeihoDtSbtFlgConstants.INIT_INFO)) {
            keikaDateSbt = KeihoDtSbtFlgConstants.INIT_INFO;
        }

        // 最新発生日時、最新発生日時識別、最新復旧日時、および現在日時から算出
        // 初回発生日時識別が「初期情報」の場合は中括弧を両端に付加
        // 初回発生日時識別が「変化情報」の場合は半角スペースを両端に付加
        return PowerfailMonitorFormatUtil.modifyDaytime(
                    PowerfailMonitorFormatUtil.getKeitaTime(
                            getLatestGenDate(),
                            getLatestRestDate(),
                            getPresentMilliSecond()),
                    keikaDateSbt,
                    LEN_KEIKA_TIME);
    }

    /**
     * <p>[概 要] 帳票出力用経過時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 経過時間
     */
    String getCsvKeikaTime() {

        // 最新発生日時、最新発生日時識別、最新復旧日時、および現在日時から算出
        return PowerfailMonitorFormatUtil.getKeitaTime(
                getLatestGenDate(),
                getLatestRestDate(),
                getPresentMilliSecond());
    }

    /**
     * <p>[概 要] 帳票出力用経過時間日時識別を返します。</p>
     * <p>[詳 細] 最新発生日時識別、または、最新復旧日時識別が初期情報の場合に無効を表す文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 経過時間日時識別
     */
    String getCsvKeikaTimeSbt() {

        if ((getLatestGenDateSbt() == KeihoDtSbtFlgConstants.INIT_INFO)
                || (getLatestRestDateSbt() == KeihoDtSbtFlgConstants.INIT_INFO)) {
            return CSV_SIKIBETSU_MUKO;
        }
        return "";
    }

    /**
     * <p>[概 要] 未確認停電警報情報のリストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/03/07 CW22-0126 SI 対応により追加。</p>
     * @return 未確認停電警報情報のリスト
     */
    public List getUnconfirmAlarmInfoList() {
        return unconfirmAlarmInfoList;
    }

    /**
     * <p>[概 要] 未確認停電警報情報のリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/03/07 CW22-0126 SI 対応により追加。</p>
     * @param newUnconfirmAlarmInfoList 未確認停電警報情報のリスト
     */
    public void setUnconfirmAlarmInfoList(List newUnconfirmAlarmInfoList) {
        unconfirmAlarmInfoList = newUnconfirmAlarmInfoList;
    }

    // IV-V1-2-3 追加開始
    /**
     * <p>[概 要]「運転可能残時間（分）」を画面と同じ形式（hh:mm または仕様に合わせた形式）へ変換します。</p>
     * <p>[備 考] 列表示（getTableDischargeRemainderTmXxx）とツールチップ表の表示を統一するために使用します。</p>
     * @param untenImTm 運転可能残時間（分）
     * @return hh:mm H 形式
     */
    String formatHhMmH(int untenImTm) {
        return PowerfailMonitorFormatUtil.chgHhMmTime(untenImTm);
    }

    /**
     * 「最短保持時間」ツールチップ表示用の明細（資産管理会社単位）です。
     * Key：資産管理会社CD（昇順ソート）
     */
    private final Map<Integer, BatteryMinHoldTimeDetail> batMinHoldTimeDetailBySisnkaiCd = new TreeMap<>();

    /**
     * 「最短保持時間」ツールチップ表示用の明細（資産管理会社単位）です。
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
     * 「最短保持時間」ツールチップ表示用明細を追加します。
     * 資産管理会社CDの昇順で保持されます。
     */
    void putBatMinHoldTimeDetail(int sisnkaiCd, String sisnkaiNm, int minHoldTime48VMin, int minHoldTimeOtherMin) {
        batMinHoldTimeDetailBySisnkaiCd.put(
                Integer.valueOf(sisnkaiCd),
                new BatteryMinHoldTimeDetail(sisnkaiCd, sisnkaiNm, minHoldTime48VMin, minHoldTimeOtherMin));
    }

    /**
     * 「最短保持時間」ツールチップ表示用明細を返します（資産管理会社CD昇順）。
     */
    Map<Integer, BatteryMinHoldTimeDetail> getBatMinHoldTimeDetailBySisnkaiCd() {
        return Collections.unmodifiableMap(batMinHoldTimeDetailBySisnkaiCd);
    }
    // IV-V1-2-3 追加終了

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        // ------------------------------------------------
        // ビル情報
        // ------------------------------------------------
        // ビルID
        sb.append("billId = ");
        sb.append(billId);
        // ビル名称
        sb.append(", billNm = ");
        sb.append(billNm);
        // ビル読み仮名
        sb.append(", billKnm = ");
        sb.append(billKnm);
        // ビルランクCD
        sb.append(", blrankCd = ");
        sb.append(blrankCd);
        // ビルランク記号
        sb.append(", billRk = ");
        sb.append(billRk);
        // ブロック支店CD
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        // 県域支店CD
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        // 県域支店名称
        sb.append(", eigyoNm = ");
        sb.append(eigyoNm);
        // サービスセンタCD
        sb.append(", scCd = ");
        sb.append(scCd);
        // サービスセンタ名称
        sb.append(", scNm = ");
        sb.append(scNm);
        // 監視資産管理会社CD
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
        // 受電形態名称
        sb.append(", receivedTypeNm = ");
        sb.append(receivedTypeNm);
        // 業拡
        sb.append(", gyokakuFlg = ");
        sb.append(gyokakuFlg);

        // ------------------------------------------------
        // 発生中警報情報
        // ------------------------------------------------
        // ENG(運転)台数
        sb.append(", engOpeCnt = ");
        sb.append(engOpeCnt);
        // ENG(故障)台数
        sb.append(", engTrblCnt = ");
        sb.append(engTrblCnt);
        // ENG(運転)(共有)件数
        sb.append(", engOpeComCnt = ");
        sb.append(engOpeComCnt);
        // ENG(故障)(共有)件数
        sb.append(", engTrblComCnt = ");
        sb.append(engTrblComCnt);

        // ------------------------------------------------
        // 設備運転状態情報
        // ------------------------------------------------
        // 運転中エンジンの最短の運転可能初期時間
        sb.append(", engUntenImTm = ");
        sb.append(engUntenImTm);
        // 放電中蓄電池(-48V)の最短の放電可能初期時間
        sb.append(", bat48VUntenImTm = ");
        sb.append(bat48VUntenImTm);
        // 放電中蓄電池(その他)の最短の放電可能初期時間
        sb.append(", batOtherUntenImTm = ");
        sb.append(batOtherUntenImTm);
        // ENG台数
        sb.append(", engCnt = ");
        sb.append(engCnt);

        // ------------------------------------------------
        // 警報情報
        // ------------------------------------------------
        // 運転中エンジンの警報発生日時
        sb.append(", engAlarmGenDt = ");
        sb.append(engAlarmGenDt);
        // 運転中エンジンの警報日時識別
        sb.append(", engUntenKeihoDtSbt = ");
        sb.append(engUntenKeihoDtSbt);
        // 放電中蓄電池(-48V)の警報発生日時
        sb.append(", bat48VAlarmGenDt = ");
        sb.append(bat48VAlarmGenDt);
        // 放電中蓄電池(-48V)の警報日時識別
        sb.append(", bat48VUntenKeihoDtSbt = ");
        sb.append(bat48VUntenKeihoDtSbt);
        // 蓄電池(-48V)の放電中台数
        sb.append(", bat48VAccumuDischgCnt = ");
        sb.append(bat48VAccumuDischgCnt);
        // 放電中蓄電池(その他)の警報発生日時
        sb.append(", batOtherAlarmGenDt = ");
        sb.append(batOtherAlarmGenDt);
        // 放電中蓄電池(その他)の警報日時識別
        sb.append(", batOtherUntenKeihoDtSbt = ");
        sb.append(batOtherUntenKeihoDtSbt);
        // 蓄電池(その他)の放電中台数
        sb.append(", batOtherAccumuDischgCnt = ");
        sb.append(batOtherAccumuDischgCnt);

        // ------------------------------------------------
        // ビル停電管理情報
        // ------------------------------------------------
        // 監視装置ID
        sb.append(", sotiId = ");
        sb.append(sotiId);
        // 設置フロアCD
        sb.append(", floorCd = ");
        sb.append(floorCd);
        // 監視設備資産管理会社CD
        sb.append(", sSisnkaiCd = ");
        sb.append(sSisnkaiCd);
        // 監視資産管理事業所CD
        sb.append(", sisnjgshCd = ");
        sb.append(sisnjgshCd);
        // 設備I/F種別CD
        sb.append(", sotiIfCd = ");
        sb.append(sotiIfCd);
        // 警報識別CD
        sb.append(", keihoSibtCd = ");
        sb.append(keihoSibtCd);
        // 対応分類CD
        sb.append(", taioubunruiCd = ");
        sb.append(taioubunruiCd);
        // 対応分類名称
        sb.append(", taioubunruiNm = ");
        sb.append(taioubunruiNm);
        // Ｍ系異常フラグ
        sb.append(", mTroublecFlg = ");
        sb.append(mTroublecFlg);
        // 初回発生警報ID
        sb.append(", firstGenId = ");
        sb.append(firstGenId);
        // 初回発生日時
        sb.append(", firstGenDate = ");
        sb.append(firstGenDate);
        // 初回発生日時識別
        sb.append(", firstGenDateSbt = ");
        sb.append(firstGenDateSbt);
        // 初回発生確認フラグ
        sb.append(", firstGenKakuninFlg = ");
        sb.append(firstGenKakuninFlg);
        // 初回復旧警報ID
        sb.append(", firstRestId = ");
        sb.append(firstRestId);
        // 初回復旧確認フラグ
        sb.append(", firstRestKakuninFlg = ");
        sb.append(firstRestKakuninFlg);
        // 停電回数
        sb.append(", teidenNum = ");
        sb.append(teidenNum);
        // 発生・復旧識別フラグ
        sb.append(", heHuFlg = ");
        sb.append(heHuFlg);
        // 最新発生警報ID
        sb.append(", latestGenId = ");
        sb.append(latestGenId);
        // 最新発生日時
        sb.append(", latestGenDate = ");
        sb.append(latestGenDate);
        // 最新発生日時識別
        sb.append(", latestGenDateSbt = ");
        sb.append(latestGenDateSbt);
        // 最新発生確認フラグ
        sb.append(", latestGenKakuninFlg = ");
        sb.append(latestGenKakuninFlg);
        // 最新復旧警報ID
        sb.append(", latestRestId = ");
        sb.append(latestRestId);
        // 最新復旧日時
        sb.append(", latestRestDate = ");
        sb.append(latestRestDate);
        // 最新復旧日時識別
        sb.append(", latestRestDateSbt = ");
        sb.append(latestRestDateSbt);
        // 最新復旧確認フラグ
        sb.append(", latestRestKakuninFlg = ");
        sb.append(latestRestKakuninFlg);
        // 累積経過時間(秒)
        sb.append(", totalSec = ");
        sb.append(totalSec);
        // 累積日時識別
        sb.append(", totalDtSbt = ");
        sb.append(totalDtSbt);
        // 業拡装置フラグ
        sb.append(", gyksotiFlg = ");
        sb.append(gyksotiFlg);
        //v3_2-365 追加開始
        // 特異情報有無フラグ
        sb.append(", tokuinfoFlg = ");
        sb.append(tokuinfoFlg);
        //v3_2-365 追加終了

        // ------------------------------------------------
        // その他情報
        // ------------------------------------------------
        // 現在時間のミリ秒
        sb.append(", presentMilliSecond = ");
        sb.append(presentMilliSecond);

        // CW22-0126SI 追加開始
        // 未確認停電警報情報
        sb.append(", unconfirmAlarmInfoList = {");
        for (int i = 0; i < unconfirmAlarmInfoList.size(); i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = {");
            sb.append(unconfirmAlarmInfoList.get(i).toString());
            sb.append("}");
        }
        sb.append("}");
        // CW22-0126SI 追加終了

        return sb.toString();
    }
}

/*
 * $Log: PowerfailMonitorAlarmInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
