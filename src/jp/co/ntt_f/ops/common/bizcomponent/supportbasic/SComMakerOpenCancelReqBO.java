package jp.co.ntt_f.ops.common.bizcomponent.supportbasic;

import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] メーカ公開テーブル削除時のリクエストBOです。</p>
 * <p>[詳 細] 検索条件を保持します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 */
public class SComMakerOpenCancelReqBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComMakerOpenCancelReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 削除対象とするレコードを特定するための情報を保持したリストです。
     */
    private List recordList;

    /**
     * 削除件数です。
     */
    private int resultCount;

    /**
     * 対応基本ＩＤです。
     */
    private long taiouId = NullValueConstants.LONG_NULL;

    /**
     * メーカ名ＣＤを指定するキーです。
     */
    public static final  String MAKER_CD_KEY = "MAKER_CD";

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage  コピーの基になるメッセージ
     */
    public SComMakerOpenCancelReqBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SComMakerOpenCancelReqBO() {
        super();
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

    /**
     * <p>[概 要] 登録するレコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecordList 登録レコード
     */
    public void setRecordList(List newRecordList) {
        // 登録レコードを保存
        recordList = newRecordList;

        // 登録レコードの件数を更新
        resultCount = recordList.size();
    }

    /**
     * <p>[概 要] 登録するレコードを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 登録レコード
     */
    public List getRecordList() {
        return recordList;
    }

    /**
     * <p>[概 要] 登録件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 登録件数
     */
    public int getResultCount() {
        return resultCount;
    }

    /**
     * <p>[概 要] 登録件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResultCount 登録件数
     */
    public void setResultCount(int newResultCount) {
        resultCount = newResultCount;
    }
}

/*
 * $Log: SComMakerOpenCancelReqBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
