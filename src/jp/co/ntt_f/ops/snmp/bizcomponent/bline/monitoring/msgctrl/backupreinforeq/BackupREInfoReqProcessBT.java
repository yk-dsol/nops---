package jp.co.ntt_f.ops.snmp.bizcomponent.bline.monitoring.msgctrl.backupreinforeq;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.timer.ITimeoutMessage;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.IDataSourceController;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.mediation.common.constants.FunctionConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 簡易ＲＥ情報要求処理トランザクションです。</p>
 * <p>[詳 細] データベース接続の取得とＳＮＭＰ情報要求処理を実行するためのクラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2005/11/04 CWK2-0064 対応。<br>
 *            2005/11/04 CWK2-0066 対応。<br>
 *            2017/04/28 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 兼子 英明
 * @author 2017/04/28 陳 ろ III-V1-5-1 変更
 */
public final class BackupREInfoReqProcessBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BackupREInfoReqProcessBT.java,v 1.4 2017/06/27 05:38:12 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = FunctionConstants.BKUP_REQ_NM;

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(BackupREInfoReqProcessBT.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] タイムアウトによって起動されるビジネストランザクションは
     *            コンストラクタ経由でコンテキストを受け取らないので、
     *            デフォルトコンストラクタのみ定義します。</p>
     */
    public BackupREInfoReqProcessBT() {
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

    /**
     * <p>[概 要] タイマアウト処理のトランザクションを管理します。</p>
     * <p>[詳 細] データベース接続の取得・解放とビジネスコンポーネントの起動を
     *            行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException
    {

        // 開始ログを出力します。
        InformationLogHelper infoLogHelper = new InformationLogHelper();

        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setMessageId("LZ00106");
        infoLogHelper.setMessageValues(new Object[]{FUNCTION_NAME});
        infoLogHelper.writeLog();

        /*
         * コンテキストからタイムアウト電文を取得し、さらにタイムアウト電文から
         * 東西 OPC 識別コードとユーザ ID を取得します。
         */
        ITimeoutMessage message
            = (ITimeoutMessage)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

        int opcSbtCd = message.getOpcSbtCd();
        String userId = message.getUserId();

        if (MHH.isDebug()) {
            MHH.debug("OPC Discrimination Code ==> " + opcSbtCd);
            MHH.debug("User ID ==> " + userId);
        }

        IDataSourceController dsc = DataSourceControllerProxy.getInstance();
        DBConnection conn = null;

        try {
            String hostAddress = AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS);
            context.put(IBusinessComponent.HOST_ADDRESS_KEY, hostAddress);

            // III-V1-5-1 変更行
            //conn = dsc.getPrimaryDBConnection();
            conn = dsc.getDBConnection(opcSbtCd);

            if (conn == null) {
                FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                logHelper.setExecutorName(getFunctionName());
                logHelper.setMessageId("LZ00112");
                logHelper.writeLog();
                throw new EscapeBusinessComponentException();
            }

            context.put(DB_CONNECTION_KEY, conn);
            // III-V1-5-1 変更行
            //context.put(OPC_SBT_CD_KEY, new Integer(dsc.getPrimaryOpcSbtCd()));
            context.put(OPC_SBT_CD_KEY, new Integer(opcSbtCd));

            IBusinessComponent bc = new BackupREInfoReqProcessBC(context);
            bc.action();

            // トランザクションをコミット
            conn.commit();
            conn.close();
            conn = null;

            // III-V1-5-1 削除開始
            //if (MHH.isDebug()) {
                //MHH.debug("激甚状態 ==> " + context.get(GEKIJIN_FLG_KEY));
            //}

            //// 激甚状態フラグが「激甚運用中」の場合は、セカンダリ分も処理します。
            //if (((Integer)context.get(GEKIJIN_FLG_KEY)).intValue() == GekijinFlgConstants.SEVERE_OPERATION) {

                //if (MHH.isDebug()) {
                    //MHH.debug("激甚運用中なので、セカンダリ側の簡易ＲＥも処理を行います。");
                //}

                //conn = dsc.getSecondaryDBConnection();

                //if (conn == null) {
                    //FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                    //logHelper.setExecutorName(getFunctionName());
                    //logHelper.setMessageId("LZ00112");
                    //logHelper.writeLog();
                    //throw new EscapeBusinessComponentException();
                //}

                //context.put(DB_CONNECTION_KEY, conn);
                //context.put(OPC_SBT_CD_KEY, new Integer(dsc.getSecondaryOpcSbtCd()));

                //bc = new BackupREInfoReqProcessBC(context);
                //bc.action();

                //// トランザクションをコミット
                //conn.commit();
                //conn.close();
                //conn = null;

            //}
            // III-V1-5-1 削除終了

        } catch (SQLException sqlEx) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        } catch (BusinessComponentException bcEx) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            throw bcEx;
        } catch (EscapeBusinessComponentException escEx) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    throw new EscapeBusinessComponentException();
                }
            }
            throw escEx;
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException closeEx) {
                    WarningLogHelper logHelper = new WarningLogHelper();
                    logHelper.setExecutorName(FUNCTION_NAME);
                    logHelper.setMessageId("LZ00110");
                    logHelper.setException(closeEx);
                    logHelper.writeLog();
                }
            }

            // 終了ログを出力します。
            infoLogHelper.setExecutorName(FUNCTION_NAME);
            infoLogHelper.setMessageId("LZ00107");
            infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
            infoLogHelper.writeLog();
        }

    }

}

/*
 * $Log: BackupREInfoReqProcessBT.java,v $
 * Revision 1.4  2017/06/27 05:38:12  chin
 * III-V1-5-1 変更 CDレビュー反映（不要なコメントのコメントアウト）
 *
 */
