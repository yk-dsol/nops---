package jp.co.ntt_f.ops.operation.bizcomponent.support.supportbasic.relatedfile;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
// CWK2-0092FC2 削除行
//import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
// CWK2-0163 SI4 削除行
//import jp.co.ntt_f.ops.base.util.log.AbstractLogHelper;
// CWK2-0092FC2 削除行
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
// CWK2-0163 SI4 削除行
//import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
//import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0163 SI4 削除行
//import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComRelatedFileBC;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.support.common.SComRelatedFileBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.relatedfile.RelatedFileReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.relatedfile.RelatedFileResBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
// CWK2-0163 SI4 削除行
//import jp.co.nttcom.parts.io.MessageHandler;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 関連ファイル一覧取得の業務ロジッククラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/30 CWK2-0163SI4 対応。
 *            2006/09/11 CWK2-0092FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発
 * @author 2006/05/30 和泉 龍 CWK2-0163SI4 関連ファイル上限値対応
 * @author 2006/09/11 山口 優 CWK2-0092FC2 対応
 */
public class RelatedFileInitBC
        extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RelatedFileInitBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "関連ファイル一覧取得業務ロジック";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "RelatedFileInitBC";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(RelatedFileInitBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public RelatedFileInitBC(BusinessComponentContext context) {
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
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException,
            EscapeBusinessComponentException {

        // 電文からリクエストBOを取得します
        RelatedFileReqBO req = (RelatedFileReqBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // レスポンスBO生成します
        RelatedFileResBO res = new RelatedFileResBO(req);

        try {

            // BCを呼出
            SComRelatedFileBC bc = new SComRelatedFileBC(context);

            // 共通ビジネスコンポーネント呼出
            try {
                bc.action();
            } catch (EscapeBusinessComponentException e) {
                // 結果格納BO
                SComRelatedFileBO resCom = (SComRelatedFileBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

                // 結果情報をコピー
                res.setProcessResult(resCom.getProcessResult());
                res.setDialogMessageId(resCom.getDialogMessageId());
                res.setDialogMessage(resCom.getDialogMessage());
                throw e;
            }

            // 結果格納BO
            SComRelatedFileBO resCom = (SComRelatedFileBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

            // 結果情報をコピー
            res.setProcessResult(resCom.getProcessResult());
            res.setFileCount(resCom.getFileCount());
            res.setRelatedFileList(resCom.getRelatedFileList());
            // CWK2-0163 SI4 追加開始
            res.setRelatedFileMaxSize(resCom.getRelatedFileMaxSize());
            // CWK2-0163 SI4 追加終了

            // 結果正常
            res.setProcessResult(ProcessResultConstants.NORMAL);

        } catch (EscapeBusinessComponentException e) {
            throw e;
        } catch (Exception e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
        }
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context) throws BusinessComponentException,
            EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
            MHH.debug("req:" + context.get(ICsMessage.REQUEST_MESSAGE_KEY));
        }
    }

    // CWK2-0092FC2 削除開始
//    /**
//     * <p>[概 要] 例外発生時の処理を実行します。</p>
//     * <p>[詳 細] 例外発生時の処理を行います。</p>
//     * <p>[備 考] CWK2-0092FC2 対応により削除。</p>
//     * @param context 共有オブジェクト格納オブジェクト
//     * @param e Exceptionから派生した例外
//     * @throws BusinessComponentException 例外発生時処理の実行に失敗した場合
//     * @throws EscapeBusinessComponentException 例外発生時処理の実行に失敗した場合
//     */
//    protected void doCatch(BusinessComponentContext context, Exception e) throws BusinessComponentException,
//            EscapeBusinessComponentException {
//        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
//        ErrorLogHelper logHelper = new ErrorLogHelper();
//        logHelper.setExecutorName(FUNCTION_NAME);
//        logHelper.setUserId(req.getUserId());
//        logHelper.setException(e);
//        logHelper.writeLog();
//    }
    // CWK2-0092FC2 削除終了

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context) throws BusinessComponentException,
            EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug("res:" + context.get(ICsMessage.RESPONSE_MESSAGE_KEY));
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }
    }

    /**
     * <p>[概 要] ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0163 SI4 対応により削除。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param logLevel ログレベル
     * @param msgId ログ出力メッセージID
     * @param msgValues ログ出力編集パラメータ
     */
//    private void writeLog(BusinessComponentContext context, int logLevel, String msgId, Object[] msgValues) {
//        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
//        AbstractLogHelper logHelper = null;
//        if (logLevel == MessageHandler.FATAL) {
//            logHelper = new FatalErrorLogHelper();
//        } else if (logLevel == MessageHandler.ERROR) {
//            logHelper = new ErrorLogHelper();
//        } else if (logLevel == MessageHandler.WARNING) {
//            logHelper = new WarningLogHelper();
//        } else if (logLevel == MessageHandler.INFO) {
//            logHelper = new InformationLogHelper();
//        } else {
//            return;
//        }
//        logHelper.setExecutorName(FUNCTION_NAME);
//        logHelper.setUserId(req.getUserId());
//        logHelper.setMessageId(msgId);
//        if (msgValues != null) {
//            logHelper.setMessageValues(msgValues);
//        }
//        logHelper.writeLog();
//    }

    /**
     * <p>[概 要] ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0163 SI4 対応により削除。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param logLevel ログレベル
     * @param msgId ログ出力メッセージID
     */
//    private void writeLog(BusinessComponentContext context, int logLevel, String msgId) {
//        writeLog(context, logLevel, msgId, null);
//    }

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
 * $Log: RelatedFileInitBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */