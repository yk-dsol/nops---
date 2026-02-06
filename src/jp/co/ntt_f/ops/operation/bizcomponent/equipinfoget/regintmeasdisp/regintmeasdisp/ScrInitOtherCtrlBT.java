package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ScrInitInfoGetOtherReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ScrInitInfoGetOtherReqMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 画面初期表示制御（他画面起動）処理ビジネストランザクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/23 CWK2-0126PT 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/3/23 伊藤正顕 CWK2-0126PT 故障改修
 */
public class ScrInitOtherCtrlBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ScrInitOtherCtrlBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "画面初期表示制御（他画面起動）処理ビジネストランザクション";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージＩＤです。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * 接続の取得に失敗した場合に出力する画面用のメッセージ ID です。
     */
    private static final String C_CONNECTION_TIMEOUT_ERROR = "CZ00108";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(ScrInitOtherCtrlBT.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public ScrInitOtherCtrlBT(BusinessComponentContext componentContext) {

        super(componentContext);

    }


    /**
     * <p>[概 要] 検索ボタン押下制御処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException,
                    EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // 要求電文取得
        ScrInitInfoGetOtherReqMsgBO requestBO = (ScrInitInfoGetOtherReqMsgBO) context
                        .get(ICsMessage.REQUEST_MESSAGE_KEY);
        ScrInitInfoGetOtherReplyMsgBO responseBO = (ScrInitInfoGetOtherReplyMsgBO) context
                        .get(ICsMessage.RESPONSE_MESSAGE_KEY);

        // データソースコントローラの取得
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy
                        .getInstance();
        DBConnection conn = null;

        try {
            conn = dscProxy.getDBConnection(requestBO.getOpcSbtCd());
            if (conn == null) {
                writeFatalLog(context);
                // 電文にエラーメッセージをセット

                // エラー情報を結果電文へ格納
                AbstractCsMessage responseMessage = (AbstractCsMessage) context
                                .get(ICsMessage.RESPONSE_MESSAGE_KEY);
                responseMessage.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
                responseMessage.setDialogMessage(MessageHandlerUtil
                                .getMessage(C_CONNECTION_TIMEOUT_ERROR));
                responseMessage.setProcessResult(ProcessResultConstants.ERROR);
                // 結果電文をコンポーネントコンテキストに格納
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseMessage);
                throw new EscapeBusinessComponentException();

            }

            // コネクションの格納
            context.put(DB_CONNECTION_KEY, conn);

            //CWK2-0126PT 修正開始
//            // 画面初期情報取得処理実行パラメータを設定
//            context.put(ScrInitInfoGetBC.REQUEST_BO_KEY, requestBO);
//            // 画面初期情報取得処理結果を設定
//            context.put(ScrInitInfoGetBC.RESPONSE_BO_KEY, responseBO);
//            // 画面初期情報取得処理ビジネスコンポネント
//            ScrInitInfoGetBC scrInitInfoGetBC = new ScrInitInfoGetBC(context);
//            scrInitInfoGetBC.action();
//
//            // 収容設備情報取得処理実行パラメータを設定
//            context.put(ReceptEquipInfoGetBC.REQUEST_BO_KEY, requestBO);
//            // 収容設備情報取得処理結果を設定
//            context.put(ReceptEquipInfoGetBC.RESPONSE_BO_KEY, responseBO);
//            // 収容設備情報取得処理ビジネスコンポネント
//            ReceptEquipInfoGetBC receptEquipInfoGetBC = new ReceptEquipInfoGetBC(
//                            context);
//            receptEquipInfoGetBC.action();
//
//            // システム番号取得処理実行パラメータを設定
//            context.put(SystemNumGetBC.REQUEST_BO_KEY, requestBO);
//            // システム番号取得処理結果を設定
//            context.put(SystemNumGetBC.RESPONSE_BO_KEY, responseBO);
//            // システム番号取得処理ビジネスコンポネント
//            SystemNumGetBC systemNumGetBC = new SystemNumGetBC(context);
//            systemNumGetBC.action();

            if (!requestBO.getSystemNumGetFlg()) {
                // 画面初期情報取得処理実行パラメータを設定
                context.put(ScrInitInfoGetBC.REQUEST_BO_KEY, requestBO);
                // 画面初期情報取得処理結果を設定
                context.put(ScrInitInfoGetBC.RESPONSE_BO_KEY, responseBO);
                // 画面初期情報取得処理ビジネスコンポネント
                ScrInitInfoGetBC scrInitInfoGetBC = new ScrInitInfoGetBC(context);
                scrInitInfoGetBC.action();

                // 収容設備情報取得処理実行パラメータを設定
                context.put(ReceptEquipInfoGetBC.REQUEST_BO_KEY, requestBO);
                // 収容設備情報取得処理結果を設定
                context.put(ReceptEquipInfoGetBC.RESPONSE_BO_KEY, responseBO);
                // 収容設備情報取得処理ビジネスコンポネント
                ReceptEquipInfoGetBC receptEquipInfoGetBC = new ReceptEquipInfoGetBC(
                                context);
                receptEquipInfoGetBC.action();
            } else {
                // システム番号取得処理実行パラメータを設定
                context.put(SystemNumGetBC.REQUEST_BO_KEY, requestBO);
                // システム番号取得処理結果を設定
                context.put(SystemNumGetBC.RESPONSE_BO_KEY, responseBO);
                // システム番号取得処理ビジネスコンポネント
                SystemNumGetBC systemNumGetBC = new SystemNumGetBC(context);
                systemNumGetBC.action();
            }
            //CWK2-0126PT 修正終了

            // コミット
            conn.commit();

        } catch (SQLException e) {
            if (conn != null) {
                try {
                    // ロールバック
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (BusinessComponentException e) {
            if (conn != null) {
                try {
                    // ロールバック
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw e;
        } catch (EscapeBusinessComponentException e) {
            if (conn != null) {
                try {
                    // ロールバック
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
        }
        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
        }
    }


    /**
     * <p>[概 要] 機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機能名
     */
    public String getFunctionName() {

        return FUNCTION_NAME;
    }


    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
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
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    private void writeFatalLog(BusinessComponentContext context) {

        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        AbstractCsMessage req = (AbstractCsMessage) context
                        .get(ICsMessage.REQUEST_MESSAGE_KEY);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(CONNECTION_TIMEOUT_ERROR);
        logHelper.writeLog();
    }

}

/*
 * $Log: ScrInitOtherCtrlBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */