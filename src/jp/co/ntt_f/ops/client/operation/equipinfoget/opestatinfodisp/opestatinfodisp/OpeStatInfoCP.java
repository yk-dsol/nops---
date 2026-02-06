package jp.co.ntt_f.ops.client.operation.equipinfoget.opestatinfodisp.opestatinfodisp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 運転状態情報画面受取パラメータクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] J2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public final class OpeStatInfoCP {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatInfoCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 東西ＯＰＣ識別ＣＤです。
     */
    private int opcSbtCd = NullValueConstants.INT_NULL;

    /**
     * ブロック支店ＣＤです。
     */
    private int sitenCd = NullValueConstants.INT_NULL;

    /**
     * 県域支店ＣＤです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;

    /**
     * サービスセンタＣＤです。
     */
    private int scCd = NullValueConstants.INT_NULL;

    /**
     * ビルＩＤです。
     */
    private String billId;

    /**
     * 監視装置ＩＤです。
     */
    private String sotiId;

    /**
     * 運転状態情報項目名称です。
     */
    private String sknkomokuNm;

    /**
     * 処理番号です。
     */
    private String shoriNo;


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeStatInfoCP() {

    }


    /**
     * <p>[概 要] 東西ＯＰＣ識別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西ＯＰＣ識別ＣＤ
     */
    public int getOpcSbtCd() {

        return opcSbtCd;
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
     * <p>[概 要] 県域支店ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店ＣＤ
     */
    public int getEigyoCd() {

        return eigyoCd;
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
     * <p>[概 要] ビルＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getBillId() {

        return billId;
    }


    /**
     * <p>[概 要] 監視装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ
     */
    public String getSotiId() {

        return sotiId;
    }


    /**
     * <p>[概 要] 運転状態情報項目名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態情報項目名称
     */
    public String getSknkomokuNm() {

        return sknkomokuNm;
    }


    /**
     * <p>[概 要] 処理番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理番号
     */
    public String getShoriNo() {

        return shoriNo;
    }


    /**
     * <p>[概 要] 東西ＯＰＣ識別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcSbtCd 東西ＯＰＣ識別ＣＤ
     */
    public void setOpcSbtCd(int newOpcSbtCd) {

        opcSbtCd = newOpcSbtCd;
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
     * <p>[概 要] 県域支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店ＣＤ
     */
    public void setEigyoCd(int newEigyoCd) {

        eigyoCd = newEigyoCd;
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
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルＩＤ
     */
    public void setBillId(String newBillId) {

        billId = newBillId;
    }


    /**
     * <p>[概 要] 監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ＩＤ
     */
    public void setSotiId(String newSotiId) {

        sotiId = newSotiId;
    }


    /**
     * <p>[概 要] 運転状態情報項目名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSknkomokuNm 運転状態情報項目名称
     */
    public void setSknkomokuNm(String newSknkomokuNm) {

        sknkomokuNm = newSknkomokuNm;
    }


    /**
     * <p>[概 要] 処理番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newShoriNo 処理番号
     */
    public void setShoriNo(String newShoriNo) {

        shoriNo = newShoriNo;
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
        sb.append("opcSbtCd = ");
        sb.append(opcSbtCd);
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", scCd = ");
        sb.append(scCd);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", sknkomokuNm = ");
        sb.append(sknkomokuNm);
        sb.append(", shoriNo = ");
        sb.append(shoriNo);

        return sb.toString();
    }

}

/*
 * $Log: OpeStatInfoCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */