package jp.co.ntt_f.ops.message.cs.support.alarm.alarmnotice;

import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;

/**
 * <p>[概 要] アラーム設定一覧の要求／応答ビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/08/17 CWK2-0030MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 李 昭連
 * @author 2005/08/17 藤本 勇人 CWK2-0030MA 対応
 */
public class AlarmNoticeDelBO extends AbstractSupportRequestMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmNoticeDelBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージIDです。
     */
    public static final String MESSAGE_ID = "AF4106";

    /**
     * 対応基本ＩＤです。
     */
    public static final String SETLIST_A_TAIOU_ID = "A_SYS_ALM_RID";

    /**
     * アラーム設定ＩＤです。
     */
    public static final String SETLIST_A_ALMS_ID = "A_ALMS_ID";

    /**
     * アラーム種別です。
     */
    public static final String SETLIST_A_ALM_SBT = "A_ALM_SBT";

    /**
     * アラーム名称です。
     */
    public static final String SETLIST_A_ALM_NM = "A_ALM_NM";

    /**
     * アラーム起動設定フラグです。
     */
    public static final String SETLIST_A_ALM_KIDO_FLG = "A_ALM_KIDO_FLG";

    /**
     * アラーム起動名称フラグです。
     */
    public static final String SETLIST_A_ALMKIDOUMEI = "A_ALMKIDOUMEI";

    /**
     * アラーム起動設定内容です。
     */
    public static final String SETLIST_A_ALM_KIDO_NM = "A_ALM_KIDO_NM";

    /**
     * 警報内容CDです。
     */
    public static final String SETLIST_A_KEIHOU_CD = "A_KEIHOU_CD";

    /**
     * 警報内容です。
     */
    public static final String SETLIST_A_KEIHOU_NM = "A_KEIHOU_NM";

    /**
     * 警報種別CDです。
     */
    public static final String SETLIST_A_KEIHOUSBT_CD = "A_KEIHOUSBT_CD";

    /**
     * 警報種別です。
     */
    public static final String SETLIST_A_KEIHOUSBT_NM = "A_KEIHOUSBT_NM";

    /**
     * 警報識別ＣＤです。
     */
    public static final String SETLIST_A_KEIHO_SIBT_CD = "A_KEIHO_SIBT_CD";

    /**
     * 警報識別です。
     */
    public static final String SETLIST_A_KEIHO_SIBT_NM = "A_KEIHO_SIBT_NM";

    /**
     * 警報識別詳細ＣＤです。
     */
    public static final String SETLIST_A_KEIHO_SIST_CD = "A_KEIHO_SIST_CD";

    /**
     * 警報識別詳細です。
     */
    public static final String SETLIST_A_KEIHO_SIST_NM = "A_KEIHO_SIST_NM";

    /**
     *  進捗状況区分ＣＤ（起動）です。
     */
    public static final String SETLIST_A_SINCYOKU_S_CD = "A_SINCYOKU_S_CD";

    /**
     *  進捗状況区分（起動）です。
     */
    public static final String SETLIST_A_SINCYOKU_S_NM = "A_SINCYOKU_S_NM";

    /**
     *  開始・完了フラグ（起動)です。
     */
    public static final String SETLIST_A_ST_ED_S_FLG = "A_ST_ED_S_FLG";

    /**
     *  進捗状況区分ＣＤ(解除)です。
     */
    public static final String SETLIST_A_SINCYOKU_E_CD = "A_SINCYOKU_E_CD";

    /**
     *  進捗状況区分(解除)です。
     */
    public static final String SETLIST_A_SINCYOKU_E_NM = "A_SINCYOKU_E_NM";

    /**
     *  開始・完了フラグ(解除)です。
     */
    public static final String SETLIST_A_ST_ED_E_FLG = "A_ST_ED_E_FLG";

    /**
     *  タイマ起動日時です。
     */
    public static final String SETLIST_A_KANNI_KIDO_MDT = "A_KANNI_KIDO_MDT";

    /**
     * 通知間隔です。
     */
    public static final String SETLIST_A_TUCHI_INTVAL = "A_TUCHI_INTVAL";

    /**
     * 通知時間です。
     */
    public static final String SETLIST_A_TUCHI_MTM = "A_TUCHI_MTM";

    /**
     * 繰り返し有効フラグです。
     */
    public static final String SETLIST_A_ORIKAE_FLG = "A_ORIKAE_FLG";

    /**
     * 通知内容です。
     */
    public static final String SETLIST_A_TUCHI_NM = "A_TUCHI_NM";

    /**
     * 東西識別コード キーです。
     */
    public static final String SETLIST_OPSSBT_CD = "A_OPSSBT_CD";

    /**
     *  対応基本ＩＤです。
     */
    private long taiouId = NullValueConstants.LONG_NULL;

    /**
     * アラームＩＤです。
     */
    private long almId = NullValueConstants.LONG_NULL;

    // CWK2-0030MA 追加開始
    /**
     * アラーム名称です。
     */
    private String almNm = null;
    // CWK2-0030MA 追加終了
    /**
     * アラームIDリストです。
     */
    private List almIdList = null;

    /**
     * 取得件数です。
     */
    private int resultCount = 0;

    /**
     *  検索結果保持リストです。
     */
    private List result = null;

    /**
     *  アラーム種別です。
     */
    private int almSbt = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] 対応基本ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return taiouId 対応基本ＩＤ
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
     * <p>[概 要] アラームＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlmId アラームＩＤ
     */
    public void setAlmId(long newAlmId) {
        almId = newAlmId;
    }

    /**
     * <p>[概 要] アラームＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return almId アラームＩＤ
     */
    public long getAlmId() {
        return almId;
    }

    /**
     * <p>[概 要] アラームＩＤリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlmIdList アラームＩＤリスト
     */
    public void setAlmIdList(List newAlmIdList) {
        almIdList = newAlmIdList;
    }

    /**
     * <p>[概 要] アラームＩＤリストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return almIdList アラームＩＤリスト
     */
    public List getAlmIdList() {
        return almIdList;
    }

    /**
     * <p>[概 要] デフォルトコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AlarmNoticeDelBO() {
        super();
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public AlarmNoticeDelBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] 検索結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 検索結果
     */
    public void setResult(List newResult) {
        result = newResult;
    }

    /**
     * <p>[概 要] 検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索結果
     */
    public List getResult() {
        return result;
    }

    /**
     * <p>[概 要] 削除結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 削除結果
     */
    public int getResultCount() {
        return resultCount;
    }

    /**
     * <p>[概 要] 削除結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResultCount 削除結果
     */
    public void setResultCount(int newResultCount) {
        resultCount = newResultCount;
    }

    /**
     * <p>[概 要] アラーム種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム種別
     */
    public int getAlmSbt() {
        return almSbt;
    }

    /**
     * <p>[概 要] アラーム種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlmSbt アラーム種別
     */
    public void setAlmSbt(int newAlmSbt) {
        almSbt = newAlmSbt;
    }

    // CWK2-0030MA 追加開始
    /**
     * <p>[概 要] アラーム名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム名称
     */
    public String getAlmNm() {
        return almNm;
    }

    /**
     * <p>[概 要] アラーム名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlmNm アラーム名称
     */
    public void setAlmNm(String newAlmNm) {
        almNm = newAlmNm;
    }
    // CWK2-0030MA 追加終了
}

/*
 * $Log: AlarmNoticeDelBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
