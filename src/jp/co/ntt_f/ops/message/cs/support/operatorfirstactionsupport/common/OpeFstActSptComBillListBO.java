package jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ビル一覧リストの情報です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/20 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/20 鄭 宰奉 初版
 */
public class OpeFstActSptComBillListBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptComBillListBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";
    /**
     * サービスセンタCDです。
     */
    private int scCd = NullValueConstants.INT_NULL;
    /**
     * サービスセンタ名称です。
     */
    private String scNm = null;
    /**
     * ビルＩＤです。
     */
    private String billId = null;
    /**
     * ビル名称です。
     */
    private String billNm = null;
    /**
     * ビル読み仮名名称です。
     */
    private String billKnm = null;
    /**
     * ビルランクCDです。
     */
    private int blrankCd = NullValueConstants.INT_NULL;
    /**
     * ビルランク名称です。
     */
    private String blrankNm = null;
    /**
     * ビル名称（絞込み用）です。
     */
    private String filterBillNm = null;
    /**
     * ビル名称（表示用）（ビルランク＋ビル名称）です。
     */
    private String dispBillNm = null;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeFstActSptComBillListBO() {
        super();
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
        this.billId = newBillId;
    }
    /**
     * <p>[概 要] ビル読み仮名名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル読み仮名名称
     */
    public String getBillKnm() {
        return billKnm;
    }
    /**
     * <p>[概 要] ビル読み仮名名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillKnm ビル読み仮名名称
     */
    public void setBillKNm(String newBillKnm) {
        this.billKnm = newBillKnm;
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
        this.billNm = newBillNm;
    }
    /**
     * <p>[概 要] ビル名称（絞込み用）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称（絞込み用）
     */
    public String getFilterBillNm() {
        return filterBillNm;
    }
    /**
     * <p>[概 要] ビル名称（絞込み用）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFilterBillNm ビル名称（絞込み用）
     */
    public void setFilterBillNm(String newFilterBillNm) {
        this.filterBillNm = newFilterBillNm;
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
        this.blrankCd = newBlrankCd;
    }
    /**
     * <p>[概 要] ビルランク名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランク名称
     */
    public String getBlrankNm() {
        return blrankNm;
    }
    /**
     * <p>[概 要] ビルランク名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlrankNm ビルランク名称
     */
    public void setBlrankNm(String newBlrankNm) {
        this.blrankNm = newBlrankNm;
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
        this.scCd = newScCd;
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
        this.scNm = newScNm;
    }
    /**
     * <p>[概 要] ビル名称（表示用）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称（表示用）
     */
    public String getDispBillNm() {
        return dispBillNm;
    }
    /**
     * <p>[概 要] ビル名称（表示用）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDispBillNm ビル名称（表示用）
     */
    public void setDispBillNm(String newDispBillNm) {
        this.dispBillNm = newDispBillNm;
    }
}

/*
 * $Log: OpeFstActSptComBillListBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
