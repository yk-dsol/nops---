package jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.telcontactepc;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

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
import jp.co.ntt_f.ops.common.constants.RenrakuKekaConstants;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.telcontactepc.TelContactEPCReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.telcontactepc.TelContactEPCResBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 電話発信(電力会社)処理のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/2/20 CWK2-0089 SI3 対応。
 *            2017/06/15 III-V1-4 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 柳 立川 初版
 * @author 2006/02/20 武正 貴嗣 CWK2-0089 SI3
 * @author 2017/06/15 小池 弘幸 III-V1-4 変更
 */
public class TelContactEPCCallBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TelContactEPCCallBC.java,v 1.3 2017/06/27 00:47:56 h-koike Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "電話発信処理BC";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "TelContactEPCCallBC";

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
     * 結果を取得するキーです。
     */
    private static final String RESULT_KEY = "RESULT";

    /**
     * 電話番号を取得するキーです。
     */
    private static final String TEL_KEY = "TEL";

    /**
     * 音声ファイル名を取得するキーです。
     */
    private static final String FILE_NM_KEY = "FILENAME";

    /**
     * CGI名です。
     */
    private static final String CGI_NAME = "cgi-bin/call_request.cgi";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(TelContactEPCCallBC.class);

    //III-V1-4 対応 追加開始
    /**
     * レスポンスコードが認識出来ない場合のgetResponseCodeの戻り値です。
     */
    private static final int RESPONSE_CODE_NG = -1;
    //III-V1-4 対応 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public TelContactEPCCallBC(BusinessComponentContext context) {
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

        // リクエストBOです。
        TelContactEPCReqBO req = (TelContactEPCReqBO) context
                .get(ICsMessage.REQUEST_MESSAGE_KEY);

        // レスポンスBOです。
        TelContactEPCResBO res = new TelContactEPCResBO(req);

        // ユーザIDを取得します。
        userId = req.getUserId();

        // 開始ログを出力します。
        writeLog(context, FUNCTION_NAME, START_MESSAGE, CLASS_NAME, userId);

        // 連絡先電話番号を取得します。
        ArrayList renrakuTel = new ArrayList();
        renrakuTel.add(req.getTelNumber());

        // 連絡元電話番号を取得します。
        String jikkouTel = req.getMyTelNumber();

        // 返却値取得用です。
        HashMap map = new HashMap();
        try {
            // 発呼処理を行います。
            map = call(jikkouTel, renrakuTel, req.getPersonalUserId());
        } catch (IOException e) {
            //エラーログを出力します。
            writeErrorLog(e, FUNCTION_NAME, SYSTEM_ERROR, userId);
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // 正常終了を設定します。
        res.setProcessResult(ProcessResultConstants.NORMAL);

        // 発信結果を設定します。
        int renrakuKekka;
        if (((String)map.get(RESULT_KEY)).equals(String.valueOf(RenrakuKekaConstants.SUCCESS))) {
            renrakuKekka = RenrakuKekaConstants.SUCCESS;
        } else {
            renrakuKekka = RenrakuKekaConstants.ERROR;
        }
        res.setRenrakuKekkaCd(renrakuKekka);
        // 接続先電話番号を設定します。
        res.setSetsuzokuTel((String)map.get(TEL_KEY));
        // NG要因を設定します。
        res.setNgYouinCd((String)map.get(RESULT_KEY));

        // 連絡日時を返します。
        res.setRenrakuDt(new Timestamp((new Date()).getTime()));

        // コンテキストに登録します。
        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);

        // 終了ログを出力します。
        writeLog(context, FUNCTION_NAME, END_MESSAGE, CLASS_NAME, userId);
    }

    /**
     * <p>[概 要] CTIとのHTTP通信処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/15 III-V1-4 変更</p>
     * @param fromAddress 送信元アドレス
     * @param toAddress 送信先アドレス
     * @param personalUserId 個人ユーザID
     * @return 実行機能名
     * @throws IOException 通信処理に失敗した場合
     * CWK2-0089 SI3により修正 OPT.CIO-1
     */
    public HashMap call(String fromAddress, ArrayList toAddress, String personalUserId) throws IOException {
        // 返却値を設定します。
        HashMap map = new HashMap();
        // 結果コードフラグを設定します。
        boolean resultFlg = false;
        // 結果格納用です。
        String resultCd = null;
        String tel = null;
        String fileName = null;

        // 送信用URLです。
        StringBuffer address = new StringBuffer();

        // 電話番号以外のURLを設定を設定します。
        String addressHeader = "http://" + getLutiServerIp() + "/" + CGI_NAME;
        address.append(addressHeader);
        // 発信元(from)を設定します。
        address.append("?from=" + fromAddress);
        // 発信元の数を設定します。
        address.append("&to_num=" + toAddress.size());
        // 発信先を設定します。
        for (int i = 0; i < toAddress.size(); i++) {
            address.append("&to" + (i + 1) + "=" + toAddress.get(i));
        }

        if (MHH.isDebug()) {
            MHH.debug("発信URL:" + address.toString());
        }

        // 戻り値取得用です。
        BufferedReader reader = null;
        // URLオブジェクトを生成します。
        URL url = new URL(address.toString());
        //III-V1-4 対応 変更開始
        //// コネクションオブジェクトを生成します。
        //HttpURLConnection con = (HttpURLConnection)url.openConnection();
        //
        //// 接続します。
        //con.connect();
        HttpURLConnection con = null;
        try {
            // コネクションオブジェクトを生成します。
            con = (HttpURLConnection)url.openConnection();
            if( con.getResponseCode() == RESPONSE_CODE_NG) {
                // レスポンスコードが-1の場合、IOExceptionをスローします
                throw new IOException();
            }
            // 接続します。
            con.connect();
        } catch (IOException e){
            throw new IOException();
        }
        //III-V1-4 対応 変更終了


        // CWK2-0089 SI3 修正開始
//        // 受信データを取得します。
//        reader = new BufferedReader(new InputStreamReader(
//            con.getInputStream()));
//
//        String line = null;
//        while ((line = reader.readLine()) != null) {
//            // <body>の次の行を結果とする。
//            if (line.indexOf("<body>") != -1) {
//                resultFlg = true;
//                continue;
//            }
//            // 結果コードを取得します。
//            if (resultFlg && resultCd == null) {
//                resultCd = line;
//                // 正常の場合は継続情報を取得します。
//                if (resultCd.equals(String.valueOf(RenrakuKekaConstants.SUCCESS))) {
//                    continue;
//                } else {
//                    break;
//                }
//            }
//            // 結果が正常の場合その他の情報を取得します。
//            if (resultCd != null && resultCd.equals(String.valueOf(RenrakuKekaConstants.SUCCESS))) {
//                // 電話番号を設定します。
//                if (tel == null) {
//                    // 電話番号を取得します。
//                    tel = line;
//                } else if (tel != null && fileName == null) {
//                    // ファイル名を取得します。
//                    fileName = line;
//                    break;
//                }
//            }
//        }
//
//        // 結果を設定します。
//        map.put(RESULT_KEY, resultCd);
//        map.put(TEL_KEY, tel);
//        map.put(FILE_NM_KEY, fileName);

        try {
            // 受信データを取得します。
            reader = new BufferedReader(new InputStreamReader(
                con.getInputStream()));

            String line = null;
            while ((line = reader.readLine()) != null) {
                // <body>の次の行を結果とする。
                if (line.indexOf("<body>") != -1) {
                    resultFlg = true;
                    continue;
                }
                // 結果コードを取得します。
                if (resultFlg && resultCd == null) {
                    resultCd = line;
                    // 正常の場合は継続情報を取得します。
                    if (resultCd.equals(String.valueOf(RenrakuKekaConstants.SUCCESS))) {
                        continue;
                    } else {
                        break;
                    }
                }
                // 結果が正常の場合その他の情報を取得します。
                if (resultCd != null && resultCd.equals(String.valueOf(RenrakuKekaConstants.SUCCESS))) {
                    // 電話番号を設定します。
                    if (tel == null) {
                        // 電話番号を取得します。
                        tel = line;
                    } else if (tel != null && fileName == null) {
                        // ファイル名を取得します。
                        fileName = line;
                        break;
                    }
                }
            }

            // 結果を設定します。
            map.put(RESULT_KEY, resultCd);
            map.put(TEL_KEY, tel);
            map.put(FILE_NM_KEY, fileName);

        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    // 警告ログを出力
                    WarningLogHelper warningLogHelper = new WarningLogHelper();
                    warningLogHelper.setUserId(personalUserId);
                    warningLogHelper.setMessageId("LZ00110");
                    warningLogHelper.setException(e);
                    warningLogHelper.writeLog();
                }
            }
        }
        // CWK2-0089 SI3 修正修正
        if (MHH.isDebug()) {
            MHH.debug("結果コード:" + (String)map.get(RESULT_KEY));
            MHH.debug("電話番号:" + (String)map.get(TEL_KEY));
            MHH.debug("音声ファイル:" + (String)map.get(FILE_NM_KEY));
        }

        return map;
    }

    /**
     * <p>[概 要] LUTiサーバIPのipを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  ディレクトリ
     */
    public String getLutiServerIp() {
        return AdhocConfigMap.get(AdhocConfigMapKeys.LUTi_SERVER_IP_ADDRESS);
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
     * <p>[概 要] 情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param functionName 実行機能名
     * @param messageId メッセージID
     * @param className クラス名
     * @param userId ユーザID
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

    /**
     * <p>[概 要] Errorログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 警告ログの出力原因となった例外
     * @param functionName 実行機能名
     * @param messageId メッセージID
     * @param userId ユーザID
     */
    public void writeErrorLog(Exception e, String functionName,
            String messageId, String userId) {
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setMessageId(messageId);
        logHelper.setException(e);
        logHelper.setUserId(userId);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug(getFunctionName() + " ###### 処理開始 #####");
            MHH.debug("req:" + context.get(ICsMessage.REQUEST_MESSAGE_KEY));
        }
    }

    /**
     * <p>[概 要] 入力チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 入力チェック実行に失敗した場合
     * @throws EscapeBusinessComponentException 入力チェック実行に失敗した場合
     */
    protected void validate(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug(getFunctionName() + " ###### 入力チェック #####");
        }
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug("res:" + context.get(ICsMessage.RESPONSE_MESSAGE_KEY));
            MHH.debug(getFunctionName() + " ###### 処理終了 #####");
        }
    }
}

/*
 * $Log: TelContactEPCCallBC.java,v $
 * Revision 1.3  2017/06/27 00:47:56  h-koike
 * III-V1-4 APポーティング：CDレビュー反映（レスポンスコードの定義化）
 *
 */