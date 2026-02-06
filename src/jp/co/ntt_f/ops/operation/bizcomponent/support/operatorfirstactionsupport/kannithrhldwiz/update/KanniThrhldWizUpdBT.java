package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.kannithrhldwiz.update;

import java.sql.SQLException;
import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.bizcomponent.eventhistory.EventHistoryManageBO;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.EventHistoryUtil;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizResBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 簡易しきい値作成ウィザード更新BTです。</p>
 * <p>[詳 細] 受付、コネクション取得、要求種別ごとにBC呼出し</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/21 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/21 平山 剛士 初版
 */
public class KanniThrhldWizUpdBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniThrhldWizUpdBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "簡易しきい値作成ウィザード更新BT";

    /**
     * 開始ログのメッセージ ID です。
     */
    private static final String START_MESSAGE = "LZ00106";

    /**
     * 終了ログのメッセージ ID です。
     */
    private static final String END_MESSAGE = "LZ00107";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(KanniThrhldWizUpdBT.class);

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * 接続の取得に失敗した場合に出力する画面用のメッセージ ID です。
     */
    private static final String C_CONNECTION_TIMEOUT_ERROR = "CZ00120";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public KanniThrhldWizUpdBT(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
    */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {
        // 開始ログを出力する
        writeLog(START_MESSAGE);
        if (MHH.isDebug()) {
            MHH.debug("req:" + context.get(ICsMessage.REQUEST_MESSAGE_KEY));
        }

        // データソースコントローラの取得
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();

        // データコネクション
        DBConnection conn = null;

        //簡易しきい値ウィザード要求BO
        KanniThrhldWizReqBO req = null;
        //簡易しきい値ウィザード結果BO
        KanniThrhldWizResBO res = null;

        //リクエストオブジェクトを取得（簡易しきい値作成ウィザード要求BO）
        req = (KanniThrhldWizReqBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        //レスポンスブジェクトを取得（簡易しきい値作成ウィザード結果BO）
        res = new KanniThrhldWizResBO((AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY));

        try {
            // コネクションの取得
            conn = dscProxy.getDBConnection(req.getSelectOpcSbtCd());
            if (conn == null) {
                writeFatalLog(context);
                // エラーメッセージの設定
                res.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
                res.setDialogMessage(
                    MessageHandlerUtil.getMessage(C_CONNECTION_TIMEOUT_ERROR));
                res.setProcessResult(ProcessResultConstants.ERROR);
                res.setProcResult(KanniThrhldWizResBO.PROCRESULT_ERR);

                // レスポンスをコンテキストに登録
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
                throw new EscapeBusinessComponentException();

            }
            // コネクションの格納
            context.put(DB_CONNECTION_KEY, conn);

            // 簡易しきい値追加・変更処理BC
            IBusinessComponent updBC = new KanniThrhldWizUpdBC(context);
            updBC.action();

            // コミットを行う
            conn.commit();

            // 処理結果を取得
            res = (KanniThrhldWizResBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

            //処理結果が0（正常）の場合、イベント履歴の登録を行う
            if (res.getProcResult() == KanniThrhldWizResBO.PROCRESULT_OK) {

                // リクエストBOから起動元種別を取得
                int reqSbt  = req.getStartUpSbt();

                // 操作履歴を登録判定
                EventHistoryManageBO bo = new EventHistoryManageBO(req);

                // 項番IDの設定（起動元種別が追加の場合）
                if (reqSbt == KanniThrhldWizReqBO.STARTUPSBT_OPERATOR_FIRSTACTION_ADD
                        || reqSbt == KanniThrhldWizReqBO.STARTUPSBT_REGINTMEASDISP_ADD) {
                    bo.setItemNumId(EventHistoryManageBO.ITEMNUMID_INSERT);
                // 項番IDの設定（起動元種別が変更の場合）
                } else if (reqSbt == KanniThrhldWizReqBO.STARTUPSBT_OPERATOR_FIRSTACTION_CHANGE) {
                    bo.setItemNumId(EventHistoryManageBO.ITEMNUMID_UPDATE);
                // 項番IDの設定（起動元種別が再設定の場合）
                } else if (reqSbt == KanniThrhldWizReqBO.STARTUPSBT_ALARM_NOTICE_RESETUP) {
                    bo.setItemNumId(EventHistoryManageBO.ITEMNUMID_OTHER);
                }

                // イベント内容設定
                bo.setEventContentsValues(new String[] {req.getKeyEnData().getKanniShikiiNm()});

                // イベント履歴管理起動用ユーティリティクラスの呼出し
                EventHistoryUtil.addEventHistory(bo);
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
        } catch (EscapeBusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw e;
        } catch (BusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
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

            // 終了ログを出力する
            if (MHH.isDebug()) {
                MHH.debug("res:" + context.get(ICsMessage.RESPONSE_MESSAGE_KEY));
            }
            writeLog(END_MESSAGE);
        }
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
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    private void writeFatalLog(BusinessComponentContext context) {
        AbstractCsMessage req = (AbstractCsMessage) context
                .get(ICsMessage.REQUEST_MESSAGE_KEY);
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(CONNECTION_TIMEOUT_ERROR);
        logHelper.writeLog();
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
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージID
     */
    private void writeLog(String messageId) {

        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageValues(new String[]{FUNCTION_NAME});
        logHelper.setMessageId(messageId);
        logHelper.writeLog();
    }
}

/*
 * $Log: KanniThrhldWizUpdBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
