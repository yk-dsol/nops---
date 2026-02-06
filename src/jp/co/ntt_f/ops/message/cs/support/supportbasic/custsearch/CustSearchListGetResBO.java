package jp.co.ntt_f.ops.message.cs.support.supportbasic.custsearch;

import java.util.ArrayList;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] お客様検索の検索用レスポンスBOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 土屋 淳
 */
public class CustSearchListGetResBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CustSearchListGetResBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 顧客区分です。
     */
    private int kokyakuKbnKey = NullValueConstants.INT_NULL;

    /**
     * お客様情報です。
     */
    private String customerNmKey;

    /**
     * 電話番号です。
     */
    private String telnoKey;

    /**
     * 取得件数です。
     */
    private int resultCount;

    /**
     * 検索結果レコード保持リストです。
     */
    ArrayList result = new ArrayList();

    /**
     * 検索結果レコード数です。
     */
    private long sultcount = NullValueConstants.LONG_NULL;

    /**
     * 顧客ＩＤを取得するキーです。
     */
    public static final String KOKYAKU_ID_KEY = "KOKYAKU_ID";

    /**
     * 顧客区分を取得するキーです。
     */
    public static final String KOKAKU_KBN_KEY = "KOKAKU_KBN";

    /**
     * 顧客名を取得するキーです。
     */
    public static final String KOKYAKU_NM_KEY = "KOKYAKU_NM";

    /**
     * 部署名を取得するキーです。
     */
    public static final String BUSYO_NM_KEY = "BUSYO_NM";

    /**
     * 担当者名を取得するキーです。
     */
    public static final String TANTO_NM_KEY = "TANTO_NM_ID";

    /**
     * 電話番号を取得するキーです。
     */
    public static final String TELNO_KEY = "TELNO_ID";

    /**
     * 顧客IDです。
     */
    private long kokyakuId = NullValueConstants.LONG_NULL;

    /**
     * 顧客名です。
     */
    private String kokykuNm;

    /**
     * 部署名です。
     */
    private String busyoNm;

    /**
     * 担当者名です。
     */
    private String tantoNm;

    /**
     * 電話番号です。
     */
    private String telno;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CustSearchListGetResBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public CustSearchListGetResBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 顧客区分を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 顧客区分
     */
    public int getKokyakuKbnKey() {
        return kokyakuKbnKey;
    }

    /**
     * <p>[概 要] 顧客区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKokyakuKbnKey 顧客区分
     */
    public void setKokyakuKbnKey(int newKokyakuKbnKey) {
        kokyakuKbnKey = newKokyakuKbnKey;
    }

    /**
     * <p>[概 要] お客様情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return お客様情報
     */
    public String getCustomerNmKey() {
        return customerNmKey;
    }

    /**
     * <p>[概 要] お客様情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCustomerNmKey お客様情報
     */
    public void setCustomerNmKey(String newCustomerNmKey) {
        customerNmKey = newCustomerNmKey;
    }

    /**
     * <p>[概 要] 電話番号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電話番号
     */
    public String getTelnoKey() {
        return telnoKey;
    }

    /**
     * <p>[概 要] 電話番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTelnoKey 電話番号
     */
    public void setTelnoKey(String newTelnoKey) {
        telnoKey = newTelnoKey;
    }

    /**
     * <p>[概 要] 検索結果レコード数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索結果レコード数
     */
    public long getSultcount() {
        return sultcount;
    }

    /**
     * <p>[概 要] 検索結果レコード数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSultcount 検索結果レコード数
     */
    public void setSultcount(long newSultcount) {
        sultcount = newSultcount;
    }

    /**
     * <p>[概 要] 顧客IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 顧客ID
     */
    public long getKokyakuId() {
        return kokyakuId;
    }

    /**
     * <p>[概 要] 顧客IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKokyakuId 顧客ID
     */
    public void setKokyakuId(long newKokyakuId) {
        kokyakuId = newKokyakuId;
    }

    /**
     * <p>[概 要] 顧客名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 顧客名
     */
    public String getKokykuNm() {
        return kokykuNm;
    }

    /**
     * <p>[概 要] 顧客名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKokykuNm 顧客名
     */
    public void setKokykuNm(String newKokykuNm) {
        kokykuNm = newKokykuNm;
    }

    /**
     * <p>[概 要] 部署名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 部署名
     */
    public String getBusyoNm() {
        return busyoNm;
    }

    /**
     * <p>[概 要] 部署名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBusyoNm 部署名
     */
    public void setBusyoNm(String newBusyoNm) {
        busyoNm = newBusyoNm;
    }

    /**
     * <p>[概 要] 担当者名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 担当者名
     */
    public String getTantoNm() {
        return tantoNm;
    }

    /**
     * <p>[概 要] 担当者名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTantoNm 担当者名
     */
    public void setTantoNm(String newTantoNm) {
        tantoNm = newTantoNm;
    }

    /**
     * <p>[概 要] 電話番号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電話番号
     */
    public String getTelno() {
        return telno;
    }

    /**
     * <p>[概 要] 電話番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTelno 電話番号
     */
    public void setTelno(String newTelno) {
        telno = newTelno;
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
        sb.append(", sultcount = ");
        sb.append(sultcount);
        sb.append(", kokyakuId = ");
        sb.append(kokyakuId);
        sb.append(", kokykuNm = ");
        sb.append(kokykuNm);
        sb.append(", busyoNm = ");
        sb.append(busyoNm);
        sb.append(", tantoNm = ");
        sb.append(tantoNm);
        sb.append(", telno = ");
        sb.append(telno);

        return sb.toString();

    }

    /**
     * <p>[概 要] 検索結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 検索結果
     */
    public void setResult(ArrayList newResult) {
        // 検索結果を保存
        result = newResult;

        // 取得件数を更新
        resultCount = result.size();
    }

    /**
     * <p>[概 要] 検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索結果
     */
    public ArrayList getResult() {
        return result;
    }

    /**
     * <p>[概 要] resultCountを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return resultCount
     */
    public int getResultCount() {
        return resultCount;
    }

}

/*
 * $Log: CustSearchListGetResBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */