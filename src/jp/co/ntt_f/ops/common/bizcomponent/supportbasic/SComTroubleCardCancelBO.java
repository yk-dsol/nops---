package jp.co.ntt_f.ops.common.bizcomponent.supportbasic;

import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 故障カードテーブル削除用ビジネスオブジェクトです。</p>
 * <p>[詳 細] 検索条件を保持します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 */
public class SComTroubleCardCancelBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComTroubleCardCancelBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 対応基本ＩＤです。
     */
    private long taiouId = NullValueConstants.LONG_NULL;

    /**
     * レコードIDを取得するキーです。
     */
    public static final String REC_ID_KEY = "REC_ID";

    /**
     * カード番号を取得するキーです。
     */
    public static final String CARD_NO_KEY = "CARD_NO";

    /**
     * リクエスト情報格納リストです。
     */
    private List recordList = new ArrayList();

    /**
     * リクエストレコード件数です。
     */
    private int recordCount;

    /**
     * 処理結果件数です。
     */
    private int resultCount;

    /**
     * コンストラクタです。
     */
    public SComTroubleCardCancelBO() {
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 電文共通項目のみコピーします。
     *            また、発生時刻を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage コピーの基になるメッセージ
     */
    public SComTroubleCardCancelBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] リクエスト情報格納を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 検索結果
     */
    public void setRecordList(List newResult) {
        // 検索結果を保存
        recordList = newResult;

        // 取得件数を更新
        recordCount = recordList.size();
    }

    /**
     * <p>[概 要] リクエストレコード件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 取得レコード件数
     */
    public int getRecordCount() {
        return recordCount;
    }

    /**
     * <p>[概 要] リクエスト情報格納を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索結果
     */
    public List getRecordList() {
        return recordList;
    }

    /**
     * <p>[概 要] 処理結果件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理結果件数
     */
    public int getResultCount() {
        return resultCount;
    }

    /**
     * <p>[概 要] 処理結果件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResultCount 処理結果件数
     */
    public void setResultCount(int newResultCount) {
        resultCount = newResultCount;
    }

    /**
     * <p>[概 要] 対応基本ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本ＩＤ
     */
    public long getTaiouId() {
        return taiouId;
    }

    /**
     * <p>[概 要] 対応基本ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouId 対応基本ＩＤ
     */
    public void setTaiouId(long newTaiouId) {
        taiouId = newTaiouId;
    }
}

/*
 * $Log: SComTroubleCardCancelBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
