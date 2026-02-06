package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common;

import java.util.Date;
import java.util.List;

import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.CommonAlarmTermKindInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.TextHelper;
//v2_2-22 追加行
import jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmDetailComAlarmKindInfo;
import jp.co.ntt_f.ops.common.constants.EnsikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoDtSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.KyoyuFlgConstants;
import jp.co.ntt_f.ops.common.constants.MainDuringTrblFlagConstants;
import jp.co.ntt_f.ops.common.constants.ManyMaskFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.ntt_f.ops.common.constants.ReSikenFlgConstants;
//v2_2-22 追加行
import jp.co.ntt_f.ops.common.constants.ShindanStateFlgConstants;
import jp.co.ntt_f.ops.common.constants.SikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.SinsetuFlgConstants;
import jp.co.ntt_f.ops.common.constants.TaiocyuFlgConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.TokuteiFlgConstants;
import jp.co.ntt_f.ops.common.constants.TokuteiOnFlgConstants;

/**
 * <p>[概 要] 発生状況一覧機能で使用する警報情報を表現する骨格実装です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/xx/xx 初版。
 *            2006/07/04 CWK2-0196 PT2 対応。
 *            2006/10/20 CWK2-0091 MA  対応。
 *            2006/12/20 v2_2-15 変更。
 *            2007/01/11 v2_2-15,22 変更
 *            2007/09/19 v3_1-20 変更</p>
 * <p>[履 歴] 2007/11/30 v3_1-43 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 武藤 達彦
 * @author 2006/07/04 原口 雅則 CWK2-0196 PT2 バグ修正
 * @author 2006/10/20 原口 雅則 CWK2-0091 MA  バグ修正
 * @author 2006/12/20 鄭林琳 v2_2-15 変更
 * @author 2007/01/11 李 可 v2_2-15,22 変更
 * @author 2007/09/19 方 頴慧 v3_1-20 変更
 * @author 2007/11/30 宮澤 宇寛 v3_1-43 変更
 */
public abstract class AbstractGenSttnListAlarmInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractGenSttnListAlarmInfo.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 発生状況一覧用の警報・端子種別設定です。
     */
    private GenSttnListComAlarmKindInfo genComAlarmKindInfo = GenSttnListComAlarmKindInfo.getInstance();

    /**
     * ブロック支店名称の文字列長です。
     */
    private static final int LEN_BLOCK_NM = 10;

    /**
     * 県域支店名称の文字列長です。
     */
    private static final int LEN_KENIKI_NM = 10;

    /**
     * サービスセンタ名称の文字列長です。
     */
    private static final int LEN_SC_NM = 20;

    /**
     * ビルランク名称の文字列長です。
     */
    private static final int LEN_BILRANK_NM = 2;

    /**
     * ビル名称の文字列長です。
     */
    private static final int LEN_BILNM_NM = 24;

    /**
     * 監視資産管理会社名称の文字列長です。
     */
    private static final int LEN_BILSISNKAI_NM = 40;

    /**
     * 設置フロア名称の文字列長です。
     */
    private static final int LEN_FLOOR_NM = 10;

    /**
     * 監視装置名称(共有)の文字列長です。
     */
    private static final int LEN_SOT_NM1 = 30;

    /**
     * 監視装置名称(個別)の文字列長です。
     */
    private static final int LEN_SOT_NM2 = 30;

    /**
     * 号器の文字列長です。
     */
    private static final int LEN_GOKI = 4;

    /**
     * 監視資産管理会社名称の文字列長です。
     */
    private static final int LEN_SETUBISISNKAI_NM = 40;

    /**
     * 資産管理事業所名称の文字列長です。
     */
    private static final int LEN_SETUBISISNJIGYO_NM = 40;

    /**
     * 警報種別名称の文字列長です。
     */
    private static final int LEN_KEIHOUSBT_NM = 10;

    /**
     * 警報内容名称の文字列長です。
     */
    private static final int LEN_KEIHOU_NM = 30;

    /**
     * 対応分類名称の文字列長です。
     */
    private static final int LEN_TAIOUBUNRUI_NM = 30;

    /**
     * 設備・号器の画面表示用にあける半角スペースの数です。
     */
    private static final int EQUIP_SPACE = 6;

    /**
     * 警報種別・発生日時の画面表示用にあける半角スペースの数です。
     */
    private static final int ALARM_SPACE = 12;

    /**
     * ビル名称、特定作業中フラグの印刷表示用にあける半角スペースの数です。
     */
    private static final int BILL_SPACE = 2;

    /**
     * 特定作業中フラグの印刷表示文字列です。
     */
    private static final String PRINT_TOKUTEI = "特定作業中";

    /**
     * 特定作業中フラグのCSV表示文字列です。
     */
    private static final String CSV_TOKUTEI = "有";

    /**
     * ＲＥ状態(ＲＥ試験中フラグ)の画面表示文字列です。
     */
    private static final String TEXT_RESTATE = "試験中";

    /**
     * ＲＥ状態(Ｍ系異常)の画面表示文字列です。
     */
    private static final String TEXT_MTRBL = "Ｍ系異常";

    /**
     * 設備状態(装置試験中フラグ)テキストです。
     */
    private static final String TEXT_EQUIP_TEST = "試験中";

    /**
     * 設備状態(新設中)テキストです。
     */
    private static final String TEXT_EQUIP_SINSETU = "新設中";

    /**
     * 共有フラグテキストです。
     */
    private static final String TEXT_COMMON_FLG = "（共有）";

    /**
     * 診断テキストです。
     */
    private static final String TEXT_CHECK = "●";

    /**
     * 診断のCSV表示文字列です。
     */
    private static final String CSV_CHECK = "有";

    //v2_2-22 追加開始
    /**
     * 診断の「採取中」状態の文字列です。
     */
    private static final String DURING = "採取中";

    /**
     * 診断の「他装置診断有」状態の文字列です。
     */
    private static final String OTHERHAVE = "他装置有";
    //v2_2-22 追加終了

    /**
     * マスク情報（警報）です。
     */
    private static final String TEXT_MASK_ALARAM = "●";

    /**
     * マスク情報（警報）のCSV表示文字列です。
     */
    private static final String CSV_MASK_ALARAM = "マスク中";

    /**
     * マスク情報（停電）です。
     */
    private static final String TEXT_MASK_POWERFAIL = "●";

    /**
     * マスク情報（停電）のCSV表示文字列です。
     */
    private static final String CSV_MASK_POWERFAIL = "マスク中";

    /**
     * マスク情報（多発）です。
     */
    private static final String TEXT_MASK_MANY = "●";

    /**
     * マスク情報（多発）のCSV表示文字列です。
     */
    private static final String CSV_MASK_MANY = "マスク中";

    /**
     * マスク情報（遠試）です。
     */
    private static final String TEXT_MASK_REMOTE = "●";

    /**
     * マスク情報（遠試）のCSV表示文字列です。
     */
    private static final String CSV_MASK_REMOTE = "マスク中";

    /**
     * ビル情報のビルＩＤです。
     */
    private String billId = null;

    /**
     * ビル情報のブロック支店ＣＤです。
     */
    private int sitenCd = NullValueConstants.INT_NULL;

    /**
     * ビル情報のブロック支店名称です。
     */
    private String sitenNm = null;

    /**
     * ビル情報の県域支店ＣＤです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;

    /**
     * ビル情報の県域支店名称です。
     */
    private String eigyoNm = null;

    /**
     * ビル情報のサービスセンタＣＤです。
     */
    private int scCd = NullValueConstants.INT_NULL;

    /**
     * ビル情報のサービスセンタ名称です。
     */
    private String scNm = null;

    /**
     * ビル情報のビルランクＣＤです。
     */
    private int blrankCd = NullValueConstants.INT_NULL;

    /**
     * ビル情報のビルランク記号です。
     */
    private String billRk = null;

    /**
     * ビル情報のビル名称です。
     */
    private String billNm = null;

    /**
     * ビル情報のビル読み仮名です。
     */
    private String billKnm = null;

    /**
     * ビル情報の監視資産管理会社ＣＤです。
     */
    private int kSisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * ビル情報の監視資産管理会社名称です。
     */
    private String kSisnkaiNm = null;

    /**
     * ビル情報の特定作業中フラグです。
     */
    private int tokuteiOnFlg = NullValueConstants.INT_NULL;

    /**
     * ビル情報のエンジン有無です。
     */
    private int engFlag = NullValueConstants.INT_NULL;

    /**
     * 発生中警報情報の停電(M系)です。
     */
    private int powerFailM = NullValueConstants.INT_NULL;

    /**
     * 発生中警報情報の停電(B系)です。
     */
    private int powerFailB = NullValueConstants.INT_NULL;

    /**
     * 警報情報の発生警報ＩＤです。
     */
    private long genId = NullValueConstants.LONG_NULL;

    /**
     * 警報情報の復旧警報ＩＤです。
     */
    private long restId = NullValueConstants.LONG_NULL;

    /**
     * 警報情報のＭ系・簡易ＲＥ識別フラグです。
     */
    private int mbFlg = NullValueConstants.INT_NULL;

    /**
     * 警報情報の発生・復旧識別です。
     */
    private int genRestDisting = NullValueConstants.INT_NULL;

    /**
     * 警報情報の警報内容ＣＤです。
     */
    private int keihouCd = NullValueConstants.INT_NULL;

    /**
     * 警報情報の最新警報内容名称です。
     */
    private String newestKeihouNm = null;

    /**
     * 警報情報の警報種別ＣＤです。
     */
    private int keihousbtCd = NullValueConstants.INT_NULL;

    /**
     * 警報情報の最新警報種別名称です。
     */
    private String newestKeihousbtNm = null;

    /**
     * 警報情報の警報識別ＣＤです。
     */
    private int keihoSibtCd = NullValueConstants.INT_NULL;

    /**
     * 警報情報の警報識別詳細ＣＤです。
     */
    private int keihoSistCd = NullValueConstants.INT_NULL;

    /**
     * 警報情報の対応分類ＣＤです。
     */
    private int taioubunruiCd = NullValueConstants.INT_NULL;

    /**
     * 警報情報の最新対応分類名称です。
     */
    private String newestTaioubunruiNm = null;

    /**
     * 警報情報の共有フラグです。
     */
    private int kyoyuFlg = NullValueConstants.INT_NULL;

    /**
     * 警報情報の設備Ｉ／Ｆ種別です。
     */
    private int sotiIfCd = NullValueConstants.INT_NULL;

    /**
     * 警報情報の警報発生日時です。
     */
    private Date alarmGenDt = null;

    /**
     * 警報情報の警報日時識別(発生)です。
     */
    private int genKeihoDtSbt = NullValueConstants.INT_NULL;

    /**
     * 警報情報の発生中画面表示フラグです。
     */
    private int udgenScrDispFlg = NullValueConstants.INT_NULL;

    /**
     * 警報情報の診断グループ識別(発生)です。
     */
    private String genShindanG = null;

    /**
     * 警報情報の最新ＲＥ試験中フラグです。
     */
    private int newestResikenFlg = NullValueConstants.INT_NULL;

    /**
     * 警報情報の最新停電マスク中フラグです。
     */
    private int newestTidenmskcFlg = NullValueConstants.INT_NULL;

    /**
     * 警報情報の最新警報マスク中フラグです。
     */
    private int newestKeihoMskcFlg = NullValueConstants.INT_NULL;

    /**
     * 警報情報の最新装置試験中フラグです。
     */
    private int newestSikenFlg = NullValueConstants.INT_NULL;

    /**
     * 警報情報の最新新設中試験モードフラグです。
     */
    private int newestSinsetuFlg = NullValueConstants.INT_NULL;

    /**
     * 警報情報の最新対応中フラグです。
     */
    private int newestTaiocyuFlg = NullValueConstants.INT_NULL;

    /**
     * 警報情報の最新遠隔試験中フラグです。
     */
    private int newestEnsikenFlg = NullValueConstants.INT_NULL;

    /**
     * 警報情報の最新多発警報マスク中フラグです。
     */
    private int newestManyMaskFlg = NullValueConstants.INT_NULL;

    /**
     * 警報情報の監視装置ＩＤです。
     */
    private String sotiId = null;

    /**
     * 警報情報の設置フロアＣＤです。
     */
    private int floorCd = NullValueConstants.INT_NULL;

    /**
     * 警報情報の最新設置フロア名称です。
     */
    private String newestFloorNm = null;

    /**
     * 警報情報の最新Ｍ系異常です。
     */
    private int newestMTroublecFlg = NullValueConstants.INT_NULL;

    /**
     * 警報情報の機器品名ＣＤです。
     */
    private long kikiCd = NullValueConstants.LONG_NULL;

    /**
     * 警報情報の最新監視装置名称（共通）です。
     */
    private String newestSotNm1 = null;

    /**
     * 警報情報の最新監視装置名称（個別）です。
     */
    private String newestSotNm2 = null;

    /**
     * 警報情報の最新号器です。
     */
    private int newestGoki = NullValueConstants.INT_NULL;

    /**
     * 警報情報の最新ユニット数です。
     */
    private int newestUnitSu = NullValueConstants.INT_NULL;

    /**
     * 警報情報の監視設備資産管理会社ＣＤです。
     */
    private int sSisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * 警報情報の最新監視設備資産管理会社名称です。
     */
    private String newestSSisnkaiNm = null;

    /**
     * 警報情報の資産管理事業所ＣＤです。
     */
    private int sisnjgshCd = NullValueConstants.INT_NULL;

    /**
     * 警報情報の資産管理事業所名称です。
     */
    private String newestSisnjgshNm = null;

    // v2_2-22 追加開始
    /**
     * 診断情報採取状態フラグです。
     */
    private int shindanStateFlag = NullValueConstants.INT_NULL;

    /**
     * 発生状況一覧用の警報・端子種別設定です。
     */
    private ConfirmAlarmDetailComAlarmKindInfo comAlarmKindInfo =
        ConfirmAlarmDetailComAlarmKindInfo.getInstance();
    // v2_2-22 追加終了
    // v3_1-20 追加開始
    /**
     * 入局無し0件です。
     */
    public static final int NUM_ZERO_ENTER = 0;

    /**
     * ビル情報の入局状態です。
     */
    private int enterStat = NullValueConstants.INT_NULL;

    /**
     * 入局の画面表示テキストです。
     */
    private static final String TEXT_ONSTAT = "●";

    /**
     * 入局のCSV表示文字列です。
     */
    private static final String CSV_ONSTAT = "入局中";

    /**
     * ＲＥ状態(ＲＥ試験中フラグ)の画面表示文字列です。
     */
    private static final String TEXT_RE = "●";

    /**
     * 設備状態(装置試験中フラグ)テキストです。
     */
    private static final String TEXT_SOTI_TEST = "●";
    // v3_1-20 追加終了

    // v3_1-43 追加開始
    /**
     * ＲＥ状態(Ｂ系監視中)の画面表示文字列です。
     */
    private static final String TEXT_BKUP = "Ｂ系監視中";
    // v3_1-43 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AbstractGenSttnListAlarmInfo() {
    }

    /**
     * <p>[概 要] ビル情報のビルＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getBillId() {

        return billId;
    }

    /**
     * <p>[概 要] ビル情報のビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルＩＤ
     */
    public void setBillId(String newBillId) {

        billId = newBillId;
    }

    /**
     * <p>[概 要] ビル情報のブロック支店ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店ＣＤ
     */
    public int getSitenCd() {

        return sitenCd;
    }

    /**
     * <p>[概 要] ビル情報のブロック支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd ブロック支店ＣＤ
     */
    public void setSitenCd(int newSitenCd) {

        sitenCd = newSitenCd;
    }

    /**
     * <p>[概 要] ビル情報のブロック支店名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店名称
     */
    public String getSitenNm() {

        return sitenNm;
    }

    /**
     * <p>[概 要] テーブル表示用ブロック支店名称を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集したブロック支店名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店名称
     */
    public String getTableSitenNm() {

        if (this.sitenNm == null) {

            // ブロック支店名称がnullの場合は"？"でパディングして返す
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_BLOCK_NM);
        }

        return sitenNm;
    }

    /**
     * <p>[概 要] ビル情報のブロック支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenNm ブロック支店名称
     */
    public void setSitenNm(String newSitenNm) {

        sitenNm = newSitenNm;
    }

    /**
     * <p>[概 要] ビル情報の県域支店ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店ＣＤ
     */
    public int getEigyoCd() {

        return eigyoCd;
    }

    /**
     * <p>[概 要] ビル情報の県域支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店ＣＤ
     */
    public void setEigyoCd(int newEigyoCd) {

        eigyoCd = newEigyoCd;
    }

    /**
     * <p>[概 要] ビル情報の県域支店名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店名称
     */
    public String getEigyoNm() {

        return eigyoNm;
    }

    /**
     * <p>[概 要] テーブル表示用県域支店名称を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した県域支店名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店名称
     */
    public String getTableEigyoNm() {

        if (this.eigyoNm == null) {

            // 県域支店名称がnullの場合は"？"でパディングして返す
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_KENIKI_NM);
        }
        return eigyoNm;
    }

    /**
     * <p>[概 要] ビル情報の県域支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoNm 県域支店名称
     */
    public void setEigyoNm(String newEigyoNm) {

        eigyoNm = newEigyoNm;
    }

    /**
     * <p>[概 要] ビル情報のサービスセンタＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタＣＤ
     */
    public int getScCd() {

        return scCd;
    }

    /**
     * <p>[概 要] ビル情報のサービスセンタＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCd サービスセンタＣＤ
     */
    public void setScCd(int newScCd) {

        scCd = newScCd;
    }

    /**
     * <p>[概 要] ビル情報のサービスセンタ名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ名称
     */
    public String getScNm() {

        return scNm;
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
     * <p>[概 要] ビル情報のサービスセンタ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScNm サービスセンタ名称
     */
    public void setScNm(String newScNm) {

        scNm = newScNm;
    }

    /**
     * <p>[概 要] ビル情報のビルランクＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランクＣＤ
     */
    public int getBlrankCd() {
        return blrankCd;
    }

    /**
     * <p>[概 要] ビル情報のビルランクＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBilrankCd ビルランクＣＤ
     */
    public void setBlrankCd(int newBilrankCd) {

            blrankCd =  newBilrankCd;
    }

    /**
     * <p>[概 要] ビル情報のビルランク記号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランク名称
     */
    public String getBillRk() {
        return billRk;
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
     * <p>[概 要] ビル情報のビルランク記号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillRk ビルランク記号
     */
    public void setBillRk(String newBillRk) {

        billRk = newBillRk;
    }

    /**
     * <p>[概 要] ビル情報のビル名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称
     */
    public String getBillNm() {

        return billNm;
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
     * <p>[概 要] 印刷用ビル名称を返します。</p>
     * <p>[詳 細] 印刷用に編集したビル名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称
     */
    public String getPrintBillNm() {

        if (this.billNm == null) {

            // ビル名称がnullの場合は"？"でパディングして返す
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_BILNM_NM)
                  + StringUtil.rightPadding("", PaddingCharConstants.PADDING_CHAR, BILL_SPACE);
        }
        return StringUtil.rightPadding(billNm, PaddingCharConstants.PADDING_CHAR, LEN_BILNM_NM + BILL_SPACE);
    }

    /**
     * <p>[概 要] ビル情報のビル名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillNm ビル名称
     */
    public void setBillNm(String newBillNm) {

        billNm = newBillNm;
    }

    /**
     * <p>[概 要] ビル情報のビル読み仮名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル（読み仮名）
     */
    public String getBillKnm() {

        return billKnm;
    }

    /**
     * <p>[概 要] テーブル表示用ビル読み仮名を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集したビル読み仮名を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル読み仮名
     */
    public String getTableBillKnm() {

        if (this.billKnm == null) {

            // ビル読み仮名がnullの場合は、全角のハイフォンを返す
            return PaddingCharConstants.DOUBLE_HYPHEN;
        }
        return billKnm;
    }

    /**
     * <p>[概 要] 印刷用ビル読み仮名を返します。</p>
     * <p>[詳 細] 印刷用に編集したビル読み仮名を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル読み仮名
     */
    public String getPrintBillKnm() {

        if (this.billKnm == null) {

            // ビル読み仮名がnullの場合は、全角のハイフォンを返す
            return "　" + PaddingCharConstants.DOUBLE_HYPHEN;
        }
        return "　" + billKnm;
    }

    /**
     * <p>[概 要] ビル情報のビル読み仮名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillKnm ビル読み仮名
     */
    public void setBillKnm(String newBillKnm) {

        billKnm = newBillKnm;
    }

    /**
     * <p>[概 要] ビル情報の監視資産管理会社ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視資産管理会社ＣＤ
     */
    public int getKSisnkaiCd() {

        return kSisnkaiCd;
    }

    /**
     * <p>[概 要] ビル情報の監視資産管理会社ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKSisnkaiCd 監視資産管理会社ＣＤ
     */
    public void setKSisnkaiCd(int newKSisnkaiCd) {

        kSisnkaiCd = newKSisnkaiCd;
    }

    /**
     * <p>[概 要] ビル情報の監視資産管理会社名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視資産管理会社名称
     */
    public String getKSisnkaiNm() {

        return kSisnkaiNm;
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
        return kSisnkaiNm;
    }

    /**
     * <p>[概 要] 印刷用監視資産管理会社名称を返します。</p>
     * <p>[詳 細] 印刷用に編集した監視資産管理会社名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視資産管理会社名称
     */
    public String getPrintKSisnkaiNm() {

        if (this.kSisnkaiNm == null) {

            // 監視資産管理会社名称がnullの場合は"？"でパディングして返す
            return "　" + StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_BILSISNKAI_NM);
        }
        return "　" + kSisnkaiNm;
    }

    /**
     * <p>[概 要] ビル情報の監視資産管理会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKSisnkaiNm 監視資産管理会社名称
     */
    public void setKSisnkaiNm(String newKSisnkaiNm) {

        kSisnkaiNm = newKSisnkaiNm;
    }

    /**
     * <p>[概 要] ビル情報の特定作業中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 特定作業中フラグ
     */
    public int getTokuteiOnFlg() {

        return tokuteiOnFlg;
    }

    /**
     * <p>[概 要] ビル情報の特定作業中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 特定作業中フラグ
     */
    public String getPrintTokuteiOnFlg() {

        if (tokuteiOnFlg == TokuteiOnFlgConstants.FLAG_ON) {

            return PRINT_TOKUTEI;
        }
        return "　";
    }

    /**
     * <p>[概 要] CSV用ビル情報の特定作業中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 特定作業中フラグ
     */
    public String getCsvTokuteiOnFlg() {

        if (tokuteiOnFlg == TokuteiOnFlgConstants.FLAG_ON) {

            return CSV_TOKUTEI;
        }
        return "";
    }

    /**
     * <p>[概 要] ビル情報の特定作業中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTokuteiOnFlg 特定作業中フラグ
     */
    public void setTokuteiOnFlg(int newTokuteiOnFlg) {

        // 発生状況一覧用警報・端子種別設定の特定作業表示が無しの場合
        if (genComAlarmKindInfo.isTokuteiOnFlg()) {

            // 特定作業無し
            tokuteiOnFlg = TokuteiFlgConstants.FLAG_OFF;
        } else {

            tokuteiOnFlg = newTokuteiOnFlg;
        }
    }

    /**
     * <p>[概 要] ビル情報のエンジン有無を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン有無
     */
    public int getEngFlag() {

        return engFlag;
    }

    /**
     * <p>[概 要] ビル情報のエンジン有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngFlag エンジン有無
     */
    public void setEngFlag(int newEngFlag) {

        engFlag = newEngFlag;
    }

    /**
     * <p>[概 要] 発生中警報情報の停電(M系)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電(M系)
     */
    public int getPowerFailM() {

        return powerFailM;
    }

    /**
     * <p>[概 要] 発生中警報情報の停電(M系)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPowerFailM 停電(M系)
     */
    public void setPowerFailM(int newPowerFailM) {

        powerFailM = newPowerFailM;
    }

    /**
     * <p>[概 要] 発生中警報情報の停電(B系)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電(B系)
     */
    public int getPowerFailB() {

        return powerFailB;
    }

    /**
     * <p>[概 要] 発生中警報情報の停電(B系)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPowerFailB 停電(B系)
     */
    public void setPowerFailB(int newPowerFailB) {

        powerFailB = newPowerFailB;
    }

    /**
     * <p>[概 要] 警報情報の発生警報ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生警報ＩＤ
     */
    public long getGenId() {

        return genId;
    }

    /**
     * <p>[概 要] 警報情報の発生警報ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenId 発生警報ＩＤ
     */
    public void setGenId(long newGenId) {

        genId = newGenId;
    }

    /**
     * <p>[概 要] 警報情報の復旧警報ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 復旧警報ＩＤ
     */
    public long getRestId() {

        return restId;
    }

    /**
     * <p>[概 要] 警報情報の復旧警報ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRestId 復旧警報ＩＤ
     */
    public void setRestId(long newRestId) {

        restId = newRestId;
    }

    /**
     * <p>[概 要] 警報情報のＭ系・簡易ＲＥ識別フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｍ系・簡易ＲＥ識別フラグ
     */
    public int getMbFlg() {

        return mbFlg;
    }

    /**
     * <p>[概 要] 警報情報のＭ系・簡易ＲＥ識別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMbFlg Ｍ系・簡易ＲＥ識別フラグ
     */
    public void setMbFlg(int newMbFlg) {

        mbFlg = newMbFlg;
    }

    /**
     * <p>[概 要] 警報情報の発生・復旧識別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生・復旧識別
     */
    public int getGenRestDisting() {

        return genRestDisting;
    }

    /**
     * <p>[概 要] 警報情報の発生・復旧識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenRestDisting 発生・復旧識別
     */
    public void setGenRestDisting(int newGenRestDisting) {

        genRestDisting = newGenRestDisting;
    }

    /**
     * <p>[概 要] 警報情報の警報内容ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容ＣＤ
     */
    public int getKeihouCd() {

        return keihouCd;
    }

    /**
     * <p>[概 要] 警報情報の警報内容ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouCd 警報内容ＣＤ
     */
    public void setKeihouCd(int newKeihouCd) {

        keihouCd = newKeihouCd;
    }

    /**
     * <p>[概 要] 警報情報の最新警報内容名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新警報内容名称
     */
    public String getNewestKeihouNm() {

        return newestKeihouNm;
    }

    /**
     * <p>[概 要] CSV用最新警報内容名称を返します。</p>
     * <p>[詳 細] CSV用に編集した最新警報内容名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容名称
     */
    public String getCsvNewestKeihouNm() {

        if (this.newestKeihouNm == null) {
            // 最新警報内容名称がnullの場合は"？"でパディングして返す
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_KEIHOU_NM);
        }

        return newestKeihouNm;
    }

    /**
     * <p>[概 要] テーブル表示用最新警報内容名称を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した最新警報内容名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容名称
     */
    public String getTableNewestKeihouNm() {

        if (this.newestKeihouNm == null) {
            // 最新警報内容名称がnullの場合は"？"でパディングして返す
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_KEIHOU_NM);
        }
        // 半角スペースでパディングして返す
        return StringUtil.rightPadding(this.newestKeihouNm, PaddingCharConstants.PADDING_CHAR, LEN_KEIHOU_NM);
    }

    /**
     * <p>[概 要] 警報情報の最新警報内容名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestKeihouNm 最新警報内容名称
     */
    public void setNewestKeihouNm(String newNewestKeihouNm) {

        newestKeihouNm = newNewestKeihouNm;
    }

    /**
     * <p>[概 要] 警報情報の警報種別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別ＣＤ
     */
    public int getKeihousbtCd() {

        return keihousbtCd;
    }

    /**
     * <p>[概 要] 警報情報の警報種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtCd 警報種別ＣＤ
     */
    public void setKeihousbtCd(int newKeihousbtCd) {

        keihousbtCd = newKeihousbtCd;

    }

    /**
     * <p>[概 要] 警報情報の最新警報種別名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新警報種別名称
     */
    public String getNewestKeihousbtNm() {

        return newestKeihousbtNm;
    }

    /**
     * <p>[概 要] CSV用最新警報種別名称を返します。</p>
     * <p>[詳 細] CSV用に編集した最新警報種別名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新警報種別名称
     */
    public String getCsvNewestKeihousbtNm() {

        if (this.newestKeihousbtNm == null) {
            // 最新警報種別名称がnullの場合は"？"でパディングして返す
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_KEIHOUSBT_NM);
        }

        return newestKeihousbtNm;
    }

    /**
     * <p>[概 要] テーブル表示用最新警報種別名称を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した最新警報種別名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新警報種別名称
     */
    public String getTableNewestKeihousbtNm() {

        if (genComAlarmKindInfo.isGenComAlarmKindInfo(this.keihousbtCd)) {
            // 非表示設定の場合
            // 警報日時めで空白でパディングする
            //v2_2-15 変更行
            //「警報種別＋半角スペース（n-4）桁」の文字列連結となるように修正して、秒表示により増える桁数を確保する。
            //return StringUtil.rightPadding("", PaddingCharConstants.PADDING_CHAR, LEN_KEIHOUSBT_NM + ALARM_SPACE);
            return StringUtil.rightPadding("", PaddingCharConstants.PADDING_CHAR, LEN_KEIHOUSBT_NM + ALARM_SPACE -4);
        }
        //v2_2-15 変更行
        //「警報種別＋半角スペース（n-4）桁」の文字列連結となるように修正して、秒表示により増える桁数を確保する。
        //return StringUtil.rightPadding(getPaddedNewestKeihousbtNm(),
        //        PaddingCharConstants.PADDING_CHAR,
        //        LEN_KEIHOUSBT_NM + ALARM_SPACE);
        return StringUtil.rightPadding(getPaddedNewestKeihousbtNm(),
                                        PaddingCharConstants.PADDING_CHAR,
                                        LEN_KEIHOUSBT_NM + ALARM_SPACE - 4);
    }

    /**
     * <p>[概 要] パディングされた最新警報種別名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return パディングされた最新警報種別名称
     */
    private String getPaddedNewestKeihousbtNm() {

        // 非表示設定の場合
        if (genComAlarmKindInfo.isGenComAlarmKindInfo(keihousbtCd)) {
            return StringUtil.rightPadding("", PaddingCharConstants.PADDING_CHAR, LEN_KEIHOUSBT_NM);
        } else if (this.keihousbtCd == NullValueConstants.INT_NULL || this.newestKeihousbtNm == null) {
            // 不明の場合は？でパディングする
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_KEIHOUSBT_NM)
                    + getTableKyoyuFlg();
        }

        return this.newestKeihousbtNm + getTableKyoyuFlg();
    }

    /**
     * <p>[概 要] 警報情報の最新警報種別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestKeihousbtNm 最新警報種別名称
     */
    public void setNewestKeihousbtNm(String newNewestKeihousbtNm) {

        newestKeihousbtNm = newNewestKeihousbtNm;
    }

    /**
     * <p>[概 要] 警報情報の警報識別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別ＣＤ
     */
    public int getKeihoSibtCd() {

        return keihoSibtCd;
    }

    /**
     * <p>[概 要] 警報情報の警報識別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSibtCd 警報識別ＣＤ
     */
    public void setKeihoSibtCd(int newKeihoSibtCd) {

        keihoSibtCd = newKeihoSibtCd;
    }

    /**
     * <p>[概 要] 警報情報の警報識別詳細ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別詳細ＣＤ
     */
    public int getKeihoSistCd() {

        return keihoSistCd;
    }

    /**
     * <p>[概 要] 警報情報の警報識別詳細ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSistCd 警報識別詳細ＣＤ
     */
    public void setKeihoSistCd(int newKeihoSistCd) {

        keihoSistCd = newKeihoSistCd;
    }

    /**
     * <p>[概 要] 警報情報の対応分類ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類ＣＤ
     */
    public int getTaioubunruiCd() {

        return taioubunruiCd;
    }

    /**
     * <p>[概 要] 警報情報の対応分類ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiCd 対応分類ＣＤ
     */
    public void setTaioubunruiCd(int newTaioubunruiCd) {

        taioubunruiCd = newTaioubunruiCd;
    }

    /**
     * <p>[概 要] 警報情報の最新対応分類名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新対応分類名称
     */
    public String getNewestTaioubunruiNm() {

        return newestTaioubunruiNm;
    }

    /**
     * <p>[概 要] CSV用最新対応分類名称を返します。</p>
     * <p>[詳 細] CSV用に編集した最新対応分類名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新対応分類名称
     */
    public String getCsvNewestTaioubunruiNm() {

        // CWK2-0196 PT2 修正開始
        //if (this.newestTaioubunruiNm == null) {
        //    // 最新対応分類名称がnullの場合は、全角のハイフォンを返す
        //    return PaddingCharConstants.DOUBLE_HYPHEN;
        //}
        //
        //return newestTaioubunruiNm;

        // 発生状況一覧用警報・端子種別設定の対応分類表示が無しの場合 "－" を返却
        if (genComAlarmKindInfo.isTaioubunruiFlg()) {
            return PaddingCharConstants.DOUBLE_HYPHEN;
        }
        // 対応分類ＣＤ = null の場合 "－" を返却
        if (this.taioubunruiCd == NullValueConstants.INT_NULL) {
            return PaddingCharConstants.DOUBLE_HYPHEN;
        }
        // 対応分類名称 = null の場合 "？" 変換して返却
        return TextHelper.nullToQuestion(this.newestTaioubunruiNm, LEN_TAIOUBUNRUI_NM);
        // CWK2-0196 PT2 修正終了
    }

    /**
     * <p>[概 要] テーブル表示用最新対応分類名称を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した最新対応分類名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新対応分類名称
     */
    public String getTableNewestTaioubunruiNm() {

        // CWK2-0196 PT2 修正開始
        //if (this.newestTaioubunruiNm == null) {
        //    // 最新対応分類名称がnullの場合は、全角のハイフォンを返す
        //    return PaddingCharConstants.DOUBLE_HYPHEN;
        //}
        //
        //// 半角スペースでパディングして返す
        //return StringUtil.rightPadding(this.newestTaioubunruiNm, PaddingCharConstants.PADDING_CHAR, LEN_TAIOUBUNRUI_NM);

        // 発生状況一覧用警報・端子種別設定の対応分類表示が無しの場合 "－" を返却
        if (genComAlarmKindInfo.isTaioubunruiFlg()) {
            return PaddingCharConstants.DOUBLE_HYPHEN;
        }
        // 対応分類ＣＤ = null の場合 "－" を返却
        if (this.taioubunruiCd == NullValueConstants.INT_NULL) {
            return PaddingCharConstants.DOUBLE_HYPHEN;
        }
        // 対応分類名称 = null の場合 "？" 変換して返却
        if (this.newestTaioubunruiNm == null) {
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_TAIOUBUNRUI_NM);
        }
        return StringUtil.rightPadding(this.newestTaioubunruiNm,
                PaddingCharConstants.PADDING_CHAR, LEN_TAIOUBUNRUI_NM);
        // CWK2-0196 PT2 修正終了
    }

    /**
     * <p>[概 要] 警報情報の最新対応分類名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestTaioubunruiNm 最新対応分類名称
     */
    public void setNewestTaioubunruiNm(String newNewestTaioubunruiNm) {

        // 発生状況一覧用警報・端子種別設定の対応分類表示が無しの場合
        if (genComAlarmKindInfo.isTaioubunruiFlg()) {

            newestTaioubunruiNm = null;
        } else {

            newestTaioubunruiNm = newNewestTaioubunruiNm;
        }
    }

    /**
     * <p>[概 要] 警報情報の共有フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有フラグ
     */
    public int getKyoyuFlg() {

        return kyoyuFlg;
    }

    /**
     * <p>[概 要] テーブル表示用警報情報の共有フラグを取得します。</p>
     * <p>[詳 細] テーブル表示用に編集した共有フラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有フラグ
     */
    public String getTableKyoyuFlg() {
        if (this.kyoyuFlg == KyoyuFlgConstants.EXIST) {
            return TEXT_COMMON_FLG;
        }
        return "";
    }

    /**
     * <p>[概 要] 印刷用警報情報の共有フラグを取得します。</p>
     * <p>[詳 細] 印刷用に編集した共有フラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有フラグ
     */
    public String getPrintKyoyuFlg() {

        if (kyoyuFlg == KyoyuFlgConstants.EXIST) {

            return TEXT_COMMON_FLG;
        }

        return "";
    }

    /**
     * <p>[概 要] CSV用共有フラグを返します。</p>
     * <p>[詳 細] CSV用に編集した共有フラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有フラグ
     */
    public String getCsvKyoyuFlg() {

        if (kyoyuFlg == KyoyuFlgConstants.EXIST) {

            return TEXT_COMMON_FLG;
        }

        return "";
    }

    /**
     * <p>[概 要] 警報情報の共有フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKyoyuFlg 共有フラグ
     */
    public void setKyoyuFlg(int newKyoyuFlg) {

        kyoyuFlg = newKyoyuFlg;
    }

    /**
     * <p>[概 要] 警報情報の設備Ｉ／Ｆ種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報情報の設備Ｉ／Ｆ種別
     */
    public int getSotiIfCd() {

        return sotiIfCd;
    }

    /**
     * <p>[概 要] 警報情報の設備Ｉ／Ｆ種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiIfCd 警報情報の設備Ｉ／Ｆ種別
     */
    public void setSotiIfCd(int newSotiIfCd) {

        sotiIfCd = newSotiIfCd;
    }

    /**
     * <p>[概 要] 警報情報の警報発生日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報発生日時
     */
    public Date getAlarmGenDt() {

        return alarmGenDt;
    }

    /**
     * <p>[概 要] テーブル表示用警報発生日時を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した警報発生日時を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報発生日時
     */
    public String getTableAlarmGenDt() {

        return getEditGenDate(this.alarmGenDt);
    }

    /**
     * <p>[概 要] CSV用警報発生日時を返します。</p>
     * <p>[詳 細] CSV用に編集した警報発生日時を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報発生日時
     */
    public String getCsvAlarmGenDt() {

        return getEditGenDate(this.alarmGenDt);
    }

    /**
     * <p>[概 要] 警報情報の警報発生日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmGenDt 警報発生日時
     */
    public void setAlarmGenDt(Date newAlarmGenDt) {

        alarmGenDt = newAlarmGenDt;
    }

    /**
     * <p>[概 要] 警報情報の警報日時識別(発生)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報日時識別(発生)
     */
    public int getGenKeihoDtSbt() {

        return genKeihoDtSbt;
    }

    /**
     * <p>[概 要] 警報情報の警報日時識別(発生)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenKeihoDtSbt 警報日時識別(発生)
     */
    public void setGenKeihoDtSbt(int newGenKeihoDtSbt) {

        genKeihoDtSbt = newGenKeihoDtSbt;
    }

    /**
     * <p>[概 要] 警報情報の発生中画面表示フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中画面表示フラグ
     */
    public int getUdgenScrDispFlg() {

        return udgenScrDispFlg;
    }

    /**
     * <p>[概 要] 警報情報の発生中画面表示フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUdgenScrDispFlg 発生中画面表示フラグ
     */
    public void setUdgenScrDispFlg(int newUdgenScrDispFlg) {

        udgenScrDispFlg = newUdgenScrDispFlg;
    }

    /**
     * <p>[概 要] 警報情報の最新診断グループ識別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新診断グループ識別
     */
    public String getGenShindanG() {

        return genShindanG;
    }

    /**
     * <p>[概 要] テーブル表示用警報情報の最新診断グループ識別を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した最新診断グループ識別を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新診断グループ識別
     */
    public String getTableGenShindanG() {

        //v2_2-22 変更開始
        //if (this.genShindanG != null) {

        //    // 最新診断グループ識別がnull以外なら、"●"を画面上に表示させる
        //    return TEXT_CHECK;
        //}
        if (!comAlarmKindInfo.isShindanFlg()
                && (this.genShindanG != null || this.shindanStateFlag == ShindanStateFlgConstants.DURING)) {
            return TEXT_CHECK;
        }
        return "";
        //v2_2-22 変更終了
    }

    /**
     * <p>[概 要] 最新診断グループ識別を返します。</p>
     * <p>[詳 細] 最新診断グループ識別を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-22 追加</p>
     * @return shindanStateFlg 最新診断グループ識別
     */
    public int getShindanStateFlag(){
        return shindanStateFlag;
    }

    /**
     * <p>[概 要] 診断情報採取状態フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-22 追加</p>
     * @param newShindanStateFlg 診断情報採取状態フラグ
     */
    public void setShindanStateFlag(int newShindanStateFlg) {
        this.shindanStateFlag = newShindanStateFlg;
    }

    //v2_2-22 変更開始
    ///**
    // * <p>[概 要] CSV用警報情報の最新診断グループ識別を返します。</p>
    // * <p>[詳 細] CSV用に編集した最新診断グループ識別を返します。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @return 最新診断グループ識別
    // */
    //public String getCsvGenShindanG() {

        //if (this.genShindanG != null) {

            // 最新診断グループ識別がnull以外なら、"●"を画面上に表示させる
            //return CSV_CHECK;
        //}
        //return "　";
    //}
    /**
     * <p>[概 要] CSV用警報情報の最新診断グループ識別を返します。</p>
     * <p>[詳 細] CSV用に編集した最新診断グループ識別を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新診断グループ識別
     */
    public String getCsvGenShindanG() {
        if (null != genShindanG ){
            switch (shindanStateFlag) {
                // 診断情報採取状態フラグ：3
                case ShindanStateFlgConstants.OTHER :
                    return AbstractGenSttnListAlarmInfo.OTHERHAVE;
                // 診断情報採取状態フラグ：null
                case NullValueConstants.INT_NULL :
                // 診断情報採取状態フラグ：1
                case ShindanStateFlgConstants.DURING :
                // 診断情報採取状態フラグ：2
                case ShindanStateFlgConstants.FINISHED :
                    return AbstractGenSttnListAlarmInfo.CSV_CHECK;
                default :
                    break;
                    
            }
        } else if(shindanStateFlag == ShindanStateFlgConstants.DURING){
            // 診断情報採取状態フラグが「採取中」の場合
            
            return AbstractGenSttnListAlarmInfo.DURING;
        }
        return PaddingCharConstants.DOUBLE_PADDING_CHAR;
    }
    //v2_2-22 変更終了

    /**
     * <p>[概 要] 警報情報の最新診断グループ識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenShindanG 最新診断グループ識別
     */
    public void setGenShindanG(String newGenShindanG) {

        // 発生状況一覧用警報・端子種別設定の診断表示が無しの場合
        if (genComAlarmKindInfo.isShindanFlg()) {

            // 表示無しを設定
            genShindanG = null;
        } else {

            genShindanG = newGenShindanG;
        }

    }

    /**
     * <p>[概 要] ビル入局状態を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v3_1-20 追加</p>
     * @return ビル情報の入局状態
     */
    public int getEnterStat() {
        return enterStat;
    }

    /**
     * <p>[概 要] ビル入局状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v3_1-20 追加</p>
     * @param newEnterStat ビル情報の入局状態
     */
    public void setEnterStat(int newEnterStat) {

        // ＲＥ試験中設定が無し且つお客様端末の場合
        if (genComAlarmKindInfo.isReTestingFlg()) {

            enterStat = NUM_ZERO_ENTER;
        } else {

            enterStat = newEnterStat;
        }
    }

    /**
     * <p>[概 要] テーブル表示用入局状態を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した入局状態を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v3_1-20 追加</p>
     * @return 入局状態
     */
    public String getTableEnterStat() {

        // 入局状態0件以下の場合
        if (this.enterStat <= NUM_ZERO_ENTER) {

            // 空文字を返す
            return "　";
        }
        return TEXT_ONSTAT;
    }

    /**
     * <p>[概 要] CSV出力用入局状態を返します。</p>
     * <p>[詳 細] 画面上のCSV出力用に編集した入局状態を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v3_1-20 追加</p>
     * @return 入局状態
     */
    public String getCsvEnterStat() {

        // 入局状態0件以下の場合
        if (this.enterStat <= NUM_ZERO_ENTER) {

            // 空文字を返す
            return "";
        }
        return AbstractGenSttnListAlarmInfo.CSV_ONSTAT;
    }

    /**
     * <p>[概 要] 警報情報の最新ＲＥ試験中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新ＲＥ試験中フラグ
     */
    public int getNewestResikenFlg() {

        return newestResikenFlg;
    }

    /**
     * <p>[概 要] テーブル表示用最新ＲＥ試験中フラグを返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した最新ＲＥ試験中フラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新ＲＥ試験中フラグ
     */
    public String getTableNewestResikenFlg() {

        // 最新ＲＥ試験中フラグの判定
        if (this.newestResikenFlg == ReSikenFlgConstants.FLAG_ON) {

            // CWK2-0091 MA 追加開始
            if (this.newestManyMaskFlg == ManyMaskFlgConstants.MANY_MASK) {
                // 多発マスク中の場合、空文字を返す
                return "";
            }
            // CWK2-0091 MA 追加終了

            // 最新ＲＥ試験中の場合、"試験中"を返す
            return "　" + TEXT_RESTATE;
        }
        // 最新ＲＥ試験中ではない場合、空文字を返す
        return "";
    }

    /**
     * <p>[概 要] テーブル表示用ＲＥ試験中欄表示内容を返します。</p>
     * <p>[詳 細] 画面上のテーブル追加表示用に編集したＲＥ試験中欄表示内容を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v3_1-20 追加。</p>
     * @return ＲＥ試験中欄表示内容
     */
    public String getTableDispNewestResikenFlg() {

        // 最新ＲＥ試験中フラグの判定
        if (this.newestResikenFlg == ReSikenFlgConstants.FLAG_ON) {

            if (this.newestManyMaskFlg == ManyMaskFlgConstants.MANY_MASK) {
                // 多発マスク中の場合、空文字を返す
                return "";
            }
            // 最新ＲＥ試験中の場合、"●"を返す
            return TEXT_RE;
        }
        // 最新ＲＥ試験中ではない場合、空文字を返す
        return "";
    }

    /**
     * <p>[概 要] CSV用最新ＲＥ試験中フラグを返します。</p>
     * <p>[詳 細] CSV用に編集した最新ＲＥ試験中フラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新ＲＥ試験中フラグ
     */
    public String getCsvNewestResikenFlg() {

        // CWK2-0091 MA 追加開始
        if (this.newestManyMaskFlg == ManyMaskFlgConstants.MANY_MASK) {
            // 多発マスク中の場合、空文字を返す
            return "";
        }
        // CWK2-0091 MA 追加終了

        // 最新ＲＥ試験中フラグの判定
        if (this.newestResikenFlg == ReSikenFlgConstants.FLAG_ON) {

            // 最新ＲＥ試験中の場合、"試験中"を返す
            return TEXT_RESTATE;
        }
        // 最新ＲＥ試験中ではない場合、空文字を返す
        return "";
    }

    /**
     * <p>[概 要] 警報情報の最新ＲＥ試験中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestResikenFlg 最新ＲＥ試験中フラグ
     */
    public void setNewestResikenFlg(int newNewestResikenFlg) {

        // 発生状況一覧用警報・端子種別設定のRE状態（試験中）表示が無しの場合
        if (genComAlarmKindInfo.isReTestingFlg()) {

            // 未試験を設定
            newestResikenFlg = ReSikenFlgConstants.FLAG_OFF;
        } else {

            newestResikenFlg = newNewestResikenFlg;
        }

    }

    /**
     * <p>[概 要] 警報情報の最新停電マスク中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新停電マスク中フラグ
     */
    public int getNewestTidenmskcFlg() {

        return newestTidenmskcFlg;
    }

    /**
     * <p>[概 要] CSV用最新停電マスク中フラグを返します。</p>
     * <p>[詳 細] CSV用に編集した最新停電マスク中フラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新停電マスク中フラグ
     */
    public String getCsvNewestTidenmskcFlg() {

        if (this.newestTidenmskcFlg == TidenMskcFlgConstants.FLG_MASK) {

            // 最新停電マスク中フラグが論理null以外なら、"マスク中"を画面上に表示させる
            return CSV_MASK_POWERFAIL;
        }
        return "";
    }

    /**
     * <p>[概 要] テーブル表示用最新停電マスク中フラグを返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した最新停電マスク中フラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新停電マスク中フラグ
     */
    public String getTableNewestTidenmskcFlg() {

        if (this.newestTidenmskcFlg == TidenMskcFlgConstants.FLG_MASK) {

            // 最新停電マスク中フラグが論理null以外なら、"●"を画面上に表示させる
            return TEXT_MASK_POWERFAIL;
        }
        return "　";
    }

    /**
     * <p>[概 要] 警報情報の最新停電マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestTidenmskcFlg 最新停電マスク中フラグ
     */
    public void setNewestTidenmskcFlg(int newNewestTidenmskcFlg) {

        // 発生状況一覧用警報・端子種別設定のマスク情報（停電）表示が無しの場合
        if (genComAlarmKindInfo.isPowerFailureMskFlg()) {

            // 通常を設定
            newestTidenmskcFlg = TidenMskcFlgConstants.FLG_GENERAL;
        } else {

            newestTidenmskcFlg = newNewestTidenmskcFlg;
        }
    }

    /**
     * <p>[概 要] 警報情報の最新警報マスク中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return alarmFlg
     */
    public int getNewestKeihoMskcFlg() {

        return newestKeihoMskcFlg;
    }

    /**
     * <p>[概 要] CSV用最新警報マスク中フラグを返します。</p>
     * <p>[詳 細] CSV用に編集した最新警報マスク中フラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return alarmFlg
     */
    public String getCsvNewestKeihoMskcFlg() {

        if (this.newestKeihoMskcFlg == KeihoMskcFlgConstants.MASK) {

            // 最新警報マスク中フラグが論理null以外なら、"マスク中"を画面上に表示させる
            return CSV_MASK_ALARAM;
        }
        return "";
    }

    /**
     * <p>[概 要] テーブル表示用最新警報マスク中フラグを返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した最新警報マスク中フラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return alarmFlg
     */
    public String getTableNewestKeihoMskcFlg() {

        if (this.newestKeihoMskcFlg == KeihoMskcFlgConstants.MASK) {

            // 最新警報マスク中フラグが論理null以外なら、"●"を画面上に表示させる
            return TEXT_MASK_ALARAM;
        }
        return "　";
    }

    /**
     * <p>[概 要] 警報情報の最新警報マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestKeihoMskcFlg 最新警報マスク中フラグ
     */
    public void setNewestKeihoMskcFlg(int newNewestKeihoMskcFlg) {

        newestKeihoMskcFlg = newNewestKeihoMskcFlg;
    }

    /**
     * <p>[概 要] 警報情報の最新装置試験中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新装置試験中フラグ
     */
    public int getNewestSikenFlg() {

        return newestSikenFlg;
    }

    /**
     * <p>[概 要] CSV用最新装置試験中フラグを返します。</p>
     * <p>[詳 細] CSV用に編集した最新装置試験中フラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新装置試験中フラグ
     */
    public String getCsvNewestSikenFlg() {

        // 最新装置試験中フラグの判定
        if (this.newestSikenFlg == SikenFlgConstants.FLAG_ON) {

            // CWK2-0091 MA 追加開始
            if (this.newestManyMaskFlg == ManyMaskFlgConstants.MANY_MASK) {
                // 多発マスク中の場合、空文字を返す
                return "";
            }
            // CWK2-0091 MA 追加終了

            // 最新装置試験中の場合、"試験中"を返す
            return TEXT_EQUIP_TEST;
        }
        // 最新装置試験中ではない場合、空文字を返す
        return "";
    }

    /**
     * <p>[概 要] テーブル表示用最新装置試験中フラグを返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した最新装置試験中フラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新装置試験中フラグ
     */
    public String getTableNewestSikenFlg() {

        // 最新装置試験中フラグの判定
        if (this.newestSikenFlg == SikenFlgConstants.FLAG_ON) {

            // CWK2-0091 MA 追加開始
            if (this.newestManyMaskFlg == ManyMaskFlgConstants.MANY_MASK) {
                // 多発マスク中の場合、空文字を返す
                return "";
            }
            // CWK2-0091 MA 追加終了

            // 最新装置試験中の場合、"試験中"を返す
            return "［" + TEXT_EQUIP_TEST + "］" + "　";
        }
        // 最新装置試験中ではない場合、空文字を返す
        return "";
    }

    /**
     * <p>[概 要] テーブル表示用装置試験中欄表示内容を返します。</p>
     * <p>[詳 細] 画面上のテーブル追加表示用に編集した装置試験中表示内容を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v3_1-20 追加</p>
     * @return 装置試験中欄表示内容
     */
    public String getTableDispNewestSikenFlg() {

        // 最新装置試験中フラグの判定
        if (this.newestSikenFlg == SikenFlgConstants.FLAG_ON) {

            if (this.newestManyMaskFlg == ManyMaskFlgConstants.MANY_MASK) {
                // 多発マスク中の場合、空文字を返す
                return "";
            }

            // 最新装置試験中の場合、"●"を返す
            return TEXT_SOTI_TEST;
        }
        // 最新装置試験中ではない場合、空文字を返す
        return "";
    }

    /**
     * <p>[概 要] 警報情報の最新装置試験中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestSikenFlg 最新装置試験中フラグ
     */
    public void setNewestSikenFlg(int newNewestSikenFlg) {

        // 発生状況一覧用警報・端子種別設定の設備状態（試験中）表示が無しの場合
        if (genComAlarmKindInfo.isSikenFlg()) {

            // 未試験を設定
            newestSikenFlg = SikenFlgConstants.FLAG_OFF;
        } else {

            newestSikenFlg = newNewestSikenFlg;
        }
    }

    /**
     * <p>[概 要] 警報情報の最新新設中試験モードフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新新設中試験モードフラグ
     */
    public int getNewestSinsetuFlg() {

        return newestSinsetuFlg;
    }

    /**
     * <p>[概 要] CSV用新設中試験モードフラグを返します。</p>
     * <p>[詳 細] CSV用に編集した新設中試験モードフラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中試験モードフラグ
     */
    public String getCsvNewestSinsetuFlg() {

        // 最新新設中試験モードフラグの判定
        if (this.newestSinsetuFlg == SinsetuFlgConstants.FLAG_ON) {

            // CWK2-0091 MA 追加開始
            if (this.newestManyMaskFlg == ManyMaskFlgConstants.MANY_MASK) {
                // 多発マスク中の場合、空文字を返す
                return "";
            }
            // CWK2-0091 MA 追加終了

            // 最新新設中試験モードフラグの場合、"新設中"を返す
            return TEXT_EQUIP_SINSETU;
        }
        // 最新新設中試験モードフラグではない場合、空文字を返す
        return "";
    }

    /**
     * <p>[概 要] テーブル表示用新設中試験モードフラグを返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した新設中試験モードフラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中試験モードフラグ
     */
    public String getTableNewestSinsetuFlg() {

        // 最新新設中試験モードフラグの判定
        if (this.newestSinsetuFlg == SinsetuFlgConstants.FLAG_ON) {

            // CWK2-0091 MA 追加開始
            if (this.newestManyMaskFlg == ManyMaskFlgConstants.MANY_MASK) {
                // 多発マスク中の場合、空文字を返す
                return "";
            }
            // CWK2-0091 MA 追加終了

            // 最新新設中試験モードフラグの場合、"新設中"を返す
            return "［" + TEXT_EQUIP_SINSETU + "］" + "　";
        }
        // 最新新設中試験モードフラグではない場合、空文字を返す
        return "";
    }

    /**
     * <p>[概 要] 警報情報の最新新設中試験モードフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestSinsetuFlg 最新新設中試験モードフラグ
     */
    public void setNewestSinsetuFlg(int newNewestSinsetuFlg) {

        // 発生状況一覧用警報・端子種別設定の設備状態（新設中）表示が無しの場合
        if (genComAlarmKindInfo.isSinsetuFlg()) {

            // 新設中以外を設定
            newestSinsetuFlg = SinsetuFlgConstants.FLAG_OFF;
        } else {

            newestSinsetuFlg = newNewestSinsetuFlg;
        }
    }

    /**
     * <p>[概 要] 警報情報の最新対応中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新対応中フラグ
     */
    public int getNewestTaiocyuFlg() {

        return newestTaiocyuFlg;
    }

    /**
     * <p>[概 要] 警報情報の最新対応中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestTaiocyuFlg 最新対応中フラグ
     */
    public void setNewestTaiocyuFlg(int newNewestTaiocyuFlg) {

        // 発生状況一覧用警報・端子種別設定の設備状態（対応有り）表示が無しの場合
        if (genComAlarmKindInfo.isTaiocyuFlg()) {

            // 対応前を設定
            newestTaiocyuFlg = TaiocyuFlgConstants.FLG_BEFORE;
        } else {

            newestTaiocyuFlg = newNewestTaiocyuFlg;
        }
    }

    /**
     * <p>[概 要] 警報情報の最新遠隔試験中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新遠隔試験中フラグ
     */
    public int getNewestEnsikenFlg() {

        return newestEnsikenFlg;
    }

    /**
     * <p>[概 要] CSV用最新遠隔試験中フラグを返します。</p>
     * <p>[詳 細] CSV用に編集した最新遠隔試験中フラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新遠隔試験中フラグ
     */
    public String getCsvNewestEnsikenFlg() {

        if (this.newestEnsikenFlg == EnsikenFlgConstants.FLG_TEST) {

            // 最新遠隔試験中フラグが論理null以外なら、"マスク中"を画面上に表示させる
            return CSV_MASK_REMOTE;
        }
        return "";
    }

    /**
     * <p>[概 要] テーブル表示用最新遠隔試験中フラグを返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した最新遠隔試験中フラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新遠隔試験中フラグ
     */
    public String getTableNewestEnsikenFlg() {

        if (this.newestEnsikenFlg == EnsikenFlgConstants.FLG_TEST) {

            // 最新遠隔試験中フラグが論理null以外なら、"●"を画面上に表示させる
            return TEXT_MASK_REMOTE;
        }
        return "　";
    }

    /**
     * <p>[概 要] 警報情報の最新遠隔試験中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestEnsikenFlg 最新遠隔試験中フラグ
     */
    public void setNewestEnsikenFlg(int newNewestEnsikenFlg) {

        // 発生状況一覧用警報・端子種別設定のマスク情報（遠試）表示が無しの場合
        if (genComAlarmKindInfo.isEnsikenMskFlg()) {

            // 遠隔試験無しを設定
            newestEnsikenFlg = EnsikenFlgConstants.FLG_NON_TEST;
        } else {

            newestEnsikenFlg = newNewestEnsikenFlg;
        }
    }

    /**
     * <p>[概 要] 警報情報の最新多発警報マスク中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新多発警報マスク中フラグ
     */
    public int getNewestManyMaskFlg() {

        return newestManyMaskFlg;
    }

    /**
     * <p>[概 要] CSV用最新多発警報マスク中フラグを返します。</p>
     * <p>[詳 細] CSV用に編集した最新多発警報マスク中フラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新多発警報マスク中フラグ
     */
    public String getCsvNewestManyMaskFlg() {

        if (this.newestManyMaskFlg == ManyMaskFlgConstants.MANY_MASK) {

            // 最新多発警報マスク中フラグが論理null以外なら、"マスク中"を画面上に表示させる
            return CSV_MASK_MANY;
        }
        return "";
    }

    /**
     * <p>[概 要] テーブル表示用最新多発警報マスク中フラグを返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した最新多発警報マスク中フラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新多発警報マスク中フラグ
     */
    public String getTableNewestManyMaskFlg() {

        if (this.newestManyMaskFlg == ManyMaskFlgConstants.MANY_MASK) {

            // 最新多発警報マスク中フラグが論理null以外なら、"●"を画面上に表示させる
            return TEXT_MASK_MANY;
        }
        return "　";
    }

    /**
     * <p>[概 要] 警報情報の最新多発警報マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestManyMaskFlg 最新多発警報マスク中フラグ
     */
    public void setNewestManyMaskFlg(int newNewestManyMaskFlg) {

        // 発生状況一覧用警報・端子種別設定のマスク情報（多発）表示が無しの場合
        if (genComAlarmKindInfo.isManyMskFlg()) {

            // マスク無しを設定
            newestManyMaskFlg = ManyMaskFlgConstants.NOT_MANY_MASK;
        } else {

            newestManyMaskFlg = newNewestManyMaskFlg;
        }
    }

    /**
     * <p>[概 要] 警報情報の監視装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ
     */
    public String getSotiId() {

        return sotiId;
    }

    /**
     * <p>[概 要] 警報情報の監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ＩＤ
     */
    public void setSotiId(String newSotiId) {

        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 警報情報の設置フロアＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロアＣＤ
     */
    public int getFloorCd() {

        return floorCd;
    }

    /**
     * <p>[概 要] 警報情報の設置フロアＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorCd 設置フロアＣＤ
     */
    public void setFloorCd(int newFloorCd) {

        floorCd = newFloorCd;
    }

    /**
     * <p>[概 要] 警報情報の最新設置フロア名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新設置フロア名称
     */
    public String getNewestFloorNm() {

        return newestFloorNm;
    }

    /**
     * <p>[概 要] CSV用最新設置フロア名称を返します。</p>
     * <p>[詳 細] CSV用に編集した最新設置フロア名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新設置フロア名称
     */
    public String getCsvNewestFloorNm() {

        if (this.newestFloorNm == null) {

            // 最新設置フロア名称がnullの場合は"？"でパディングして返す
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_FLOOR_NM);
        }
        return newestFloorNm;
    }

    /**
     * <p>[概 要] テーブル表示用最新設置フロア名称を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した最新設置フロア名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新設置フロア名称
     */
    public String getTableNewestFloorNm() {

        if (this.newestFloorNm == null) {

            // 最新設置フロア名称がnullの場合は"？"でパディングして返す
            return "　" + StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_FLOOR_NM);
        }
        return "　" + newestFloorNm;
    }

    /**
     * <p>[概 要] 警報情報の最新設置フロア名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestFloorNm 最新設置フロア名称
     */
    public void setNewestFloorNm(String newNewestFloorNm) {

            newestFloorNm = newNewestFloorNm;
    }

    /**
     * <p>[概 要] 警報情報の最新Ｍ系異常中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新Ｍ系異常中フラグ
     */
    public int getNewestMTroublecFlg() {

        return newestMTroublecFlg;
    }

    /**
     * <p>[概 要] CSV用最新Ｍ系異常中フラグを返します。</p>
     * <p>[詳 細] CSV用に編集した最新Ｍ系異常中フラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新Ｍ系異常中フラグ
     */
    public String getCsvNewestMTroublecFlg() {

        // 最新Ｍ系異常中フラグの判定
        if (this.newestMTroublecFlg == MainDuringTrblFlagConstants.TROUBLE) {

            // CWK2-0091 MA 追加開始
            if (this.newestManyMaskFlg == ManyMaskFlgConstants.MANY_MASK) {
                // 多発マスク中の場合、空文字を返す
                return "";
            }
            // CWK2-0091 MA 追加終了

            // Ｍ系異常の場合、"Ｍ系異常"を返す
            return TEXT_MTRBL;
        }
        // Ｍ系異常ではない場合、空文字を返す
        return "";
    }

    /**
     * <p>[概 要] テーブル表示用最新Ｍ系異常中フラグを返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した最新Ｍ系異常中フラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新Ｍ系異常中フラグ
     */
    public String getTableNewestMTroublecFlg() {

        // 最新Ｍ系異常中フラグの判定
        if (this.newestMTroublecFlg == MainDuringTrblFlagConstants.TROUBLE) {

            // CWK2-0091 MA 追加開始
            if (this.newestManyMaskFlg == ManyMaskFlgConstants.MANY_MASK) {
                // 多発マスク中の場合、空文字を返す
                return "";
            }
            // CWK2-0091 MA 追加終了

            // Ｍ系異常の場合、"Ｍ系異常"を返す
            return "　" + TEXT_MTRBL;
        //v3_1-43 変更開始
        //}
        } else if (this.newestMTroublecFlg == MainDuringTrblFlagConstants.BKUP_MONITORING) {
            return TEXT_BKUP;
        }
        //v3_1-43 変更終了

        // Ｍ系異常ではない場合、空文字を返す
        return "";
    }

    /**
     * <p>[概 要] 警報情報の最新Ｍ系異常中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestMTroublecFlg 最新Ｍ系異常中フラグ
     */
    public void setNewestMTroublecFlg(int newNewestMTroublecFlg) {

        newestMTroublecFlg = newNewestMTroublecFlg;
    }

    /**
     * <p>[概 要] 警報情報の機器品名ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機器品名ＣＤ
     */
    public long getKikiCd() {

        return kikiCd;
    }

    /**
     * <p>[概 要] 警報情報の機器品名ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKikiCd 機器品名ＣＤ
     */
    public void setKikiCd(long newKikiCd) {

        kikiCd = newKikiCd;
    }

    /**
     * <p>[概 要] 警報情報の最新監視装置名称（共通）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備名称（共通）
     */
    public String getNewestSotNm1() {

        return newestSotNm1;
    }

    /**
     * <p>[概 要] CSV用最新監視装置名称（共通）を返します。</p>
     * <p>[詳 細] CSV用に編集した最新監視装置名称（共通）を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新監視装置名称（共通）
     */
    public String getCsvNewestSotNm1() {

        if (this.newestSotNm1 == null) {

            // 最新監視装置名称(共有)がnullの場合は"？"でパディングして返す
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_SOT_NM1);
        }
        // 半角スペースでパディングして返す
        return newestSotNm1;
    }

    /**
     * <p>[概 要] テーブル表示用最新監視装置名称（共通）を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した最新監視装置名称（共通）を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新監視装置名称（共通）
     */
    public String getTableNewestSotNm1() {

        if (this.newestSotNm1 == null) {

            // 最新監視装置名称(共有)がnullの場合は"？"でパディングして返す
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_SOT_NM1)
                  + StringUtil.rightPadding("", PaddingCharConstants.PADDING_CHAR, EQUIP_SPACE);
        }
        // 半角スペースでパディングして返す
        return StringUtil.rightPadding(this.newestSotNm1, PaddingCharConstants.PADDING_CHAR, LEN_SOT_NM1 + EQUIP_SPACE);
    }

    /**
     * <p>[概 要] 警報情報の最新監視装置名称（共通）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestSotNm1 最新監視装置名称（共通）
     */
    public void setNewestSotNm1(String newNewestSotNm1) {

        newestSotNm1 = newNewestSotNm1;
    }

    /**
     * <p>[概 要] 警報情報の最新監視装置名称（個別）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新監視装置名称（個別）
     */
    public String getNewestSotNm2() {

        return newestSotNm2;
    }

    /**
     * <p>[概 要] 警報情報のCSV用最新監視装置名称（個別）を返します。</p>
     * <p>[詳 細] CSV用に編集した最新監視装置名称（個別）を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新監視装置名称（個別）
     */
    public String getCsvNewestSotNm2() {

        if (this.newestSotNm2 == null) {

            // 最新監視装置名称(共有)がnullの場合は、全角のハイフォンを返す
            return  PaddingCharConstants.DOUBLE_HYPHEN;
        }
        // 半角スペースでパディングして返す
        return newestSotNm2;
    }

    /**
     * <p>[概 要] 警報情報のテーブル表示用最新監視装置名称（個別）を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した最新監視装置名称（個別）を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新監視装置名称（個別）
     */
    public String getTableNewestSotNm2() {

        if (this.newestSotNm2 == null) {
            // 最新監視装置名称(個別)がnullの場合は、全角のハイフォンを返す
            return PaddingCharConstants.DOUBLE_HYPHEN;
        }
        // 半角スペースでパディングして返す
        return StringUtil.rightPadding(this.newestSotNm2, PaddingCharConstants.PADDING_CHAR, LEN_SOT_NM2);
    }

    /**
     * <p>[概 要] 警報情報の最新監視装置名称（個別）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestSotNm2 最新監視装置名称（個別）
     */
    public void setNewestSotNm2(String newNewestSotNm2) {

        newestSotNm2 = newNewestSotNm2;
    }

    /**
     * <p>[概 要] 警報情報の最新号器を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新号器
     */
    public int getNewestGoki() {

        return newestGoki;
    }

    /**
     * <p>[概 要] CSV用最新号器を返します。</p>
     * <p>[詳 細] CSV用に編集した最新号器を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新号器
     */
    public String getCsvNewestGoki() {

        if (this.newestGoki == NullValueConstants.INT_NULL) {
            // 最新号器がnullの場合は"？"でパディングして返す
            return StringUtil.leftPadding("", PaddingCharConstants.SINGLE_QUEST, LEN_GOKI);
        }
        // 半角スペースでパディングして返す
        return String.valueOf(this.newestGoki);
    }

    /**
     * <p>[概 要] テーブル表示用最新号器を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した最新号器を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新号器
     */
    public String getTableNewestGoki() {

        if (this.newestGoki == NullValueConstants.INT_NULL) {
            // 最新号器がnullの場合は"？"でパディングして返す
            return StringUtil.leftPadding("", PaddingCharConstants.SINGLE_QUEST, LEN_GOKI);
        }
        // 半角スペースでパディングして返す
        return StringUtil.leftPadding(String.valueOf(this.newestGoki), PaddingCharConstants.PADDING_CHAR, LEN_GOKI);
    }

    /**
     * <p>[概 要] 警報情報の最新号器を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestGoki 最新号器
     */
    public void setNewestGoki(int newNewestGoki) {

        newestGoki = newNewestGoki;
    }

    /**
     * <p>[概 要] 警報情報の最新ユニット数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新ユニット数
     */
    public int getNewestUnitSu() {

        return newestUnitSu;
    }

    /**
     * <p>[概 要] CSV用警報情報の最新ユニット数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新ユニット数
     */
    public String getCsvNewestUnitSu() {

        if (this.newestUnitSu == NullValueConstants.INT_NULL) {
            // 最新ユニット数がnullの場合は""空文字を返す
            return "";
        }
        return String.valueOf(newestUnitSu);
    }

    /**
     * <p>[概 要] 警報情報の最新ユニット数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestUnitSu 最新ユニット数
     */
    public void setNewestUnitSu(int newNewestUnitSu) {

        newestUnitSu = newNewestUnitSu;
    }

    /**
     * <p>[概 要] 警報情報の監視設備資産管理会社ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視設備資産管理会社ＣＤ
     */
    public int getSSisnkaiCd() {

        return sSisnkaiCd;
    }

    /**
     * <p>[概 要] 警報情報の監視設備資産管理会社ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSSisnkaiCd 監視設備資産管理会社ＣＤ
     */
    public void setSSisnkaiCd(int newSSisnkaiCd) {

        sSisnkaiCd = newSSisnkaiCd;
    }

    /**
     * <p>[概 要] 警報情報の最新監視設備資産管理会社名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新監視設備資産管理会社名称
     */
    public String getNewestSSisnkaiNm() {

        return newestSSisnkaiNm;
    }

    /**
     * <p>[概 要] CSV用最新監視設備資産管理会社名称を返します。</p>
     * <p>[詳 細] CSV用に編集した最新監視設備資産管理会社名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新監視設備資産管理会社名称
     */
    public String getCsvNewestSSisnkaiNm() {

        if (this.newestSSisnkaiNm == null) {

            // 最新監視設備資産管理会社名称がnullの場合は"？"でパディングして返す
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_SETUBISISNKAI_NM);
        }

        return newestSSisnkaiNm;
    }

    /**
     * <p>[概 要] テーブル表示用最新監視設備資産管理会社名称を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した最新監視設備資産管理会社名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新監視設備資産管理会社名称
     */
    public String getTableNewestSSisnkaiNm() {

        if (this.newestSSisnkaiNm == null) {

            // 最新監視設備資産管理会社名称がnullの場合は"？"でパディングして返す
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_SETUBISISNKAI_NM);
        }
        // 半角スペースでパディングして返す
        return StringUtil.rightPadding(this.newestSSisnkaiNm, PaddingCharConstants.PADDING_CHAR, LEN_SETUBISISNKAI_NM);
    }

    /**
     * <p>[概 要] 警報情報の最新監視設備資産管理会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestSSisnkaiNm 最新監視設備資産管理会社名称
     */
    public void setSSisnkaiNm(String newNewestSSisnkaiNm) {

        newestSSisnkaiNm = newNewestSSisnkaiNm;
    }

    /**
     * <p>[概 要] 警報情報の資産管理事業所ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所ＣＤ
     */
    public int getSisnjgshCd() {

        return sisnjgshCd;
    }

    /**
     * <p>[概 要] 警報情報の資産管理事業所ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshCd 資産管理事業所ＣＤ
     */
    public void setSisnjgshCd(int newSisnjgshCd) {

        sisnjgshCd = newSisnjgshCd;
    }

    /**
     * <p>[概 要] 警報情報の最新資産管理事業所名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新資産管理事業所名称
     */
    public String getNewestSisnjgshNm() {

        return newestSisnjgshNm;
    }

    /**
     * <p>[概 要] CSV用最新資産管理事業所名称を返します。</p>
     * <p>[詳 細] CSV用に編集した最新資産管理事業所名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新資産管理事業所名称
     */
    public String getCsvNewestSisnjgshNm() {

        if (this.newestSisnjgshNm == null) {
            // 最新資産管理会社名称がnullの場合は"？"でパディングして返す
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_SETUBISISNJIGYO_NM);
        }

        // 半角スペースでパディングして返す
        return newestSisnjgshNm;
    }

    /**
     * <p>[概 要] テーブル表示用最新資産管理事業所名称を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した最新資産管理事業所名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新資産管理事業所名称
     */
    public String getTableNewestSisnjgshNm() {

        if (this.newestSisnjgshNm == null) {
            // 最新資産管理会社名称がnullの場合は"？"でパディングして返す
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_SETUBISISNJIGYO_NM);
        }

        // 半角スペースでパディングして返す
        return StringUtil.rightPadding(this.newestSisnjgshNm,
                                        PaddingCharConstants.PADDING_CHAR,
                                        LEN_SETUBISISNJIGYO_NM);
    }

    /**
     * <p>[概 要] 警報情報の最新資産管理事業所名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestSisnjgshNm 最新資産管理事業所名称
     */
    public void setNewestSisnjgshNm(String newNewestSisnjgshNm) {

        newestSisnjgshNm = newNewestSisnjgshNm;
    }

    /**
     * <p>[概 要] 発生警報日時を表示用に編集した文字列を返します。</p>
     * <p>[詳 細] 発生警報日時の表示用文字列を取得する場合に呼び出されます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dateString 日付文字列
     * @return 表示用に編集した日付文字列(MM/dd HH:mm:ssの形式または(MM/dd HH:mm:ss))
     */
    private String getEditGenDate(Date dateString) {

        // 画面表示用日付けフォーマット設定
        //v2_2-15 変更行
        //StringBuffer sb = new StringBuffer(TextHelper.formatDate(dateString));
        StringBuffer sb = new StringBuffer(TextHelper.formatDate2(dateString));

        // 警報日時識別(発生)の判定
        if (genKeihoDtSbt == KeihoDtSbtFlgConstants.INIT_INFO) {
            // 初期情報の場合
            // ()で括る
            sb.insert(0, "(").append(")");
        }
        return sb.toString();
    }

    /**
     * <p>[概 要] 最新設定値識別CD1を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新設定値識別CD1
     */
    public abstract int getNewestSetteisbtCd1();

    /**
     * <p>[概 要] 最新時間しきい値1設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新時間しきい値1設定値
     */
    public abstract int getNewestTm1Value();

    /**
     * <p>[概 要] 最新設定値識別CD2を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新設定値識別CD2
     */
    public abstract int getNewestSetteisbtCd2();

    /**
     * <p>[概 要] 最新時間しきい値2設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新時間しきい値2設定値
     */
    public abstract int getNewestTm2Value();

    /**
     * <p>[概 要] 警報情報の発生計測値情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生計測値情報
     */
    public abstract List getGenMeasValInfoList();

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
        // 特定作業中フラグ
        sb.append(", tokuteiOnFlg = ");
        sb.append(tokuteiOnFlg);
        // エンジン有無
        sb.append(", engFlag = ");
        sb.append(engFlag);
        // 発生警報ＩＤ
        sb.append(", genId = ");
        sb.append(genId);
        // 復旧警報ＩＤ
        sb.append(", restId = ");
        sb.append(restId);
        // Ｍ系・簡易ＲＥ識別フラグ
        sb.append(", mbFlg = ");
        sb.append(mbFlg);
        // 発生・復旧識別
        sb.append(", genRestDisting = ");
        sb.append(genRestDisting);
        // 警報内容ＣＤ
        sb.append(", keihouCd = ");
        sb.append(keihouCd);
        // 最新警報内容名称
        sb.append(", newestKeihouNm = ");
        sb.append(newestKeihouNm);
        // 警報種別ＣＤ
        sb.append(", keihousbtCd = ");
        sb.append(keihousbtCd);
        // 最新警報種別名称
        sb.append(", newestKeihousbtNm = ");
        sb.append(newestKeihousbtNm);
        // 警報識別ＣＤ
        sb.append(", keihoSibtCd = ");
        sb.append(keihoSibtCd);
        // 警報識別詳細ＣＤ
        sb.append(", keihoSistCd = ");
        sb.append(keihoSistCd);
        // 対応分類ＣＤ
        sb.append(", taioubunruiCd = ");
        sb.append(taioubunruiCd);
        // 最新対応分類名称
        sb.append(", newestTaioubunruiNm = ");
        sb.append(newestTaioubunruiNm);
        // 共有フラグ
        sb.append(", kyoyuFlg = ");
        sb.append(kyoyuFlg);
        // 設備Ｉ／Ｆ種別
        sb.append(", sotiIfCd = ");
        sb.append(sotiIfCd);
        // 警報発生日時
        sb.append(", alarmGenDt = ");
        sb.append(alarmGenDt);
        // 警報日時識別(発生)
        sb.append(", keihodtSbt = ");
        sb.append(genKeihoDtSbt);
        // 発生中画面表示フラグ
        sb.append(", genTableDispFlg = ");
        sb.append(udgenScrDispFlg);
        // 診断グループ識別(発生)
        sb.append(", genShindanG = ");
        sb.append(genShindanG);
        // 最新ＲＥ試験中フラグ
        sb.append(", newestResikenFlg = ");
        sb.append(newestResikenFlg);
        // 最新停電マスク中フラグ
        sb.append(", newestTidenmskcFlg = ");
        sb.append(newestTidenmskcFlg);
        // 最新警報マスク中フラグ
        sb.append(", newestKeihoMskcFlg = ");
        sb.append(newestKeihoMskcFlg);
        // 最新装置試験中フラグ
        sb.append(", newestSikenFlg = ");
        sb.append(newestSikenFlg);
        // 最新新設中試験モードフラグ
        sb.append(", newestSinsetuFlg = ");
        sb.append(newestSinsetuFlg);
        // 最新対応中フラグ
        sb.append(", newestTaiocyuFlg = ");
        sb.append(newestTaiocyuFlg);
        // 最新遠隔試験中フラグ
        sb.append(", newestEnsikenFlg = ");
        sb.append(newestEnsikenFlg);
        // 最新多発警報マスク中フラグ
        sb.append(", newestManyMaskFlg = ");
        sb.append(newestManyMaskFlg);
        // 監視装置ＩＤ
        sb.append(", sotiId = ");
        sb.append(sotiId);
        // 設置フロアＣＤ
        sb.append(", floorCd = ");
        sb.append(floorCd);
        // 最新設置フロア名称
        sb.append(", newestFloorNm = ");
        sb.append(newestFloorNm);
        // 最新Ｍ系異常
        sb.append(", newestMTroublecFlg = ");
        sb.append(newestMTroublecFlg);
        // 機器品名ＣＤ
        sb.append(", kikiCd = ");
        sb.append(kikiCd);
        // 最新監視装置名称（共通）
        sb.append(", newestSotNm1 = ");
        sb.append(newestSotNm1);
        // 最新監視装置設備名称（個別）
        sb.append(", newestSotNm2 = ");
        sb.append(newestSotNm2);
        // 最新号器
        sb.append(", newestGoki = ");
        sb.append(newestGoki);
        // 最新ユニット数
        sb.append(", newestUnitSu = ");
        sb.append(newestUnitSu);
        // 監視設備資産管理会社ＣＤ
        sb.append(", sSisnkaiCd = ");
        sb.append(sSisnkaiCd);
        // 最新監視設備資産管理会社名称
        sb.append(", newestSSisnkaiNm = ");
        sb.append(newestSSisnkaiNm);
        // 資産管理事業所ＣＤ
        sb.append(", sisnjgshCd = ");
        sb.append(sisnjgshCd);
        // 最新資産管理事業所名称
        sb.append(", newestSisnjgshNm = ");
        sb.append(newestSisnjgshNm);
        //v2_2-22 追加開始
        // 診断情報採取状態フラグ
        sb.append(", shindanStateFlg = ");
        sb.append(this.shindanStateFlag);
        //v2_2-22 追加終了

        return sb.toString();
    }
}

/*
 * $Log: AbstractGenSttnListAlarmInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */