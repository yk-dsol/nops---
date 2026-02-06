package jp.co.ntt_f.ops.message.cs.support.supportbasic.exbizequipsrch;

import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
/**
 * <p>[概 要] 業拡設備検索のための情報検索を行うBOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 松丸 政明
 */
public class ExbizEquipSrchListBO extends AbstractSupportRequestMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ExbizEquipSrchListBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージIDです。
     */
    public static final String MESSAGE_ID = "BF0800";

    /**
     * 顧客IDです。
     */
    private String kkkId;

    /**
     * ブロック支店CD（=エリアＣＤ）です。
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
     * ブロック支店ＣＤを取得するキーです。
     */
    public static final String SITEN_CD_KEY = "SITEN_CD";

    /**
     * ブロック支店名称を取得するキーです。
     */
    public static final String SITEN_NM_KEY = "SITEN_NM";

    /**
     * 県域支店ＣＤを取得するキーです。
     */
    public static final String EIGYO_CD_KEY = "EIGYO_CD";

    /**
     * 県域支店名称を取得するキーです。
     */
    public static final String EIGYO_NM_KEY = "EIGYO_NM";

    /**
     * サービスセンタＣＤを取得するキーです。
     */
    public static final String SCD_KEY = "SCD";

    /**
     * サービスセンタ名称を取得するキーです。
     */
    public static final String SNM_KEY = "SNM";

    /**
     * ビルＩＤを取得するキーです。
     */
    public static final String BILL_ID_KEY = "BILL_ID";

    /**
     * ビル名称を取得するキーです。
     */
    public static final String BILL_NM_KEY = "BILL_NM";

    /**
     * 設置場所を取得するキーです。
     */
    public static final String SECHI_KEY = "SECHI";

    /**
     * 本体装置ＩＤを取得するキーです。
     */
    public static final String HONTAISOTI_ID_KEY = "HONTAISOTI_ID";

    /**
     * 装置名を取得するキーです。
     */
    public static final String HONTAISOTI_NM_KEY = "HONTAISOTI_NM";

    /**
     * 取得件数です。
     */
    private int resultCount;

    /**
     * 業拡設備情報の検索結果を格納するArrayListです。
     */
    private ArrayList result = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ExbizEquipSrchListBO () {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public ExbizEquipSrchListBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 処理結果が異常でtrueを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理結果
     */
    public boolean isProcessResultError() {
        if (!ProcessResultConstants.NORMAL.equals(getProcessResult())) {
            return true;
        }
        return false;
    }

    /**
     * <p>[概 要] 顧客IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 顧客ID
     */
    public String getKkkId() {
        return kkkId;
    }

    /**
     * <p>[概 要] 顧客IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newkkkId 顧客ID
     */
    public void setKkkId(String newkkkId) {
        kkkId = newkkkId;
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
     * <p>[概 要] 対応情報の検索結果をListに設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 対応情報の検索結果
     */
    public void setResult(List newResult) {
        // 検索結果を保存
        result = (ArrayList) newResult;
        // 取得件数を更新
        resultCount = result.size();
    }

    /**
     * <p>[概 要] 業拡設備情報の検索結果を格納したListを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 業拡設備情報の検索結果を格納したList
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

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", kkkId = ");
        sb.append(kkkId);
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
        return sb.toString();

    }

}

/*
 * $Log: ExbizEquipSrchListBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
