package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.autoremotetest;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.message.eis.node.MureCommTrblNoticeBO;
import jp.co.ntt_f.ops.message.eis.node.SnmpCommTrblNoticeBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 自動遠隔試験ＭＵＲＥ通信異常処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 自動遠隔試験ＭＵＲＥ通信異常処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
public final class AutoRemoteTestMureCommTrblBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AutoRemoteTestMureCommTrblBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "A1858";

    /**
     * 実行機能名（処理名）：自動遠隔試験ＭＵＲＥ通信異常処理
     */
    private static final String FUNCTION_NAME = "自動遠隔試験ＭＵＲＥ通信異常処理";

    /**
     * 各処理の開始時に出力するログのメッセージIDです。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 各処理の終了時に出力するログのメッセージIDです。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
    .getMessageHandlingHelper(AutoRemoteTestMureCommTrblBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "AutoRemoteTestMureCommTrblBC";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AutoRemoteTestMureCommTrblBC() {

        this(null);
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public AutoRemoteTestMureCommTrblBC(BusinessComponentContext componentContext) {

        super(componentContext);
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

        AbstractNodeMessage req = (AbstractNodeMessage) context
        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 開始ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[]{FUNCTION_NAME});
        infoLogHelper.writeLog();
    }


    /**
     * <p>[概 要] 自動遠隔試験ＭＵＲＥ通信異常処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 自動遠隔試験ＭＵＲＥ通信異常処理に失敗した場合
     * @throws EscapeBusinessComponentException 自動遠隔試験ＭＵＲＥ通信異常処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        IEisMessage eisMessage = (IEisMessage) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);
        String messageId = eisMessage.getMessageId();

        // ＳＮＭＰ通信異常通知の場合は処理を終了する。
        if (messageId.equals(SnmpCommTrblNoticeBO.MESSAGE_ID.getValue())) {

            if (MHH.isDebug()) {
                MHH.debug(FUNCTION_NAME + "終了");
            }
            return;
        }

        // ＭＵＲＥ通信異常電文取得
        MureCommTrblNoticeBO recvBO = (MureCommTrblNoticeBO) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        if (MHH.isDebug()) {
            MHH.debug("ＭＵＲＥ通信異常電文：" + recvBO.toString());
        }

        try {

            // ＤＢコネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 自動遠隔試験スケジュールを更新する。
            updateAutoRemoteScdulMureTrbl(conn, recvBO);

            // 要求管理削除
            deleteRequestManage(conn, recvBO);

        } catch (SQLException e) {
            // データベース異常
            // ※ログは基盤で出力
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
        }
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

        AbstractNodeMessage req = (AbstractNodeMessage) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 終了ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }


    /**
     * <p>[概 要] 自動遠隔試験スケジュールの異常更新を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO ＭＵＲＥ通信異常通知電文
     * @return 更新件数
     * @throws SQLException 自動遠隔試験スケジュールの異常更新に失敗した場合
     */
    private int updateAutoRemoteScdulMureTrbl(
            DBConnection conn,
            MureCommTrblNoticeBO recvBO)
    throws SQLException {

        AutoRemoteTestMureCommTrblUpdBO commTrblUpdBO =
                new AutoRemoteTestMureCommTrblUpdBO();

        String centerDivId = recvBO.getCenterDivId().getValue();
        String xferId = recvBO.getXferId().getValue();
        String xferunitId = recvBO.getXferunitId().getValue();
        String sotiId = recvBO.getSotiId().getValue();

        String errorCd;
        if (centerDivId != null) {
            // センタ接続装置IDが設定されている場合
            commTrblUpdBO.setCenterDivId(centerDivId);
            errorCd = ErrorCdConstants.MURE_COMM_ERROR;

        } else if (xferId != null) {
            // 情報転送装置IDが設定されている場合
            commTrblUpdBO.setXferId(xferId);
            if (recvBO.getKeihoSistCd().isRglt()) {
                // 警報識別詳細CDが「業務規制」の場合
                errorCd = ErrorCdConstants.BIZ_RGLT;
            } else {
                errorCd = ErrorCdConstants.RE_COMM_ERROR;
            }

        } else if (xferunitId != null) {
            // 情報転送装置ユニットIDが設定されている場合
            commTrblUpdBO.setXferunitId(xferunitId);
            errorCd = ErrorCdConstants.RE_COMM_ERROR;

        } else {
            // 監視装置IDが設定されている場合
            commTrblUpdBO.setSotiId(sotiId);
            errorCd = ErrorCdConstants.SOTI_COMM_ERROR;
        }

        commTrblUpdBO.setErrorCd(errorCd);
        commTrblUpdBO.setRecUpdateId(FUNCTION_ID);

        AutoRemoteTestMureCommTrblUpdDAO commTrblUpdDAO =
                new AutoRemoteTestMureCommTrblUpdDAO(recvBO.getUserId());

        return commTrblUpdDAO.update(conn, commTrblUpdBO, true);

    }

    /**
     * <p>[概 要] 要求管理テーブルからレコードを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param recvBO MURE通信異常通知電文
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void deleteRequestManage(DBConnection conn, MureCommTrblNoticeBO recvBO) throws SQLException {

        RequestManageDeleteBO condBO = new RequestManageDeleteBO();
        condBO.setCenterDivId(recvBO.getCenterDivId().getValue());
        condBO.setXferId(recvBO.getXferId().getValue());
        condBO.setXferunitId(recvBO.getXferunitId().getValue());
        condBO.setSotiId(recvBO.getSotiId().getValue());
        condBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
        condBO.setYoukyuSbt(YoukyuSbtConstants.AUTOMATIC_REMOTE_TEST);

        new RequestManageDeleteDAO(recvBO.getUserId()).delete(conn, condBO);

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
 * $Log: AutoRemoteTestMureCommTrblBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
