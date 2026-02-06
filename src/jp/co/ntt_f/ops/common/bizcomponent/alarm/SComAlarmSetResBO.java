package jp.co.ntt_f.ops.common.bizcomponent.alarm;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] アラーム設定テーブル登録/更新時のレスポンスBOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 */
public class SComAlarmSetResBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComAlarmSetResBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理件数です。
     */
    private int resultCount = 0;

    /**
     * アラーム設定IDです。
     */
    private long almsId = NullValueConstants.LONG_NULL;

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 電文共通項目のみコピーします。
     *            また、発生時刻を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage コピーの基になるメッセージ
     */
    public SComAlarmSetResBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 処理件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理件数
     */
    public int getResultCount() {
        return resultCount;
    }

    /**
     * <p>[概 要] 処理件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResultCount 処理件数
     */
    public void setResultCount(int newResultCount) {
        resultCount = newResultCount;
    }
    /**
     * <p>[概 要] アラーム設定IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム設定ID
     */
    public long getAlmsId() {
        return almsId;
    }

    /**
     * <p>[概 要] アラーム設定IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlmsId アラーム設定ID
     */
    public void setAlmsId(long newAlmsId) {
        almsId = newAlmsId;
    }
}

/*
 * $Log: SComAlarmSetResBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
