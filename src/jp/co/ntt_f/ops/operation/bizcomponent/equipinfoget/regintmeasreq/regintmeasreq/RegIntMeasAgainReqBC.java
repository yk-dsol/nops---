package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasreq.regintmeasreq;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.timer.ITimeoutMessage;
import jp.co.ntt_f.ops.base.services.timer.TimerService;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.MediationServerResolver;
import jp.co.ntt_f.ops.message.eis.node.RegIntMeasCollectStartReqBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

/**
 * <p>[概 要] 定間隔計測再要求処理を実行するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/10/04 CWK2-0147 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/10/04 野崎 啓史 CWK2-0147 FC2 故障対応
 */
public final class RegIntMeasAgainReqBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasAgainReqBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = RegIntMeasReqConstants.FUNCTION_NAME_AGAIN;

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "RegIntMeasAgainReqBC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
                = MessageHandlerUtil.getMessageHandlingHelper(RegIntMeasAgainReqBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public RegIntMeasAgainReqBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        ITimeoutMessage message = (ITimeoutMessage)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

        RegIntMeasReqLogUtil.writeStartLog(FUNCTION_NAME, message.getUserId());
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        ITimeoutMessage message = (ITimeoutMessage)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

        RegIntMeasReqLogUtil.writeEndLog(FUNCTION_NAME, message.getUserId());
    }

    /**
     * <p>[概 要] 定間隔計測再要求処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        try {

            // 定間隔計測再要求取得
            RegIntMeasAgainReqBO timeoutBO = (RegIntMeasAgainReqBO)
                                              context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

            // DBコネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 定間隔計測中であるかどうかのチェック
            if (isMeasuring(conn, timeoutBO.getTeikanKids())) {
                // 定間隔計測中の場合

                // 定間隔計測収集開始要求電文取得
                RegIntMeasCollectStartReqBO sendBO = timeoutBO.getRegIntMeasCollectStartReqBO();

                // 通信サーバのIPアドレスを取得
                String ipAddress = MediationServerResolver.resolveByCenterDivId
                                                           (conn, sendBO.getCenterDivId().getValue());

                // CWK2-0147FC2 追加開始
                if (ipAddress == null) {
                    RegIntMeasReqLogUtil.writeErrorLogNoMediationServerIp(
                            FUNCTION_NAME, timeoutBO.getUserId(), sendBO.getCenterDivId().getValue());
                    return;
                }
                // CWK2-0147FC2 追加終了

                try {
                    // 電文送信
                    sendMessage(ipAddress, sendBO);

                } catch (ComwareEisConnectionException e) {
                    // 送信異常の場合
                    // 致命的エラーログ出力
                    RegIntMeasReqLogUtil.writeFatalLogComm(FUNCTION_NAME, timeoutBO.getUserId(), e);
                    // 処理終了
                    return;
                }

                // 送信正常の場合
                // タイマキャンセル
                TimerService timer = TimerService.getInstance();
                timer.cancel(timeoutBO.getCurrentTaskId(), conn);

                // 定間隔計測タイムアウト通知
                RegIntMeasTimeoutNoticeBO noticeBO = new RegIntMeasTimeoutNoticeBO();
                noticeBO.setOpcSbtCd(timeoutBO.getOpcSbtCd());
                noticeBO.setUserId(timeoutBO.getUserId());
                noticeBO.setTeikanKids(timeoutBO.getTeikanKids());
                // タイマ管理機能へ設定
                RegIntMeasReqCommonUtil.scheduleTimeoutNotice(conn, noticeBO);

            } else {
                // 定間隔計測中でない場合
                // タイマキャンセル
                TimerService timer = TimerService.getInstance();
                timer.cancel(timeoutBO.getCurrentTaskId(), conn);
            }

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 指定された定間隔計測管理IDが定間隔計測中かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param teikanKid 定間隔計測管理ID
     * @return 定間隔計測中の場合はtrue、そうでない場合はfalse
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private boolean isMeasuring(DBConnection conn, long[] teikanKid) throws SQLException  {

        WhereClause where = new WhereClause();
        where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.REG_INT_MEASUREMENT);
        where.longColumn("A_TEIKAN_KID").in(teikanKid);

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));

        int count = SimpleSQLExecuter.selectCount(conn, "E_REQUEST", where, hint);

        if (MHH.isDebug()) {
            MHH.debug("定間隔計測中の件数：" + count);
        }

        return (count > 0);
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
 * $Log: RegIntMeasAgainReqBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
