package jp.co.ntt_f.ops.common.bizcomponent.supportbasic;

import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.AbstractLogHelper;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
// CWK2-0163 SI4 追加開始
import jp.co.ntt_f.ops.common.constants.RelatedFileConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
// CWK2-0163 SI4 追加終了
import jp.co.ntt_f.ops.message.cs.support.common.SComRelatedFileBO;
import jp.co.nttcom.parts.io.MessageHandler;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 関連ファイル登録・削除・取得ビジネスロジッククラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[履 歴] 2006/05/30 CWK2-0163SI4 対応。
 *            2006/09/11 CWK2-0092FC2 対応。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発
 * @author 2006/05/30 和泉 龍 CWK2-0163SI4 関連ファイル上限値対応
 * @author 2006/09/11 山口 優 CWK2-0092FC2 対応
 */
public class SComRelatedFileBC
        extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComRelatedFileBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * パラメータ不正の場合のメッセージIDです。
     */
    private static final String ERROR_ID_PARAM = "CZ00122";

    /**
     * ダウンロードデータ存在しない場合のメッセージIDです。
     */
    private static final String ERROR_ID_NODATA = "CZ00121";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "関連ファイル登録・削除・取得ビジネスロジック";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "SComRelatedFileBC";

    // CWK2-0163 SI4 追加開始
    /**
     * 汎用コードマスタ関連ファイル上限サイズのコード値です。
     */
    private static final String A_CODE_PROP_MAX_SIZE = "1";

    /**
     * 汎用コードマスタに関連ファイル上限サイズが存在しない場合のメッセージIDです。
     */
    private static final String WARNING_ID_NO_MAX_SIZE = "LZ00120";
    // CWK2-0163 SI4 追加終了

    /**
     * メッセージ出力です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(SComRelatedFileBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context リクエストオブジェクト
     */
    public SComRelatedFileBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] アラーム設定テーブルの登録、更新を行います。</p>
     * <p>[詳 細] レコード件数0だった場合は、登録処理を行いません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context リクエストオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException,
            EscapeBusinessComponentException {

        // 電文からリクエストBOを取得します
        SComRelatedFileBO reqBO = (SComRelatedFileBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // レスポンスBO生成します
        SComRelatedFileBO resBO = new SComRelatedFileBO(reqBO);

        try {
            //コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            resBO.setFileCount(0);

            SComRelatedFileDAO dao = new SComRelatedFileDAO();

            if (reqBO.getOpSbt() == SComRelatedFileBO.OPSBT_LIST) {
                // CWK2-0163 SI4 削除開始
//                if (reqBO.getTaiouRId() == NullValueConstants.LONG_NULL
//                        && reqBO.getRenHaisnSId() == NullValueConstants.LONG_NULL) {
//                    resBO.setProcessResult(ProcessResultConstants.ERROR);
//                    resBO.setDialogMessageId(ERROR_ID_PARAM);
//                    // 終了
//                    return;
//                }
                // CWK2-0163 SI4 削除終了
                List list = dao.getFileList(conn, reqBO);
                resBO.setRelatedFileList(list);
                if (list != null) {
                    resBO.setFileCount(list.size());
                }
                // CWK2-0163 SI4 追加開始

                // DBから関連ファイル上限サイズを取得し、応答に設定。
                String strMaxSize = null;
                int intMaxSize = 0;
                boolean sizeErr = true;

                // 汎用コードマスタクラスから関連ファイル上限サイズを取得します。
                strMaxSize = MultipurpCodeManager.getMultipurpCode(conn,
                        MultipurpCodeManager.RELATED_FILE_MAX_SIZE,
                        A_CODE_PROP_MAX_SIZE,
                        MultipurpCodeManager.CODE_PROP1);

                if (MHH.isDebug()) {
                    MHH.debug("関連ファイル上限サイズ:" + strMaxSize);
                }

                // 上限サイズは数字で、１以上の場合、正常。
                try {
                    intMaxSize = Integer.parseInt(strMaxSize);
                    if (intMaxSize >= 1) {
                        sizeErr = false;
                        if (MHH.isDebug()) {
                            MHH.debug("intMaxSize is positive number. intMaxSize : "
                                    + intMaxSize);
                        }
                    } else {
                        if (MHH.isDebug()) {
                            MHH.debug("intMaxSize isn't positive number. intMaxSize : "
                                    + intMaxSize);
                        }
                    }
                } catch (NumberFormatException e) {
                    if (MHH.isDebug()) {
                        MHH.debug(e);
                    }
                }

                // 上限サイズ取得でエラーが発生した場合、警告メッセージを
                // 出力し、デフォルト値を設定する。
                if (sizeErr) {
                    writeLog(context, MessageHandler.WARNING, WARNING_ID_NO_MAX_SIZE,
                            new String[] {MultipurpCodeManager.RELATED_FILE_MAX_SIZE});
                    intMaxSize = RelatedFileConstants.SUPPORT_RELATED_FILE_DEFAULT_MAX_SIZE;
                }

                if (MHH.isDebug()) {
                    MHH.debug("関連ファイル上限サイズ:" + intMaxSize);
                }

                // 応答に設定する。
                resBO.setRelatedFileMaxSize(intMaxSize);
                // CWK2-0163 SI4 追加終了
            } else if (reqBO.getOpSbt() == SComRelatedFileBO.OPSBT_DOWNLOAD) {
                List list = dao.getFileContent(conn, reqBO);
                resBO.setRelatedFileList(list);
                if (list != null) {
                    resBO.setFileCount(list.size());
                }
                if (resBO.getFileCount() == 0) {
                    resBO.setProcessResult(ProcessResultConstants.ERROR);
                    resBO.setDialogMessageId(ERROR_ID_NODATA);
                    WarningLogHelper wHelper = new WarningLogHelper();
                    wHelper.writeLog();
                    // 終了
                    return;
                }
            } else if (reqBO.getOpSbt() == SComRelatedFileBO.OPSBT_ADD) {
                if (reqBO.getTaiouRId() == NullValueConstants.LONG_NULL
                        && reqBO.getRenHaisnSId() == NullValueConstants.LONG_NULL) {
                    resBO.setProcessResult(ProcessResultConstants.ERROR);
                    resBO.setDialogMessageId(ERROR_ID_PARAM);
                    // 終了
                    return;
                }
                int addCount = dao.appendFile(conn, reqBO);
                resBO.setFileCount(addCount);
            } else if (reqBO.getOpSbt() == SComRelatedFileBO.OPSBT_DEL) {
                int delCount = dao.deleteFile(conn, reqBO);
                resBO.setFileCount(delCount);
            } else if (reqBO.getOpSbt() == SComRelatedFileBO.OPSBT_ADD_AND_DEL) {
                if (reqBO.getTaiouRId() == NullValueConstants.LONG_NULL
                        && reqBO.getRenHaisnSId() == NullValueConstants.LONG_NULL) {
                    resBO.setProcessResult(ProcessResultConstants.ERROR);
                    resBO.setDialogMessageId(ERROR_ID_PARAM);
                    // 終了
                    return;
                }
                int delCount = dao.deleteFile(conn, reqBO);
                int addCount = dao.appendFile(conn, reqBO);
                resBO.setFileCount(delCount + addCount);
            } else {
                resBO.setProcessResult(ProcessResultConstants.ERROR);
                resBO.setDialogMessageId(ERROR_ID_PARAM);
                // 終了
                return;
            }

            // 結果正常
            resBO.setProcessResult(ProcessResultConstants.NORMAL);

        } catch (Exception e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, reqBO);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBO);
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
     * @param context 共有オブジェクト格納オブジェクト
     * @param logLevel ログレベル
     * @param msgId ログ出力メッセージID
     * @param msgValues ログ出力編集パラメータ
     */
    private void writeLog(BusinessComponentContext context, int logLevel, String msgId, Object[] msgValues) {
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        AbstractLogHelper logHelper = null;
        if (logLevel == MessageHandler.FATAL) {
            logHelper = new FatalErrorLogHelper();
        } else if (logLevel == MessageHandler.ERROR) {
            logHelper = new ErrorLogHelper();
        } else if (logLevel == MessageHandler.WARNING) {
            logHelper = new WarningLogHelper();
        } else if (logLevel == MessageHandler.INFO) {
            logHelper = new InformationLogHelper();
        } else {
            return;
        }
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(msgId);
        if (msgValues != null) {
            logHelper.setMessageValues(msgValues);
        }
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0163 SI4修正により削除。</p>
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
 * $Log: SComRelatedFileBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
