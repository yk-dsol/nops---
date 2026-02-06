package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 運転状態グループID払出応答電文クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/4/13 CWK2-0011 SP 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 * @author 2006/4/13 野崎 啓史 CWK2-0011 SP 機能改善
 */
public class OpeStatGroupIdExpenReplyBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatGroupIdExpenReplyBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * BusinessComponentContextに設定する時のキー名です。
     */
    public static final String PARAM_KEY = "OPESTATGROUPIDEXPENREPLYBO_PARAM_KEY";

    /**
     * 正常(=0)を表す処理結果です。
     */
    public static final int PROCRESULT_NORMAL = EquipStatCompeteCheckBO.PROCRESULT_NORMAL;

    /**
     * 既に要求中(=1)を表す処理結果です。
     */
    public static final int PROCRESULT_DEMANDING = 1;

    /**
     * DI発生中(=2)を表す処理結果です。
     */
    public static final int PROCRESULT_DI_UDGEN  = EquipStatCompeteCheckBO.PROCRESULT_DI_UDGEN;

    /**
     * 手動遠隔試験中(=3)を表す処理結果です。
     */
    public static final int PROCRESULT_MANUAL_REMOTE_TEST = EquipStatCompeteCheckBO.PROCRESULT_MANUAL_REMOTE_TEST;

    /**
     * 手元試験中(=4)を表す処理結果です。
     */
    public static final int PROCRESULT_HAND_TEST = EquipStatCompeteCheckBO.PROCRESULT_HAND_TEST;

    /**
     * 自動遠隔試験中(=5)を表す処理結果です。
     */
    public static final int PROCRESULT_AUTO_REMOTE_TEST = EquipStatCompeteCheckBO.PROCRESULT_AUTO_REMOTE_TEST;

    /**
     * 監視装置ID不正(=9)を表す処理結果です。
     */
    public static final int PROCRESULT_INCORRECT = 9;

    // CWK2-0011 SP 追加開始
    /**
     * 表示数上限エラー(=10)を表す処理結果です。
     */
    public static final int DISPLAY_LIMIT_ERROR = 10;

    /**
     * 要求数上限エラー(=11)を表す処理結果です。
     */
    public static final int REQUEST_LIMIT_ERROR = 11;
    // CWK2-0011 SP 追加終了

    /**
     * 処理結果です。
     */
    private int procResult = NullValueConstants.INT_NULL;

    /**
     * 運転状態グループIDです。
     */
    private long untngId = NullValueConstants.LONG_NULL;

    /**
     * 要求管理IDです。
     */
    private long youkyukId = NullValueConstants.LONG_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeStatGroupIdExpenReplyBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public OpeStatGroupIdExpenReplyBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 処理結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理結果
     */
    public int getProcResult() {
        return procResult;
    }

    /**
     * <p>[概 要] 処理結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newProcResult 処理結果
     */
    public void setProcResult(int newProcResult) {
        this.procResult = newProcResult;
    }

    /**
     * <p>[概 要] 運転状態グループIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態グループID
     */
    public long getUntngId() {
        return untngId;
    }

    /**
     * <p>[概 要] 運転状態グループIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUntngId 運転状態グループID
     */
    public void setUntngId(long newUntngId) {
        this.untngId = newUntngId;
    }

    /**
     * <p>[概 要] 要求管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求管理ID
     */
    public long getYoukyukId() {
        return youkyukId;
    }

    /**
     * <p>[概 要] 要求管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYoukyukId 要求管理ID
     */
    public void setYoukyukId(long newYoukyukId) {
        this.youkyukId = newYoukyukId;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        sb.append(", procResult = ");
        sb.append(procResult);
        sb.append(", untngId = ");
        sb.append(untngId);
        sb.append(", youkyukId = ");
        sb.append(youkyukId);

        return sb.toString();
    }

}

/*
 * $Log: OpeStatGroupIdExpenReplyBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */