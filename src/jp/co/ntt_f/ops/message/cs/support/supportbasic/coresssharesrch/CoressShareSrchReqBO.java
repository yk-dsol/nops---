package jp.co.ntt_f.ops.message.cs.support.supportbasic.coresssharesrch;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;

/**
 * <p>[概 要] 対応先一覧情報検索用リクエストBOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.3.1, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/01 CWK2-0297 SI4 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/06/01 森 美也子 CWK2-0297 SI4
 */
public class CoressShareSrchReqBO extends AbstractSupportRequestMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CoressShareSrchReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 設備情報取得キーです。
     */
    public static final String SETUBI_ID = "A_SETUBI_ID";

    /**
     * 検索パターンです。
     */
    private int pattern = NullValueConstants.INT_NULL;

    /**
     * 連絡先区分です。
     */
    private int renrakuKbn = NullValueConstants.INT_NULL;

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
    private String billId = null;

    /**
     * 設置フロアCDです。
     */
    private int floorCd = NullValueConstants.INT_NULL;

    /**
     * 監視装置IDです。
     */
    private String sotiId = null;

    /**
     * 設備IDです。
     */
    private String[] setubiId = null;

    /**
     * 顧客区分です。
     */
    private String kokyakuKbn;

    /**
     * 連絡先名称です。
     */
    private String renrakuNm = null;

    /**
     * 電話番号です。
     */
    private String telNo;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CoressShareSrchReqBO() {
        super();
    }

    /**
     * <p>[概 要] 検索パターンを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索パターン
     */
    public int getPattern() {
        return pattern;
    }

    /**
     * <p>[概 要] 検索パターンを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPattern 検索パターン
     */
    public void setPattern(int newPattern) {
        pattern = newPattern;
    }

    /**
     * <p>[概 要] 連絡先区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先区分
     */
    public int getRenrakuKbn() {
        return renrakuKbn;
    }

    /**
     * <p>[概 要] 連絡先区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuKbn 連絡先区分
     */
    public void setRenrakuKbn(int newRenrakuKbn) {
        renrakuKbn = newRenrakuKbn;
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
     * <p>[概 要] 設備IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備ID
     */
    public String[] getSetubiId() {
        return setubiId;
    }

    /**
     * <p>[概 要] 設備IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetubiId 設備ID
     */
    public void setSetubiId(String[] newSetubiId) {
        setubiId = newSetubiId;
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
     * <p>[概 要] 顧客区分を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 顧客区分
     */
    public String getKokyakuKbn() {
        return kokyakuKbn;
    }

    /**
     * <p>[概 要] 顧客区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKokyakuKbn 顧客区分
     */
    public void setKokyakuKbn(String newKokyakuKbn) {
        kokyakuKbn = newKokyakuKbn;
    }

    /**
     * <p>[概 要] 連絡先名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先名称
     */
    public String getRenrakuNm() {
        return renrakuNm;
    }

    /**
     * <p>[概 要] 連絡先名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuNm 連絡先名称
     */
    public void setRenrakuNm(String newRenrakuNm) {
        renrakuNm = newRenrakuNm;
    }

    /**
     * <p>[概 要] 電話番号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電話番号
     */
    public String getTelNo() {
        return telNo;
    }

    /**
     * <p>[概 要] 電話番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTelNo 電話番号
     */
    public void setTelNo(String newTelNo) {
        telNo = newTelNo;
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
        sb.append(", pattern = ");
        sb.append(pattern);
        sb.append(", renrakuKbn = ");
        sb.append(renrakuKbn);
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", scCd = ");
        sb.append(scCd);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", floorCd = ");
        sb.append(floorCd);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", setubiId = ");
        sb.append("{ ");
        if (setubiId == null) {
            sb.append(setubiId);
        } else {
            int len = setubiId.length;
            for (int i = 0; i < len; i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append((setubiId[i] != null ? setubiId[i].toString() : "null"));
            }
        }
        sb.append("}");
        sb.append(", kokyakuKbn = ");
        sb.append(kokyakuKbn);
        sb.append(", renrakuNm = ");
        sb.append(renrakuNm);
        sb.append(", telNo = ");
        sb.append(telNo);

        return sb.toString();
    }
}

/*
 * $Log: CoressShareSrchReqBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */