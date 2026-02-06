package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttndetail;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.SingleSpaceReplace;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.TextHelper;
import jp.co.ntt_f.ops.common.constants.EnsikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoDtSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.KyoyuFlgConstants;
import jp.co.ntt_f.ops.common.constants.MainDuringTrblFlagConstants;
import jp.co.ntt_f.ops.common.constants.ManyMaskFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.ntt_f.ops.common.constants.ReSikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.SikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.SinsetuFlgConstants;
//v2_2-22追加行
import jp.co.ntt_f.ops.common.constants.ShindanStateFlgConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskcFlgConstants;

/**
 * <p>[概 要] ビル状況詳細画面の警報情報保持クラスです。</p>
 * <p>[詳 細] 警報キャッシュから取得したビル状況詳細画面で扱う情報を保持します。</p>
 * <p>[備 考] データアクセサメソッドのみのクラスです。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/07/04 CWK2-0204 PT2 対応。
 *            2006/10/20 CWK2-0091 MA  対応。
 *            2007/1/09 v2_2-15,22 変更</p>
 * <p>Copyright(c) 2005,2006,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 辻本 雅章
 * @author 2006/07/04 原口 雅則 CWK2-0204 PT2 バグ修正
 * @author 2006/10/20 原口 雅則 CWK2-0091 MA  バグ修正
 * @author 2007/1/09 田中 久夫 v2_2-15,22変更
 */
public final class BilSttnDetailAlarmInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BilSttnDetailAlarmInfo.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * ビル状況詳細用の警報・端子種別設定です。
     */
    private BilSttnDetailComAlarmKindInfo alarmKindInfo
            = BilSttnDetailComAlarmKindInfo.getInstance();

    /**
     * 設置フロア名称の文字列長です。
     */
    private static final int LEN_FLOOR_NM = 10;

    /**
     * 設備名称(共有)(監視装置名称(共有))の文字列長です。
     */
    private static final int LEN_SOT_NM1 = 30;

    /**
     * 号器の文字列長です。
     */
    private static final int LEN_GOKI = 4;

    /**
     * 資産管理会社名称の文字列長です。
     */
    private static final int LEN_SISNKAI_NM = 40;

    /**
     * 資産管理事業所名称の文字列長です。
     */
    private static final int LEN_SETUBISISNJIGYO_NM = 40;

    /**
     * 警報種別名称の文字列長です。
     */
    private static final int LEN_KEIHOUSBT_NM = 10;

    /**
     * 最新警報内容名称の文字列長です。
     */
    private static final int LEN_KEIHOU_NM = 30;

    /**
     * 対応分類名称の文字列長です。
     */
    private static final int LEN_TAIOUBUNRUI_NM = 30;

    /**
     * 警報発生日時の最大文字列長です。
     */
    //v2_2-15変更行
    //private static final int LEN_ALARM_GEN_DT = 13;
    private static final int LEN_ALARM_GEN_DT = 16;
    /**
     * 警報種別・発生日時の画面表示用にあける半角スペースの数です。
     */
    //v2_2-15変更行
    //private static final int ALARM_SPACE = 10;
    private static final int ALARM_SPACE = 7;
    /**
     * 設備・号器の画面表示用にあける半角スペースの数です。
     */
    private static final int EQUIP_SPACE = 6;

    /**
     * RE状態(装置試験中フラグ)の画面表示文字列です。
     */
    private static final String TEXT_RESTATE = "試験中";

    /**
     * ＲＥ状態(Ｍ系異常)の画面表示文字列です。
     */
    private static final String TEXT_MTRBL = "Ｍ系異常";

    /**
     * 診断テキストです。
     */
    private static final String TEXT_CHECK = "●";
    //v2_2-22 追加開始
    /**
     * 診断の「採取中」状態の文字列です。
     */
    private static final String DURING = "採取中";

    /**
     * 診断の「他装置診断有」状態の文字列です。
     */
    private static final String OTHERHAVE = "他装置有";

    /**
     * 診断情報採取状態フラグです。
     */
    private int shindanStateFlag = NullValueConstants.INT_NULL;

    //v2_2-22 追加終了
    /**
     * マスク情報（警報）です。
     */
    private static final String TEXT_MASK_ALARAM = "●";

    /**
     * マスク情報（停電）です。
     */
    private static final String TEXT_MASK_POWERFAIL = "●";

    /**
     * マスク情報（多発）です。
     */
    private static final String TEXT_MASK_MANY = "●";

    /**
     * マスク情報（遠試）です。
     */
    private static final String TEXT_MASK_REMOTE = "●";

    /**
     * 設備状態(試験中)テキストです（テーブル、XML用）。
     */
    private static final String TEXT_EQUIP_TEST = "［試験中］　";

    /**
     * 設備状態(試験中)テキストです（CSV用）。
     */
    private static final String TEXT_EQUIP_TEST_CSV = "試験中";

    /**
     * 設備状態(新設中)テキストです（テーブル、XML用）。
     */
    private static final String TEXT_EQUIP_SINSETU = "［新設中］　";

    /**
     * 設備状態(新設中)テキストです（CSV用）。
     */
    private static final String TEXT_EQUIP_SINSETU_CSV = "新設中";

    /**
     * 「有」状態です。
     */
    private static final String ON_CHECK = "有";

    /**
     * 「無」状態です。
     */
    private static final String OFF_CHECK = "";

    /**
     * 共有フラグテキストです。
     */
    private static final String TEXT_COMMON_FLG = "（共有）";

    /**
     * マスク中であることを示す文字列です（CSV用）。
     */
    private static final String TEXT_MASK_CSV = "マスク中";

    /**
     * マスク中でないことを示す文字列です（CSV用）。
     */
    private static final String TEXT_NOT_MASK_CSV = "";

    ///////////////// 警報情報パラメータ定義 /////////////////
    /**
     * 警報キャッシュ発生警報IDです。
     */
    private long genId = NullValueConstants.LONG_NULL;

    /**
     * 警報キャッシュ復旧警報IDです。
     */
    private long restId = NullValueConstants.LONG_NULL;

    /**
     * Ｍ系・簡易ＲＥ識別フラグです。
     */
    private int mbFlg = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ発生・復旧識別です。
     */
    private int genRestDisting = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ警報内容CDです。
     */
    private int keihouCd = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ最新警報内容名称です。
     */
    private String newestKeihouNm = null;

    /**
     * 警報キャッシュ警報種別CDです。
     */
    private int keihousbtCd = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ最新警報種別名称です。
     */
    private String newestKeihousbtNm = null;

    /**
     * 地気端子種別CDです。
     */
    private int tikitansisbtCd = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ警報識別CDです。
     */
    private int keihoSibtCd = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ警報識別詳細CDです。
     */
    private int keihoSibtDetailCd = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ対応分類CDです。
     */
    private int taioubunruiCd = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ最新対応分類名称です。
     */
    private String newestTaioubunruiNm = null;

    /**
     * 共有フラグです。
     */
    private int kyoyuFlg = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ設備I/F種別です。
     */
    private int sotiIfCd = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ警報発生日時です。
     */
    private Date alarmGenDt = null;

    /**
     * 警報キャッシュ警報日時識別(発生)です。
     */
    private int genKeihoDtSbt = NullValueConstants.INT_NULL;

    /**
     * 発生中画面表示フラグです。
     */
    private int udgenScrDispFlg = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ診断グループ識別(発生)です。
     */
    private String genGenShindanG = null;

    /**
     * 最新ＲＥ試験中フラグです。
     */
    private int newestResikenFlg = NullValueConstants.INT_NULL;

    /**
     * 最新停電マスク中フラグです。
     */
    private int newestTidenmskcFlg = NullValueConstants.INT_NULL;

    /**
     * 最新警報マスク中フラグです。
     */
    private int newestKeihoMskcFlg = NullValueConstants.INT_NULL;

    /**
     * 最新新設中試験モードフラグです。
     */
    private int newestSinsetuFlg = NullValueConstants.INT_NULL;

    /**
     * 最新対応中フラグです。
     */
    private int newestTaiocyuFlg = NullValueConstants.INT_NULL;

    /**
     * 最新遠隔試験中フラグです。
     */
    private int newestEnsikenFlg = NullValueConstants.INT_NULL;

    /**
     * 最新多発警報マスク中フラグです。
     */
    private int newestManyMaskFlg = NullValueConstants.INT_NULL;

    /**
     * 最新装置試験中フラグです。
     */
    private int newestSikenFlg = NullValueConstants.INT_NULL;

    /**
     * 警報情報の最新設定値識別CD1です。
     */
    private int newestSetteisbtCd1 = NullValueConstants.INT_NULL;

    /**
     * 警報情報の最新時間しきい値1設定値です。
     */
    private int newestTm1Value = NullValueConstants.INT_NULL;

    /**
     * 警報情報の最新設定値識別CD2です。
     */
    private int newestSetteisbtCd2 = NullValueConstants.INT_NULL;

    /**
     * 警報情報の最新時間しきい値2設定値です。
     */
    private int newestTm2Value = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ監視装置IDです。
     */
    private String sotId = null;

    /**
     * 警報キャッシュ設置フロアCDです。
     */
    private int floorCd = NullValueConstants.INT_NULL;

    /**
     * 最新設置フロア名称です。
     */
    private String newestFloorNm = null;

    /**
     * 最新Ｍ系異常です。
     */
    private int newestMTroublecFlg = NullValueConstants.INT_NULL;

    /**
     * 警報キャッシュ設備状態情報の機器品名CDです。
     */
    private long kikiCd = NullValueConstants.LONG_NULL;

    /**
     * 最新監視装置名称（共通）です。
     */
    private String newestSotNm1 = null;

    /**
     * 最新監視装置名称（個別）です。
     */
    private String newestSotNm2 = null;

    /**
     * 最新号器です。
     */
    private int newestGoki = NullValueConstants.INT_NULL;

    /**
     * 最新ユニット数です。
     */
    private int newestUnitSu = NullValueConstants.INT_NULL;

    /**
     * 監視設備資産管理会社CDです。
     */
    private int sSisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * 最新監視設備資産管理会社名称です。
     */
    private String newestSSisnkaiNm = null;

    /**
     * 資産管理事業所ＣＤです。
     */
    private int sisnjgshCd = NullValueConstants.INT_NULL;

    /**
     * 最新資産管理事業所名称です。
     */
    private String newestSisnjgshNm = null;

    /**
     * この警報に関連する複数の計測値情報(発生)クラスです。
     */
    private List genMeasValInfoList = new ArrayList();

    /**
     * <p>[概 要] 発生警報IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生警報ID
     */
    long getGenId() {
        return this.genId;
    }

    /**
     * <p>[概 要] 発生警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenId 発生警報ID
     */
    void setGenId(long newGenId) {
        this.genId = newGenId;
    }

    /**
     * <p>[概 要] 復旧警報IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 復旧警報ID
     */
    long getRestId() {
        return this.restId;
    }

    /**
     * <p>[概 要] 復旧警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRestId 復旧警報ID
     */
    void setRestId(long newRestId) {
        this.restId = newRestId;
    }

    /**
     * <p>[概 要] Ｍ系・簡易ＲＥ識別フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｍ系・簡易ＲＥ識別フラグ
     */
    int getMbFlg() {
        return this.mbFlg;
    }

    /**
     * <p>[概 要] Ｍ系・簡易ＲＥ識別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMbFlg Ｍ系・簡易ＲＥ識別フラグ
     */
    void setMbFlg(int newMbFlg) {

        this.mbFlg = newMbFlg;
    }

    /**
     * <p>[概 要] 発生・復旧識別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生・復旧識別
     */
    public int getGenRestDisting() {
        return this.genRestDisting;
    }

    /**
     * <p>[概 要] 発生・復旧識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenRestDisting 発生・復旧識別
     */
    void setGenRestDisting(int newGenRestDisting) {
        this.genRestDisting = newGenRestDisting;
    }

    /**
     * <p>[概 要] 警報内容CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容CD
     */
    int getKeihouCd() {
        return this.keihouCd;
    }

    /**
     * <p>[概 要] 警報内容CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouCd 警報内容CD
     */
    void setKeihouCd(int newKeihouCd) {
        this.keihouCd = newKeihouCd;
    }

    /**
     * <p>[概 要] 最新警報内容名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新警報内容名称
     */
    public String getKeihouNm() {
        return this.newestKeihouNm;
    }

    /**
     * <p>[概 要] テーブル表示用最新警報内容名称を取得します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した最新警報内容名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新警報内容名称
     */
    String getTableNewestKeihouNm() {
        if (keihouCd == NullValueConstants.INT_NULL || newestKeihouNm == null) {
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_KEIHOU_NM);
        } else if (alarmKindInfo.isGenComAlarmKindInfo(keihousbtCd)) {
            return "";
        }
        return newestKeihouNm;
    }

    /**
     * <p>[概 要] CSV出力用最新警報内容名称を取得します。</p>
     * <p>[詳 細] CSV出力用に編集した最新警報内容名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新警報内容名称
     */
    String getCsvNewestKeihouNm() {

        return getTableNewestKeihouNm();
    }

    /**
     * <p>[概 要] XML出力用最新警報内容名称を取得します。</p>
     * <p>[詳 細] XML出力用に編集した最新警報内容名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新警報内容名称
     */
    String getXmlNewestKeihouNm() {

        return getTableNewestKeihouNm();
    }

    /**
     * <p>[概 要] 最新警報内容名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouNm 最新警報内容名称
     */
    void setNewestKeihouNm(String newKeihouNm) {
        this.newestKeihouNm = newKeihouNm;
    }

    /**
     * <p>[概 要] 警報種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別CD
     */
    int getKeihousbtCd() {
        return this.keihousbtCd;
    }

    /**
     * <p>[概 要] 警報種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtCd 警報種別CD
     */
    void setKeihousbtCd(int newKeihousbtCd) {
        this.keihousbtCd = newKeihousbtCd;
    }

    /**
     * <p>[概 要] 最新警報種別名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新警報種別名称
     */
    String getNewestKeihousbtNm() {
        return this.newestKeihousbtNm;
    }

    /**
     * <p>[概 要] 最新警報種別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestKeihousbtNm 最新警報種別名称
     */
    void setNewestKeihousbtNm(String newNewestKeihousbtNm) {
        this.newestKeihousbtNm = newNewestKeihousbtNm;
    }

    /**
     * <p>[概 要] テーブル表示用最新警報種別名称を取得します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した最新警報種別名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新警報種別名称
     */
    public String getTableNewestKeihousbtNm() {

        if (alarmKindInfo.isGenComAlarmKindInfo(this.keihousbtCd)) {
            // 非表示設定の場合
            // 警報日時めで空白でパディングする
            return StringUtil.rightPadding("", PaddingCharConstants.PADDING_CHAR, LEN_KEIHOUSBT_NM + ALARM_SPACE);
        }

        return StringUtil.rightPadding(getPaddedNewestKeihousbtNm(),
                                        PaddingCharConstants.PADDING_CHAR,
                                        LEN_KEIHOUSBT_NM + ALARM_SPACE);
    }

    /**
     * <p>[概 要] CSV出力用最新警報種別名称を取得します。</p>
     * <p>[詳 細] CSV出力用に編集した最新警報種別名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return CSV出力最新警報種別名称
     */
    String getCsvNewestKeihousbtNm() {
        if (this.keihousbtCd == NullValueConstants.INT_NULL || this.newestKeihousbtNm == null) {
            // 最新警報内容名称がnullなら？でパディングして返却
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_KEIHOUSBT_NM);
        } else if (alarmKindInfo.isGenComAlarmKindInfo(this.keihousbtCd)) {
            return "";
        }
        return newestKeihousbtNm;
    }

    /**
     * <p>[概 要] XML出力用最新警報種別名称を取得します。</p>
     * <p>[詳 細] XML出力用に編集した最新警報種別名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return XML出力最新警報種別名称
     */
    String getXmlNewestKeihousbtNm() {
        return SingleSpaceReplace.replace(getTableNewestKeihousbtNm());
    }

    /**
     * <p>[概 要] パディングされた最新警報種別名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return パディングされた最新警報種別名称
     */
    private String getPaddedNewestKeihousbtNm() {

        // 非表示設定の場合
        if (alarmKindInfo.isGenComAlarmKindInfo(keihousbtCd)) {
            return StringUtil.rightPadding("", PaddingCharConstants.PADDING_CHAR, LEN_KEIHOUSBT_NM);
        } else if (this.keihousbtCd == NullValueConstants.INT_NULL || this.newestKeihousbtNm == null) {
            // 不明の場合は？でパディングする
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_KEIHOUSBT_NM)
                    + getTableKyoyuFlg();
        }

        return this.newestKeihousbtNm + getTableKyoyuFlg();
    }

    /**
     * <p>[概 要] 地気端子種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 地気端子種別CD
     */
    public int getTikitansisbtCd() {
        return this.tikitansisbtCd;
    }

    /**
     * <p>[概 要] 地気端子種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTikitansisbtCd 地気端子種別CD
     */
    public void setTikitansisbtCd(int newTikitansisbtCd) {
        this.tikitansisbtCd = newTikitansisbtCd;
    }

    /**
     * <p>[概 要] 警報識別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別CD
     */
    public int getKeihoSibtCd() {
        return this.keihoSibtCd;
    }

    /**
     * <p>[概 要] 警報識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSibtCd 警報識別CD
     */
    void setKeihoSibtCd(int newKeihoSibtCd) {
        this.keihoSibtCd = newKeihoSibtCd;
    }

    /**
     * <p>[概 要] 警報識別詳細CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別詳細CD
     */
    int getKeihoSistCd() {
        return this.keihoSibtDetailCd;
    }

    /**
     * <p>[概 要] 警報識別詳細CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSibtDetailCd 警報識別詳細CD
     */
    void setKeihoSistCd(int newKeihoSibtDetailCd) {
        this.keihoSibtDetailCd = newKeihoSibtDetailCd;
    }

    /**
     * <p>[概 要] 対応分類CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類CD
     */
    int getTaioubunruiCd() {
        return this.taioubunruiCd;
    }

    /**
     * <p>[概 要] 対応分類CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiCd 対応分類CD
     */
    void setTaioubunruiCd(int newTaioubunruiCd) {
        this.taioubunruiCd = newTaioubunruiCd;
    }

    /**
     * <p>[概 要] 最新対応分類名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新対応分類名称
     */
    String getNewestTaioubunruiNm() {
        return this.newestTaioubunruiNm;
    }

    /**
     * <p>[概 要] テーブル表示用最新対応分類名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル表示用最新対応分類名称
     */
    String getTableNewestTaioubunruiNm() {

        // CWK2-0204 PT2 修正開始
        //if (alarmKindInfo.isTaioubunruiFlg() || this.newestTaioubunruiNm == null) {
        //    // 非表示の場合、名称未設定の場合
        //    return PaddingCharConstants.DOUBLE_HYPHEN;
        //} else if (taioubunruiCd == NullValueConstants.INT_NULL) {
        //    // ＣＤが未設定の場合
        //    return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_TAIOUBUNRUI_NM);
        //}
        //return this.newestTaioubunruiNm;

        // ビル状況詳細用・端子種別設定の対応分類表示が無しの場合 "－" を返却
        if (alarmKindInfo.isTaioubunruiFlg()) {
            return PaddingCharConstants.DOUBLE_HYPHEN;
        }
        // 対応分類ＣＤ = null の場合 "－" を返却
        if (this.taioubunruiCd == NullValueConstants.INT_NULL) {
            return PaddingCharConstants.DOUBLE_HYPHEN;
        }
        // 対応分類名称 = null の場合 "？" 変換して返却
        return TextHelper.nullToQuestion(this.newestTaioubunruiNm, LEN_TAIOUBUNRUI_NM);
        // CWK2-0204 PT2 修正終了
    }

    /**
     * <p>[概 要] CSV出力用最新対応分類名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return CSV出力用最新対応分類名称
     */
    String getCsvNewestTaioubunruiNm() {
        return getTableNewestTaioubunruiNm();
    }

    /**
     * <p>[概 要] XML出力用最新対応分類名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return XML出力用最新対応分類名称
     */
    String getXmlNewestTaioubunruiNm() {
        return getCsvNewestTaioubunruiNm();
    }

    /**
     * <p>[概 要] 最新対応分類名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestTaioubunruiNm 最新対応分類名称
     */
    void setNewestTaioubunruiNm(String newNewestTaioubunruiNm) {
        this.newestTaioubunruiNm = newNewestTaioubunruiNm;
    }

    /**
     * <p>[概 要] 共有フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有フラグ
     */
    public int getKyoyuFlg() {
        return this.kyoyuFlg;
    }

    /**
     * <p>[概 要] 共有フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKyoyuFlg 共有フラグ
     */
    void setKyoyuFlg(int newKyoyuFlg) {
        this.kyoyuFlg = newKyoyuFlg;
    }

    /**
     * <p>[概 要] テーブル表示用共有フラグを返します。</p>
     * <p>[詳 細] テーブル表示用共有フラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル表示用共有フラグ
     */
    String getTableKyoyuFlg() {
        if (this.kyoyuFlg == KyoyuFlgConstants.EXIST) {
            return TEXT_COMMON_FLG;
        }
        return "";
    }

    /**
     * <p>[概 要] 設備I/F種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備I/F種別
     */
    public int getSotiIfCd() {
        return this.sotiIfCd;
    }

    /**
     * <p>[概 要] 設備I/F種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiIfCd 設備I/F種別
     */
    void setSotiIfCd(int newSotiIfCd) {
        this.sotiIfCd = newSotiIfCd;
    }

    /**
     * <p>[概 要] 警報発生日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報発生日時
     */
    public Date getAlarmGenDt() {
        return this.alarmGenDt;
    }

    /**
     * <p>[概 要] テーブル表示用警報発生日時を取得します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した警報発生日時を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報発生日時
     */
    String getTableAlarmGenDt() {

        return StringUtil.leftPadding(getEditGenRestDate(this.alarmGenDt), PaddingCharConstants.PADDING_CHAR,
                LEN_ALARM_GEN_DT);
    }

    /**
     * <p>[概 要] CSV出力用警報発生日時を取得します。</p>
     * <p>[詳 細] CSV出力用に編集した警報発生日時を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報発生日時
     */
    String getCsvAlarmGenDt() {
        return getEditGenRestDate(this.alarmGenDt);
    }

    /**
     * <p>[概 要] XML出力用警報発生日時を取得します。</p>
     * <p>[詳 細] XML出力用に編集した警報発生日時を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報発生日時
     */
    String getXmlAlarmGenDt() {
        String str = getEditGenRestDate(this.alarmGenDt);
        return SingleSpaceReplace.replace(
                StringUtil.leftPadding(str, PaddingCharConstants.PADDING_CHAR, ALARM_SPACE));
    }

    /**
     * <p>[概 要] 警報発生日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmGenDt 警報発生日時
     */
    void setAlarmGenDt(Date newAlarmGenDt) {
        this.alarmGenDt = newAlarmGenDt;
    }

    /**
     * <p>[概 要] 警報日時識別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報日時識別
     */
    public int getGenKeihoDtSbt() {
        return this.genKeihoDtSbt;
    }

    /**
     * <p>[概 要] 警報日時識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihodtSbt 警報日時識別
     */
    void setGenKeihoDtSbt(int newKeihodtSbt) {
        this.genKeihoDtSbt = newKeihodtSbt;
    }

    /**
     * <p>[概 要] 発生中画面表示フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中画面表示フラグ
     */
    int getUdgenScrDispFlg() {
        return this.udgenScrDispFlg;
    }

    /**
     * <p>[概 要] 発生中画面表示フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenUdgenScrDispFlg 発生中画面表示フラグ
     */
    void setUdgenScrDispFlg(int newGenUdgenScrDispFlg) {
        this.udgenScrDispFlg = newGenUdgenScrDispFlg;
    }

    /**
     * <p>[概 要] 診断グループ識別(発生)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断グループ識別(発生)
     */
    String getGenShindanG() {
        return this.genGenShindanG;
    }

    /**
     * <p>[概 要] 診断情報採取状態フラグを返します。</p>
     * <p>[詳 細] 診断情報採取状態フラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-22 追加</p>
     * @return shindanStateFlg 診断情報採取状態フラグ
     */
    public int getShindanStateFlag() {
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

    /**
     * <p>[概 要] テーブル表示用診断グループ識別(発生)を取得します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した診断グループ識別(発生)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-22 変更</p>
     * @return 診断
     */
    String getTableGenShindanG() {
        //v2_2-22 変更開始
        // newCheckがnull以外なら、"●"を画面上に表示させる
        //return genGenShindanG != null && !alarmKindInfo.isShindanFlg() ? TEXT_CHECK : "";
        if (!alarmKindInfo.isShindanFlg()) {
            if (this.shindanStateFlag == ShindanStateFlgConstants.DURING || this.genGenShindanG != null) {
                return TEXT_CHECK;
            }
        }
        return "";
//      v2_2-22 変更終了
    }

    /**
     * <p>[概 要] CSV表示用診断グループ識別(発生)を取得します。</p>
     * <p>[詳 細] CSV表示用に編集した診断グループ識別(発生)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-22 変更</p>
     * @return 診断
     */
    String getCsvGenShindanG() {

        //v2_2-22 変更開始
        // 診断の有無
        //return genGenShindanG != null && !alarmKindInfo.isShindanFlg() ? ON_CHECK : OFF_CHECK;
        if (!alarmKindInfo.isShindanFlg()) {
            if (this.shindanStateFlag == ShindanStateFlgConstants.DURING
                    && this.genGenShindanG == null) {
                return BilSttnDetailAlarmInfo.DURING;
            } else if (this.genGenShindanG != null) {
                if (this.shindanStateFlag == ShindanStateFlgConstants.FINISHED || this.shindanStateFlag
                    == NullValueConstants.INT_NULL
                    || this.shindanStateFlag == ShindanStateFlgConstants.DURING) {
                    return BilSttnDetailAlarmInfo.ON_CHECK;
                }
                if (this.shindanStateFlag == ShindanStateFlgConstants.OTHER) {
                    return BilSttnDetailAlarmInfo.OTHERHAVE;
                }
            }
        }
            return OFF_CHECK;
        //v2_2-22 変更開始
    }

    /**
     * <p>[概 要] XML表示用診断グループ識別(発生)を取得します。</p>
     * <p>[詳 細] XML表示用に編集した診断グループ識別(発生)を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-22 変更</p>
     * @return 診断
     */
    String getXmlGenShindanG() {
        //v2_2-22 変更開始
        // 診断グループ識別(発生)がnull以外なら、"●"を画面上に表示させる
        //if (this.genGenShindanG != null && !alarmKindInfo.isShindanFlg()) {
            //return TEXT_CHECK;
        //}
        // 全角のスペースを返す
        //return "　";
        if (!alarmKindInfo.isShindanFlg()) {
            if (this.shindanStateFlag == ShindanStateFlgConstants.DURING
                    && this.genGenShindanG == null) {
                return BilSttnDetailAlarmInfo.DURING;
            } else if (this.genGenShindanG != null) {
                if (this.shindanStateFlag == ShindanStateFlgConstants.FINISHED || this.shindanStateFlag
                    == NullValueConstants.INT_NULL
                    || this.shindanStateFlag == ShindanStateFlgConstants.DURING) {
                    return BilSttnDetailAlarmInfo.ON_CHECK;
                }
                if (this.shindanStateFlag == ShindanStateFlgConstants.OTHER) {
                    return BilSttnDetailAlarmInfo.OTHERHAVE;
                }
            }
        }
        return PaddingCharConstants.DOUBLE_PADDING_CHAR;
        //v2_2-22 変更終了
    }

    /**
     * <p>[概 要] 診断グループ識別(発生)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenShindanG 診断グループ識別(発生)
     */
    void setGenShindanG(String newGenShindanG) {
        this.genGenShindanG = newGenShindanG;
    }

    /**
     * <p>[概 要] 最新ＲＥ試験中フラグを返します。</p>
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
    String getTableNewestResikenFlg() {
        // 最新ＲＥ試験中フラグの判定
        if (!alarmKindInfo.isTestingFlg() && this.newestResikenFlg == ReSikenFlgConstants.FLAG_ON) {

            // CWK2-0091 MA 追加開始
            if (this.newestManyMaskFlg == ManyMaskFlgConstants.MANY_MASK) {
                // 多発マスク中の場合、空文字を返す
                return "";
            }
            // CWK2-0091 MA 追加終了

            // 最新ＲＥ試験中の場合、"試験中"を返す
            return TEXT_RESTATE;
        }
        // 最新ＲＥ試験中ではない場合、空文字を返す
        return "";
    }

    /**
     * <p>[概 要] CSV出力用最新ＲＥ試験中フラグを返します。</p>
     * <p>[詳 細] CSV出力用に編集した最新ＲＥ試験中フラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return CSV出力用最新ＲＥ試験中フラグ
     */
    String getCsvNewestResikenFlg() {
        // 最新ＲＥ試験中フラグの判定
        if (!alarmKindInfo.isTestingFlg() && this.newestResikenFlg == ReSikenFlgConstants.FLAG_ON) {

            // CWK2-0091 MA 追加開始
            if (this.newestManyMaskFlg == ManyMaskFlgConstants.MANY_MASK) {
                // 多発マスク中の場合、空文字を返す
                return "";
            }
            // CWK2-0091 MA 追加終了

            // 最新ＲＥ試験中の場合、"試験中"を返す
            return TEXT_RESTATE;
        }
        // 最新ＲＥ試験中ではない場合、空文字を返す
        return "";
    }

    /**
     * <p>[概 要] XML出力用最新ＲＥ試験中フラグを返します。</p>
     * <p>[詳 細] XML出力用に編集した最新ＲＥ試験中フラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return XML出力用最新ＲＥ試験中フラグ
     */
    String getXmlNewestResikenFlg() {
        // 最新ＲＥ試験中フラグの判定
        if (!alarmKindInfo.isTestingFlg() && this.newestResikenFlg == ReSikenFlgConstants.FLAG_ON) {

            // CWK2-0091 MA 追加開始
            if (this.newestManyMaskFlg == ManyMaskFlgConstants.MANY_MASK) {
                // 多発マスク中の場合、空文字を返す
                return "";
            }
            // CWK2-0091 MA 追加終了

            // 最新ＲＥ試験中の場合、"試験中"を返す
            // CWK2-0091 修正開始
            //return (
            //        // Ｍ系異常が発生している場合、文字列の前に空白を入れる
            //        this.newestMTroublecFlg == MainDuringTrblFlagConstants.TROUBLE
            //            ?  "　" + TEXT_RESTATE : TEXT_RESTATE);
            return TEXT_RESTATE;
            // CWK2-0091 修正終了
        }
        // 最新ＲＥ試験中ではない場合、空文字を返す
        return "";
    }

    /**
     * <p>[概 要] 最新ＲＥ試験中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestResikenFlg 最新ＲＥ試験中フラグ
     */
    void setNewestResikenFlg(int newNewestResikenFlg) {

        newestResikenFlg = newNewestResikenFlg;
    }

    /**
     * <p>[概 要] テーブル表示用最新停電マスク中フラグを返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した最新停電マスク中フラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新停電マスク中フラグ
     */
    String getTableNewestTidenmskcFlg() {
        return this.newestTidenmskcFlg == TidenMskcFlgConstants.FLG_MASK
                && !alarmKindInfo.isPowerFailureMskFlg() ? TEXT_MASK_POWERFAIL : "";
    }

    /**
     * <p>[概 要] CSV出力用最新停電マスク中フラグを返します。</p>
     * <p>[詳 細] CSV出力用に編集した最新停電マスク中フラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新停電マスク中フラグ
     */
    String getCsvNewestTeidenmskcFlg() {
        return newestTidenmskcFlg == TidenMskcFlgConstants.FLG_MASK && !alarmKindInfo.isPowerFailureMskFlg()
                ? TEXT_MASK_CSV : TEXT_NOT_MASK_CSV;
    }

    /**
     * <p>[概 要] XML表示用最新停電マスク中フラグを返します。</p>
     * <p>[詳 細] XML表示用に編集した最新停電マスク中フラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新停電マスク中フラグ
     */
    String getXmlNewestTidenmskcFlg() {
        if (this.newestTidenmskcFlg == TidenMskcFlgConstants.FLG_MASK
                && !alarmKindInfo.isPowerFailureMskFlg()) {
            // 最新停電マスク中フラグがマスク中なら、"●"を画面上に表示させる
            return TEXT_MASK_POWERFAIL;
        }
        return "　";
    }

    /**
     * <p>[概 要] 最新停電マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestTidenmskcFlg 最新停電マスク中フラグ
     */
    void setNewestTidenmskcFlg(int newNewestTidenmskcFlg) {

        newestTidenmskcFlg = newNewestTidenmskcFlg;
    }

    /**
     * <p>[概 要] 最新停電マスク中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新停電マスク中フラグ
     */
    public int getNewestTidenmskcFlg() {

        return this.newestTidenmskcFlg;
    }

    /**
     * <p>[概 要] 最新警報マスク中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新警報マスク中フラグ
     */
    public int getNewestKeihoMskcFlg() {
        return newestKeihoMskcFlg;
    }

    /**
     * <p>[概 要] テーブル表示用最新警報マスク中フラグを返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した最新警報マスク中フラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル表示用最新警報マスク中フラグ
     */
    String getTableNewestKeihoMskcFlg() {
        return this.newestKeihoMskcFlg == KeihoMskcFlgConstants.MASK ? TEXT_MASK_ALARAM : "";
    }

    /**
     * <p>[概 要] CSV出力用最新警報マスク中フラグを返します。</p>
     * <p>[詳 細] CSV出力用に編集した最新警報マスク中フラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return CSV出力用最新警報マスク中フラグ
     */
    String getCsvNewestKeihoMskcFlg() {
        return newestKeihoMskcFlg == KeihoMskcFlgConstants.MASK
                ? TEXT_MASK_CSV : TEXT_NOT_MASK_CSV;
    }

    /**
     * <p>[概 要] XML表示用最新警報マスク中フラグを返します。</p>
     * <p>[詳 細] XML用に編集した最新警報マスク中フラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return XML表示用最新警報マスク中フラグ
     */
    String getXmlNewestKeihoMskcFlg() {
        if (this.newestKeihoMskcFlg == KeihoMskcFlgConstants.MASK) {
            // 最新警報マスク中フラグがマスク中なら、"●"を画面上に表示させる
            return TEXT_MASK_ALARAM;
        }
        return "　";
    }

    /**
     * <p>[概 要] 最新警報マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestKeihoMskcFlg 最新警報マスク中フラグ
     */
    void setNewestKeihoMskcFlg(int newNewestKeihoMskcFlg) {

        newestKeihoMskcFlg = newNewestKeihoMskcFlg;
    }

    /**
     * <p>[概 要] 最新新設中試験モードフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新新設中試験モードフラグ
     */
    public int getNewestSinsetuFlg() {
        return newestSinsetuFlg;
    }

    /**
     * <p>[概 要] テーブル表示用新設中試験モードフラグを返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した新設中試験モードフラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中試験モードフラグ
     */
    String getTableNewestSinsetuFlg() {

        // CWK2-0091 MA 追加開始
        if (this.newestManyMaskFlg == ManyMaskFlgConstants.MANY_MASK) {
            // 多発マスク中の場合、空文字を返す
            return "";
        }
        // CWK2-0091 MA 追加終了

        // 最新新設中試験モードフラグの判定
        return this.newestSinsetuFlg == SinsetuFlgConstants.FLAG_ON && !alarmKindInfo.isSinsetuFlg()
                ? TEXT_EQUIP_SINSETU + "　" : "";
    }

    /**
     * <p>[概 要] CSV出力用新設中試験モードフラグを返します。</p>
     * <p>[詳 細] CSV出力用に編集した新設中試験モードフラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return CSV出力新設中試験モードフラグ
     */
    String getCsvNewestSinsetuFlg() {
        // 最新新設中試験モードフラグの判定
        if (!alarmKindInfo.isSinsetuFlg() && this.newestSinsetuFlg == SinsetuFlgConstants.FLAG_ON) {

            // CWK2-0091 MA 追加開始
            if (this.newestManyMaskFlg == ManyMaskFlgConstants.MANY_MASK) {
                // 多発マスク中の場合、空文字を返す
                return "";
            }
            // CWK2-0091 MA 追加終了

            // 最新新設中試験モードフラグの場合、"新設中"を返す
            return TEXT_EQUIP_SINSETU_CSV;
        }
        // 最新新設中試験モードフラグではない場合、空文字を返す
        return "";
    }

    /**
     * <p>[概 要] XML出力用新設中試験モードフラグを返します。</p>
     * <p>[詳 細] XML出力用に編集した新設中試験モードフラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return XML出力新設中試験モードフラグ
     */
    String getXmlNewestSinsetuFlg() {
        // 最新新設中試験モードフラグの判定
        if (!alarmKindInfo.isSinsetuFlg() && this.newestSinsetuFlg == SinsetuFlgConstants.FLAG_ON) {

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
     * <p>[概 要] 最新新設中試験モードフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestSinsetuFlg 最新新設中試験モードフラグ
     */
    void setNewestSinsetuFlg(int newNewestSinsetuFlg) {

        newestSinsetuFlg = newNewestSinsetuFlg;
    }

    /**
     * <p>[概 要] 最新対応中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新対応中フラグ
     */
    int getNewestTaiocyuFlg() {
        return newestTaiocyuFlg;
    }

    /**
     * <p>[概 要] 最新対応中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestTaiocyuFlg 最新対応中フラグ
     */
    void setNewestTaiocyuFlg(int newNewestTaiocyuFlg) {

        newestTaiocyuFlg = newNewestTaiocyuFlg;
    }

    /**
     * <p>[概 要] 最新遠隔試験中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新遠隔試験中フラグ
     */
    public int getNewestEnsikenFlg() {
        return newestEnsikenFlg;
    }

    /**
     * <p>[概 要] テーブル表示用最新遠隔試験中フラグを返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した最新遠隔試験中フラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新遠隔試験中フラグ
     */
    String getTableNewestEnsikenFlg() {
        return newestEnsikenFlg == EnsikenFlgConstants.FLG_TEST
                && !alarmKindInfo.isEnsikenMskFlg() ? TEXT_MASK_REMOTE : "";
    }

    /**
     * <p>[概 要] CSV出力用最新遠隔試験中フラグを返します。</p>
     * <p>[詳 細] CSV出力用に編集した最新遠隔試験中フラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return CSV出力用最新遠隔試験中フラグ
     */
    String getCsvNewestEnsikenFlg() {
        return newestEnsikenFlg == EnsikenFlgConstants.FLG_TEST && !alarmKindInfo.isEnsikenMskFlg()
                ? TEXT_MASK_CSV : TEXT_NOT_MASK_CSV;
    }

    /**
     * <p>[概 要] XML表示用最新遠試警報マスク中フラグを返します。</p>
     * <p>[詳 細] XML表示用に編集した最新遠試警報マスク中フラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新遠試警報マスク中フラグ
     */
    String getXmlNewestEnsikenFlg() {
        if (this.newestEnsikenFlg == EnsikenFlgConstants.FLG_TEST
                && !alarmKindInfo.isEnsikenMskFlg()) {
            return TEXT_MASK_REMOTE;
        }
        return "　";
    }

    /**
     * <p>[概 要] 最新遠隔試験中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestEnsikenFlg 最新遠隔試験中フラグ
     */
    void setNewestEnsikenFlg(int newNewestEnsikenFlg) {

        newestEnsikenFlg = newNewestEnsikenFlg;
    }

    /**
     * <p>[概 要] 最新多発警報マスク中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新多発警報マスク中フラグ
     */
    int getNewestManyMaskFlg() {
        return newestManyMaskFlg;
    }

    /**
     * <p>[概 要] テーブル表示用最新多発警報マスク中フラグを返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した最新多発警報マスク中フラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新多発警報マスク中フラグ
     */
    String getTableNewestManyMaskFlg() {
        return newestManyMaskFlg == ManyMaskFlgConstants.MANY_MASK
                && !alarmKindInfo.isManyMskFlg() ? TEXT_MASK_MANY : "";
    }

    /**
     * <p>[概 要] CSV出力用最新多発警報マスク中フラグを返します。</p>
     * <p>[詳 細] CSV出力用に編集した最新多発警報マスク中フラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return CSV出力最新多発警報マスク中フラグ
     */
    String getCsvNewestManyMaskFlg() {
        return this.newestManyMaskFlg == ManyMaskFlgConstants.MANY_MASK && !alarmKindInfo.isManyMskFlg()
                ? TEXT_MASK_CSV : TEXT_NOT_MASK_CSV;
    }

    /**
     * <p>[概 要] XML表示用最新多発警報マスク中フラグを返します。</p>
     * <p>[詳 細] XML表示用に編集した最新多発警報マスク中フラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新多発警報マスク中フラグ
     */
    String getXmlNewestManyMaskFlg() {
        if (this.newestManyMaskFlg == ManyMaskFlgConstants.MANY_MASK
                && !alarmKindInfo.isManyMskFlg()) {
            // 最新多発警報マスク中フラグがマスク中なら、"●"を画面上に表示させる
            return TEXT_MASK_MANY;
        }
        return "　";
    }

    /**
     * <p>[概 要] 最新多発警報マスク中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestManyMaskFlg 最新多発警報マスク中フラグ
     */
    void setNewestManyMaskFlg(int newNewestManyMaskFlg) {

        newestManyMaskFlg = newNewestManyMaskFlg;
    }

    /**
     * <p>[概 要] 最新装置試験中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新装置試験中フラグ
     */
    public int getNewestSikenFlg() {
        return newestSikenFlg;
    }

    /**
     * <p>[概 要] XML出力用最新装置試験中フラグを返します。</p>
     * <p>[詳 細] XML出力用に編集した最新装置試験中フラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return XML出力最新装置試験中フラグ
     */
    String getXmlNewestSikenFlg() {
        // 最新装置試験中フラグの判定
        if (!alarmKindInfo.isSikenFlg() && this.newestSikenFlg == SikenFlgConstants.FLAG_ON) {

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
    String getTableNewestSikenFlg() {

        // CWK2-0091 MA 追加開始
        if (this.newestManyMaskFlg == ManyMaskFlgConstants.MANY_MASK) {
            // 多発マスク中の場合、空文字を返す
            return "";
        }
        // CWK2-0091 MA 追加終了

        // 最新装置試験中フラグの判定
        return this.newestSikenFlg == SikenFlgConstants.FLAG_ON && !alarmKindInfo.isSikenFlg()
                ? TEXT_EQUIP_TEST : "";
    }

    /**
     * <p>[概 要] CSV出力用最新装置試験中フラグを返します。</p>
     * <p>[詳 細] CSV出力用に編集した最新装置試験中フラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return CSV出力最新装置試験中フラグ
     */
    String getCsvNewestSikenFlg() {
        // 最新装置試験中フラグの判定
        if (!alarmKindInfo.isSikenFlg() && this.newestSikenFlg == SikenFlgConstants.FLAG_ON) {

            // CWK2-0091 MA 追加開始
            if (this.newestManyMaskFlg == ManyMaskFlgConstants.MANY_MASK) {
                // 多発マスク中の場合、空文字を返す
                return "";
            }
            // CWK2-0091 MA 追加終了

            // 最新装置試験中の場合、"試験中"を返す
            return TEXT_EQUIP_TEST_CSV;
        }
        // 最新装置試験中ではない場合、空文字を返す
        return "";
    }

    /**
     * <p>[概 要] 最新装置試験中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestSikenFlg 最新装置試験中フラグ
     */
    void setNewestSikenFlg(int newNewestSikenFlg) {

        newestSikenFlg = newNewestSikenFlg;
    }

    /**
     * <p>[概 要] 最新設定値識別CD1を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新設定値識別CD1
     */
    public int getNewestSetteisbtCd1() {
        return this.newestSetteisbtCd1;
    }

    /**
     * <p>[概 要] 最新設定値識別CD1を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestSetteisbtCd1 最新設定値識別CD1
     */
    public void setNewestSetteisbtCd1(int newNewestSetteisbtCd1) {
        this.newestSetteisbtCd1 = newNewestSetteisbtCd1;
    }

    /**
     * <p>[概 要] 最新時間しきい値1設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新時間しきい値1設定値
     */
    public int getNewestTm1Value() {
        return this.newestTm1Value;
    }

    /**
     * <p>[概 要] 最新時間しきい値1設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestTm1Value 最新時間しきい値1設定値
     */
    void setNewestTm1Value(int newNewestTm1Value) {
        this.newestTm1Value = newNewestTm1Value;
    }

    /**
     * <p>[概 要] 最新設定値識別CD2を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新設定値識別CD2
     */
    public int getNewestSetteisbtCd2() {
        return this.newestSetteisbtCd2;
    }

    /**
     * <p>[概 要] 最新設定値識別CD2を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestSetteisbtCd2 最新設定値識別CD2
     */
    public void setNewestSetteisbtCd2(int newNewestSetteisbtCd2) {
        this.newestSetteisbtCd2 = newNewestSetteisbtCd2;
    }

    /**
     * <p>[概 要] 最新時間しきい値2設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新時間しきい値2設定値
     */
    public int getNewestTm2Value() {
        return this.newestTm2Value;
    }

    /**
     * <p>[概 要] 最新時間しきい値2設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestTm2Value 最新時間しきい値2設定値
     */
    void setNewestTm2Value(int newNewestTm2Value) {
        this.newestTm2Value = newNewestTm2Value;
    }

    /**
     * <p>[概 要] 監視装置IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    String getSotiId() {
        return this.sotId;
    }

    /**
     * <p>[概 要] 監視装置IDを取得します。</p>
     * <p>[詳 細] 画面遷移を行う際に使用します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    String getContextMenuSotiId() {
        if (this.sotId == null) {
            this.sotId = "";
        }
        return this.sotId;
    }

    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotId 監視装置ID
     */
    void setSotiId(String newSotId) {
        this.sotId = newSotId;
    }

    /**
     * <p>[概 要] 設置フロアCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロアCD
     */
    int getFloorCd() {
        return this.floorCd;
    }

    /**
     * <p>[概 要] 設置フロアCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorCd 設置フロアCD
     */
    void setFloorCd(int newFloorCd) {
        this.floorCd = newFloorCd;
    }

    /**
     * <p>[概 要] 最新設置フロア名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新設置フロア名称
     */
    public String getNewestFloorNm() {

        return newestFloorNm;
    }

    /**
     * <p>[概 要] テーブル表示用最新設置フロア名称を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した最新設置フロア名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新設置フロア名称
     */
    String getTableNewestFloorNm() {
        if (floorCd == NullValueConstants.INT_NULL || newestFloorNm == null) {
            // 最新設置フロア名称がnullの場合は"？"でパディングして返す
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_FLOOR_NM);
        }
        return newestFloorNm;
    }

    /**
     * <p>[概 要] CSV出力用最新設置フロア名称を返します。</p>
     * <p>[詳 細] CSV出力用に編集した最新設置フロア名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return CSV出力最新設置フロア名称
     */
    String getCsvNewestFloorNm() {

        return getTableNewestFloorNm();
    }

    /**
     * <p>[概 要] XML出力用最新設置フロア名称を返します。</p>
     * <p>[詳 細] XML出力用に編集した最新設置フロア名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return XML出力用最新設置フロア名称
     */
    String getXmlNewestFloorNm() {

        return getCsvNewestFloorNm();
    }

    /**
     * <p>[概 要] 最新設置フロア名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestFloorNm 最新設置フロア名称
     */
    void setNewestFloorNm(String newNewestFloorNm) {

            newestFloorNm = newNewestFloorNm;
    }

    /**
     * <p>[概 要] 最新Ｍ系異常中フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新Ｍ系異常中フラグ
     */
    public int getNewestMTroublecFlg() {

        return newestMTroublecFlg;
    }

    /**
     * <p>[概 要] テーブル表示用最新Ｍ系異常中フラグを返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した最新Ｍ系異常中フラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新Ｍ系異常中フラグ
     */
    String getTableNewestMTroublecFlg() {

        // 最新Ｍ系異常中フラグの判定
        if (newestMTroublecFlg == MainDuringTrblFlagConstants.TROUBLE) {

            // CWK2-0091 MA 追加開始
            if (this.newestManyMaskFlg == ManyMaskFlgConstants.MANY_MASK) {
                // 多発マスク中の場合、空文字を返す
                return "";
            }
            // CWK2-0091 MA 追加終了

            //v2_2-14変更開始
            // 試験中の場合、全角スペースを文字列の前につける
            //if (getNewestResikenFlg() == ReSikenFlgConstants.FLAG_ON
            //        && !alarmKindInfo.isTestingFlg()) {
            //    return PaddingCharConstants.DOUBLE_PADDING_CHAR + TEXT_MTRBL;
            //}
            if (getNewestResikenFlg() == ReSikenFlgConstants.FLAG_ON
                    && !alarmKindInfo.isTestingFlg()) {
                return TEXT_MTRBL + PaddingCharConstants.DOUBLE_PADDING_CHAR;
            }
            //v2_2-14変更終了
            return TEXT_MTRBL;

        }
        return "";
    }

    /**
     * <p>[概 要] CSV出力用最新Ｍ系異常中フラグを返します。</p>
     * <p>[詳 細] CSV出力用に編集した最新Ｍ系異常中フラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return CSV出力用最新Ｍ系異常中フラグ
     */
    String getCsvNewestMTroublecFlg() {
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
     * <p>[概 要] XML出力用最新Ｍ系異常中フラグを返します。</p>
     * <p>[詳 細] XML出力用に編集した最新Ｍ系異常中フラグを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-14　変更</p>
     * @return XML出力用最新Ｍ系異常中フラグ
     */
    String getXmlNewestMTroublecFlg() {
        // 最新Ｍ系異常中フラグの判定
        if (this.newestMTroublecFlg == MainDuringTrblFlagConstants.TROUBLE) {

            // CWK2-0091 MA 追加開始
            if (this.newestManyMaskFlg == ManyMaskFlgConstants.MANY_MASK) {
                // 多発マスク中の場合、空文字を返す
                return "";
            }
            // CWK2-0091 MA 追加終了

            // CWK2-0091 MA 修正開始
            // Ｍ系異常の場合、"Ｍ系異常"を返す
            //return TEXT_MTRBL;
            return (
                    //v2_2-14変更開始
                    // ＲＥ試験中が発生している場合、文字列の前に空白を入れる
                    //this.newestResikenFlg == ReSikenFlgConstants.FLAG_ON
                    //    ?  PaddingCharConstants.DOUBLE_PADDING_CHAR + TEXT_MTRBL : TEXT_MTRBL);
            // CWK2-0091 MA 修正終了
                    this.newestResikenFlg == ReSikenFlgConstants.FLAG_ON
                    ? TEXT_MTRBL + PaddingCharConstants.DOUBLE_PADDING_CHAR : TEXT_MTRBL);
                    //v2_2-14変更終了

        }
        // Ｍ系異常ではない場合、空文字を返す
        return "";
    }

    /**
     * <p>[概 要] 最新Ｍ系異常中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestMTroublecFlg 最新Ｍ系異常中フラグ
     */
    void setNewestMTroublecFlg(int newNewestMTroublecFlg) {
        newestMTroublecFlg = newNewestMTroublecFlg;
    }

    /**
     * <p>[概 要] 機器品名CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機器品名CD
     */
    long getKikiCd() {
        return this.kikiCd;
    }

    /**
     * <p>[概 要] 機器品名CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKikiCd 機器品名CD
     */
    void setKikiCd(long newKikiCd) {
        this.kikiCd = newKikiCd;
    }

    /**
     * <p>[概 要] 最新監視装置名称（共通）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備名称（共通）
     */
    public String getNewestSotNm1() {
        return newestSotNm1;
    }

    /**
     * <p>[概 要] テーブル表示用最新監視装置名称（共通）を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した最新監視装置名称（共通）を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新監視装置名称（共通）
     */
    String getTableNewestSotNm1() {
        if (this.newestSotNm1 == null) {
            // 最新監視装置名称(共有)がnullの場合は"？"でパディングして返す
            return StringUtil.rightPadding(
                    StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_SOT_NM1),
                                            PaddingCharConstants.PADDING_CHAR,  LEN_SOT_NM1 + EQUIP_SPACE);
        }
        // 半角スペースでパディングして返す
        return StringUtil.rightPadding(this.newestSotNm1, PaddingCharConstants.PADDING_CHAR, LEN_SOT_NM1 + EQUIP_SPACE);
    }

    /**
     * <p>[概 要] CSV出力用最新監視装置名称（共通）を返します。</p>
     * <p>[詳 細] CSV出力用に編集した最新監視装置名称（共通）を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return CSV出力用最新監視装置名称（共通）
     */
    String getCsvNewestSotNm1() {
        if (this.newestSotNm1 == null) {
            // 最新監視装置名称(共有)がnullの場合は"？"でパディングして返す
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_SOT_NM1);
        }
        return this.newestSotNm1;
    }

    /**
     * <p>[概 要] XML出力用最新監視装置名称（共通）を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した最新監視装置名称（共通）を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新監視装置名称（共通）
     */
    String getXmlNewestSotNm1() {
        // テーブル表示用のアクセッサに対して置換を行う
        return SingleSpaceReplace.replace(getTableNewestSotNm1());
    }

    /**
     * <p>[概 要] 最新監視装置名称（共通）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestSotNm1 最新監視装置名称（共通）
     */
    void setNewestSotNm1(String newNewestSotNm1) {

        newestSotNm1 = newNewestSotNm1;
    }

    /**
     * <p>[概 要] 最新監視装置名称（個別）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新監視装置名称（個別）
     */
    public String getNewestSotNm2() {
        return newestSotNm2;
    }

    /**
     * <p>[概 要] テーブル表示用最新監視装置名称（個別）を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した最新監視装置名称（個別）を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新監視装置名称（個別）
     */
    String getTableNewestSotNm2() {
        if (this.newestSotNm2 == null) {
            // 最新監視装置名称(個別)がnullの場合は"－"を返す
            return PaddingCharConstants.DOUBLE_HYPHEN;
        }
        return this.newestSotNm2;
    }

    /**
     * <p>[概 要] CSV出力用最新監視装置名称（個別）を返します。</p>
     * <p>[詳 細] CSV出力用に編集した最新監視装置名称（個別）を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return CSV出力最新監視装置名称（個別）
     */
    String getCsvNewestSotNm2() {
        return getTableNewestSotNm2();
    }

    /**
     * <p>[概 要] XML出力用最新監視装置名称（個別）を返します。</p>
     * <p>[詳 細] XML出力用に編集した最新監視装置名称（個別）を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return XML出力用最新監視装置名称（個別）
     */
    String getXmlNewestSotNm2() {
        return getTableNewestSotNm2();
    }

    /**
     * <p>[概 要] 最新監視装置名称（個別）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestSotNm2 最新監視装置名称（個別）
     */
    void setNewestSotNm2(String newNewestSotNm2) {

        newestSotNm2 = newNewestSotNm2;
    }

    /**
     * <p>[概 要] 最新号器を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新号器
     */
    public int getNewestGoki() {

        return newestGoki;
    }

    /**
     * <p>[概 要] CSV出力用最新号器を返します。</p>
     * <p>[詳 細] CSV出力用に編集した最新号器を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return CSV出力最新号器
     */
    String getCsvNewestGoki() {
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
    String getTableNewestGoki() {
        if (this.newestGoki == NullValueConstants.INT_NULL) {
            // 最新号器がnullの場合は"？"でパディングして返す
            return StringUtil.leftPadding("", PaddingCharConstants.SINGLE_QUEST, LEN_GOKI);
        }
        // 半角スペースでパディングして返す
        return StringUtil.leftPadding(String.valueOf(this.newestGoki), PaddingCharConstants.PADDING_CHAR, LEN_GOKI);
    }

    /**
     * <p>[概 要] XML出力用最新号器を返します。</p>
     * <p>[詳 細] XML出力用に編集した最新号器を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return XML出力用最新号器
     */
    String getXmlNewestGoki() {
        return SingleSpaceReplace.replace(getTableNewestGoki());
    }

    /**
     * <p>[概 要] 最新号器を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestGoki 最新号器
     */
    void setNewestGoki(int newNewestGoki) {
        newestGoki = newNewestGoki;
    }

    /**
     * <p>[概 要] 最新ユニット数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新ユニット数
     */
    public int getNewestUnitSu() {
        return newestUnitSu;
    }

    /**
     * <p>[概 要] XML出力用最新ユニット数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return XML出力用最新ユニット数
     */
    String getXmlNewestUnitSu() {
        return SingleSpaceReplace.replace(
                newestUnitSu != NullValueConstants.INT_NULL
                        ? String.valueOf(newestUnitSu) : PaddingCharConstants.PADDING_CHAR);
    }

    /**
     * <p>[概 要] 最新ユニット数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestUnitSu 最新ユニット数
     */
    void setNewestUnitSu(int newNewestUnitSu) {

        newestUnitSu = newNewestUnitSu;
    }

    /**
     * <p>[概 要] 監視設備資産管理会社CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視設備資産管理会社CD
     */
    int getSSisnkaiCd() {
        return this.sSisnkaiCd;
    }

    /**
     * <p>[概 要] 監視設備資産管理会社CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiCd 監視設備資産管理会社CD
     */
    void setSSisnkaiCd(int newSisnkaiCd) {
        this.sSisnkaiCd = newSisnkaiCd;
    }

    /**
     * <p>[概 要] 最新監視設備資産管理会社名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新監視設備資産管理会社名称
     */
    public String getNewestSSisnkaiNm() {
        return newestSSisnkaiNm;
    }

    /**
     * <p>[概 要] テーブル表示用最新監視設備資産管理会社名称を返します。</p>
     * <p>[詳 細] 画面上のテーブル表示用に編集した最新監視設備資産管理会社名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新監視設備資産管理会社名称
     */
    String getTableNewestSSisnkaiNm() {
        if (sSisnkaiCd == NullValueConstants.INT_NULL || this.newestSSisnkaiNm == null) {
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_SISNKAI_NM);
        }
        return newestSSisnkaiNm;
    }

    /**
     * <p>[概 要] CSV出力用最新監視設備資産管理会社名称を返します。</p>
     * <p>[詳 細] CSV出力用に編集した最新監視設備資産管理会社名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return CSV出力最新監視設備資産管理会社名称
     */
    String getCsvNewestSSisnkaiNm() {
        return getTableNewestSSisnkaiNm();
    }

    /**
     * <p>[概 要] XML出力用最新監視設備資産管理会社名称を返します。</p>
     * <p>[詳 細] XML出力用に編集した最新監視設備資産管理会社名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return XML出力用最新監視設備資産管理会社名称
     */
    String getXmlNewestSSisnkaiNm() {
        return getTableNewestSSisnkaiNm();
    }

    /**
     * <p>[概 要] 最新監視設備資産管理会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSSisnkaiNm 最新監視設備資産管理会社名称
     */
    void setNewestSSisnkaiNm(String newSSisnkaiNm) {
        this.newestSSisnkaiNm = newSSisnkaiNm;
    }

    /**
     * <p>[概 要] 資産管理事業所ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所ＣＤ
     */
    int getSisnjgshCd() {

        return sisnjgshCd;
    }

    /**
     * <p>[概 要] 資産管理事業所ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshCd 資産管理事業所ＣＤ
     */
    void setSisnjgshCd(int newSisnjgshCd) {
        sisnjgshCd = newSisnjgshCd;
    }

    /**
     * <p>[概 要] 最新資産管理事業所名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最新資産管理事業所名称
     */
    public String getNewestSisnjgshNm() {
        return newestSisnjgshNm;
    }

    /**
     * <p>[概 要] CSV出力用最新資産管理事業所名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return CSV出力用最新資産管理事業所名称
     */
    String getCsvNewestSisnjgshNm() {
        if (sisnjgshCd == NullValueConstants.INT_NULL || newestSisnjgshNm == null) {
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_SETUBISISNJIGYO_NM);
        }
        return newestSisnjgshNm;
    }

    /**
     * <p>[概 要] XML出力用最新資産管理事業所名称を返します。</p>
     * <p>[詳 細] XML出力用に編集した最新資産管理事業所名称を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return XML出力用最新資産管理事業所名称
     */
    String getXmlNewestSisnjgshNm() {
        return getCsvNewestSisnjgshNm();
    }

    /**
     * <p>[概 要] 最新資産管理事業所名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewestSisnjgshNm 最新資産管理事業所名称
     */
    void setNewestSisnjgshNm(String newNewestSisnjgshNm) {
        this.newestSisnjgshNm = newNewestSisnjgshNm;
    }

    /**
     * <p>[概 要] 計測値情報保持クラス(発生)のリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 複数の計測値情報保持クラス(発生)を保持するリスト
     */
    public List getGenMeasValInfoList() {
        return this.genMeasValInfoList;
    }

    /**
     * <p>[概 要] 計測値情報保持リスト(発生)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenMeasValInfoList 計測値情報保持クラス(発生)
     */
    void setGenMeasValInfoList(List newGenMeasValInfoList) {
        this.genMeasValInfoList = newGenMeasValInfoList;
    }

    /**
     * <p>[概 要] 発生または復旧警報日時を表示用に編集した文字列を返します。</p>
     * <p>[詳 細] 発生または復旧警報日時の表示用文字列を取得する場合に呼び出されます。</p>
     * <p>[備 考] 引数の文字列は"yyyy/MM/dd HH:mm:ss"でなければいけません。</p>
     * <p>[履 歴] v2_2-28変更</p>
     * @param dateString 日付文字列
     * @return 表示用に編集した日付文字列(MM/dd HH:mmの形式または(MM/dd HH:mm))
     */
    private String getEditGenRestDate(Date dateString) {

        if (dateString == null) {
            return "";
        }

        // 画面表示用日付けフォーマット設定
        //v2_2-15変更行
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
     * <p>[概 要] オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-28変更</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

        // 発生警報ID
        sb.append("genId = ");
        sb.append(this.genId);
        // 復旧警報ID
        sb.append(", restId = ");
        sb.append(this.restId);
        // 発生・復旧識別
        sb.append(", genRestDisting = ");
        sb.append(this.genRestDisting);
        // 警報内容CD
        sb.append(", keihouCd = ");
        sb.append(this.keihouCd);
        // 最新警報内容名称
        sb.append(", keihouNm = ");
        sb.append(this.newestKeihouNm);
        // 警報種別CD
        sb.append(", keihousbtCd = ");
        sb.append(this.keihousbtCd);
        // 最新警報種別名称
        sb.append(", newestkeihousbtNm = ");
        sb.append(this.newestKeihousbtNm);
        // 地気端子種別CD
        sb.append(", tikitansisbtCd = ");
        sb.append(tikitansisbtCd);
        // 警報識別CD
        sb.append(", keihoSibtCd = ");
        sb.append(this.keihoSibtCd);
        // 警報識別詳細CD
        sb.append(", keihoSibtDetailCd = ");
        sb.append(this.keihoSibtDetailCd);
        // 対応分類CD
        sb.append(", taioubunruiCd = ");
        sb.append(this.taioubunruiCd);
        // 最新対応分類名称
        sb.append(", newestTaioubunruiNm = ");
        sb.append(this.newestTaioubunruiNm);
        // 共有フラグ
        sb.append(", kyoyuFlg = ");
        sb.append(kyoyuFlg);
        // 設備I/F種別
        sb.append(", sotiIfCd = ");
        sb.append(sotiIfCd);
        // 警報発生日時
        sb.append(", kGenDt = ");
        sb.append(this.alarmGenDt);
        // 警報日時識別(発生)
        sb.append(", genKeihoDtSbt = ");
        sb.append(this.genKeihoDtSbt);
        // 発生中画面表示フラグ
        sb.append(", udgenScrDispFlg = ");
        sb.append(udgenScrDispFlg);
        // 診断グループ識別(発生)
        sb.append(", genShindanG = ");
        sb.append(this.genGenShindanG);
        // 最新ＲＥ試験中フラグ
        sb.append(", newestResikenFlg = ");
        sb.append(this.newestResikenFlg);
        // 最新停電マスク中フラグ
        sb.append(", newestTidenmskcFlg = ");
        sb.append(this.newestTidenmskcFlg);
        // 最新警報マスク中フラグ
        sb.append(", newestKeihoMskcFlg = ");
        sb.append(this.newestKeihoMskcFlg);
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
        // 最新装置試験中フラグ
        sb.append(", newestSikenFlg = ");
        sb.append(newestSikenFlg);
        // 最新設定値識別CD1
        sb.append(", newestSetteisbtCd1 = ");
        sb.append(newestSetteisbtCd1);
        // 最新時間しきい値1設定値
        sb.append(", newestTm1Value = ");
        sb.append(newestTm1Value);
        // 最新設定値識別CD2
        sb.append(", newestSetteisbtCd2 = ");
        sb.append(newestSetteisbtCd2);
        // 最新時間しきい値2設定値
        sb.append(", newestTm2Value = ");
        sb.append(newestTm2Value);
        // 監視装置ＩＤ
        sb.append(", sotId = ");
        sb.append(this.sotId);
        // 設置フロアＣＤ
        sb.append(", floorCd = ");
        sb.append(this.floorCd);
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
        // 監視設備資産管理会社CD
        sb.append(", sSisnkaiCd = ");
        sb.append(sSisnkaiCd);
        // 最新監視設備資産管理会社名称
        sb.append(", sSisnkaiNm = ");
        sb.append(newestSSisnkaiNm);
        // 資産管理事業所ＣＤ
        sb.append(", sisnjgshCd = ");
        sb.append(sisnjgshCd);
        // 最新資産管理事業所名称
        sb.append(", newestSisnjgshNm = ");
        sb.append(newestSisnjgshNm);
        // 計測値情報(発生)
        if (this.genMeasValInfoList != null) {
             sb.append(", genMeasValInfoList =");
            int size = genMeasValInfoList.size();
            for (int i = 0; i < size; i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append("{");
                sb.append(genMeasValInfoList.get(i)).toString();
                sb.append("}");
            }
        }
        //v2_2-22 追加開始
        // 診断情報採取状態フラグ
        sb.append(", shindanStateFlg = ");
        sb.append(this.shindanStateFlag);
        //v2_2-22 追加終了
        return sb.toString();
    }
}

/*
 * $Log: BilSttnDetailAlarmInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */