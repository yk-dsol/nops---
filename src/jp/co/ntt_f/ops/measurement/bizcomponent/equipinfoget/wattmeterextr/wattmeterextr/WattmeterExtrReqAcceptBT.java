package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.wattmeterextr.wattmeterextr;

import java.sql.SQLException;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.timer.ITimeoutMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.IDataSourceController;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;


/**
 * <p>[概 要] 電力採取要求受付処理ビジネストランザクションです。</p>
 * <p>[詳 細] 電力採取要求受付処理ビジネスコンポーネントを起動します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西野 淳子
 */
public final class WattmeterExtrReqAcceptBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: WattmeterExtrReqAcceptBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(WattmeterExtrReqAcceptBT.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public WattmeterExtrReqAcceptBT() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public WattmeterExtrReqAcceptBT(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 電力採取要求受付処理のトランザクションを管理します。</p>
     * <p>[詳 細] データベース接続の取得・解放とビジネスコンポーネントの起動を
     *            行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        /*
         * コンテキストからタイムアウト電文を取得し、さらにタイムアウト電文から
         * 東西 OPC 識別コードを取得します。
         */
        ITimeoutMessage message = (ITimeoutMessage) context
                        .get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);
        int opcSbtCd = message.getOpcSbtCd();
        if (MHH.isDebug()) {
            MHH.debug("OPC Discrimination Code ==> " + opcSbtCd);
        }
        IDataSourceController dsc = DataSourceControllerProxy.getInstance();
        DBConnection conn = null;
        try {
            conn = dsc.getDBConnection(opcSbtCd);
            if (conn == null) {
                FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                logHelper.setExecutorName(getFunctionName());
                logHelper.setUserId(message.getUserId());
                logHelper.setMessageId(WattmeterExtrLog.CONNECTION_TIMEOUT_ERROR);
                logHelper.writeLog();
                throw new EscapeBusinessComponentException();
            }
            context.put(DB_CONNECTION_KEY, conn);
            IBusinessComponent bc = new WattmeterExtrReqAcceptBC(context);
            bc.action();
            // コミット
            conn.commit();

            if (context.get(WattmeterUnitInfoBO.PARAM_KEY) != null) {
                // 電力量採取要求情報送信情報が設定されている場合

                if (MHH.isDebug()) {
                    MHH.debug("電力量採取要求情報送信処理を呼び出します。");
                }

                // 電力量採取要求情報送信処理を実行
                IBusinessComponent sendBc = new WattmeterUnitInfoSendBC(context);
                sendBc.action();

                // コミット
                conn.commit();
            }

        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (BusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw e;
        } catch (EscapeBusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new EscapeBusinessComponentException();
                }
            }
            throw e;
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    writeWarningLog(context, e);
                }
            }
        }
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(BusinessComponentContext context, Exception e) {
        ITimeoutMessage req = (ITimeoutMessage) context
                            .get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(getFunctionName());
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(WattmeterExtrLog.RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return WattmeterExtrConstants.FUNCTION_NAME_REQUEST;
    }
}
/*
 * $Log: WattmeterExtrReqAcceptBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
