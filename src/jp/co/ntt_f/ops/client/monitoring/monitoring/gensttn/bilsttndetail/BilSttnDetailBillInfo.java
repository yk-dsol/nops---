package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttndetail;

import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.monitoring.common.constants.BlRankCdConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.BillMonitoringTargetFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;

/**
 * <p>[概 要] ビル状況詳細画面で使用するビル情報を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/1/09  v2_2-14 変更</p>
 *  <p>[履 歴] 2007/03/23 CW22-0154SI バグ修正</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 辻本 雅章
 * @author 2007/1/09 田中 久夫 v2_2-14変更
 * @author 2007/3/23 田中 久夫 CW22-0154SI バグ修正
 */
public final class BilSttnDetailBillInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BilSttnDetailBillInfo.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";


    /**
     * ブロック支店名称の文字列長です。
     */
    private static final int LEN_SITEN_NM = 10;

    /**
     * 県域支店名称の文字列長です。
     */
    private static final int LEN_EIGYO_NM = 10;

    /**
     * サービスセンタ名称の文字列長です。
     */
    private static final int LEN_SC_NM = 20;

    /**
     * ビル名称の文字列長です。
     */
    private static final int LEN_BILL_NM = 26;

    /**
     * ビル資産管理会社名称
     */
    private static final int LEN_KSISANKAI_NM = 40;

    /**
     * ENG設置有の定数です。
     */
    private static final String ENGESTABARI = "有";

    /**
     * ENG設置無の定数です。
     */
    private static final String ENGESTABNASI = "無";

    /**
     * ENG設置有（共有）の定数です。
     */
    private static final String ENGESTABARIK = "有（共有）";

    /**
     * ENG設置無（共有）の定数です。
     */
    private static final String ENGESTABNASIK = "無（共有）";

    /**
     * ビルＩＤです。
     */
    private String billId = null;

    /**
     * ブロック支店ＣＤです。
     */
    private int sitenCd = NullValueConstants.INT_NULL;

    /**
     * ブロック支店名称です。
     */
    private String sitenNm;

    /**
     * 県域支店ＣＤです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;

    /**
     * 県域支店名称です。
     */
    private String eigyoNm;

    /**
     * サービスセンタＣＤです。
     */
    private int scCd = NullValueConstants.INT_NULL;

    /**
     * サービスセンタ名称です。
     */
    private String scNm;

    /**
     * ビルランクCDです。
     */
    private int blrankCd = NullValueConstants.INT_NULL;

    /**
     * ビルランク記号です。
     */
    private String billRkMark;

    /**
     * ビル名称です。
     */
    private String billNm;

    /**
     * ビル読み仮名です。
     */
    private String billKnm;

    /**
     * 監視資産管理会社ＣＤです。
     */
    private int kSisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * 監視資産管理会社名称です。
     */
    private String kSisnkaiNm;

    /**
     * 入局状態です。
     */
    private int enterStat = NullValueConstants.INT_NULL;

    /**
     * 特定作業中フラグです。
     */
    private int tokuteiOnFlg = NullValueConstants.INT_NULL;

    /**
     * エンジン有無です。
     */
    private int engFlag = NullValueConstants.INT_NULL;

    /**
     * 発生中警報情報の通信異常(共有)件数です。
     */
    private int commTrblComCnt = 0;

    /**
     * 発生中警報情報の停電(共有)件数です。
     */
    private int powerFailComCnt = 0;

    /**
     * 発生中警報情報のB系(共有)件数です。
     */
    private int bcComCnt = 0;

    /**
     * 発生中警報情報のENG(運転)(共有)件数です。
     */
    private int engOpeComCnt = 0;

    /**
     * 発生中警報情報のENG(故障)(共有)件数です。
     */
    private int engTrblComCnt = 0;

    /**
     * 発生中警報情報の通信異常件数です。
     */
    private int commTrblCnt = 0;

    /**
     * 発生中警報情報の停電件数です。
     */
    private int powerFailCnt = 0;

    /**
     * 発生中警報情報のB系件数です。
     */
    private int bcCnt = 0;

    /**
     * 発生中警報情報のENG(運転)件数です。
     */
    private int engOpeCnt = 0;

    /**
     * 発生中警報情報のENG(故障)件数です。
     */
    private int engTrblCnt = 0;

    /**
     * 自ビルで発生した検索対象となる通信異常(共有)件数です。
     */
    private int selfCommTrblComCnt = 0;

    /**
     * 自ビルで発生した検索対象となるＢ系(共有)件数です。
     */
    private int selfBcComCnt = 0;

    /**
     * 自ビルで発生した検索対象となる ENG(運転)(共有)件数です。
     */
    private int selfEngOpeComCnt = 0;

    /**
     * 自ビルで発生した検索対象となる ENG(故障)(共有)件数です。
     */
    private int selfEngTrblComCnt = 0;

    /**
     * 自ビルで発生した検索対象となる停電（共有）件数です。
     */
    private int selfPowerFailComCnt = 0;

    /**
     * 自ビルで発生した検索対象となる通信異常件数です。
     */
    private int selfCommTrblCnt = 0;

    /**
     * 自ビルで発生した検索対象となる停電件数です。
     */
    private int selfPowerFailCnt = 0;

    /**
     * 自ビルで発生した検索対象となるB系件数です。
     */
    private int selfBcCnt = 0;

    /**
     * 自ビルで発生した検索対象となるENG(運転)件数です。
     */
    private int selfEngOpeCnt = 0;

    /**
     * 自ビルで発生した検索対象となるENG(故障)件数です。
     */
    private int selfEngTrblCnt = 0;

    /**
     * このビル情報に紐付く警報情報です。
     */
    private List alarmInfoList;

    //CW22-0154SI追加開始
    /**
     * 監視対象ビルフラグです。
     */
    private int billMonitoringTargetFlg = BillMonitoringTargetFlgConstants.ON;
    //CW22-0154SI追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BilSttnDetailBillInfo() {
        alarmInfoList = new ArrayList();
    }

    /**
     * <p>[概 要] ビル読み仮名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル読み仮名
     */
    public String getBillKnm() {
        return this.billKnm;
    }

    /**
     * <p>[概 要] テキスト表示用ビル読み仮名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テキスト表示用ビル読み仮名
     */
    public String getTextBoxBillKnm() {
        if (this.billKnm == null) {
            return PaddingCharConstants.DOUBLE_HYPHEN;
        }
        return this.billKnm;
    }

    /**
     * <p>[概 要] CSV出力用ビル読み仮名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return CSV出力用ビル読み仮名
     */
    public String getCsvBillKnm() {
        return getTextBoxBillKnm();
    }

    /**
     * <p>[概 要] XML出力用ビル読み仮名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return XML出力用ビル読み仮名
     */
    public String getXmlBillKnm() {
        return getTextBoxBillKnm();
    }

    /**
     * <p>[概 要] ビル読み仮名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillKnm ビル読み仮名
     */
    public void setBillKnm(String newBillKnm) {
        this.billKnm = newBillKnm;
    }

    /**
     * <p>[概 要] ビルランクCDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランクCD
     */
    public int getBlrankCd() {
        return this.blrankCd;
    }

    /**
     * <p>[概 要] ビルランクCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlrankCd ビルランクCD
     */
    public void setBlrankCd(int newBlrankCd) {
        this.blrankCd = newBlrankCd;
    }

    /**
     * <p>[概 要] ビル名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称
     */
    public String getBillNm() {
        return this.billNm;
    }

    /**
     * <p>[概 要] テキストボックス表示用ビル名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @return テキストボックス表示用ビル名称
     */
    public String getTextBoxBillNm() {
        if (this.billNm == null || this.billId == null) {
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_BILL_NM);
        }

        return getTextBoxBillRkMark() + this.billNm;
    }

    /**
     * <p>[概 要] CSV出力用ビル名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return CSV出力用ビル名称
     */
    public String getCsvBillNm() {
        if (this.billNm == null || this.billId == null) {
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_BILL_NM);
        }
        return this.billNm;
    }

    /**
     * <p>[概 要] XML出力用ビル名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return XML出力用ビル名称
     */
    public String getXmlBillNm() {
        return getTextBoxBillNm();
    }

    /**
     * <p>[概 要] ビル名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillNm ビル名称
     */
    public void setBillNm(String newBillNm) {
        this.billNm = newBillNm;
    }

    /**
     * <p>[概 要] 県域支店ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店ＣＤ
     */
    public int getEigyoCd() {

        return eigyoCd;
    }

    /**
     * <p>[概 要] ビルランク記号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランク記号
     */
    public String getBillRkMark() {
        return this.billRkMark;
    }

    /**
     * <p>[概 要] テキストボックス表示用ビルランク記号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/1/09  v2_2-14 変更</p>
     * @return テキストボックス表示用ビルランク記号
     */
    public String getTextBoxBillRkMark() {

        String editBillRkMark;
        switch (this.blrankCd) {
            case NullValueConstants.INT_NULL:

                editBillRkMark = PaddingCharConstants.DOUBLE_QUEST;
                break;
            case BlRankCdConstants.BILRANK_STAN:
                //v2_2-14 変更開始
                // ビルランクが標準の場合は空文字
                //editBillRkMark = "";
                //ビルランクが標準の場合は全角スペース
                editBillRkMark = PaddingCharConstants.DOUBLE_PADDING_CHAR;
                //v2_2-14 変更終了
                break;
            case BlRankCdConstants.BILRANK_SAIMAIN:
            case BlRankCdConstants.BILRANK_MAIN:

                // ビルランクが、（最）重要の場合ビルランク記号を返す
                editBillRkMark = (billRkMark != null ? billRkMark : PaddingCharConstants.DOUBLE_QUEST);
                break;
            default:
                editBillRkMark = "";
                break;
        }
        return editBillRkMark;
    }

    /**
     * <p>[概 要] CSV出力用ビルランク記号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return CSV出力用ビルランク記号
     */
    public String getCsvBillRkMark() {
        return getTextBoxBillRkMark();
    }

    /**
     * <p>[概 要] ビルランク記号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillRk ビルランク記号
     */
    public void setBillRkMark(String newBillRk) {
        this.billRkMark = newBillRk;
    }


    /**
     * <p>[概 要] 県域支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店ＣＤ
     */
    public void setEigyoCd(int newEigyoCd) {

        eigyoCd = newEigyoCd;
    }

    /**
     * <p>[概 要] 県域支店名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店名称
     */
    public String getEigyoNm() {
        return this.eigyoNm;
    }

    /**
     * <p>[概 要] テキストボックス表示用県域支店名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テキストボックス表示用県域支店名称
     */
    public String getTextBoxEigyoNm() {
        if (this.eigyoCd == NullValueConstants.INT_NULL || this.eigyoNm == null) {
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_EIGYO_NM);
        }
        return this.eigyoNm;
    }

    /**
     * <p>[概 要] CSV出力用県域支店名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return CSV出力用県域支店名称
     */
    public String getCsvEigyoNm() {
        return getTextBoxEigyoNm();
    }

    /**
     * <p>[概 要] XML出力用県域支店名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return XML出力用県域支店名称
     */
    public String getXmlEigyoNm() {
        return getTextBoxEigyoNm();
    }

    /**
     * <p>[概 要] 県域支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoNm 県域支店名称
     */
    public void setEigyoNm(String newEigyoNm) {
        this.eigyoNm = newEigyoNm;
    }

    /**
     * <p>[概 要] サービスセンタＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタＣＤ
     */
    public int getScCd() {

        return scCd;
    }

    /**
     * <p>[概 要] サービスセンタＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCd サービスセンタＣＤ
     */
    public void setScCd(int newScCd) {

        scCd = newScCd;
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
     * <p>[概 要] エンジン有無に対するENG設置有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ENG設置有無
     */
    public String getEngEstabl() {

        String engEstablStr;
        switch (this.engFlag) {
            case 0:
                engEstablStr = ENGESTABNASI;
                break;
            case 1:
                engEstablStr = ENGESTABARI;
                break;
            case 2:
                engEstablStr = ENGESTABARIK;
                break;
            case 3:
                engEstablStr = ENGESTABNASIK;
                break;
            default:
                engEstablStr = "";
                break;
        }

        return engEstablStr;
    }

    /**
     * <p>[概 要] エンジン有無に対するENG設置有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return XML出力用ENG設置有無
     */
    public String getXmlEngEstabl() {
        return getEngEstabl();
    }

    /**
     * <p>[概 要] 入局状態を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 入局状態
     */
    public int getEnterStat() {
        return this.enterStat;
    }

    /**
     * <p>[概 要] 入局状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEnterStat 入局状態
     */
    public void setEnterStat(int newEnterStat) {
        this.enterStat = newEnterStat;
    }

    /**
     * <p>[概 要] 監視資産管理会社ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視資産管理会社ＣＤ
     */
    public int getKSisnkaiCd() {

        return kSisnkaiCd;
    }

    /**
     * <p>[概 要] 監視資産管理会社ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKSisnkaiCd 監視資産管理会社ＣＤ
     */
    public void setKSisnkaiCd(int newKSisnkaiCd) {

        kSisnkaiCd = newKSisnkaiCd;
    }

    /**
     * <p>[概 要] 監視資産管理会社名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視資産管理会社名称
     */
    public String getKSisnkaiNm() {
        return this.kSisnkaiNm;
    }

    /**
     * <p>[概 要] テキストボックス表示用監視資産管理会社名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テキストボックス表示用監視資産管理会社名称
     */
    public String getTextBoxKSisnkaiNm() {
        if (this.kSisnkaiCd == NullValueConstants.INT_NULL || this.kSisnkaiNm == null) {
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_KSISANKAI_NM);
        }
        return this.kSisnkaiNm;
    }

    /**
     * <p>[概 要] CSV出力用監視資産管理会社名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return CSV出力用監視資産管理会社名称
     */
    public String getCsvKSisnkaiNm() {
        return getTextBoxKSisnkaiNm();
    }

    /**
     * <p>[概 要] XML出力用監視資産管理会社名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return XML出力用監視資産管理会社名称
     */
    public String getXmlKSisnkaiNm() {
        return getTextBoxKSisnkaiNm();
    }

    /**
     * <p>[概 要] 監視資産管理会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiNm 監視資産管理会社名称
     */
    public void setKSisnkaiNm(String newSisnkaiNm) {
        this.kSisnkaiNm = newSisnkaiNm;
    }

    /**
     * <p>[概 要] サービスセンタ名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ名称
     */
    public String getScNm() {
        return this.scNm;
    }

    /**
     * <p>[概 要] テキストボックス表示用サービスセンタ名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テキストボックス表示用サービスセンタ名称
     */
    public String getTextBoxScNm() {
        if (this.scNm == null || this.scCd == NullValueConstants.INT_NULL) {
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_SC_NM);
        }
        return this.scNm;
    }

    /**
     * <p>[概 要] CSV出力用サービスセンタ名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return CSV出力用サービスセンタ名称
     */
    public String getCsvScNm() {
        return getTextBoxScNm();
    }

    /**
     * <p>[概 要] XML出力用サービスセンタ名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return XML出力用サービスセンタ名称
     */
    public String getXmlScNm() {
        return getTextBoxScNm();
    }

    /**
     * <p>[概 要] サービスセンタ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScNm サービスセンタ名称
     */
    public void setScNm(String newScNm) {
        this.scNm = newScNm;
    }


    /**
     * <p>[概 要] ブロック支店名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店名称
     */
    public String getSitenNm() {
        return sitenNm;
    }

    /**
     * <p>[概 要] テキストボックス用ブロック支店名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テキストボックス用ブロック支店名称
     */
    public String getTextBoxSitenNm() {
        if (sitenCd == NullValueConstants.INT_NULL || sitenNm == null) {
            return StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, LEN_SITEN_NM);
        }
        return sitenNm;
    }

    /**
     * <p>[概 要] CVS出力用ブロック支店名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return CVS出力用ブロック支店名称
     */
    public String getCsvSitenNm() {
        return getTextBoxSitenNm();
    }

    /**
     * <p>[概 要] XML表示用ブロック支店名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return XML表示用ブロック支店名称
     */
    public String getXmlSitenNm() {
        return getTextBoxSitenNm();
    }

    /**
     * <p>[概 要] ブロック支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenNm ブロック支店名称
     */
    public void setSitenNm(String newSitenNm) {
        this.sitenNm = newSitenNm;
    }

    /**
     * <p>[概 要] ビルＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルＩＤ
     */
    public void setBillId(String newBillId) {

        billId = newBillId;
    }

    /**
     * <p>[概 要] ブロック支店ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店ＣＤ
     */
    public int getSitenCd() {

        return sitenCd;
    }

    /**
     * <p>[概 要] ブロック支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd ブロック支店ＣＤ
     */
    public void setSitenCd(int newSitenCd) {

        sitenCd = newSitenCd;
    }

    /**
     * <p>[概 要] 特定作業中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 特定作業中フラグ
     */
    public int getTokuteiOnFlg() {
        return this.tokuteiOnFlg;
    }

    /**
     * <p>[概 要] 特定作業中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTokuteiOnFlg 特定作業中フラグ
     */
    public void setTokuteiOnFlg(int newTokuteiOnFlg) {
        this.tokuteiOnFlg = newTokuteiOnFlg;
    }

    /**
     * <p>[概 要] 発生中警報情報のB系(共有)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return B系(共有)件数
     */
    public int getBcComCnt() {
        return this.bcComCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報のB系(共有)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBcComCnt B系(共有)件数
     */
    public void setBcComCnt(int newBcComCnt) {
        this.bcComCnt = newBcComCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報のB系(共有)件数を1減算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void decBcComCnt() {
        this.bcComCnt--;
    }

    /**
     * <p>[概 要] 発生中警報情報のB系(共有)件数を1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void incBcComCnt() {
        this.bcComCnt++;
    }

    /**
     * <p>[概 要] 発生中警報情報の通信異常(共有)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信異常(共有)件数
     */
    public int getCommTrblComCnt() {
        return this.commTrblComCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報の通信異常(共有)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCommTrblComCnt 通信異常(共有)件数
     */
    public void setCommTrblComCnt(int newCommTrblComCnt) {
        this.commTrblComCnt = newCommTrblComCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報の通信異常(共有)件数を1減算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void decCommTrblComCnt() {
        this.commTrblComCnt--;
    }

    /**
     * <p>[概 要] 発生中警報情報の通信異常(共有)件数を1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void incCommTrblComCnt() {
        this.commTrblComCnt++;
    }

    /**
     * <p>[概 要] 発生中警報情報のENG(運転)(共有)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ENG(運転)(共有)件数
     */
    public int getEngOpeComCnt() {
        return this.engOpeComCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報のENG(運転)(共有)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngOpeComCnt ENG(運転)(共有)件数
     */
    public void setEngOpeComCnt(int newEngOpeComCnt) {
        this.engOpeComCnt = newEngOpeComCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報のENG(運転)(共有)件数を1減算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void decEngOpeComCnt() {
        this.engOpeComCnt--;
    }

    /**
     * <p>[概 要] 発生中警報情報のENG(運転)(共有)件数を1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void incEngOpeComCnt() {
        this.engOpeComCnt++;
    }

    /**
     * <p>[概 要] 発生中警報情報のENG(故障)(共有)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ENG(故障)(共有)件数
     */
    public int getEngTrblComCnt() {
        return this.engTrblComCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報のENG(故障)(共有)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngTrblComCnt ENG(故障)(共有)件数
     */
    public void setEngTrblComCnt(int newEngTrblComCnt) {
        this.engTrblComCnt = newEngTrblComCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報のENG(故障)(共有)件数を1減算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void decEngTrblComCnt() {
        this.engTrblComCnt--;
    }

    /**
     * <p>[概 要] 発生中警報情報のENG(故障)(共有)件数を1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void incEngTrblComCnt() {
        this.engTrblComCnt++;
    }

    /**
     * <p>[概 要] 発生中警報情報の停電(共有)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電(共有)件数
     */
    public int getPowerFailComCnt() {
        return this.powerFailComCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報の停電(共有)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPowerFailComCnt 停電(共有)件数
     */
    public void setPowerFailComCnt(int newPowerFailComCnt) {
        this.powerFailComCnt = newPowerFailComCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報の停電(共有)件数を1減算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void decPowerFailComCnt() {
        this.powerFailComCnt--;
    }

    /**
     * <p>[概 要] 発生中警報情報の停電(共有)件数を1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void incPowerFailComCnt() {
        this.powerFailComCnt++;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報のB系(共有)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自ビルで発生したB系(共有)件数
     */
    public int getSelfBcComCnt() {
        return this.selfBcComCnt;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報のB系(共有)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBcComCnt 自ビルで発生したB系(共有)件数
     */
    public void setSelfBcComCnt(int newBcComCnt) {
        this.selfBcComCnt = newBcComCnt;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報のB系(共有)件数を 1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void incSelfBcComCnt() {
        this.selfBcComCnt++;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報のB系(共有)件数を 1減算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void decSelfBcComCnt() {
        this.selfBcComCnt--;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報の通信異常(共有)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自ビルで発生した通信異常(共有)件数
     */
    public int getSelfCommTrblComCnt() {
        return this.selfCommTrblComCnt;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報の通信異常(共有)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCommTrblComCnt 自ビルで発生した通信異常(共有)件数
     */
    public void setSelfCommTrblComCnt(int newCommTrblComCnt) {
        this.selfCommTrblComCnt = newCommTrblComCnt;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報の通信異常(共有)件数を 1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void incSelfCommTrblComCnt() {
        this.selfCommTrblComCnt++;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報の通信異常(共有)件数を 1減算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void decSelfCommTrblComCnt() {
        this.selfCommTrblComCnt--;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報のENG(運転)(共有)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自ビルで発生したENG(運転)(共有)件数
     */
    public int getSelfEngOpeComCnt() {
        return this.selfEngOpeComCnt;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報のENG(運転)(共有)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngOpeComCnt 自ビルで発生したENG(運転)(共有)件数
     */
    public void setSelfEngOpeComCnt(int newEngOpeComCnt) {
        this.selfEngOpeComCnt = newEngOpeComCnt;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報のENG(運転)(共有)件数を 1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void incSelfEngOpeComCnt() {
        this.selfEngOpeComCnt++;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報のENG(運転)(共有)件数を 1減算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void decSelfEngOpeComCnt() {
        this.selfEngOpeComCnt--;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報のENG(故障)(共有)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自ビルで発生したENG(故障)(共有)件数
     */
    public int getSelfEngTrblComCnt() {
        return this.selfEngTrblComCnt;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報のENG(故障)(共有)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngTrblComCnt 自ビルで発生したENG(故障)(共有)件数
     */
    public void setSelfEngTrblComCnt(int newEngTrblComCnt) {
        this.selfEngTrblComCnt = newEngTrblComCnt;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報のENG(故障)(共有)件数を 1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void incSelfEngTrblComCnt() {
        this.selfEngTrblComCnt++;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報のENG(故障)(共有)件数を 1減算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void decSelfEngTrblComCnt() {
        this.selfEngTrblComCnt--;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報の停電(共有)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自ビルで発生した停電(共有)件数
     */
    public int getSelfPowerFailComCnt() {
        return this.selfPowerFailComCnt;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報の停電(共有)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPowerFailComCnt 自ビルで発生した停電(共有)件数
     */
    public void setSelfPowerFailComCnt(int newPowerFailComCnt) {
        this.selfPowerFailComCnt = newPowerFailComCnt;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報の停電(共有)件数を 1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     **/
    public void incSelfPowerFailComCnt() {
        this.selfPowerFailComCnt++;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報の停電(共有)件数を 1減算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     **/
    public void decSelfPowerFailComCnt() {
        this.selfPowerFailComCnt--;
    }

    /**
     * <p>[概 要] 発生中警報情報のB系件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return B系件数
     */
    public int getBcCnt() {
        return this.bcCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報のB系件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBcCnt B系件数
     */
    public void setBcCnt(int newBcCnt) {
        this.bcCnt = newBcCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報のB系件数を1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void incBcCnt() {
        this.bcCnt++;
    }

    /**
     * <p>[概 要] 発生中警報情報の通信異常件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信異常件数
     */
    public int getCommTrblCnt() {
        return this.commTrblCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報の通信異常件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCommTrblCnt 通信異常件数
     */
    public void setCommTrblCnt(int newCommTrblCnt) {
        this.commTrblCnt = newCommTrblCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報の通信異常件数を1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void incCommTrblCnt() {
        this.commTrblCnt++;
    }

    /**
     * <p>[概 要] 発生中警報情報のENG(運転)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ENG(運転)件数
     */
    public int getEngOpeCnt() {
        return this.engOpeCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報のENG(運転)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngOpeCnt ENG(運転)件数
     */
    public void setEngOpeCnt(int newEngOpeCnt) {
        this.engOpeCnt = newEngOpeCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報のENG(運転)件数を1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void incEngOpeCnt() {
        this.engOpeCnt++;
    }

    /**
     * <p>[概 要] 発生中警報情報のENG(故障)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ENG(故障)件数
     */
    public int getEngTrblCnt() {
        return this.engTrblCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報のENG(故障)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngTrblCnt ENG(故障)件数
     */
    public void setEngTrblCnt(int newEngTrblCnt) {
        this.engTrblCnt = newEngTrblCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報のENG(故障)件数を1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void incEngTrblCnt() {
        this.engTrblCnt++;
    }

    /**
     * <p>[概 要] 発生中警報情報の停電件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電件数
     */
    public int getPowerFailCnt() {
        return this.powerFailCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報の停電件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPowerFailCnt 停電件数
     */
    public void setPowerFailCnt(int newPowerFailCnt) {
        this.powerFailCnt = newPowerFailCnt;
    }

    /**
     * <p>[概 要] 発生中警報情報の停電件数を1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void incPowerFailCnt() {
        this.powerFailCnt++;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報のB系件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自ビルで発生した発生中警報情報のB系件数
     */
    public int getSelfBcCnt() {
        return this.selfBcCnt;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報のB系件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelfBcCnt 自ビルで発生した発生中警報情報のB系件数
     */
    public void setSelfBcCnt(int newSelfBcCnt) {
        this.selfBcCnt = newSelfBcCnt;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報のB系件数を1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void incSelfBcCnt() {
        this.selfBcCnt++;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報の通信異常件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自ビルで発生した発生中警報情報の通信異常件数
     */
    public int getSelfCommTrblCnt() {
        return this.selfCommTrblCnt;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報の通信異常件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelfCommTrblCnt 自ビルで発生した発生中警報情報の通信異常件数
     */
    public void setSelfCommTrblCnt(int newSelfCommTrblCnt) {
        this.selfCommTrblCnt = newSelfCommTrblCnt;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報の通信異常件数を1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void incSelfCommTrblCnt() {
        this.selfCommTrblCnt++;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報のENG(運転)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自ビルで発生した発生中警報情報のENG(運転)件数
     */
    public int getSelfEngOpeCnt() {
        return this.selfEngOpeCnt;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報のENG(運転)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelfEngOpeCnt E自ビルで発生した発生中警報情報のENG(運転)件数
     */
    public void setSelfEngOpeCnt(int newSelfEngOpeCnt) {
        this.selfEngOpeCnt = newSelfEngOpeCnt;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報のENG(運転)件数を1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void incSelfEngOpeCnt() {
        this.selfEngOpeCnt++;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報のENG(故障)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自ビルで発生した発生中警報情報のENG(故障)件数
     */
    public int getSelfEngTrblCnt() {
        return this.selfEngTrblCnt;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報のENG(故障)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelfEngTrblCnt 自ビルで発生した発生中警報情報のENG(故障)件数
     */
    public void setSelfEngTrblCnt(int newSelfEngTrblCnt) {
        this.selfEngTrblCnt = newSelfEngTrblCnt;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報のENG(故障)件数を1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void incSelfEngTrblCnt() {
        this.selfEngTrblCnt++;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報の停電件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自ビルで発生した発生中警報情報の停電件数
     */
    public int getSelfPowerFailCnt() {
        return this.selfPowerFailCnt;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報の停電件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelfPowerFailCnt 自ビルで発生した発生中警報情報の停電件数
     */
    public void setSelfPowerFailCnt(int newSelfPowerFailCnt) {
        this.selfPowerFailCnt = newSelfPowerFailCnt;
    }

    /**
     * <p>[概 要] 自ビルで発生した発生中警報情報の停電件数を1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void incSelfPowerFailCnt() {
        this.selfPowerFailCnt++;
    }
    /**
     * <p>[概 要] 監視対象ビルフラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/03/23 CW22-0154SI対応により追加</p>
     * @return 監視対象ビルフラグ
     */
    public int getBillMonitoringTargetFlg() {
        return billMonitoringTargetFlg;
    }

    /**
     * <p>[概 要] 監視対象ビルフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/03/23 CW22-0154SI対応により追加</p>
     * @param newbillMonitoringTargetFlg 監視対象ビルフラグ
     */
    public void setBillMonitoringTargetFlg(int newbillMonitoringTargetFlg) {
        this.billMonitoringTargetFlg = newbillMonitoringTargetFlg;
    }

    /**
     * <p>[概 要] このビル情報に紐付く警報情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このビル情報に紐付く警報情報
     */
    public List getAlarmInfoList() {
        return this.alarmInfoList;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/03/23 CW22-0154SI対応により修正</p>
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
        // ビルランクCD
        sb.append(", blrankCd = ");
        sb.append(blrankCd);
        // ビルランク記号
        sb.append(", billRk = ");
        sb.append(billRkMark);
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
        // 通信異常(共有)件数
        sb.append(", commTrblComCnt = ");
        sb.append(commTrblComCnt);
        // 停電(共有)件数
        sb.append(", powerFailComCnt = ");
        sb.append(powerFailComCnt);
        // B系(共有)件数
        sb.append(", bCcomCnt = ");
        sb.append(bcComCnt);
        // ENG(運転)(共有)件数
        sb.append(", engOpeComCnt = ");
        sb.append(engOpeComCnt);
        // ENG(故障)(共有)件数
        sb.append(", engTrblComCnt = ");
        sb.append(engTrblComCnt);
        // 自ビルで発生した通信異常(共有)件数
        sb.append(", selfCommTrblComCnt = ");
        sb.append(selfCommTrblComCnt);
        // 自ビルで発生した停電(共有)件数
        sb.append(", selfPowerFailComCnt = ");
        sb.append(selfPowerFailComCnt);
        // 自ビルで発生したB系(共有)件数
        sb.append(", selfBcComCnt = ");
        sb.append(selfBcComCnt);
        // 自ビルで発生したENG(運転)(共有)件数
        sb.append(", selfEngOpeComCnt = ");
        sb.append(selfEngOpeComCnt);
        // 自ビルで発生したENG(故障)(共有)件数
        sb.append(", selfEngTrblComCnt = ");
        sb.append(selfEngTrblComCnt);
        // 自ビルで発生した通信異常件数
        sb.append(", commTrblCnt = ");
        sb.append(commTrblCnt);
        // 自ビルで発生した停電件数
        sb.append(", powerFailCnt = ");
        sb.append(powerFailCnt);
        // 自ビルで発生したB系件数
        sb.append(", bcCnt = ");
        sb.append(bcCnt);
        // 自ビルで発生したENG(運転)件数
        sb.append(", engOpeCnt = ");
        sb.append(engOpeCnt);
        // 自ビルで発生したENG(故障)件数
        sb.append(", engTrblCnt = ");
        sb.append(engTrblCnt);
        // 自ビルで発生した検索対象となる通信異常件数
        sb.append(", selfCommTrblCnt = ");
        sb.append(selfCommTrblCnt);
        // 自ビルで発生した検索対象となる停電件数
        sb.append(", selfPowerFailCnt = ");
        sb.append(selfPowerFailCnt);
        // 自ビルで発生した検索対象となるB系件数
        sb.append(", selfBcCnt = ");
        sb.append(selfBcCnt);
        // 自ビルで発生した検索対象となるENG(運転)件数
        sb.append(", selfEngOpeCnt = ");
        sb.append(selfEngOpeCnt);
        // 自ビルで発生した検索対象となるENG(故障)件数
        sb.append(", selfEngTrblCnt = ");
        sb.append(selfEngTrblCnt);
        //CW22-0154SI 追加開始
        //監視対象ビルフラグ
        sb.append(", billMonitoringTargetFlg= ");
        sb.append(billMonitoringTargetFlg);
        //CW22-0154SI 追加終了
        // このビル情報に紐付く警報情報
        sb.append(", alarmInfoList = {");
        if (alarmInfoList != null) {
            sb.append("{");
            for (int i = 0; i < alarmInfoList.size(); i++) {
                if (0 < i) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append(alarmInfoList.get(i));
            }
            sb.append("}");
        } else {
            sb.append(alarmInfoList);
        }

        return sb.toString();
    }
}

/*
 * $Log: BilSttnDetailBillInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */