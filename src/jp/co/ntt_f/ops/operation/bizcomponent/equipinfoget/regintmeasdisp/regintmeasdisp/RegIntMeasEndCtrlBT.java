package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiRequestMessage;
import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiResponseMessage;
import jp.co.ntt_f.ops.base.message.rmi.IRmiMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.bizcomponent.eventhistory.EventHistoryManageBO;
import jp.co.ntt_f.ops.common.bizcomponent.rmi.RmiCommonHeaderCheckBC;
import jp.co.ntt_f.ops.common.util.db.EventHistoryUtil;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.AbstractRegIntMeasDispReqMsgBO;

/**
 * <p>[概 要] 定間隔計測終了制御処理のトランザクションを管理します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
public final class RegIntMeasEndCtrlBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasEndCtrlBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名(処理名)です。
     */
    private static final String FUNCTION_NAME = "定間隔計測終了制御処理";

    /**
     * リソースの解放に失敗した場合に出力するメッセージIDです。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "C0801";

    /**
     * イベント履歴で使用される定間隔計測終了要求(API)の項番IDです。
     */
    private static final String EVENT_ITEM_ID = "4";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RegIntMeasEndCtrlBT() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public RegIntMeasEndCtrlBT(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 定間隔計測終了制御処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        DBConnection conn = null;

        AbstractRmiRequestMessage reqMsg = (AbstractRmiRequestMessage)context.get(IRmiMessage.REQUEST_MESSAGE_KEY);

        try {

            // ヘッダ項目チェック
            IBusinessComponent bc = new RmiCommonHeaderCheckBC(context);
            bc.action();

            conn = dscProxy.getDBConnection(Integer.parseInt(reqMsg.getOpcSbtCd()));
            if (conn == null) {
                writeFatalLog(context);
                // 応答電文がシステム異常発生を示すよう編集する
                AbstractRmiResponseMessage resMsg = (AbstractRmiResponseMessage)
                                                     context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);
                resMsg.editAsFatalErrorMessage();
                throw new EscapeBusinessComponentException();
            }
            context.put(DB_CONNECTION_KEY, conn);

            // 定間隔計測終了要求受付処理
            bc = new RegIntMeasEndReqAcceptBC(context);
            bc.action();

            conn.commit();

            // 操作履歴登録
            EventHistoryManageBO eventBO = new EventHistoryManageBO();
            eventBO.setMessageId(AbstractRegIntMeasDispReqMsgBO.MESSAGE_ID);
            eventBO.setOpcSbtCd(Integer.parseInt(reqMsg.getOpcSbtCd()));
            eventBO.setUserId(reqMsg.getUserId());
            eventBO.setPersonalUserId(reqMsg.getUserId());
            eventBO.setPersonalUserName(reqMsg.getUserName());
            eventBO.setCompanyNm(reqMsg.getCompanyNm());
            eventBO.setBusyoNm(reqMsg.getBusyoNm());
            eventBO.setSenderFunctionId(FUNCTION_ID);
            eventBO.setSenderFunctionName(reqMsg.getFrameId());
            eventBO.setSenderIpAddress(reqMsg.getIpAddress());
            eventBO.setItemNumId(EVENT_ITEM_ID);

            EventHistoryUtil.addEventHistory(eventBO);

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
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            throw escEx;
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException closeEx) {
                    writeWarningLog(context, closeEx);
                }
            }
        }
    }

    /**
     * <p>[概 要] 接続失敗時の異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    private void writeFatalLog(BusinessComponentContext context) {

        AbstractRmiRequestMessage reqMsg = (AbstractRmiRequestMessage)
                                            context.get(IRmiMessage.REQUEST_MESSAGE_KEY);
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(reqMsg.getUserId());
        logHelper.setMessageId(CONNECTION_TIMEOUT_ERROR);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] リソース解放失敗時の警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(BusinessComponentContext context, Exception e) {

        AbstractRmiRequestMessage reqMsg = (AbstractRmiRequestMessage)
                                            context.get(IRmiMessage.REQUEST_MESSAGE_KEY);
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(reqMsg.getUserId());
        logHelper.setMessageId(RELEASE_ERROR);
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
 * $Log: RegIntMeasEndCtrlBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
