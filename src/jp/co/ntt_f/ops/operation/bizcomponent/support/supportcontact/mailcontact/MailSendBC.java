package jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.mailcontact;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.base.util.mail.JavaMailHelper;
import jp.co.ntt_f.ops.base.util.mail.JavaMailHelperException;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.mailcontact.MailReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.mailcontact.MailResBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] メール送信処理のビジネスコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/2/20 CWK2-0089 SI3 対応。
 *            2006/7/03 CWK2-0300 SI4 対応。
 *            2006/7/14 CWK2-0033 PT3 対応。
 *            2007/1/30 v2_2-25 対応。</p>
 * <p>[履 歴] 2007/2/19 CW22-7021SI,CW22-7022SI修正</p>
 * <p>[履 歴] 2011/1/18 CW42-1244SI 対応</p>
 * <p>Copyright(c) 2005,2011 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田尻 秀信 初版
 * @author 2006/02/20 武正 貴嗣 CWK2-0089 SI3
 * @author 2006/07/03 武正 貴嗣 CWK2-0300 SI4
 * @author 2006/07/14 武正 貴嗣 CWK2-0033 PT3
 * @author 2007/01/30 寺下 真理子 v2_2-25
 * @author 2007/02/19 寺下 真理子 CW22-7021SI,CW22-7022SI修正
 * @author 2011/01/18 宋   正訓 CW42-1244SI 対応
 */
public class MailSendBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MailSendBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "メール送信";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "MailSendBC";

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

    // CWK2-0300SI4 削除開始
//    /**
//     * ファイル名の区切り文字です。
//     */
//    private static final String FILE_SEPARATOR = "-";
//
//    /**
//     * ファイル名に使われる日時のフォーマットです。
//     */
//    private static final String DATE_FORMAT = "yyyyMMddHHmmss";
//
//    /**
//     * htmlファイルの拡張子です。
//     */
//    private static final String EXTENSION_HTML = ".html";
    // CWK2-0300SI4 削除終了

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MailSendBC.class);

    // CWK2-0300 SI4 削除開始
//    /**
//     * ヒント句です。
//     */
//    private static final String HINT = DBUtil.createInsHintComment("MailSendBC");
    // CWK2-0300 SI4 削除終了

    /**
     * 東西ＯＰＣ識別ＣＤ(東日本ＯＰＣ)です。
     */
    private static final int OPSSBT_CD_EAST = 1;

    // CWK2-0300 SI4 削除開始
//    /**
//     * 東西ＯＰＣ識別ＣＤ(西日本ＯＰＣ)です。
//     */
//    private static final int OPSSBT_CD_WEST = 2;
    // CWK2-0300 SI4 削除終了

    /**
     * コード値(東日本ＯＰＣ)です。
     */
    private static final String CODE_PROP_EAST = "0";

    /**
     * コード値(西日本ＯＰＣ)です。
     */
    private static final String CODE_PROP_WEST = "1";

    // CWK2-0300SI4 削除開始
//    /**
//     * 受領確認用URLの固定値です。
//     */
//    private static final String URL_PARAM = "?application=alm_mail&service=startup";
//
//    /**
//     * 受領確認用URLのパラメータ(連絡・情報配信識別ＣＤ)です。
//     */
//    private static final String PARAM_REN_HAISN_S_ID = "&A_REN_HAISN_S_ID=";
//
//    /**
//     * 受領確認用URLのパラメータ(OPC識別ＣＤ)です。
//     */
//    private static final String PARAM_OPCSBT_CD = "&OPCSBT_CD=";
//
//    /**
//     * 受領確認用URLの表示文言です。
//     */
//    private static final String URL_STR = "<メール受領確認>";
//
//    /**
//     * 本文ファイル名文言です。
//     */
//    private static final String HONBUN_STR = "(本文)";
//
//    /**
//     * 本文内容HTMLです。
//     */
//    private String htmlHonbun = null;
//
//    /**
//     * XML変換後HTMLです。
//     */
//    private String htmlOutput = null;
//
//    /**
//     * 本文内容HTMLファイル名です。
//     */
//    private String htmlHonbunFileName = null;
//
//    /**
//     * XML変換後HTMLファイル名です。
//     */
//    private String htmlOutputFileName = null;
    // CWK2-0300SI4 削除終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MailSendBC(BusinessComponentContext context) {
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
        try {
            //コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            // リクエストBOです。
            MailReqBO req = (MailReqBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            // レスポンスBOです。
            MailResBO res = null;

            // 開始ログを出力します。
            writeLog(context, FUNCTION_NAME, START_MESSAGE, CLASS_NAME, userId);

            // 送信元メールアドレスを設定します。
            setFromAddress(conn, req);

            String toAddress = null;
            // メールアドレスを取得します。
            toAddress = req.getSendMailAddress();
            // 送信先を設定します。
            req.setToAddress(toAddress);

            // メールを送信します。
            mailSend(req);

            //レスポンスBOを設定します。
            res = new MailResBO(req);
            //結果を設定します。
            res.setProcessResult(ProcessResultConstants.NORMAL);

            //コンテキストに登録します。
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);

            // 終了ログを出力します。
            writeLog(context, FUNCTION_NAME, END_MESSAGE, CLASS_NAME, userId);

        // SQLエラーです。
        } catch (SQLException e) {
            //エラーログを出力します。
            writeErrorLog(e, FUNCTION_NAME, SYSTEM_ERROR, userId);
            throw new EscapeBusinessComponentException();
        } catch (JavaMailHelperException e) {
        // メール送信処理エラーです。
            //エラーログを出力します。
            writeErrorLog(e, FUNCTION_NAME, SYSTEM_ERROR, userId);
            throw new EscapeBusinessComponentException();
        } catch (Exception e) {
            // その他のエラー
            //エラーログを出力します。
            writeErrorLog(e, FUNCTION_NAME, SYSTEM_ERROR, userId);
            throw new EscapeBusinessComponentException();
        }
    }

    /**
     * <p>[概 要] 送信元メールアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req ビジネスオブジェクト
     * @throws SQLException SQL例外です。
     */
    private void setFromAddress(DBConnection conn, MailReqBO req) throws SQLException {
        // 送信メールアドレスです。
        String fromAddress = null;
        // 送信メールアドレス名称です。
        String fromName = null;

        // OSP区分を条件に設定します。
        int opcCd = req.getOpcSbtCd();
        String codeProp = null;

        if (opcCd == OPSSBT_CD_EAST) {
            // 東日本ＯＰＣの場合です。
            codeProp = CODE_PROP_EAST;
        } else {
            // 西日本ＯＰＣの場合です。
            codeProp = CODE_PROP_WEST;
        }

        // 汎用コードマスタクラスを使用してタイマー値を取得します。
        Iterator it = MultipurpCodeManager.getMultipurpCodeIt(conn,
                                                         MultipurpCodeManager.SENDER_MAILADDRESS,
                                                         codeProp);
        // 戻り値格納用です。
        HashMap itReslt = new HashMap();

        // メールアドレスを取得します。
        while (it.hasNext()) {
            itReslt = (HashMap)it.next();
            fromAddress = (String)itReslt.get(MultipurpCodeManager.CODE_PROP1);
        }

        if (MHH.isDebug()) {
            MHH.debug("送信元メールアドレス=" + fromAddress + ":送信元メールアドレス名称 = " + fromName);
        }

        // リクエストBOに送信元メールアドレスを設定します。
        req.setFromAddress(fromAddress);
    }

    /**
     * <p>[概 要] メール送信処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req リクエストBO
     * @throws JavaMailHelperException JavaMailHelperクラスが返す例外
     * @throws EscapeBusinessComponentException Encodeに失敗したときの例外
     * CWK2-0089 SI3により修正 OPT.CIO-1
     */
    private void mailSend(MailReqBO req) throws JavaMailHelperException, EscapeBusinessComponentException {
        // メールヘルパークラスのインスタンスを作成する。
        JavaMailHelper mailHelper = new JavaMailHelper();

        // 送信先名です。
        String toName = null;
        // 送信元名です。
        String fromName = null;
        // 送信先メールアドレスです。
        String toAddress = null;
        // メール送信用のHTML内容です。
        String htmlText = null;
        // HTML変換後の本文です。
        String honbun = null;
        // 本文格納用です。
        String message = null;

        if (MHH.isDebug()) {
            MHH.debug("送信元会社名:" + req.getRenrakuCompNm());
            MHH.debug("送信元部門名:" + req.getRenrakuBumnNm());
            MHH.debug("送信元担当者名:" + req.getRenrakuAiteNm());
            MHH.debug("送信先会社名:" + req.getJikkouCompNm());
            MHH.debug("送信先部門名:" + req.getJikkouBumnNm());
            MHH.debug("送信先担当者名:" + req.getJikkouNm());
        }

        // 送信先メールアドレスを設定します。
        toAddress = req.getToAddress();
        // 送信先の名前を編集します。
        toName = getEMailAddlessName(req.getRenrakuCompNm(), req.getRenrakuBumnNm(), req.getRenrakuAiteNm());
        mailHelper.setTo(toAddress, toName);
        // 件名を設定します。
        mailHelper.setSubject(req.getKenmei());
        // 送信元の名前を編集します。
        fromName = getEMailAddlessName(req.getJikkouCompNm(), req.getJikkouBumnNm(), req.getJikkouNm());
        // 送信元メールアドレスを設定します。
        mailHelper.setFrom(req.getFromAddress(), fromName);
        // HTMLファイル内容を取得します。
        htmlText = req.getHtmlOutput();
        // 本文用のHTMLを作成します。
        honbun = req.getHtmlHonbun();

        //v2_2-25 追加開始
        String gamenId = req.getGamenId();
        boolean monitoringGamenFlg = gamenId != null
            && (gamenId.equals("A010200")       // A010200 警報確認詳細
                || gamenId.equals("A020100")    // A020100 故障発生状況一覧
                || gamenId.equals("A020200")    // A020200 故障発生状況一覧（フィルタ）
                || gamenId.equals("A020500")    // A020500 通信異常発生状況一覧
                || gamenId.equals("A020600")    // A020600 通信異常発生状況一覧（フィルタ）
                || gamenId.equals("A020700")    // A020700 B系警報発生状況一覧
                || gamenId.equals("A020800")    // A020800 B系警報発生状況一覧（フィルタ）
                //v2_2-18 修正開始
                //|| gamenId.equals("A021200"));    // A021200 ビル状況詳細
                || gamenId.equals("A021200")    // A021200 ビル状況詳細
                || gamenId.equals("A280100"));  // A280100 停電監視表示
                //v2_2-18 修正終了

        //起動元画面が監視系の場合、
        if (monitoringGamenFlg) {
            // メールに本文を設定します。
            mailHelper.setMessage(honbun);

            //CW22-7021SI,CW22-7022SI 修正開始
            //// 添付ファイルを設定します。
            //setTempFile(req, mailHelper);

            ////メールを送信します。
            ////添付ファイルがある場合とない場合でメールの送信方法を変更します。
            //if (req.getFilename().length < 1) {
            //    mailHelper.imodeMailSend();
            //} else {
            //    mailHelper.htmlMailSend();
            //}

            //iモードの場合添付ファイルは設定しません。
            if (req.isImode()) {
                mailHelper.imodeMailSend();
            } else {
                //添付ファイルがある場合とない場合でメールの送信方法を変更します。
                if (req.getFilename().length < 1) {
                    mailHelper.pcMailSend();
                } else {
                    //添付ファイルを設定します。
                    setTempFile(req, mailHelper);
                    mailHelper.mailSend();
                }
            }
            //CW22-7021SI,CW22-7022SI 修正終了
        } else {
        //v2_2-25 追加終了

        // iモードの場合は変換したHTMLを本文に設定します。
        if (req.isImode()) {
            if (MHH.isDebug()) {
                MHH.debug("メールアドレスはiモードです:" + toAddress);
            }

            if (htmlText != null && !htmlText.equals("")) {
                // iモード用のHTMLがある場合は、本文に設定します。
                message = htmlText;
            } else {
                // ない場合は、HTML変換された本文を設定します。
                message = honbun;
            }

            // メールに設定します。
            mailHelper.setMessage(message);
            // CWK2-0300 SI4 修正開始
            if (MHH.isDebug()) {
                MHH.debug("メッセージ(業務サーバ)" + message);
            }
            // CWK2-0300 SI4 修正終了
            // メールを送信します。
            // CWK2-0300 SI4 修正開始
//            mailHelper.htmlMailSend();
            mailHelper.imodeMailSend();
            // CWK2-0300 SI4 修正終了
        } else {
            if (MHH.isDebug()) {
                MHH.debug("メールアドレスは通常メールです:" + toAddress);
            }

            // メールに本文を設定します。
            mailHelper.setMessage(honbun);

            // HTML内容が設定されている場合、メールに添付します。
            if (htmlText != null && !htmlText.equals("")) {
                // ファイル名を作成します。
                String filename = req.getHtmlOutputFileName();
                        // CWK2-0033 PT3 修正開始
                try {
                    if ("C080100".equals(req.getGamenId())
                     || "C090200".equals(req.getGamenId())
                     || "C100100".equals(req.getGamenId())) {
                        // 変換されたHTMLをメールに添付します。
                          mailHelper.setAttach(new ByteArrayInputStream(htmlText.getBytes("UTF-8")), filename);
                    } else {
                        // 変換されたHTMLをメールに添付します。
//                      mailHelper.setAttach(new ByteArrayInputStream(htmlText.getBytes()), filename);
//                      //CW42-1244SI 修正開始
                        //  mailHelper.setAttach(new ByteArrayInputStream(htmlText.getBytes("Shift_JIS")), filename);
                        mailHelper.setAttach(new ByteArrayInputStream(htmlText.getBytes("Windows-31J")), filename);
                        //CW42-1244SI 修正終了
                    }
                } catch (UnsupportedEncodingException e) {
                    // 特にパラメータを設定しません。（上位クラスでcatchした場合も正常に動作させるため必要ない）
                    throw new EscapeBusinessComponentException();
                }
                // CWK2-0033 PT3 修正終了

                // CWK2-0300 SI4 削除開始
//                // 返却値のXML変換後HTMLです。
//                htmlOutput = htmlText;
//                // 返却値のXML変換後HTMLファイル名です。
//                htmlOutputFileName = filename;
                // CWK2-0300 SI4 削除終了
            }

            // 添付ファイルを設定します。
            //v2_2-25 修正開始
            //添付ファイルの設定処理をメソッド(setTempFile())として切り出し
            setTempFile(req, mailHelper);
            //v2_2-25 修正終了

            // メールを送信します。
            mailHelper.htmlMailSend();
        }
        //v2_2-25 追加開始
        }
        //v2_2-25 追加終了
    }

    /**
     * <p>[概 要] 添付ファイルを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-25 対応により追加。</p>
     * @param req リクエストBO
     * @param mailHelper メールヘルパークラスのインスタンス
     */
    private void setTempFile(MailReqBO req, JavaMailHelper mailHelper) {
        // ファイル名称を取り出します。
        // CWK2-0145 SI4 修正開始
//            ArrayList fileName = req.getFilename();
//            // ファイル実体を取り出します。
//            HashMap file = req.getFile();
        String[] fileName = req.getFilename();
        // ファイル実体を取り出します。
        byte[][] file = req.getFile();
        // CWK2-0145 SI4 修正終了
        // ファイルの実態格納用です。
        InputStream tempFileIs = null;

        // ファイル名称リストの数だけメールに添付します。
        // CWK2-0145 SI4 修正開始
//            for (int i = 0; i < fileName.size(); i++) {
        for (int i = 0; i < fileName.length; i++) {
        // CWK2-0145 SI4 修正終了
            // ファイルパスです。
            String sendFilePath = null;
            // 出力ファイル名です。
            String sendFileName = null;

            // ファイルパスを取得します。
            // CWK2-0145 SI4 修正開始
//                sendFilePath = (String)fileName.get(i);
            sendFilePath = fileName[i];
            // CWK2-0145 SI4 修正終了

            // ファイル名を設定します。
            sendFileName = sendFilePath.substring(
                                   sendFilePath.lastIndexOf("\\") + 1,
                                   sendFilePath.length());

            // CWK2-0089 SI3 修正開始
//                // ファイル実体をBOにセットします。
//                tempFileIs = new ByteArrayInputStream((byte[])file.get(sendFilePath));
//                // メールに添付します。
//                mailHelper.setAttach(tempFileIs, sendFileName);
            try {
                // ファイル実体をBOにセットします。
                // CWK2-0145 SI4 修正開始
//                    tempFileIs = new ByteArrayInputStream((byte[])file.get(sendFilePath));
                tempFileIs = new ByteArrayInputStream((byte[])file[i]);
                // CWK2-0145 SI4 修正終了
                // メールに添付します。
                mailHelper.setAttach(tempFileIs, sendFileName);
            } finally {
                if (tempFileIs != null) {
                    try {
                        tempFileIs.close();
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
            // CWK2-0089 SI3 修正終了
        }
    }

    /**
     * <p>[概 要] メールアドレスに表示する日本語名を設定します。</p>
     * <p>[詳 細] メールアドレスに付加する会社名、部署名、担当者名を結合します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param kaisyanm 会社名
     * @param busyonm 部署名
     * @param tantonm 担当者名
     * @return メールアドレスに表示する名称
     */
    public String getEMailAddlessName(String kaisyanm, String busyonm, String tantonm) {
        StringBuffer sbfReturn = new StringBuffer();

        // 会社名、部署名、担当者名が存在する場合
        if (kaisyanm != null && !StringUtil.rtrim(kaisyanm).equals("")) {
            sbfReturn.append(kaisyanm);
            if (busyonm != null && !StringUtil.rtrim(busyonm).equals("")) {
                sbfReturn.append(" ").append(busyonm);
                if (tantonm != null && !StringUtil.rtrim(tantonm).equals("")) {
                    sbfReturn.append(" ").append(tantonm);
                }
            }
        // 部署名、部署名が存在する場合
        } else if (busyonm != null && !StringUtil.rtrim(busyonm).equals("")) {
            sbfReturn.append(busyonm);
            if (tantonm != null && !StringUtil.rtrim(tantonm).equals("")) {
                sbfReturn.append(" ").append(tantonm);
            }
        // 担当者名が存在する場合
        } else if (tantonm != null && !StringUtil.rtrim(tantonm).equals("")) {
            sbfReturn.append(tantonm);
        // 会社名、部署名、担当者名が存在しない場合
        } else {
            sbfReturn.append(" ");
        }

        return sbfReturn.toString();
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
}

/*
 * $Log: MailSendBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */