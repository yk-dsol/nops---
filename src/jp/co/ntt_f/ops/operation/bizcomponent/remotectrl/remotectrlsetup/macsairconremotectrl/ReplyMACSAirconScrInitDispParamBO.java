package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

// CWK2-0168 SI4 追加開始
import java.sql.Timestamp;
// CWK2-0168 SI4 追加終了

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
// CWK2-0083 SP 追加開始
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.CtrlReqStatGroup;
// CWK2-0083 SP 追加終了
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.MACSAirconCtrlRsltGroup;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.OpeStatKomokuGroup;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.SeigyoKomokuGroup;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.TemptSetupManageGroup;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 画面初期表示処理（応答）パラメータです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>[履 歴] 2006/05/09 CWK2-0168 SI4 対応。</p>
 * <p>[履 歴] 2006/05/19 CWK2-0083 SP 対応。</p>
 * <p>[履 歴] 2006/09/14 CWK2-0174 PT2 対応。</p>
 * <p>[履 歴] 2007/12/10 v3_2-365 変更。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 * @author 2006/05/09 梅崎 聡 CWK2-0168 SI4 故障対応
 * @author 2006/05/19 梅崎 聡 CWK2-0083 SP 故障対応
 * @author 2006/09/14 瀧宮 善正 CWK2-0174PT2 故障対応
 * @author 2007/12/10 原口 雅則 v3_2-365 変更
 */
public final class ReplyMACSAirconScrInitDispParamBO
        extends AbstractMACSAirconRemoteCtrlComponentReplyParamBO
        implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReplyMACSAirconScrInitDispParamBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * コンテキストから応答パラメータを取得するためのキーです。
     */
    public static final String PARAM_KEY = "REPLY_MACS_AIRCON_SCR_INIT_DISP_BO";

    /**
     * ビル表示1です。
     */
    private int billDisp1;

    /**
     * ビル表示2です。
     */
    private int billDisp2;

    /**
     * ブロック支店CDです。
     */
    private int sitenCd = NullValueConstants.INT_NULL;

    /**
     * 県域支店CDです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;

    /**
     * サービスセンタCDです。
     */
    private int scCd = NullValueConstants.INT_NULL;

    /**
     * ビルIDです。
     */
    private String billId;

    /**
     * ビル名称です。
     */
    private String billNm;

    /**
     * ビル読み仮名称です。
     */
    private String billKnm;

    /**
     * ビルランクCDです。
     */
    private int blrankCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社CD(ビル)です。
     */
    private int sisnkaiBiCd = NullValueConstants.INT_NULL;

    /**
     * ブロック支店名称です。
     */
    private String sitenNm;

    /**
     * 県域支店名称です。
     */
    private String eigyoNm;

    /**
     * サービスセンタ名称です。
     */
    private String scNm;

    /**
     * 資産管理会社名称(ビル)です。
     */
    private String sisnkaiBiNm;

    /**
     * ビルランクです。
     */
    private String blrank;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 監視装置名称(共有)です。
     */
    private String sotNm1;

    /**
     * 監視装置名称(個別)です。
     */
    private String sotNm2;

    /**
     * 号器です。
     */
    private int goki = NullValueConstants.INT_NULL;

    /**
     * 機器品名CDです。
     */
    private long kikiCd = NullValueConstants.LONG_NULL;

    /**
     * 装置区分CDです。
     */
    private int sotikbnCd = NullValueConstants.INT_NULL;

    /**
     * 設置フロアCDです。
     */
    private int floorCd = NullValueConstants.INT_NULL;

    /**
     * 装置群CDです。
     */
    private int sotignCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社CD(設備)です。
     */
    private int sisnkaiSoCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理事業所CDです。
     */
    private int sisnjgshCd = NullValueConstants.INT_NULL;

    /**
     * 設置フロア名称です。
     */
    private String floorNm;

    /**
     * 装置群名称です。
     */
    private String sotignNm;

    /**
     * 資産管理会社名称(設備)です。
     */
    private String sisnkaiSoNm;

    /**
     * 資産管理事業所名称です。
     */
    private String sisnjgshNm;

    /**
     * 温度設定値繰り返し数です。
     */
    private int temptSetupManageGroupNum = 0;

    /**
     * 温度設定値情報です。
     */
    private TemptSetupManageGroup[] temptSetupManageGroup;

    /**
     * 設備資産管理事業所名称です。
     */
    private String sisnJgsh;

    /**
     * ＭＡＣＳ装置判定区分です。
     */
    private String macsSotiKbn;

    /**
     * 運転状態取得タイマ間隔です。
     */
    private int untnJyotaiSyutokuTimer = NullValueConstants.INT_NULL;

    /**
     * 温度情報取得タイマ間隔です。
     */
    private int ondoJyohoSyutoku = NullValueConstants.INT_NULL;

    /**
     * 遠隔制御項目情報です。
     */
    private SeigyoKomokuGroup[] seigyoKomokuGroup;

    /**
     * 運転状態項目情報です。
     */
    private OpeStatKomokuGroup[] opeStatKomokuGroup;

    /**
     * MACS空調制御結果数です。
     */
    private int macsAirconCtrlRsltGroupNum = 0;

    /**
     * MACS空調制御結果情報です。
     */
    private MACSAirconCtrlRsltGroup[] macsAirconCtrlRsltGroup;

    // CWK2-0168 SI4 追加開始
    /**
     * 前回取得日時です。
     */
    private Timestamp beforeGetTime;
    // CWK2-0168 SI4 追加終了

    // CWK2-0083 SP 追加開始
    /**
     * 制御要求状態です。
     */
    private CtrlReqStatGroup[] ctrlReqStatGroup;
    // CWK2-0083 SP 追加終了

    // CWK2-0174PT2 追加開始
    /**
     * 制御要求状態有無フラグです。
     */
    private boolean ctlrReqStatFlg = false;
    // CWK2-0174PT2 追加終了

    // v3_2-365 追加開始
    /**
     * ビル特異情報有無フラグです。
     */
    private int billTokuiUmFlg = NullValueConstants.INT_NULL;

    /**
     * 設備特異情報有無フラグです。
     */
    private int sotiTokuiUmFlg = NullValueConstants.INT_NULL;
    // v3_2-365 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ReplyMACSAirconScrInitDispParamBO() {

        super();
    }


    /**
     * <p>[概 要] ビル表示1を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル表示1
     */
    public int getBillDisp1() {

        return billDisp1;
    }


    /**
     * <p>[概 要] ビル表示1を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillDisp1 ビル表示1
     */
    public void setBillDisp1(int newBillDisp1) {

        billDisp1 = newBillDisp1;
    }


    /**
     * <p>[概 要] ビル表示2を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル表示2
     */
    public int getBillDisp2() {

        return billDisp2;
    }


    /**
     * <p>[概 要] ビル表示2を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillDisp2 ビル表示2
     */
    public void setBillDisp2(int newBillDisp2) {

        billDisp2 = newBillDisp2;
    }


    /**
     * <p>[概 要] ブロック支店CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店CD
     */
    public int getSitenCd() {

        return sitenCd;
    }


    /**
     * <p>[概 要] ブロック支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd ブロック支店CD
     */
    public void setSitenCd(int newSitenCd) {

        sitenCd = newSitenCd;
    }


    /**
     * <p>[概 要] 県域支店CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店CD
     */
    public int getEigyoCd() {

        return eigyoCd;
    }


    /**
     * <p>[概 要] 県域支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店CD
     */
    public void setEigyoCd(int newEigyoCd) {

        eigyoCd = newEigyoCd;
    }


    /**
     * <p>[概 要] サービスセンタCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタCD
     */
    public int getScCd() {

        return scCd;
    }


    /**
     * <p>[概 要] サービスセンタCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCd サービスセンタCD
     */
    public void setScCd(int newScCd) {

        scCd = newScCd;
    }


    /**
     * <p>[概 要] ビルIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    public String getBillId() {

        return billId;
    }


    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルID
     */
    public void setBillId(String newBillId) {

        billId = newBillId;
    }


    /**
     * <p>[概 要] ビル名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称
     */
    public String getBillNm() {

        return billNm;
    }


    /**
     * <p>[概 要] ビル名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillNm ビル名称
     */
    public void setBillNm(String newBillNm) {

        billNm = newBillNm;
    }


    /**
     * <p>[概 要] ビル読み仮名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル読み仮名称
     */
    public String getBillKnm() {

        return billKnm;
    }


    /**
     * <p>[概 要] ビル読み仮名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillKnm ビル読み仮名称
     */
    public void setBillKnm(String newBillKnm) {

        billKnm = newBillKnm;
    }


    /**
     * <p>[概 要] ビルランクCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランクCD
     */
    public int getBlrankCd() {

        return blrankCd;
    }


    /**
     * <p>[概 要] ビルランクCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlrankCd ビルランクCD
     */
    public void setBlrankCd(int newBlrankCd) {

        blrankCd = newBlrankCd;
    }


    /**
     * <p>[概 要] 資産管理会社CD(ビル)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社CD(ビル)
     */
    public int getSisnkaiBiCd() {

        return sisnkaiBiCd;
    }


    /**
     * <p>[概 要] 資産管理会社CD(ビル)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiBiCd 資産管理会社CD(ビル)
     */
    public void setSisnkaiBiCd(int newSisnkaiBiCd) {

        sisnkaiBiCd = newSisnkaiBiCd;
    }


    /**
     * <p>[概 要] ブロック支店名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店名称
     */
    public String getSitenNm() {

        return sitenNm;
    }


    /**
     * <p>[概 要] ブロック支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenNm ブロック支店名称
     */
    public void setSitenNm(String newSitenNm) {

        sitenNm = newSitenNm;
    }


    /**
     * <p>[概 要] 県域支店名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店名称
     */
    public String getEigyoNm() {

        return eigyoNm;
    }


    /**
     * <p>[概 要] 県域支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoNm 県域支店名称
     */
    public void setEigyoNm(String newEigyoNm) {

        eigyoNm = newEigyoNm;
    }


    /**
     * <p>[概 要] サービスセンタ名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ名称
     */
    public String getScNm() {

        return scNm;
    }


    /**
     * <p>[概 要] サービスセンタ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScNm サービスセンタ名称
     */
    public void setScNm(String newScNm) {

        scNm = newScNm;
    }


    /**
     * <p>[概 要] 資産管理会社名称(ビル)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社名称(ビル)
     */
    public String getSisnkaiBiNm() {

        return sisnkaiBiNm;
    }


    /**
     * <p>[概 要] 資産管理会社名称(ビル)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiBiNm 資産管理会社名称(ビル)
     */
    public void setSisnkaiBiNm(String newSisnkaiBiNm) {

        sisnkaiBiNm = newSisnkaiBiNm;
    }


    /**
     * <p>[概 要] ビルランクを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランク
     */
    public String getBlrank() {

        return blrank;
    }


    /**
     * <p>[概 要] ビルランクを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlrank ビルランク
     */
    public void setBlrank(String newBlrank) {

        blrank = newBlrank;
    }


    /**
     * <p>[概 要] 監視装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    public String getSotiId() {

        return sotiId;
    }


    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {

        sotiId = newSotiId;
    }


    /**
     * <p>[概 要] 監視装置名称(共有)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称(共有)
     */
    public String getSotNm1() {

        return sotNm1;
    }


    /**
     * <p>[概 要] 監視装置名称(共有)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotNm1 監視装置名称(共有)
     */
    public void setSotNm1(String newSotNm1) {

        sotNm1 = newSotNm1;
    }


    /**
     * <p>[概 要] 監視装置名称(個別)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称(個別)
     */
    public String getSotNm2() {

        return sotNm2;
    }


    /**
     * <p>[概 要] 監視装置名称(個別)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotNm2 監視装置名称(個別)
     */
    public void setSotNm2(String newSotNm2) {

        sotNm2 = newSotNm2;
    }


    /**
     * <p>[概 要] 号器を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 号器
     */
    public int getGoki() {

        return goki;
    }


    /**
     * <p>[概 要] 号器を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGoki 号器
     */
    public void setGoki(int newGoki) {

        goki = newGoki;
    }


    /**
     * <p>[概 要] 機器品名CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機器品名CD
     */
    public long getKikiCd() {

        return kikiCd;
    }


    /**
     * <p>[概 要] 機器品名CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKikiCd 機器品名CD
     */
    public void setKikiCd(long newKikiCd) {

        kikiCd = newKikiCd;
    }


    /**
     * <p>[概 要] 装置区分CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置区分CD
     */
    public int getSotikbnCd() {

        return sotikbnCd;
    }


    /**
     * <p>[概 要] 装置区分CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotikbnCd 装置区分CD
     */
    public void setSotikbnCd(int newSotikbnCd) {

        sotikbnCd = newSotikbnCd;
    }


    /**
     * <p>[概 要] 設置フロアCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロアCD
     */
    public int getFloorCd() {

        return floorCd;
    }


    /**
     * <p>[概 要] 設置フロアCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorCd 設置フロアCD
     */
    public void setFloorCd(int newFloorCd) {

        floorCd = newFloorCd;
    }


    /**
     * <p>[概 要] 装置群CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置群CD
     */
    public int getSotignCd() {

        return sotignCd;
    }


    /**
     * <p>[概 要] 装置群CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotignCd 装置群CD
     */
    public void setSotignCd(int newSotignCd) {

        sotignCd = newSotignCd;
    }


    /**
     * <p>[概 要] 資産管理会社CD(設備)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社CD(設備)
     */
    public int getSisnkaiSoCd() {

        return sisnkaiSoCd;
    }


    /**
     * <p>[概 要] 資産管理会社CD(設備)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiSoCd 資産管理会社CD(設備)
     */
    public void setSisnkaiSoCd(int newSisnkaiSoCd) {

        sisnkaiSoCd = newSisnkaiSoCd;
    }


    /**
     * <p>[概 要] 資産管理事業所CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所CD
     */
    public int getSisnjgshCd() {

        return sisnjgshCd;
    }


    /**
     * <p>[概 要] 資産管理事業所CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshCd 資産管理事業所CD
     */
    public void setSisnjgshCd(int newSisnjgshCd) {

        sisnjgshCd = newSisnjgshCd;
    }


    /**
     * <p>[概 要] 設置フロア名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロア名称
     */
    public String getFloorNm() {

        return floorNm;
    }


    /**
     * <p>[概 要] 設置フロア名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorNm 設置フロア名称
     */
    public void setFloorNm(String newFloorNm) {

        floorNm = newFloorNm;
    }


    /**
     * <p>[概 要] 装置群名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置群名称
     */
    public String getSotignNm() {

        return sotignNm;
    }


    /**
     * <p>[概 要] 装置群名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotignNm 装置群名称
     */
    public void setSotignNm(String newSotignNm) {

        sotignNm = newSotignNm;
    }


    /**
     * <p>[概 要] 資産管理会社名称(設備)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社名称(設備)
     */
    public String getSisnkaiSoNm() {

        return sisnkaiSoNm;
    }


    /**
     * <p>[概 要] 資産管理会社名称(設備)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiSoNm 資産管理会社名称(設備)
     */
    public void setSisnkaiSoNm(String newSisnkaiSoNm) {

        sisnkaiSoNm = newSisnkaiSoNm;
    }


    /**
     * <p>[概 要] 資産管理事業所名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所名称
     */
    public String getSisnjgshNm() {

        return sisnjgshNm;
    }


    /**
     * <p>[概 要] 資産管理事業所名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshNm 資産管理事業所名称
     */
    public void setSisnjgshNm(String newSisnjgshNm) {

        sisnjgshNm = newSisnjgshNm;
    }


    /**
     * <p>[概 要] ＭＡＣＳ装置判定区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMacsSotiKbn ＭＡＣＳ装置判定区分
     */
    public void setMacsSotiKbn(String newMacsSotiKbn) {

        macsSotiKbn = newMacsSotiKbn;
    }


    /**
     * <p>[概 要] ＭＡＣＳ装置判定区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＭＡＣＳ装置判定区分
     */
    public String getMacsSotiKbn() {

        return macsSotiKbn;
    }


    /**
     * <p>[概 要] 温度設定値繰り返し数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 温度設定値繰り返し数
     */
    public int getTemptSetupManageGroupNum() {

        return temptSetupManageGroupNum;
    }


    /**
     * <p>[概 要] 温度設定値繰り返し数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTemptSetupManageGroupNum 温度設定値繰り返し数
     */
    public void setTemptSetupManageGroupNum(int newTemptSetupManageGroupNum) {

        temptSetupManageGroupNum = newTemptSetupManageGroupNum;
    }


    /**
     * <p>[概 要] 温度設定値情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 温度設定値情報
     */
    public TemptSetupManageGroup[] getTemptSetupManageGroup() {

        return temptSetupManageGroup;
    }


    /**
     * <p>[概 要] 温度設定値情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTemptSetupManageGroup 温度設定値情報
     */
    public void setTemptSetupManageGroup(TemptSetupManageGroup[] newTemptSetupManageGroup) {

        temptSetupManageGroup = newTemptSetupManageGroup;
    }


    /**
     * <p>[概 要] 設備資産管理事業所名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備資産管理事業所名称
     */
    public String getSisnJgsh() {

        return sisnJgsh;
    }


    /**
     * <p>[概 要] 設備資産管理事業所名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnJgsh 設備資産管理事業所名称
     */
    public void setSisnJgsh(String newSisnJgsh) {

        sisnJgsh = newSisnJgsh;
    }


    /**
     * <p>[概 要] 運転状態取得タイマ間隔を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態取得タイマ間隔
     */
    public int getUntnJyotaiSyutokuTimer() {

        return untnJyotaiSyutokuTimer;
    }


    /**
     * <p>[概 要] 運転状態取得タイマ間隔を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUntnJyotaiSyutokuTimer 運転状態取得タイマ間隔
     */
    public void setUntnJyotaiSyutokuTimer(int newUntnJyotaiSyutokuTimer) {

        untnJyotaiSyutokuTimer = newUntnJyotaiSyutokuTimer;
    }


    /**
     * <p>[概 要] 温度情報取得タイマ間隔を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 温度情報取得タイマ間隔
     */
    public int getOndoJyohoSyutoku() {

        return ondoJyohoSyutoku;
    }


    /**
     * <p>[概 要] 温度情報取得タイマ間隔を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOndoJyohoSyutoku 温度情報取得タイマ間隔
     */
    public void setOndoJyohoSyutoku(int newOndoJyohoSyutoku) {

        ondoJyohoSyutoku = newOndoJyohoSyutoku;
    }


    /**
     * <p>[概 要] 遠隔制御項目情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御項目情報
     */
    public SeigyoKomokuGroup[] getSeigyoKomokuGroup() {

        return seigyoKomokuGroup;
    }


    /**
     * <p>[概 要] 遠隔制御項目情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyoKomokuGroup 遠隔制御項目情報
     */
    public void setSeigyoKomokuGroup(SeigyoKomokuGroup[] newSeigyoKomokuGroup) {

        seigyoKomokuGroup = newSeigyoKomokuGroup;
    }


    /**
     * <p>[概 要] 運転状態項目情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態項目情報
     */
    public OpeStatKomokuGroup[] getOpeStatKomokuGroup() {

        return opeStatKomokuGroup;
    }


    /**
     * <p>[概 要] 運転状態項目情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpeStatKomokuGroup 運転状態項目情報
     */
    public void setOpeStatKomokuGroup(OpeStatKomokuGroup[] newOpeStatKomokuGroup) {

        opeStatKomokuGroup = newOpeStatKomokuGroup;
    }


    /**
     * <p>[概 要] MACS空調制御結果数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MACS空調制御結果数
     */
    public int getMacsAirconCtrlRsltGroupNum() {

        return macsAirconCtrlRsltGroupNum;
    }


    /**
     * <p>[概 要] MACS空調制御結果数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMacsAirconCtrlRsltGroupNum MACS空調制御結果数
     */
    public void setMacsAirconCtrlRsltGroupNum(int newMacsAirconCtrlRsltGroupNum) {

        macsAirconCtrlRsltGroupNum = newMacsAirconCtrlRsltGroupNum;
    }


    /**
     * <p>[概 要] MACS空調制御結果情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MACS空調制御結果情報
     */
    public MACSAirconCtrlRsltGroup[] getMacsAirconCtrlRsltGroup() {

        return macsAirconCtrlRsltGroup;
    }


    /**
     * <p>[概 要] MACS空調制御結果情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMacsAirconCtrlRsltGroup MACS空調制御結果情報
     */
    public void setMacsAirconCtrlRsltGroup(
                    MACSAirconCtrlRsltGroup[] newMacsAirconCtrlRsltGroup) {

        macsAirconCtrlRsltGroup = newMacsAirconCtrlRsltGroup;
    }


    /**
     * <p>[概 要] 前回取得日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0168SI4対応により追加。</p>
     * @return 前回取得日時
     */
    public Timestamp getBeforeGetTime() {

        return beforeGetTime;
    }


    /**
     * <p>[概 要] 前回取得日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0168SI4対応により追加。</p>
     * @param newBeforeGetTime 前回取得日時
     */
    public void setBeforeGetTime(Timestamp newBeforeGetTime) {

        beforeGetTime = newBeforeGetTime;
    }


    /**
     * <p>[概 要] 制御要求状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @return 制御要求状態
     */
    public CtrlReqStatGroup[] getCtrlReqStatGroup() {

        return ctrlReqStatGroup;
    }


    /**
     * <p>[概 要] 制御要求状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @param newCtrlReqStatGroup 制御要求状態
     */
    public void setCtrlReqStatGroup(CtrlReqStatGroup[] newCtrlReqStatGroup) {

        ctrlReqStatGroup = newCtrlReqStatGroup;
    }


    /**
     * <p>[概 要] 制御要求状態フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0174PT2対応により追加。</p>
     * @return ctlrReqStatFlg 制御要求状態フラグ
     */
    public boolean getCtrlReqStatFlg() {
        return ctlrReqStatFlg;
    }


    /**
     * <p>[概 要] 制御要求状態フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0174PT2対応により追加。</p>
     * @param newCtlrReqStatFlg 制御要求状態フラグ
     */
    public void setCtrlReqStatFlg(boolean newCtlrReqStatFlg) {
        ctlrReqStatFlg = newCtlrReqStatFlg;
    }

    /**
     * <p>[概 要] ビル特異情報有無フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/12/10 v3_2-365 追加。</p>
     * @return ビル特異情報有無フラグ
     */
    public int getBillTokuiUmFlg() {
        return billTokuiUmFlg;
    }

    /**
     * <p>[概 要] ビル特異情報有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/12/10 v3_2-365 追加。</p>
     * @param newBillTokuiUmFlg ビル特異情報有無フラグ
     */
    public void setBillTokuiUmFlg(int newBillTokuiUmFlg) {
        billTokuiUmFlg = newBillTokuiUmFlg;
    }

    /**
     * <p>[概 要] 設備特異情報有無フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/12/10 v3_2-365 追加。</p>
     * @return 設備特異情報有無フラグ
     */
    public int getSotiTokuiUmFlg() {
        return sotiTokuiUmFlg;
    }

    /**
     * <p>[概 要] 設備特異情報有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/12/10 v3_2-365 追加。</p>
     * @param newSotiTokuiUmFlg 設備特異情報有無フラグ
     */
    public void setSotiTokuiUmFlg(int newSotiTokuiUmFlg) {
        sotiTokuiUmFlg = newSotiTokuiUmFlg;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", billDisp1 = ");
        sb.append(billDisp1);
        sb.append(", billDisp2 = ");
        sb.append(billDisp2);
        sb.append(", temptSetupValGroupNum = ");
        sb.append(temptSetupManageGroupNum);
        for (int i = 0; i < temptSetupManageGroupNum && i < temptSetupManageGroup.length; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(String.valueOf(i));
            sb.append("] = ");
            sb.append(temptSetupManageGroup[i].toString());
        }
        sb.append(", sisnJgsh = ");
        sb.append(sisnJgsh);
        sb.append(", untnJyotaiSyutokuTimer = ");
        sb.append(untnJyotaiSyutokuTimer);
        sb.append(", ondoJyohoSyutoku = ");
        sb.append(ondoJyohoSyutoku);
        sb.append("[0] = ");
        sb.append(macsAirconCtrlRsltGroupNum);
        for (int i = 0; i < macsAirconCtrlRsltGroupNum && i < macsAirconCtrlRsltGroup.length; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(String.valueOf(i));
            sb.append("] = ");
            sb.append(macsAirconCtrlRsltGroup[i].toString());
        }
        // CWK2-0168 SI4 追加開始
        sb.append(", beforeGetTime = ");
        sb.append(beforeGetTime);
        // CWK2-0168 SI4 追加終了
        // CWK2-0083 SP 追加開始
        sb.append(", ctrlReqStatGroup = ");
        if (ctrlReqStatGroup != null) {
            for (int i = 0; i < ctrlReqStatGroup.length; i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(String.valueOf(i));
                sb.append("] = ");
                sb.append(ctrlReqStatGroup[i].toString(i));
            }
        }
        // CWK2-0083 SP 追加終了
        // CWK2-0174PT2 追加開始
        sb.append(", ctlrReqStatFlg = ");
        sb.append(ctlrReqStatFlg);
        // CWK2-0174PT2 追加終了

        // v3_2-365 追加開始
        sb.append(", billTokuiUmFlg = ");
        sb.append(billTokuiUmFlg);
        sb.append(", sotiTokuiUmFlg = ");
        sb.append(sotiTokuiUmFlg);
        // v3_2-365 追加終了

        return sb.toString();

    }
}
/*
 * $Log: ReplyMACSAirconScrInitDispParamBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
