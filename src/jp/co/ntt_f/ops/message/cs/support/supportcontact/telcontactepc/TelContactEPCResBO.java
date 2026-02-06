package jp.co.ntt_f.ops.message.cs.support.supportcontact.telcontactepc;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.support.common.SComSupportBasicEntryBO;

/**
 * <p>[概 要] 電話連絡（電力会社）のレスポンスBOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 柳 立川
 */
public class TelContactEPCResBO extends AbstractSupportRequestMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TelContactEPCResBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * APエラー：マスタデータありません。
     */
    public static final String RESULT_NO_MASTER_DATA = "AE01";

    /**
     * 連絡結果CDです。
     */
    private int renrakuKekkaCd = NullValueConstants.INT_NULL;

    /**
     * ビル情報(リスト)です。
     */
    private List telContactEntryList = null;

    /**
     * 停電原因(リスト)です。
     */
    private List tidenGeinList = null;

    /**
     * NG要因(リスト)です。
     */
    private List ngGeinList = null;

    /**
     * 連絡結果(リスト)です。
     */
    private List contactResultList = null;

    /**
     * 停電原因を取得するためのキーです。
     */
    public static final String TIDEN_GEIN = "A_TIDEN_GEIN";

    /**
     * 停電原因コードを取得するためのキーです。
     */
    public static final String TIDEN_GEIN_CD = "A_TIDEN_GEIN_CD";

    /**
     * 連絡日時です。
     */
    private Timestamp renrakuDt;

    /**
     * 結果コードです。
     */
    private String kekkaCd = null;

    /**
     * 接続先電話番号です。
     */
    private String setsuzokuTel = null;

    /**
     * NG要因です。
     */
    private String ngYouinCd = null;

    /**
     * 対応履歴登録内容(リスト)です。
     */
    private List historyDataBoList = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TelContactEPCResBO() {
        super();
        historyDataBoList = new ArrayList();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public TelContactEPCResBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
        historyDataBoList = new ArrayList();
    }

    /**
     * <p>[概 要] 連絡結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡結果
     */
    public int getRenrakuKekkaCd() {
        return renrakuKekkaCd;
    }

    /**
     * <p>[概 要] 連絡結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuKekkaCd 連絡結果
     */
    public void setRenrakuKekkaCd(int newRenrakuKekkaCd) {
        renrakuKekkaCd = newRenrakuKekkaCd;
    }

    /**
     * <p>[概 要] NG要因を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return NG要因
     */
    public String getNgYouinCd() {
        return ngYouinCd;
    }

    /**
     * <p>[概 要] NG要因を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNgYouinCd NG要因
     */
    public void setNgYouinCd(String newNgYouinCd) {
        ngYouinCd = newNgYouinCd;
    }

    /**
     * <p>[概 要] ビル情報結果（リスト）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報結果（リスト）
     */
    public List getTelContactEntryList() {
        return telContactEntryList;
    }

    /**
     * <p>[概 要] ビル情報（リスト）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTelContactEntryList ビル情報（リスト）
     */
    public void setTelContactEntryList(List newTelContactEntryList) {
        telContactEntryList = newTelContactEntryList;
    }

    /**
     * <p>[概 要] 連絡日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡日時
     */
    public Timestamp getRenrakuDt() {
        return renrakuDt;
    }

    /**
     * <p>[概 要] 連絡日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuDt 連絡日時
     */
    public void setRenrakuDt(Timestamp newRenrakuDt) {
        renrakuDt = newRenrakuDt;
    }

    /**
     * <p>[概 要] 連絡結果（リスト）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡結果（リスト）
     */
    public List getTidenGeinList() {
        return tidenGeinList;
    }

    /**
     * <p>[概 要] 連絡結果（リスト）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTidenGeinList 連絡結果（リスト）
     */
    public void setTidenGeinList(List newTidenGeinList) {
        tidenGeinList = newTidenGeinList;
    }

    /**
     * <p>[概 要] 停電原因（リスト）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電原因（リスト）
     */
    public List getContactresultList() {
        return contactResultList;
    }

    /**
     * <p>[概 要] 停電原因（リスト）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContactResultList 連絡結果（リスト）
     */
    public void setContactresultList(List newContactResultList) {
        contactResultList = newContactResultList;
    }

    /**
     * <p>[概 要] 結果コードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKekkaCd 結果コード
     */
    public void setKekkaCd(String newKekkaCd) {
        kekkaCd = newKekkaCd;
    }

    /**
     * <p>[概 要] 結果コードを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 結果コード
     */
    public String getKekkaCd() {
        return kekkaCd;
    }

    /**
     * <p>[概 要] 接続先電話番号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 接続先電話番号
     */
    public String getSetsuzokuTel() {
        return setsuzokuTel;
    }

    /**
     * <p>[概 要] 接続先電話番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetsuzokuTel 接続先電話番号
     */
    public void setSetsuzokuTel(String newSetsuzokuTel) {
        setsuzokuTel = newSetsuzokuTel;
    }

    /**
     * <p>[概 要] NG要因（リスト）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return NG要因（リスト）
     */
    public List getNgGeinList() {
        return ngGeinList;
    }

    /**
     * <p>[概 要] NG要因（リスト）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNgGeinList NG要因（リスト）
     */
    public void setNgGeinList(List newNgGeinList) {
        ngGeinList = newNgGeinList;
    }

    /**
     * <p>[概 要] 対応履歴登録内容(リスト)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応履歴登録内容(リスト)
     */
    public List getHistoryDataBoList() {
        return historyDataBoList;
    }

    /**
     * <p>[概 要] 対応履歴登録内容(リスト)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHistoryDataBoList 対応履歴登録内容(リスト)
     */
    public void setHistoryDataBoList(List newHistoryDataBoList) {
        historyDataBoList = newHistoryDataBoList;
    }

    /**
     * <p>[概 要] 対応履歴登録内容(リスト)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHistoryDataBo 対応履歴登録内容
     */
    public void addHistoryDataBoList(SComSupportBasicEntryBO newHistoryDataBo) {
        historyDataBoList.add(newHistoryDataBo);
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
        sb.append(", renrakuKekkaCd = ");
        sb.append(renrakuKekkaCd);
        sb.append(", renrakuDt = ");
        sb.append(renrakuDt);
        sb.append(", kekkaCd = ");
        sb.append(kekkaCd);
        sb.append(", setsuzokuTel = ");
        sb.append(setsuzokuTel);
        sb.append(", ngYouinCd = ");
        sb.append(ngYouinCd);

        return sb.toString();
    }
}

/*
 * $Log: TelContactEPCResBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
