package jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorydisp.eventhistorydisp;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;

/**
 * <p>[概 要] 履歴情報存在チェック用ビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 */
public class HistoryInfoExistChkBO extends AbstractSupportRequestMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: HistoryInfoExistChkBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 電文ID です。
     */
    public static final String MESSAGE_ID = "BH0002";

    /**
     * 対応履歴IDです。
     */
    private long[] taiouRId = null;

    /**
     * 連絡・情報配信履歴ＩＤです。
     */
    private long[] renHaisnSId = null;

    /**
     * 情報数です。
     */
    private int count = 0;

    /**
     * 関連ファイル登録フラグです。
     */
    private boolean[] relatedFileExistFlg = null;

    /**
     * コンストラクタです。
     */
    public HistoryInfoExistChkBO() {
        super();
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage  コピーの基になるメッセージ
     */
    public HistoryInfoExistChkBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] 対応履歴IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＮＧ要因
     */
    public long[] getTaiouRId() {
        return taiouRId;
    }

    /**
     * <p>[概 要] 対応履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応履歴ID
     */
    public void setTaiouRId(long[] value) {
        taiouRId = value;
    }

    /**
     * <p>[概 要] 連絡・情報配信履歴ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡・情報配信履歴ＩＤ
     */
    public long[] getRenHaisnSId() {
        return renHaisnSId;
    }

    /**
     * <p>[概 要] 連絡・情報配信履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 連絡・情報配信履歴ＩＤ
     */
    public void setRenHaisnSId(long[] value) {
        renHaisnSId = value;
    }

    /**
     * <p>[概 要] 情報数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報数
     */
    public int getCount() {
        return count;
    }

    /**
     * <p>[概 要] 情報数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCount 情報数
     */
    public void setCount(int newCount) {
        count = newCount;
    }

    /**
     * <p>[概 要] 関連ファイル登録有無フラグを取得します</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 関連ファイル登録有無
     */
    public boolean[] getRelatedFileExistFlg() {
        return relatedFileExistFlg;
    }

    /**
     * <p>[概 要] 関連ファイル登録有無フラグを設定します</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRelatedFileExistFlg 関連ファイル登録有無
     */
    public void setRelatedFileExistFlg(boolean[] newRelatedFileExistFlg) {
        relatedFileExistFlg = newRelatedFileExistFlg;
    }
}

/*
 * $Log: HistoryInfoExistChkBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
