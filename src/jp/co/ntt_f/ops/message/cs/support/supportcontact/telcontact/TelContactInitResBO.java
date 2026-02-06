package jp.co.ntt_f.ops.message.cs.support.supportcontact.telcontact;

import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] 電話初期処理オブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田尻 秀信
 */
public class TelContactInitResBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TelContactInitResBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * APエラー：マスタデータありません。
     */
    public static final String RESULT_NO_MASTER_DATA = "AE01";

    /**
     * 連絡結果(リスト)です。
     */
    private List contactResultList = null;

    /**
     * タイマー値です。
     */
    private String retryTime = null;

    /**
     * リトライ回数です。
     */
    private String retryCount = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TelContactInitResBO() {
        super();
        contactResultList = new ArrayList();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public TelContactInitResBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
        contactResultList = new ArrayList();
    }

    /**
     * <p>[概 要] 連絡結果（リスト）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡結果（リスト）
     */
    public List getContactresultList() {
        return contactResultList;
    }

    /**
     * <p>[概 要] 連絡結果（リスト）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContactResultList 連絡結果（リスト）
     */
    public void setContactresultList(List newContactResultList) {
        contactResultList = newContactResultList;
    }

    /**
     * <p>[概 要] リトライタイマー値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return リトライタイマー値
     */
    public String getRetryTime() {
        return retryTime;
    }

    /**
     * <p>[概 要] リトライタイマ値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRetryTime リトライタイマー値
     */
    public void setRetryTime(String newRetryTime) {
        retryTime = newRetryTime;
    }

    /**
     * <p>[概 要] リトライ回数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return リトライ回数
     */
    public String getRetryCount() {
        return retryCount;
    }

    /**
     * <p>[概 要] リトライ回数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRetryCount リトライ回数
     */
    public void setRetryCount(String newRetryCount) {
        retryCount = newRetryCount;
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
        sb.append(", contactResultList = ");
        sb.append(contactResultList);
        sb.append(", retryTime = ");
        sb.append(retryTime);
        sb.append(", retryCount = ");
        sb.append(retryCount);

        return sb.toString();
    }
}

/*
 * $Log: TelContactInitResBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
