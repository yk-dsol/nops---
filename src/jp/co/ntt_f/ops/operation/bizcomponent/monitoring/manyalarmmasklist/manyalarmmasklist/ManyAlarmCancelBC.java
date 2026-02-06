package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.manyalarmmasklist.manyalarmmasklist;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.MonitoringProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.OpcStateManager;
import jp.co.ntt_f.ops.message.cs.monitoring.manyalarmmasklist.manyalarmmasklist.ManyAlarmMaskListCancelReqMsgBO;
import jp.co.ntt_f.ops.message.cs.monitoring.manyalarmmasklist.manyalarmmasklist.ManyAlarmMaskListCancelRsltMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 多発警報マスク解除コンポーネントです。</p>
 * <p>[詳 細] 多発警報マスク解除を担うクラスです。
 *            各DAOクラスを呼び出し、削除結果を返します。</p>
 * <p>[備 考] 多発警報マスク解除トランザクションクラスから呼び出されます。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/23 CWK2-0083 FC2 対応。
 *            2007/05/18 CW22-0180 バグ修正。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 * @author 2006/08/23 鈴木 加奈 CWK2-0083 FC2 メッセージ変更
 * @author 2007/05/18 山田 直樹 CW22-0180 バグ修正
 */
public class ManyAlarmCancelBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ManyAlarmCancelBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "多発警報マスク解除処理ビジネスコンポーネント";

    /**
     * 画面用のエラーメッセージＩＤ（マスク解除は既にされている状態）です。
     */
    private static final String MASK_NO_DATA_FOUND = "CA01005";

    /**
     * ログ用のエラーメッセージＩＤ（マスク解除は既にされている状態）です。
     */
    // CWK2-0083 FC2 修正行
    //private static final String MASK_NO_DATA_FOUND_LOG = "CA01006";
    private static final String MASK_NO_DATA_FOUND_LOG = "LA01006";

    // CWK2-0083 FC2 追加開始
    /**
     * 画面用のエラーメッセージＩＤ（激甚状態）です。
     */
    private static final String OPC_SVRE_FLAG = "CA01015";
    // CWK2-0083 FC2 追加終了

    /**
     * ログ用のエラーメッセージＩＤ（激甚状態）です。
     */
    // CWK2-0083 FC2 修正行
    //private static final String OPC_SVRE_FLAG_LOG = "CA01007";
    private static final String OPC_SVRE_FLAG_LOG = "LA01007";

    /**
     * ログ用のエラーメッセージＩＤ（激甚状態取得できず）です。
     */
    // CWK2-0083 FC2 修正行
    //private static final String NO_OPC_SVRE_FLAG_LOG = "CA01008";
    private static final String NO_OPC_SVRE_FLAG_LOG = "LA01008";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(ManyAlarmCancelBC.class);

    /**
     * コネクションです。
     */
    private DBConnection conn;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public ManyAlarmCancelBC(BusinessComponentContext context) {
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

        try {
            // 要求電文の取得
            ManyAlarmMaskListCancelReqMsgBO req = (ManyAlarmMaskListCancelReqMsgBO) context
                            .get(ICsMessage.REQUEST_MESSAGE_KEY);

            // 結果電文を生成
            ManyAlarmMaskListCancelRsltMsgBO rslt = new ManyAlarmMaskListCancelRsltMsgBO(req);

            // コネクションの取得
            conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            int gekijinFlg = OpcStateManager.getGekijinFlg(conn, req.getOpcSbtCd());
            if (gekijinFlg == NullValueConstants.INT_NULL) {
                // 激甚状態が取得できなかった
                if (MHH.isDebug()) {
                    MHH.debug(MessageHandlerUtil.getMessage(NO_OPC_SVRE_FLAG_LOG));
                }
                // ログ出力
                // CW22-0180 変更開始
                //FatalErrorLogHelper fatallogHelper = new FatalErrorLogHelper();
                //fatallogHelper.setExecutorName(FUNCTION_NAME);
                //fatallogHelper.setUserId(req.getUserId());
                //fatallogHelper.setMessageId(NO_OPC_SVRE_FLAG_LOG);
                //fatallogHelper.writeLog();
                ErrorLogHelper logHelper = new ErrorLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setUserId(req.getUserId());
                logHelper.setMessageId(NO_OPC_SVRE_FLAG_LOG);
                logHelper.writeLog();
                // CW22-0180 変更終了

                // コンポーネント実行例外スロー処理で終了
                throw new BusinessComponentException(MessageHandlerUtil.getMessage(NO_OPC_SVRE_FLAG_LOG));
            } else {
                if (!(gekijinFlg == GekijinFlgConstants.USUALLY_OPERATION
                        || gekijinFlg == GekijinFlgConstants.SEVERE_OPERATION)) {
                    // 切り替え・引き取り中か、ないしは切り替え・引き渡し中か、ないしは
                    // 切り戻し・引き渡し中か、ないしは切り戻し・引き取り中である
                    if (MHH.isDebug()) {
                        MHH.debug("激甚状態・切替・切戻 = " + gekijinFlg);
                    }
                    // ログ出力
                    InformationLogHelper logHelper = new InformationLogHelper();
                    logHelper.setExecutorName(FUNCTION_NAME);
                    logHelper.setUserId(req.getUserId());
                    logHelper.setMessageId(OPC_SVRE_FLAG_LOG);
                    logHelper.writeLog();
                    // エラー情報を結果電文へ格納
                    // CWK2-0083 FC2 修正開始
                    //rslt.setDialogMessageId(OPC_SVRE_FLAG_LOG);
                    //rslt.setDialogMessage(MessageHandlerUtil.getMessage(OPC_SVRE_FLAG_LOG));
                    rslt.setDialogMessageId(OPC_SVRE_FLAG);
                    rslt.setDialogMessage(MessageHandlerUtil.getMessage(OPC_SVRE_FLAG));
                    // CWK2-0083 FC2 修正終了
                    // 処理ステータスを結果電文へ格納
                    rslt.setProcessResult(MonitoringProcessResultConstants.OPC_SVRE_FLAG);
                    // 結果電文をコンポーネントコンテキストに格納
                    context.put(ICsMessage.RESPONSE_MESSAGE_KEY, rslt);
                    // コンポーネント実行例外スロー処理で終了
                    throw new EscapeBusinessComponentException();
                }
            }
            // 多発警報解除
            delChattering(context, req, rslt);
            // 処理ステータスを結果電文へ格納
            rslt.setProcessResult(ProcessResultConstants.NORMAL);

            // 結果電文をコンポーネントコンテキストに格納
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, rslt);
            if (MHH.isDebug()) {
                MHH.debug("多発警報マスク解除処理:結果電文をコンポーネントコンテキストに格納");
            }

        } catch (ClassCastException e) {
            if (MHH.isDebug()) {
                MHH.debug("ClassCastException IN: Error:doMain " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (SQLException e) {
            if (MHH.isDebug()) {
                MHH.debug("SQLException IN: Error:doMain " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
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
     * <p>[概 要] 多発警報解除処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param rslt 要求電文オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException ＳＱＬ実行に失敗した場合
     */
    private void delChattering(
            BusinessComponentContext context,
            ManyAlarmMaskListCancelReqMsgBO req,
            ManyAlarmMaskListCancelRsltMsgBO rslt)
    throws BusinessComponentException, EscapeBusinessComponentException, SQLException
    {
        // 多発警報マスク値削除
        ManyAlarmMaskIFBO delBO = new ManyAlarmMaskIFBO();
        delBO.setChattSetMdt(req.getChattSetMdt()); // 設定日時 YYYYMMDDHHMMSS
        delBO.setKeihouCd(req.getKeihouCd()); // 警報内容ＣＤ
        delBO.setKeihousbtCd(req.getKeihousbtCd()); // 警報種別ＣＤ
        delBO.setKeihoSibtCd(req.getKeihoSibtCd()); // 警報識別ＣＤ
        delBO.setKeihoSistCd(req.getKeihoSistCd()); // 警報識別詳細ＣＤ
        delBO.setTermId(req.getTermId()); // 端末管理ＩＤ
        delBO.setSotiId(req.getSotiId()); // 監視装置ＩＤ

        ChatteringDeleteDAO delDAO =  new ChatteringDeleteDAO(FUNCTION_NAME, req.getUserId());
        if (MHH.isDebug()) {
            MHH.debug("多発警報マスク値削除条件：" + delBO.toString());
        }
        int delCnt = delDAO.delete(conn, delBO);

        if (delCnt < 1) {
            // マスク解除は既にされている状態

            if (MHH.isDebug()) {
                MHH.debug("マスク解除は既にされている状態");
            }
            // エラー時のメッセージ
            String [] strErrMessageValues = new String[7];
            strErrMessageValues[0] = req.getChattSetMdt();
            strErrMessageValues[1] = String.valueOf(req.getKeihouCd());
            strErrMessageValues[2] = String.valueOf(req.getKeihousbtCd());
            strErrMessageValues[3] = String.valueOf(req.getKeihoSibtCd());
            strErrMessageValues[4] = String.valueOf(req.getKeihoSistCd());
            strErrMessageValues[5] = req.getTermId();
            strErrMessageValues[6] = req.getSotiId();
            // ログ出力
            // CW22-0180 変更行
            //ErrorLogHelper logHelper = new ErrorLogHelper();
            InformationLogHelper logHelper = new InformationLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId(req.getUserId());
            logHelper.setMessageId(MASK_NO_DATA_FOUND_LOG);
            logHelper.setMessageValues(strErrMessageValues);
            logHelper.writeLog();
            // エラー情報を結果電文へ格納
            rslt.setDialogMessageId(MASK_NO_DATA_FOUND);
            rslt.setDialogMessage(MessageHandlerUtil.getMessage(MASK_NO_DATA_FOUND));
            // 処理ステータスを結果電文へ格納
            rslt.setProcessResult(MonitoringProcessResultConstants.MASK_NO_DATA_FOUND);
            // 結果電文をコンポーネントコンテキストに格納
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, rslt);
            // コンポーネント実行例外スロー処理で終了
            throw new EscapeBusinessComponentException();
        }
    }

}

/*
 * $Log: ManyAlarmCancelBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
