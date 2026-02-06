package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.dayreptinfoextr.dayreptinfoextr;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.IDataSourceController;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 日報情報採取処理ビジネストランザクションです。</p>
 * <p>[詳 細] 日報情報採取処理ビジネスコンポーネントを起動します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/14 CWK2-0081PT 対応。
              2006/04/21 CWK2-0098 SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平田 幸士
 * @author 2006/04/21 梅崎 聡 CWK2-0098 SI4 故障対応
 */
public final class DayReptInfoExtrCtrlAnsBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DayReptInfoExtrCtrlAnsBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(DayReptInfoExtrCtrlAnsBT.class);

    /**
     * 日報情報採取機能の実行機能名です。
     */
    private static final String FUNCTION_NAME = "日報情報採取制御処理";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DayReptInfoExtrCtrlAnsBT() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public DayReptInfoExtrCtrlAnsBT(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 日報情報採取制御処理のトランザクションを管理します。</p>
     * <p>[詳 細] データベース接続の取得・解放とビジネスコンポーネントの起動を
     *            行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        AbstractNodeMessage req = (AbstractNodeMessage) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        int opcSbtCd = req.getOpcSbtCd().getValue();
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
                logHelper.setUserId(req.getUserId());
                logHelper.setMessageId(DayReptInfoExtrLog.CONNECTION_TIMEOUT_ERROR);
                logHelper.writeLog();
                throw new EscapeBusinessComponentException();
            }
            context.put(DB_CONNECTION_KEY, conn);

            /*
             * 日報情報採取制御処理
             * (計測値＋最大最小値更新)
             */
            IBusinessComponent bc = new DayReptInfoExtrCtrlAnsBC(context);
            bc.action();
            // CWK2-0098SI4 削除開始
//          // コミット
//          conn.commit();
            // CWK2-0098SI4 削除終了

            /*
             * 日報情報採取制御処理（最大最小値のみ）
             * (計測日と異なる場合に最大最小値のみ更新)
             */
            IBusinessComponent mmbc = new DayReptInfoExtrCtrlMaxMinBC(context);
            mmbc.action();
            // コミット
            conn.commit();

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
        AbstractCsMessage req = (AbstractCsMessage) context
                        .get(ICsMessage.REQUEST_MESSAGE_KEY);
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(getFunctionName());
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(DayReptInfoExtrLog.RELEASE_ERROR);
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
        return FUNCTION_NAME;
    }
}
/*
 * $Log: DayReptInfoExtrCtrlAnsBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

