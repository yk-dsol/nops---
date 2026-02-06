package jp.co.ntt_f.ops.message.cs.support.alarm.systemalarmsetuplist;

import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;

/**
 * <p>[概 要] システムアラーム設定一覧の要求／応答ビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 李 昭連
 */
public class SystemAlarmSetupListBO extends AbstractSupportRequestMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String RCSID = "$Id: SystemAlarmSetupListBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージIDです。
     */
    public static final String MESSAGE_ID = "BF4101";

    /**
     * システムアラーム設定ＩＤキーです。
     */
    public static final String SETLIST_SYS_ALM_ID = "A_SYS_ALM_RID";

    /**
     * アラーム名称キーです。
     */
    public static final String SETLIST_ALM_NM = "A_ALM_NM";

    /**
     * アラーム起動設定フラグキーです。
     */
    public static final String SETLIST_ALM_KIDO_FLG = "A_ALM_KIDO_FLG";

    /**
     * アラーム起動設定名称 キーです。
     */
    public static final String SETLIST_ALM_KIDO_NM = "A_ALM_KIDO_NM";

    /**
     * アラーム起動設定名称 キーです。
     */
    public static final String SETLIST_ALM_KAIJYO_NM = "A_ALM_KAIJYO_NM";

    /**
     * 進捗状況区分ＣＤ（起動）キーです。
     */
    public static final String SETLIST_SINCYOKU_S_CD = "A_SINCYOKU_S_CD";

    /**
     * 進捗状況区分名称 キーです。
     */
    public static final String SETLIST_ST_SINCYOKU_NM = "A_ST_SINCYOKU_NM";

    /**
     * 開始・完了フラグ（起動キーです。
     */
    public static final String SETLIST_ST_ED_S_FLG = "A_ST_ED_S_FLG";

    /**
     * 進捗状況区分ＣＤ（解除）キーです。
     */
    public static final String SETLIST_SINCYOKU_E_CD = "A_SINCYOKU_E_CD";

    /**
     * 進捗状況区分名称終了キーです。
     */
    public static final String SETLIST_EN_SINCYOKU_NM = "A_EN_SINCYOKU_NM";

    /**
     * 開始・完了フラグ（解除キーです。
     */
    public static final String SETLIST_ST_ED_E_FLG = "A_ST_ED_E_FLG";

    /**
     * 通知間隔キーです。
     */
    public static final String SETLIST_TUCHI_INTVAL = "A_TUCHI_INTVAL";

    /**
     * 繰り返し有効フラグキーです。
     */
    public static final String SETLIST_ORIKAE_FLG = "A_ORIKAE_FLG";

    /**
     * 通知端末種別ＣＤキーです。
     */
    public static final String SETLIST_TERM_TUCHI = "A_TERM_TUCHI";

    /**
     * 通知端末種別名称キーです。
     */
    public static final String SETLIST_TSUCHI_NM = "A_TSUCHI_NM";

    /**
     * 通知内容キーです。
     */
    public static final String SETLIST_TUCHI_NM = "A_TUCHI_NM";

    /**
     * ブロック支店ＣＤキーです。
     */
    public static final String SETLIST_SITEN_CD = "A_SITEN_CD";

    /**
     * ブロック支店名称キーです。
     */
    public static final String SETLIST_SITEN_NM = "A_SITEN_NM";

    /**
     * 県域支店ＣＤキーです。
     */
    public static final String SETLIST_EIGYO_CD = "A_EIGYO_CD";

    /**
     * 県域支店名称キーです。
     */
    public static final String SETLIST_EIGYO_NM = "A_EIGYO_NM";

    /**
     * サービスセンタＣＤキーです。
     */
    public static final String SETLIST_SC_CD = "A_SC_CD";

    /**
     * サービスセンタ名称 キーです。
     */
    public static final String SETLIST_SC_NM = "A_SC_NM";

    /**
     * ビルＩＤキーです。
     */
    public static final String SETLIST_BILL_ID = "A_BILL_ID";

    /**
     * ビル名キーです。
     */
    public static final String SETLIST_BILL_NM = "A_BILL_NM";

    /**
     * 監視設置ＩＤキーです。
     */
    public static final String SETLIST_SOTI_ID = "A_SOTI_ID";

    /**
     * 装置群ＣＤキーです。
     */
    public static final String SETLIST_SOTIGN_CD = "A_SOTIGN_CD";

    /**
     * 装置群名称キーです。
     */
    public static final String SETLIST_SOTIGN_NM = "A_SOTIGN_NM";

    /**
     * 装置種別群ＣＤキーです。
     */
    public static final String SETLIST_SOTISBT_CD = "A_SOTISBT_CD";

    /**
     * 装置種別名称キーです。
     */
    public static final String SETLIST_SOTISBT_NM = "A_SOTISBT_NM";

    /**
     * 資産管理会社ＣＤキーです。
     */
    public static final String SETLIST_SISNKAI_CD = "A_SISNKAI_CD";

    /**
     * 資産管理名称キーです。
     */
    public static final String SETLIST_SISNKAI_NM = "A_SISNKAI_NM";

    /**
     * 警報内容ＣＤキーです。
     */
    public static final String SETLIST_KEIHOU_CD = "A_KEIHOU_CD";

    /**
     * 警報内容名称キーです。
     */
    public static final String SETLIST_KEIHOU_NM = "A_KEIHOU_NM";

    /**
     * 計測内容名称キーです。
     */
    public static final String SETLIST_A_KEISOKU_NM = "A_KEISOKU_NM";

    /**
     * 警報種別ＣＤキーです。
     */
    public static final String SETLIST_KEIHOUSBT_CD = "A_KEIHOUSBT_CD";

    /**
     * 警報種別名称キーです。
     */
    public static final String SETLIST_KEIHOUSBT_NM = "A_KEIHOUSBT_NM";

    /**
     * 警報識別ＣＤキーです。
     */
    public static final String SETLIST_KEIHO_SIBT_CD = "A_KEIHO_SIBT_CD";

    /**
     * 警報識別名称キーです。
     */
    public static final String SETLIST_KEIHO_SHIKIBETSU_NM = "A_KEIHO_SHIKIBETSU_NM";

    /**
     * 警報識別詳細ＣＤキーです。
     */
    public static final String SETLIST_KEIHO_SIST_CD = "A_KEIHO_SIST_CD";

    /**
     * 警報識別詳細名称キーです。
     */
    public static final String SETLIST_KEIHO_SHIKIBETSU_SHOSAI_NM = "A_KEIHO_SHIKIBETSU_SHOSAI_NM";

    /**
     * 無効化フラグキーです。
     */
    public static final String SETLIST_MUKO_FLG = "A_MUKO_FLG";

    /**
     * 有効期間開始日時キーです。
     */
    public static final String SETLIST_YUKO_FROM_MDT = "A_YUKO_FROM_MDT";

    /**
     * 有効期間完了日時 キーです。
     */
    public static final String SETLIST_YUKO_END_MDT = "A_YUKO_END_MDT";

    /**
     * フロアＩＤ キーです。
     */
    public static final String SETLIST_FLOOR_CD = "A_FLOOR_CD";

    /**
     * フロア名所キーです。
     */
    public static final String SETLIST_FLOOR_NM = "A_FLOOR_NM";

    /**
     * 設備(共有)キーです。
     */
    public static final String SETLIST_SOT_NM1 = "A_SOT_NM1";

    /**
     * 設備(個別)キーです。
     */
    public static final String SETLIST_SOT_NM2 = "A_SOT_NM2";

    /**
     * 号器キーです。
     */
    public static final String SETLIST_GOKI = "A_GOKI";

    /**
     * 東西識別コード キーです。
     */
    public static final String SETLIST_OPSSBT_CD = "A_OPSSBT_CD";

    /**
     * <p>[概 要] デフォルトコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SystemAlarmSetupListBO() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public SystemAlarmSetupListBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
        setMessageId(MESSAGE_ID);
    }

    /**
     * 取得件数です。
     */
    private int resultCount = 0;

    /**
     * 検索結果レコード保持リストです。
     */
    private ArrayList result = null;

    /**
     * 削除するレコードを保持するリストです。
     */
    private List sysAlmRidList = null;

    /**
     * システムアラーム設定IDです。
     */
    private Integer sysAlmRid = null;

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
     * <p>[概 要] 検索結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 検索結果
     */
    public void setResult(ArrayList newResult) {
        result = newResult;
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
     * <p>[概 要] システムアラーム設定ID返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return システムアラーム設定ID
     */
    public Integer getSysAlmRid() {
        return sysAlmRid;
    }

    /**
     * <p>[概 要] システムアラーム設定IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSysAlmRid システムアラーム設定ID
     */
    public void setSysAlmRid(Integer newSysAlmRid) {
        sysAlmRid =  newSysAlmRid;
    }

    /**
     * <p>[概 要] システムアラーム設定IDリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return システムアラーム設定IDリスト
     */
    public List getSysAlmRidList() {
        return sysAlmRidList;
    }

    /**
     * <p>[概 要] システムアラーム設定IDリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSysAlmRidList システムアラーム設定IDリスト
     */
    public void setSysAlmRidList(List newSysAlmRidList) {
        sysAlmRidList =  newSysAlmRidList;
    }
}

/*
 * $Log: SystemAlarmSetupListBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
