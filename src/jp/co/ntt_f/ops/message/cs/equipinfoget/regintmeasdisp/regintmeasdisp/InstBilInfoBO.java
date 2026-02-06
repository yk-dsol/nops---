package jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 設置ビル情報です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/09/12 CWK2-0122 MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/09/12 野崎 啓史 CWK2-0122 MA 故障対応
 */
public class InstBilInfoBO implements IBilInfo, IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InstBilInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ブロック支店CDです。
     */
    private int sitenCd = NullValueConstants.INT_NULL;

    /**
     * ブロック支店名称です。
     */
    private String sitenNm;

    /**
     * 東西OPC識別CDです。
     */
    private int opssbtCd = NullValueConstants.INT_NULL;

    /**
     * 県域支店CDです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;

    /**
     * 県域支店名称です。
     */
    private String eigyoNm;

    /**
     * サービスセンタCDです。
     */
    private int scCd = NullValueConstants.INT_NULL;

    /**
     * サービスセンタ名称です。
     */
    private String scNm;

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
     * 資産管理会社CDです。
     */
    private int sisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社名称です。
     */
    private String sisnkaiNm;

    /**
     * エンジン有無です。
     */
    private int engineFlg = NullValueConstants.INT_NULL;

    /**
     * エンジン有無名称です。
     */
    private String engineNm;

    // CWK2-0122MA 追加開始
    /**
     * 設備比較用データ有無です。
     */
    private boolean equipComp = false;
    // CWK2-0122MA 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public InstBilInfoBO() {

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
     * <p>[概 要] 東西OPC識別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西OPC識別CD
     */
    public int getOpssbtCd() {

        return opssbtCd;
    }


    /**
     * <p>[概 要] 東西OPC識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpssbtCd 東西OPC識別CD
     */
    public void setOpssbtCd(int newOpssbtCd) {

        opssbtCd = newOpssbtCd;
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
     * <p>[概 要] 資産管理会社CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社CD
     */
    public int getSisnkaiCd() {

        return sisnkaiCd;
    }


    /**
     * <p>[概 要] 資産管理会社CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiCd 資産管理会社CD
     */
    public void setSisnkaiCd(int newSisnkaiCd) {

        sisnkaiCd = newSisnkaiCd;
    }


    /**
     * <p>[概 要] 資産管理会社名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社名称
     */
    public String getSisnkaiNm() {

        return sisnkaiNm;
    }


    /**
     * <p>[概 要] 資産管理会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiNm 資産管理会社名称
     */
    public void setSisnkaiNm(String newSisnkaiNm) {

        sisnkaiNm = newSisnkaiNm;
    }


    /**
     * <p>[概 要] エンジン有無を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン有無
     */
    public int getEngineFlg() {

        return engineFlg;
    }


    /**
     * <p>[概 要] エンジン有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngineFlg エンジン有無
     */
    public void setEngineFlg(int newEngineFlg) {

        engineFlg = newEngineFlg;
    }


    /**
     * <p>[概 要] エンジン有無名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン有無名称
     */
    public String getEngineNm() {

        return engineNm;
    }


    /**
     * <p>[概 要] エンジン有無名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngineNm エンジン有無名称
     */
    public void setEngineNm(String newEngineNm) {

        engineNm = newEngineNm;
    }


    /**
     * <p>[概 要] ビル区分（自ビル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル区分（自ビル）
     */
    public int getBillDiv() {

        return IBilInfo.BILL_DIV_THIS;
    }

    /**
     * <p>[概 要] 設備比較用データ有無を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>CWK2-0122 MA 対応により追加。</p>
     * @return 設備比較用データ有無
     */
    public boolean isEquipComp() {

        return equipComp;
    }

    /**
     * <p>[概 要] 設備比較用データ有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>CWK2-0122 MA 対応により追加。</p>
     * @param newEquipComp 設備比較用データ有無
     */
    public void setEquipComp(boolean newEquipComp) {

        equipComp = newEquipComp;
    }


    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("sitenCd = ");
        sb.append(sitenCd);
        sb.append(", sitenNm = ");
        sb.append(sitenNm);
        sb.append(", opssbtCd = ");
        sb.append(opssbtCd);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", eigyoNm = ");
        sb.append(eigyoNm);
        sb.append(", scCd = ");
        sb.append(scCd);
        sb.append(", scNm = ");
        sb.append(scNm);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", billNm = ");
        sb.append(billNm);
        sb.append(", billKnm = ");
        sb.append(billKnm);
        sb.append(", blrankCd = ");
        sb.append(blrankCd);
        sb.append(", sisnkaiCd = ");
        sb.append(sisnkaiCd);
        sb.append(", sisnkaiNm = ");
        sb.append(sisnkaiNm);
        sb.append(", engineFlg = ");
        sb.append(engineFlg);
        sb.append(", engineNm = ");
        sb.append(engineNm);
        // CWK2-0122MA 追加開始
        sb.append(", equipComp = ");
        sb.append(equipComp);
        // CWK2-0122MA 追加終了
        return sb.toString();

    }
}

/*
 * $Log: InstBilInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */