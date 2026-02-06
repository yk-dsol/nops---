package jp.co.ntt_f.ops.operation.bizcomponent.test.test.remotetestcollect;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.timer.ITimeoutMessage;
import jp.co.ntt_f.ops.base.services.timer.SimpleTimeSpan;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.util.db.OpcStateManager;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.RemoteTestManageIdDeleteReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 遠隔試験実行確認処理を実行するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
public final class RemoteTestActConfirmBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteTestActConfirmBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名(処理名)です。
     */
    private static final String FUNCTION_NAME = RemoteTestCollectConstants.FUNCTION_NAME_ACT_CONFIRM;

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "RemoteTestActComfirmBC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(RemoteTestActConfirmBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RemoteTestActConfirmBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public RemoteTestActConfirmBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        ITimeoutMessage message = (ITimeoutMessage)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

        RemoteTestCollectLogUtil.writeStartLog(FUNCTION_NAME, message.getUserId());
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        ITimeoutMessage message = (ITimeoutMessage)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

        RemoteTestCollectLogUtil.writeEndLog(FUNCTION_NAME, message.getUserId());
    }

    /**
     * <p>[概 要] 遠隔試験実行確認処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 遠隔試験タイムアウト通知電文取得
        RemoteTestTimeoutNoticeBO timeoutBO = (RemoteTestTimeoutNoticeBO)
                                               context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

        try {

            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 東西OPC状態テーブルから激甚フラグを取得
            int gekijinFlg = OpcStateManager.getGekijinFlg(conn, timeoutBO.getOpcSbtCd());
            if (MHH.isDebug()) {
                MHH.debug("激甚フラグ：" + gekijinFlg);
            }
            if (gekijinFlg == GekijinFlgConstants.CHANGE_DELIVERY
              || gekijinFlg == GekijinFlgConstants.RETURN_RECEIPT) {
                // 切り替え・引き渡し中、または切り戻し・引き取り中の場合

                // 再スケジュール
                reSchedule(conn, timeoutBO);
                return;
            }

            // 設備状態管理機能に遠隔試験管理ID削除を依頼
            // 遠隔試験管理ID削除要求電文
            RemoteTestManageIdDeleteReqBO reqBO = new RemoteTestManageIdDeleteReqBO();
            reqBO.setOpcSbtCd(timeoutBO.getOpcSbtCd());
            reqBO.setUserId(timeoutBO.getUserId());
            reqBO.setPersonalUserId(timeoutBO.getUserId());
            reqBO.setEnsknId(timeoutBO.getEnsknId());
            // ※応答の内容は使用しない
            RemoteTestCollectUtil.requestManageIdDelete(context, reqBO);

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);

        }
    }

    /**
     * <p>[概 要] 再スケジュールを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param timeoutBO 遠隔試験タイムアウト通知電文
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void reSchedule(DBConnection conn, RemoteTestTimeoutNoticeBO timeoutBO) throws SQLException {

        // 遠隔試験タイムアウト通知電文作成
        RemoteTestTimeoutNoticeBO retryBO = new RemoteTestTimeoutNoticeBO();
        retryBO.setOpcSbtCd(timeoutBO.getOpcSbtCd());
        retryBO.setUserId(timeoutBO.getUserId());
        retryBO.setEnsknId(timeoutBO.getEnsknId());
        retryBO.setActionInterval(timeoutBO.getActionInterval());

        // タイマ管理機能へ再設定
        RemoteTestCollectUtil.schedule(conn, new RemoteTestActConfirmBT(), retryBO,
                                       new SimpleTimeSpan(0, 0, timeoutBO.getActionInterval(), 0));
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }

}

/*
 * $Log: RemoteTestActConfirmBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
