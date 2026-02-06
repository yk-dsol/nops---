package jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.faxcontact;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.faxcontact.FaxReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.faxcontact.FaxResBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] FAX送信処理を行うビジネスコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/2/20 CWK2-0089 SI3 対応。</p>
 * <p>        2006/5/11 CWK2-0145 SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田尻 秀信 初版
 * @author 2006/02/20 武正 貴嗣 CWK2-0089 SI3
 * @author 2006/05/11 辻本 雅章 CWK2-0145 SI4
 */
public class FaxSendBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FaxSendBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "FAX送信";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "FaxSendBC";

    /**
     * 開始ログのメッセージ ID です。
     */
    private static final String START_MESSAGE = "LZ00106";

    /**
     * 終了ログのメッセージ ID です。
     */
    private static final String END_MESSAGE = "LZ00107";

    /**
     * システム異常ログのメッセージ ID です。
     */
    private static final String SYSTEM_ERROR = "LZ00104";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(FaxSendBC.class);

    /**
     * コントロールファイルの拡張子です。
     */
    private static final String CONTROLFILE_EXTENSION = ".fsc";

    /**
     * ファイル区切り文字を格納しています。
     */
    private static final String FILE_SEPARATOR = "\\";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public FaxSendBC(BusinessComponentContext context) {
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
        // ユーザーID格納用です。
        String userId = "";

        // 開始ログを出力する
        writeLog(context, FUNCTION_NAME, START_MESSAGE, CLASS_NAME, userId);

        // リクエストBOです。
        FaxReqBO req = (FaxReqBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // レスポンスBOです。
        FaxResBO res = null;

        try {
            // コントロールファイルを共有ディレクトリに格納します。
            putSendfile(req);

            // 添付ファイルを共有ディレクトリに格納します。
            putAttachedFile(req);

            // CWK2-0145 SI4 修正開始
            res = new FaxResBO(req);
            res.setProcessResult(ProcessResultConstants.NORMAL);
            // CWK2-0145 SI4 修正終了

        } catch (IOException e) {
            //エラーログを出力します。
            writeErrorLog(e, FUNCTION_NAME, SYSTEM_ERROR, userId);
            // CWK2-0145 修正開始
//            throw new EscapeBusinessComponentException();
            // 入出力エラーが発生した場合、処理結果：異常を返却する。
            res = new FaxResBO(req);
            res.setProcessResult(ProcessResultConstants.ERROR);
            // CWK2-0145 修正終了
        }

        // CWK2-0145 SI4 修正開始
//        // レスポンスBOを設定します。
//        res = new FaxResBO(req);
//        res.setProcessResult(ProcessResultConstants.NORMAL);
        // CWK2-0145 SI4 修正終了
        // コンテキストに登録します。
        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);

        // 終了ログを出力する
        writeLog(context, FUNCTION_NAME, END_MESSAGE, CLASS_NAME, userId);

    }

    /**
     * <p>[概 要] コントロールファイルを共有ディレクトリに格納します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req リクエストBO
     * @throws IOException 処理中にエラーが発生した場合
     * CWK2-0089 SI3により修正 OPT.CIO-1
     */
    public void putSendfile(FaxReqBO req) throws IOException {
        // CWK2-0145 SI4 修正開始
//        // コントロールファイル実態です。
//        byte[] sendFile = null;
//        // 出力ファイル名です。
//        String sendFileName = null;
//
//        // コントロールファイルを取得します。
//        sendFile = req.getSendFile();
//
//        // 時間をファイル名に設定します。
//        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd'_'HHmmss");
//        String filename = sdf.format(new Date());
//
//        // ファイル名を設定します。
//        sendFileName = getSendfilePath() + filename + CONTROLFILE_EXTENSION;
//        // ファイル内容です。
//        ByteArrayInputStream fis = new ByteArrayInputStream(sendFile);
//        // CWK2-0089 SI3 修正開始
////        // 出力内容です。
////        FileOutputStream fos = new FileOutputStream(sendFileName);
////
////        // ファイル出力処理を行います。
////        BufferedInputStream input = new BufferedInputStream(fis);
////        BufferedOutputStream output = new BufferedOutputStream(fos);
////        byte[] buf = new byte[256];
////        int len;
////        while ((len = input.read(buf)) != -1) {
////            output.write(buf, 0, len);
////        }
////        output.flush();
////        output.close();
////        input.close();
//        // 出力内容です。
//        FileOutputStream fos = null;
//        BufferedInputStream input = null;
//        BufferedOutputStream output = null;
//        try {
//            fos = new FileOutputStream(sendFileName);
//
//            // ファイル出力処理を行います。
//            input = new BufferedInputStream(fis);
//            output = new BufferedOutputStream(fos);
//            byte[] buf = new byte[256];
//            int len;
//            while ((len = input.read(buf)) != -1) {
//                output.write(buf, 0, len);
//            }
//            output.flush();
//        } finally {
//            if (output != null) {
//                try {
//                    output.close();
//                } catch (IOException e) {
//                    // 警告ログを出力
//                    WarningLogHelper warningLogHelper = new WarningLogHelper();
//                    warningLogHelper.setUserId(req.getPersonalUserId());
//                    warningLogHelper.setMessageId("LZ00110");
//                    warningLogHelper.setException(e);
//                    warningLogHelper.writeLog();
//                }
//            }
//            if (input != null) {
//                try {
//                    input.close();
//                } catch (IOException e) {
//                    // 警告ログを出力
//                    WarningLogHelper warningLogHelper = new WarningLogHelper();
//                    warningLogHelper.setUserId(req.getPersonalUserId());
//                    warningLogHelper.setMessageId("LZ00110");
//                    warningLogHelper.setException(e);
//                    warningLogHelper.writeLog();
//                }
//            }
//            if (fos != null) {
//                try {
//                    fos.close();
//                } catch (IOException e) {
//                    // 警告ログを出力
//                    WarningLogHelper warningLogHelper = new WarningLogHelper();
//                    warningLogHelper.setUserId(req.getPersonalUserId());
//                    warningLogHelper.setMessageId("LZ00110");
//                    warningLogHelper.setException(e);
//                    warningLogHelper.writeLog();
//                }
//            }
//        }
//        // CWK2-0089 SI3 修正終了
//        if (MHH.isDebug()) {
//            MHH.debug("FAXコントロールファイル名：" + filename);
//        }
        // コントロールファイル実態
        byte[] sendFile = req.getSendFile();

        // 時間をファイル名に設定します。
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd'_'HHmmss");
        String filename = sdf.format(new Date());

        // 出力ファイル名を設定します。
        String sendFileName = getSendfilePath() + filename + CONTROLFILE_EXTENSION;

        // ファイルを保存します。
        saveFile(req, sendFileName, sendFile);
        // CWK2-0145 SI4 修正終了
    }

    /**
     * <p>[概 要] 添付ファイルを共有ディレクトリに格納します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req リクエストBO
     * @throws IOException 処理中にエラーが発生した場合
     * CWK2-0089 SI3により修正 OPT.CIO-1
     */
    public void putAttachedFile(FaxReqBO req) throws IOException {
        // CWK2-0145 SI4 修正開始
//        // ファイル名称格納リスト変数です。
//        ArrayList fileNameList = new ArrayList();
//        // ファイル実体格納リスト変数です。
//        // Key：ファイル名称 Value:ファイル実体（byte[]）
//        HashMap fileMap = new HashMap();
//
//
//        //ファイル名称を取り出します。
//        fileNameList = req.getFilename();
//        //ファイル実体を取り出します。
//        fileMap = req.getFile();
//
//        //ファイル名称リストの数だけinsertSQLを発行します。
//        for (int i = 0; i < fileNameList.size(); i++) {
//            // ファイルパスです。
//            String sendFilePath = null;
//            // 出力ファイル名です。
//            String sendFileName = null;
//
//            // ファイルパスを取得します。
//            sendFilePath = (String)fileNameList.get(i);
//
//            // ファイル名を設定します。
//            sendFileName = getSpoolworkPath()
//                           + sendFilePath.substring(
//                                   sendFilePath.lastIndexOf(FILE_SEPARATOR) + 1,
//                                   sendFilePath.length());
//
//            // ファイル内容です。
//            ByteArrayInputStream fis = new ByteArrayInputStream((byte[])fileMap.get(fileNameList.get(i)));
//            // CWK2-0089 SI3 修正開始
////            // 出力内容です。
////            FileOutputStream fos = new FileOutputStream(sendFileName);
////
////            BufferedInputStream input = new BufferedInputStream(fis);
////            BufferedOutputStream output = new BufferedOutputStream(fos);
////            byte[] buf = new byte[256];
////            int len;
////            while ((len = input.read(buf)) != -1) {
////                output.write(buf, 0, len);
////            }
////            output.flush();
////            output.close();
////            input.close();
////          出力内容です。
//            FileOutputStream fos = null;
//            BufferedInputStream input = null;
//            BufferedOutputStream output = null;
//            try {
//                fos = new FileOutputStream(sendFileName);
//
//                // ファイル出力処理を行います。
//                input = new BufferedInputStream(fis);
//                output = new BufferedOutputStream(fos);
//                byte[] buf = new byte[256];
//                int len;
//                while ((len = input.read(buf)) != -1) {
//                    output.write(buf, 0, len);
//                }
//                output.flush();
//            } finally {
//                if (output != null) {
//                    try {
//                        output.close();
//                    } catch (IOException e) {
//                        // 警告ログを出力
//                        WarningLogHelper warningLogHelper = new WarningLogHelper();
//                        warningLogHelper.setUserId(req.getPersonalUserId());
//                        warningLogHelper.setMessageId("LZ00110");
//                        warningLogHelper.setException(e);
//                        warningLogHelper.writeLog();
//                    }
//                }
//                if (input != null) {
//                    try {
//                        input.close();
//                    } catch (IOException e) {
//                        // 警告ログを出力
//                        WarningLogHelper warningLogHelper = new WarningLogHelper();
//                        warningLogHelper.setUserId(req.getPersonalUserId());
//                        warningLogHelper.setMessageId("LZ00110");
//                        warningLogHelper.setException(e);
//                        warningLogHelper.writeLog();
//                    }
//                }
//                if (fos != null) {
//                    try {
//                        fos.close();
//                    } catch (IOException e) {
//                        // 警告ログを出力
//                        WarningLogHelper warningLogHelper = new WarningLogHelper();
//                        warningLogHelper.setUserId(req.getPersonalUserId());
//                        warningLogHelper.setMessageId("LZ00110");
//                        warningLogHelper.setException(e);
//                        warningLogHelper.writeLog();
//                    }
//                }
//            }
//            // CWK2-0089 SI3 修正終了
//            if (MHH.isDebug()) {
//                MHH.debug("添付ファイル名：" + sendFileName);
//            }
//        }
        // ファイル名称格納リスト変数です。
        //ファイル名称を取り出します。
        String[] fileNameList = req.getFilename();
        // ファイル実体格納リスト変数です。
        // Key：ファイル名称 Value:ファイル実体（byte[]）
        byte[][] fileArray = req.getFile();

        //ファイル名称リストの数だけinsertSQLを発行します。
        for (int i = 0; i < fileNameList.length; i++) {
            // ファイルパスです。
            String sendFilePath = fileNameList[i];
            // 出力ファイル名です。
            String sendFileName = getSpoolworkPath()
                           + sendFilePath.substring(
                                   sendFilePath.lastIndexOf(FILE_SEPARATOR) + 1,
                                   sendFilePath.length());

            // ファイルを保存します。
            saveFile(req, sendFileName, fileArray[i]);
        }
        // CWK2-0145 SI4 修正終了
    }

    /**
     * <p>[概 要] ファイルを保存します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0145 SI4 対応により追加。</p>
     * @param req リクエスト情報
     * @param sendFileName 送信（出力）ファイル
     * @param sendFile 送信ファイル実態
     * @throws IOException 入出力例外が発生した場合
     */
    private void saveFile(FaxReqBO req, String sendFileName, byte[] sendFile) throws IOException {
        // ファイル内容です。
        ByteArrayInputStream fis = new ByteArrayInputStream(sendFile);

        // 出力内容です。
        FileOutputStream fos = null;
        BufferedInputStream input = null;
        BufferedOutputStream output = null;
        try {
            fos = new FileOutputStream(sendFileName);

            // ファイル出力処理を行います。
            input = new BufferedInputStream(fis);
            output = new BufferedOutputStream(fos);
            byte[] buf = new byte[256];
            int len;
            while ((len = input.read(buf)) != -1) {
                output.write(buf, 0, len);
            }
            output.flush();
        } finally {
            if (output != null) {
                try {
                    output.close();
                } catch (IOException e) {
                    // 警告ログを出力
                    WarningLogHelper warningLogHelper = new WarningLogHelper();
                    warningLogHelper.setUserId(req.getPersonalUserId());
                    warningLogHelper.setMessageId("LZ00110");
                    warningLogHelper.setException(e);
                    warningLogHelper.writeLog();
                }
            }
            if (input != null) {
                try {
                    input.close();
                } catch (IOException e) {
                    // 警告ログを出力
                    WarningLogHelper warningLogHelper = new WarningLogHelper();
                    warningLogHelper.setUserId(req.getPersonalUserId());
                    warningLogHelper.setMessageId("LZ00110");
                    warningLogHelper.setException(e);
                    warningLogHelper.writeLog();
                }
            }
            if (fos != null) {
                try {
                    fos.close();
                } catch (IOException e) {
                    // 警告ログを出力
                    WarningLogHelper warningLogHelper = new WarningLogHelper();
                    warningLogHelper.setUserId(req.getPersonalUserId());
                    warningLogHelper.setMessageId("LZ00110");
                    warningLogHelper.setException(e);
                    warningLogHelper.writeLog();
                }
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("送信ファイル名：" + sendFileName);
        }
    }

    /**
     * <p>[概 要] コントロールファイル格納ディレクトリパスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  コントロールファイル格納ディレクトリパス
     */
    public String getSendfilePath() {
        return AdhocConfigMap.get(AdhocConfigMapKeys.CTI_SENDFILE_PATH);
    }

    /**
     * <p>[概 要] 添付ファイル格納ディレクトリパスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  添付ファイル格納ディレクトリパス
     */
    public String getSpoolworkPath() {
        return AdhocConfigMap.get(AdhocConfigMapKeys.CTI_SPOOLWORK_PATH);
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
     * <p>[概 要] Errorログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 警告ログの出力原因となった例外
     * @param functionName 実行機能名
     * @param messageId メッセージID
     * @param userId    ユーザID
     */
    public void writeErrorLog(Exception e,  String functionName,
            String messageId, String userId) {
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setMessageId(messageId);
        logHelper.setException(e);
        logHelper.setUserId(userId);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param functionName 実行機能名
     * @param messageId メッセージID
     * @param className クラス名
     * @param userId    ユーザID
     */
    public void writeLog(BusinessComponentContext context, String functionName,
            String messageId, String className, String userId) {
        InformationLogHelper logHelper = new InformationLogHelper();
        String[] valuse = new String[1];
        valuse[0] = className;
        logHelper.setExecutorName(functionName);
        logHelper.setMessageValues(valuse);
        logHelper.setMessageId(messageId);
        logHelper.setUserId(userId);
        logHelper.writeLog();
    }
}

/*
 * $Log: FaxSendBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */