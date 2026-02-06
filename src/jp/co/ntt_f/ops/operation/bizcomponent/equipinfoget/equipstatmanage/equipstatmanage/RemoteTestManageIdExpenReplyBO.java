package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 遠隔試験管理ID払出応答電文クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
public class RemoteTestManageIdExpenReplyBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteTestManageIdExpenReplyBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * BusinessComponentContextに設定する時のキー名です。
     */
    public static final String PARAM_KEY = "REMOTETESTMANAGEIDEXPENREPLYBO_PARAM_KEY";

    /**
     * 正常(=0)を表す処理結果です。
     */
    public static final int PROCRESULT_NORMAL = 0;

    /**
     * DI発生中(=2)を表す処理結果です。
     */
    public static final int PROCRESULT_DI_UDGEN  = EquipStatCompeteCheckBO.PROCRESULT_DI_UDGEN;

    /**
     * 運転状態情報採取中(=8)を表す処理結果です。
     */
    public static final int PROCRESULT_OPE_STAT_INFO_GET = EquipStatCompeteCheckBO.PROCRESULT_OPE_STAT_INFO_GET;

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
     * 遠隔制御中(=6)を表す処理結果です。
     */
    public static final int PROCRESULT_REMOTE_CTRL = EquipStatCompeteCheckBO.PROCRESULT_REMOTE_CTRL;

    /**
     * 監視装置ID不正(=9)を表す処理結果です。
     */
    public static final int PROCRESULT_INCORRECT = 9;

    /**
     * 処理結果です。
     */
    private int procResult = NullValueConstants.INT_NULL;

    /**
     * 遠隔試験管理IDです。
     */
    private long ensknId = NullValueConstants.LONG_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RemoteTestManageIdExpenReplyBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public RemoteTestManageIdExpenReplyBO(AbstractCsMessage requestMessage) {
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
     * <p>[概 要] 遠隔試験管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔試験管理ID
     */
    public long getEnsknId() {
        return ensknId;
    }

    /**
     * <p>[概 要] 遠隔試験管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEnsknId 遠隔試験管理ID
     */
    public void setEnsknId(long newEnsknId) {
        this.ensknId = newEnsknId;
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
        sb.append(", ensknId = ");
        sb.append(ensknId);

        return sb.toString();
    }
}

/*
 * $Log: RemoteTestManageIdExpenReplyBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */