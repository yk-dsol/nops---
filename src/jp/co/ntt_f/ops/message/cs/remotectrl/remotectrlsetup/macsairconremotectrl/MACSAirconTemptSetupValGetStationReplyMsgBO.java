package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] 「ＭＡＣＳ空調遠隔制御」ＭＡＣＳ空調温度設定値取得常駐応答電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>[履 歴] 2006/05/19 CWK2-0083 SP 対応。</p>
 * <p>[履 歴] 2007/11/01 v3_2-365 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 * @author 2006/05/19 梅崎 聡 CWK2-0083 SP 故障対応
 * @author 2007/11/01 原口 雅則 v3_2-365 変更
 */
public class MACSAirconTemptSetupValGetStationReplyMsgBO extends
                AbstractMACSAirconRemoteCtrlResponseMsgBO implements
                // CWK2-0083 SP 修正開始
//              ITemptSetupValGetInfo {
                ITemptSetupValGetInfo, IBillEquipRelInfo {
                // CWK2-0083 SP 修正終了

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconTemptSetupValGetStationReplyMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 代表点温度情報件数です。
     */
    private int daihyoOndoGroupNum = 0;

    /**
     * 代表点温度情報です。
     */
    private DaihyoOndoGroup[] daihyoOndoGroup = null;

    /**
     * 空調温度設定取得結果です。
     */
    private int ondoKekka = NullValueConstants.INT_NULL;

    /**
     * ユニット設定値情報件数です。
     */
    private int unitSetupStatGroupNum = 0;

    /**
     * ユニット設定値情報です。
     */
    private UnitSetupStatGroup[] unitSetupStatGroup = null;

    /**
     * 採取時刻です。
     */
    private Timestamp time;

    /**
     * MACS空調制御結果数（温度設定値）です。
     */
    private int macsAirconCtrlTemptRsltGroupNum = 0;

    /**
     * MACS空調制御結果情報（温度設定値）です。
     */
    private MACSAirconCtrlOpeStatRsltGroup[] macsAirconCtrlTemptRsltGroup;

    // CWK2-0083 SP 追加開始
    /**
     * ビル表示1です。
     */
    private int billDisp1 = NullValueConstants.INT_NULL;

    /**
     * ビル表示2です。
     */
    private int billDisp2 = NullValueConstants.INT_NULL;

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
    // CWK2-0083 SP 追加終了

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

    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public MACSAirconTemptSetupValGetStationReplyMsgBO(AbstractCsMessage requestMessage) {

        super(requestMessage);
    }


    /**
     * <p>[概 要] 代表点温度情報件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 代表点温度情報件数
     */
    public int getDaihyoOndoGroupNum() {

        return daihyoOndoGroupNum;
    }


    /**
     * <p>[概 要] 代表点温度情報件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDaihyoOndoGroupNum 代表点温度情報件数
     */
    public void setDaihyoOndoGroupNum(int newDaihyoOndoGroupNum) {

        daihyoOndoGroupNum = newDaihyoOndoGroupNum;
    }


    /**
     * <p>[概 要] 代表点温度情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 代表点温度情報
     */
    public DaihyoOndoGroup[] getDaihyoOndoGroup() {

        return daihyoOndoGroup;
    }


    /**
     * <p>[概 要] 代表点温度情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDaihyoOndoGroup 代表点温度情報
     */
    public void setDaihyoOndoGroup(DaihyoOndoGroup[] newDaihyoOndoGroup) {

        daihyoOndoGroup = newDaihyoOndoGroup;
    }


    /**
     * <p>[概 要] 空調温度設定取得結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 空調温度設定取得結果
     */
    public int getOndoKekka() {

        return ondoKekka;
    }


    /**
     * <p>[概 要] 空調温度設定取得結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOndoKekka 空調温度設定取得結果
     */
    public void setOndoKekka(int newOndoKekka) {

        ondoKekka = newOndoKekka;
    }


    /**
     * <p>[概 要] ユニット設定値情報件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユニット設定値情報件数
     */
    public int getUnitSetupStatGroupNum() {

        return unitSetupStatGroupNum;
    }


    /**
     * <p>[概 要] ユニット設定値情報件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUnitSetupStatGroupNum ユニット設定値情報件数
     */
    public void setUnitSetupStatGroupNum(int newUnitSetupStatGroupNum) {

        unitSetupStatGroupNum = newUnitSetupStatGroupNum;
    }


    /**
     * <p>[概 要] ユニット設定値情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユニット設定値情報
     */
    public UnitSetupStatGroup[] getUnitSetupStatGroup() {

        return unitSetupStatGroup;
    }


    /**
     * <p>[概 要] ユニット設定値情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUnitSetupStatGroup ユニット設定値情報
     */
    public void setUnitSetupStatGroup(UnitSetupStatGroup[] newUnitSetupStatGroup) {

        unitSetupStatGroup = newUnitSetupStatGroup;
    }


    /**
     * <p>[概 要] 採取時刻を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 採取時刻
     */
    public Timestamp getTime() {

        return time;
    }


    /**
     * <p>[概 要] 採取時刻を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTime 採取時刻
     */
    public void setTime(Timestamp newTime) {

        time = newTime;
    }


    /**
     * <p>[概 要] MACS空調制御結果数（温度取得）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MACS空調制御結果数（温度取得）
     */
    public int getMacsAirconCtrlTemptRsltGroupNum() {

        return macsAirconCtrlTemptRsltGroupNum;
    }


    /**
     * <p>[概 要] MACS空調制御結果数（温度取得）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMacsAirconCtrlTemptRsltGroupNum MACS空調制御結果数（温度取得）
     */
    public void setMacsAirconCtrlTemptRsltGroupNum(int newMacsAirconCtrlTemptRsltGroupNum) {

        macsAirconCtrlTemptRsltGroupNum = newMacsAirconCtrlTemptRsltGroupNum;
    }


    /**
     * <p>[概 要] MACS空調制御結果情報（温度取得）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MACS空調制御結果情報（温度取得）
     */
    public MACSAirconCtrlOpeStatRsltGroup[] getMacsAirconCtrlTemptRsltGroup() {

        return macsAirconCtrlTemptRsltGroup;
    }


    /**
     * <p>[概 要] MACS空調制御結果情報（温度取得）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMacsAirconCtrlTemptRsltGroup MACS空調制御結果情報（温度取得）
     */
    public void setMacsAirconCtrlTemptRsltGroup(
            MACSAirconCtrlOpeStatRsltGroup[] newMacsAirconCtrlTemptRsltGroup) {

        macsAirconCtrlTemptRsltGroup = newMacsAirconCtrlTemptRsltGroup;
    }


    /**
     * <p>[概 要] ビル表示1を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @return ビル表示1
     */
    public int getBillDisp1() {

        return billDisp1;
    }


    /**
     * <p>[概 要] ビル表示1を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @param newBillDisp1 ビル表示1
     */
    public void setBillDisp1(int newBillDisp1) {

        billDisp1 = newBillDisp1;
    }


    /**
     * <p>[概 要] ビル表示2を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @return ビル表示2
     */
    public int getBillDisp2() {

        return billDisp2;
    }


    /**
     * <p>[概 要] ビル表示2を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @param newBillDisp2 ビル表示2
     */
    public void setBillDisp2(int newBillDisp2) {

        billDisp2 = newBillDisp2;
    }


    /**
     * <p>[概 要] ブロック支店CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @return ブロック支店CD
     */
    public int getSitenCd() {

        return sitenCd;
    }


    /**
     * <p>[概 要] ブロック支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @param newSitenCd ブロック支店CD
     */
    public void setSitenCd(int newSitenCd) {

        sitenCd = newSitenCd;
    }


    /**
     * <p>[概 要] 県域支店CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @return 県域支店CD
     */
    public int getEigyoCd() {

        return eigyoCd;
    }


    /**
     * <p>[概 要] 県域支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @param newEigyoCd 県域支店CD
     */
    public void setEigyoCd(int newEigyoCd) {

        eigyoCd = newEigyoCd;
    }


    /**
     * <p>[概 要] サービスセンタCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @return サービスセンタCD
     */
    public int getScCd() {

        return scCd;
    }


    /**
     * <p>[概 要] サービスセンタCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @param newScCd サービスセンタCD
     */
    public void setScCd(int newScCd) {

        scCd = newScCd;
    }


    /**
     * <p>[概 要] ビルIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @return ビルID
     */
    public String getBillId() {

        return billId;
    }


    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @param newBillId ビルID
     */
    public void setBillId(String newBillId) {

        billId = newBillId;
    }


    /**
     * <p>[概 要] ビル名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @return ビル名称
     */
    public String getBillNm() {

        return billNm;
    }


    /**
     * <p>[概 要] ビル名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @param newBillNm ビル名称
     */
    public void setBillNm(String newBillNm) {

        billNm = newBillNm;
    }


    /**
     * <p>[概 要] ビル読み仮名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @return ビル読み仮名称
     */
    public String getBillKnm() {

        return billKnm;
    }


    /**
     * <p>[概 要] ビル読み仮名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @param newBillKnm ビル読み仮名称
     */
    public void setBillKnm(String newBillKnm) {

        billKnm = newBillKnm;
    }


    /**
     * <p>[概 要] ビルランクCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @return ビルランクCD
     */
    public int getBlrankCd() {

        return blrankCd;
    }


    /**
     * <p>[概 要] ビルランクCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @param newBlrankCd ビルランクCD
     */
    public void setBlrankCd(int newBlrankCd) {

        blrankCd = newBlrankCd;
    }


    /**
     * <p>[概 要] 資産管理会社CD(ビル)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @return 資産管理会社CD(ビル)
     */
    public int getSisnkaiBiCd() {

        return sisnkaiBiCd;
    }


    /**
     * <p>[概 要] 資産管理会社CD(ビル)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @param newSisnkaiBiCd 資産管理会社CD(ビル)
     */
    public void setSisnkaiBiCd(int newSisnkaiBiCd) {

        sisnkaiBiCd = newSisnkaiBiCd;
    }


    /**
     * <p>[概 要] ブロック支店名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @return ブロック支店名称
     */
    public String getSitenNm() {

        return sitenNm;
    }


    /**
     * <p>[概 要] ブロック支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @param newSitenNm ブロック支店名称
     */
    public void setSitenNm(String newSitenNm) {

        sitenNm = newSitenNm;
    }


    /**
     * <p>[概 要] 県域支店名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @return 県域支店名称
     */
    public String getEigyoNm() {

        return eigyoNm;
    }


    /**
     * <p>[概 要] 県域支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @param newEigyoNm 県域支店名称
     */
    public void setEigyoNm(String newEigyoNm) {

        eigyoNm = newEigyoNm;
    }


    /**
     * <p>[概 要] サービスセンタ名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @return サービスセンタ名称
     */
    public String getScNm() {

        return scNm;
    }


    /**
     * <p>[概 要] サービスセンタ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @param newScNm サービスセンタ名称
     */
    public void setScNm(String newScNm) {

        scNm = newScNm;
    }


    /**
     * <p>[概 要] 資産管理会社名称(ビル)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @return 資産管理会社名称(ビル)
     */
    public String getSisnkaiBiNm() {

        return sisnkaiBiNm;
    }


    /**
     * <p>[概 要] 資産管理会社名称(ビル)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @param newSisnkaiBiNm 資産管理会社名称(ビル)
     */
    public void setSisnkaiBiNm(String newSisnkaiBiNm) {

        sisnkaiBiNm = newSisnkaiBiNm;
    }


    /**
     * <p>[概 要] ビルランクを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @return ビルランク
     */
    public String getBlrank() {

        return blrank;
    }


    /**
     * <p>[概 要] ビルランクを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @param newBlrank ビルランク
     */
    public void setBlrank(String newBlrank) {

        blrank = newBlrank;
    }


    /**
     * <p>[概 要] 監視装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @return 監視装置ID
     */
    public String getSotiId() {

        return sotiId;
    }


    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {

        sotiId = newSotiId;
    }


    /**
     * <p>[概 要] 監視装置名称(共有)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @return 監視装置名称(共有)
     */
    public String getSotNm1() {

        return sotNm1;
    }


    /**
     * <p>[概 要] 監視装置名称(共有)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @param newSotNm1 監視装置名称(共有)
     */
    public void setSotNm1(String newSotNm1) {

        sotNm1 = newSotNm1;
    }


    /**
     * <p>[概 要] 監視装置名称(個別)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @return 監視装置名称(個別)
     */
    public String getSotNm2() {

        return sotNm2;
    }


    /**
     * <p>[概 要] 監視装置名称(個別)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @param newSotNm2 監視装置名称(個別)
     */
    public void setSotNm2(String newSotNm2) {

        sotNm2 = newSotNm2;
    }


    /**
     * <p>[概 要] 号器を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @return 号器
     */
    public int getGoki() {

        return goki;
    }


    /**
     * <p>[概 要] 号器を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @param newGoki 号器
     */
    public void setGoki(int newGoki) {

        goki = newGoki;
    }


    /**
     * <p>[概 要] 機器品名CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @return 機器品名CD
     */
    public long getKikiCd() {

        return kikiCd;
    }


    /**
     * <p>[概 要] 機器品名CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @param newKikiCd 機器品名CD
     */
    public void setKikiCd(long newKikiCd) {

        kikiCd = newKikiCd;
    }


    /**
     * <p>[概 要] 装置区分CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @return 装置区分CD
     */
    public int getSotikbnCd() {

        return sotikbnCd;
    }


    /**
     * <p>[概 要] 装置区分CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @param newSotikbnCd 装置区分CD
     */
    public void setSotikbnCd(int newSotikbnCd) {

        sotikbnCd = newSotikbnCd;
    }


    /**
     * <p>[概 要] 設置フロアCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @return 設置フロアCD
     */
    public int getFloorCd() {

        return floorCd;
    }


    /**
     * <p>[概 要] 設置フロアCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @param newFloorCd 設置フロアCD
     */
    public void setFloorCd(int newFloorCd) {

        floorCd = newFloorCd;
    }


    /**
     * <p>[概 要] 装置群CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @return 装置群CD
     */
    public int getSotignCd() {

        return sotignCd;
    }


    /**
     * <p>[概 要] 装置群CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @param newSotignCd 装置群CD
     */
    public void setSotignCd(int newSotignCd) {

        sotignCd = newSotignCd;
    }


    /**
     * <p>[概 要] 資産管理会社CD(設備)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @return 資産管理会社CD(設備)
     */
    public int getSisnkaiSoCd() {

        return sisnkaiSoCd;
    }


    /**
     * <p>[概 要] 資産管理会社CD(設備)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @param newSisnkaiSoCd 資産管理会社CD(設備)
     */
    public void setSisnkaiSoCd(int newSisnkaiSoCd) {

        sisnkaiSoCd = newSisnkaiSoCd;
    }


    /**
     * <p>[概 要] 資産管理事業所CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @return 資産管理事業所CD
     */
    public int getSisnjgshCd() {

        return sisnjgshCd;
    }


    /**
     * <p>[概 要] 資産管理事業所CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @param newSisnjgshCd 資産管理事業所CD
     */
    public void setSisnjgshCd(int newSisnjgshCd) {

        sisnjgshCd = newSisnjgshCd;
    }


    /**
     * <p>[概 要] 設置フロア名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @return 設置フロア名称
     */
    public String getFloorNm() {

        return floorNm;
    }


    /**
     * <p>[概 要] 設置フロア名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @param newFloorNm 設置フロア名称
     */
    public void setFloorNm(String newFloorNm) {

        floorNm = newFloorNm;
    }


    /**
     * <p>[概 要] 装置群名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @return 装置群名称
     */
    public String getSotignNm() {

        return sotignNm;
    }


    /**
     * <p>[概 要] 装置群名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @param newSotignNm 装置群名称
     */
    public void setSotignNm(String newSotignNm) {

        sotignNm = newSotignNm;
    }


    /**
     * <p>[概 要] 資産管理会社名称(設備)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @return 資産管理会社名称(設備)
     */
    public String getSisnkaiSoNm() {

        return sisnkaiSoNm;
    }


    /**
     * <p>[概 要] 資産管理会社名称(設備)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @param newSisnkaiSoNm 資産管理会社名称(設備)
     */
    public void setSisnkaiSoNm(String newSisnkaiSoNm) {

        sisnkaiSoNm = newSisnkaiSoNm;
    }


    /**
     * <p>[概 要] 資産管理事業所名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @return 資産管理事業所名称
     */
    public String getSisnjgshNm() {

        return sisnjgshNm;
    }


    /**
     * <p>[概 要] 資産管理事業所名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
     * @param newSisnjgshNm 資産管理事業所名称
     */
    public void setSisnjgshNm(String newSisnjgshNm) {

        sisnjgshNm = newSisnjgshNm;
    }

    /**
     * <p>[概 要] ビル特異情報有無フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/01 v3_2-365 追加。</p>
     * @return ビル特異情報有無フラグ
     */
    public int getBillTokuiUmFlg() {
        return billTokuiUmFlg;
    }

    /**
     * <p>[概 要] ビル特異情報有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/01 v3_2-365 追加。</p>
     * @param newBillTokuiUmFlg ビル特異情報有無フラグ
     */
    public void setBillTokuiUmFlg(int newBillTokuiUmFlg) {
        billTokuiUmFlg = newBillTokuiUmFlg;
    }

    /**
     * <p>[概 要] 設備特異情報有無フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/01 v3_2-365 追加。</p>
     * @return 設備特異情報有無フラグ
     */
    public int getSotiTokuiUmFlg() {
        return sotiTokuiUmFlg;
    }

    /**
     * <p>[概 要] 設備特異情報有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/01 v3_2-365 追加。</p>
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

        sb.append(", ondoKekka = ");
        sb.append(ondoKekka);
        sb.append(", daihyoOndoGroupNum = ");
        sb.append(daihyoOndoGroupNum);
        if (daihyoOndoGroup != null) {
            for (int i = 0; i < daihyoOndoGroup.length; i++) {
                sb.append(", ");
                if (i == 0) {
                    sb.append("{");
                }
                sb.append(daihyoOndoGroup[i].toString(i));
                if (i == (daihyoOndoGroup.length - 1)) {
                    sb.append("}");
                }
            }
        }
        sb.append(", unitSetupStatGroupNum = ");
        sb.append(unitSetupStatGroupNum);
        if (unitSetupStatGroup != null) {
            for (int i = 0; i < unitSetupStatGroup.length; i++) {
                sb.append(", ");
                if (i == 0) {
                    sb.append("{");
                }
                sb.append(unitSetupStatGroup[i].toString(i));
                if (i == (unitSetupStatGroup.length - 1)) {
                    sb.append("}");
                }
            }
        }
        sb.append(", macsAirconCtrlTemptRsltGroupNum = ");
        sb.append(macsAirconCtrlTemptRsltGroupNum);
        if (macsAirconCtrlTemptRsltGroup != null) {
            for (int i = 0; i < macsAirconCtrlTemptRsltGroup.length; i++) {
                sb.append(", ");
                if (i == 0) {
                    sb.append("{");
                }
                sb.append(macsAirconCtrlTemptRsltGroup[i].toString(i));
                if (i == (macsAirconCtrlTemptRsltGroup.length - 1)) {
                    sb.append("}");
                }
            }
        }
        // CWK2-0083 SP 追加開始
        sb.append(", billDisp1 = ");
        sb.append(billDisp1);
        sb.append(", billDisp2 = ");
        sb.append(billDisp2);
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", scCd = ");
        sb.append(scCd);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", billNm = ");
        sb.append(billNm);
        sb.append(", billKnm = ");
        sb.append(billKnm);
        sb.append(", blrankCd = ");
        sb.append(blrankCd);
        sb.append(", sisnkaiBiCd = ");
        sb.append(sisnkaiBiCd);
        sb.append(", sitenNm = ");
        sb.append(sitenNm);
        sb.append(", eigyoNm = ");
        sb.append(eigyoNm);
        sb.append(", scNm = ");
        sb.append(scNm);
        sb.append(", sisnkaiBiNm = ");
        sb.append(sisnkaiBiNm);
        sb.append(", blrank = ");
        sb.append(blrank);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", sotNm1 = ");
        sb.append(sotNm1);
        sb.append(", sotNm2 = ");
        sb.append(sotNm2);
        sb.append(", goki = ");
        sb.append(goki);
        sb.append(", kikiCd = ");
        sb.append(kikiCd);
        sb.append(", sotikbnCd = ");
        sb.append(sotikbnCd);
        sb.append(", floorCd = ");
        sb.append(floorCd);
        sb.append(", sotignCd = ");
        sb.append(sotignCd);
        sb.append(", sisnkaiSoCd = ");
        sb.append(sisnkaiSoCd);
        sb.append(", sisnjgshCd = ");
        sb.append(sisnjgshCd);
        sb.append(", floorNm = ");
        sb.append(floorNm);
        sb.append(", sotignNm = ");
        sb.append(sotignNm);
        sb.append(", sisnkaiSoNm = ");
        sb.append(sisnkaiSoNm);
        sb.append(", sisnjgshNm = ");
        sb.append(sisnjgshNm);
        // CWK2-0083 SP 追加終了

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
 * $Log: MACSAirconTemptSetupValGetStationReplyMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
