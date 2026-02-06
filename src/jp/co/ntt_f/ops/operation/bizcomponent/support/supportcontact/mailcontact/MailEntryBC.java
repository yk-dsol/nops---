package jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.mailcontact;

//CWK2-0001SI4 追加
import java.io.UnsupportedEncodingException;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.relatefile.SComSupportAppendEntryBC;
import jp.co.ntt_f.ops.common.bizcomponent.relatefile.SComSupportAppendEntryBO;
import jp.co.ntt_f.ops.common.bizcomponent.reportinfo.SComPublishHistoryAndDispEntryBC;
import jp.co.ntt_f.ops.common.bizcomponent.reportinfo.SComPublishHistoryAndDispEntryBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComItemNameSetDAO;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComSupportEntryInitBC;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComSupportHistoryEntryBC;
import jp.co.ntt_f.ops.common.constants.AutoKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.JohoKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.JohosbtCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.RenHaisnSbtConstants;
import jp.co.ntt_f.ops.common.constants.RenrakuDomConstants;
import jp.co.ntt_f.ops.common.constants.RenrakuKekaConstants;
import jp.co.ntt_f.ops.common.constants.RenrakusCdConstants;
import jp.co.ntt_f.ops.common.constants.SoshinCdConstants;
import jp.co.ntt_f.ops.common.constants.SupportInfoReqSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouKbnConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.message.cs.support.common.SComSupportBasicEntryBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryResBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.mailcontact.MailReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.mailcontact.MailResBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.common.SupportBasicEntryFromKeihoBC;
import jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.common.SupportBasicEntryFromKeihoReqBO;
import jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.common.SupportBasicEntryFromKeihoResBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] メール送信登録処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/07 CWK2-0001SI4 対応。
 *            2006/05/03 CWK2-0194SI4 対応。
 *            2006/05/17 CWK2-0145SI4 対応。
 *            2006/05/30 CWK2-0106 FC 対応。
 *            2006/06/07 CWK2-0052PT2 対応。
 *            2006/06/07 CWK2-0053PT2 対応。
 *            2006/06/07 CWK2-0300SI4 対応。
 *            2006/07/14 CWK2-0033PT3 対応。
 *            2007/01/30 v2_2-25 対応。
 *            2007/02/08 v2_2-18 対応。
 *            2007/04/02 CW22-0258SI 修正。
 *            2011/01/18 CW42-1244SI 対応。</p>
 * <p>Copyright(c) 2005,2011 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田尻 秀信 初版
 * @author 2006/04/07 内海 淳   CWK2-0001SI4 対応
 * @author 2006/05/03 森 美也子 CWK2-0194SI4 対応
 * @author 2006/05/17 辻本 雅章 CWK2-0145SI4 対応
 * @author 2006/05/30 辻本 雅章 CWK2-0106 FC 対応
 * @author 2006/06/07 武正 貴嗣 CWK2-0052PT2 対応
 * @author 2006/06/07 武正 貴嗣 CWK2-0053PT2 対応
 * @author 2006/06/07 武正 貴嗣 CWK2-0300SI4 対応
 * @author 2006/07/14 武正 貴嗣 CWK2-0033PT3 対応
 * @author 2007/01/30 寺下 真理子 v2_2-25 対応
 * @author 2007/02/08 寺下 真理子 v2_2-18 対応
 * @author 2007/04/02 寺下 真理子 CW22-0258SI 修正
 * @author 2011/01/18 宋   正訓 CW42-1244SI 対応
 */
public class MailEntryBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MailEntryBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "メール送信";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "MailEntryBC";

    /**
     * 開始ログのメッセージ ID です。
     */
    private static final String START_MESSAGE = "LZ00106";

    /**
     * 終了ログのメッセージ ID です。
     */
    private static final String END_MESSAGE = "LZ00107";

    /**
     * 対応履歴登録時の対応内容です。
     */
    private static final String TAIOU_NAIYO = "手動情報配信";

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD =
        DBUtil.createUpdHintComment("MailEntryBC");

    /**
     * 受領確認用URLの固定値です。
     */
    private static final String URL_PARAM = "?application=alm_mail&service=startup";

    /**
     * 受領確認用URLのパラメータ(連絡・情報配信識別ＣＤ)です。
     */
    private static final String PARAM_REN_HAISN_S_ID = "&A_REN_HAISN_S_ID=";

    /**
     * 受領確認用URLのパラメータ(OPC識別ＣＤ)です。
     */
    private static final String PARAM_OPCSBT_CD = "&OPCSBT_CD=";

    /**
     * 受領確認用URLの表示文言です。
     */
    private static final String URL_STR = "<メール受領確認>";

    //v2_2-25 追加開始
    /**
     * URLタイトルです。
     */
    private static final String URL_TITLE = "メール受領確認のため、下記URLをクリックしてください。";
    //v2_2-25 追加終了

    /**
     * ファイル名の区切り文字です。
     */
    private static final String FILE_SEPARATOR = "-";

    /**
     * ファイル名に使われる日時のフォーマットです。
     */
    private static final String DATE_FORMAT = "yyyyMMddHHmmss";

    /**
     * htmlファイルの拡張子です。
     */
    private static final String EXTENSION_HTML = ".html";

    /**
     * 本文ファイル名文言です。
     */
    private static final String HONBUN_STR = "(本文)";

    // CWK2-0145 SI4 修正開始
    /**
     * 対応基本登録を行うか否かを判定する画面ＩＤです。
     * (警報確認詳細)、(故障発生状況一覧)、(故障発生状況一覧(フィルタ))
     * (停電監視表示)、(通信異常発生状況一覧)
     * (通信異常発生状況一覧(フィルタ))、(B系警報発生状況一覧)、(B系警報発生状況一覧(フィルタ))
     * (ビル状況詳細)
     */
    private static final String[] CHECK_GAMENID_ARRAY = {
            //v2_2-18 修正開始
            //"A010200", "A020100", "A020200", "A020300", "A020400", "A020500"
            "A010200", "A020100", "A020200", "A280100", "A020500"
            //v2_2-18 修正終了
            , "A020600", "A020700", "A020800", "A021200"};
    // CWK2-0145 SI4 修正終了

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MailEntryBC.class);

    //CWK2-0001SI4 追加開始
    /**
     * 出力するエンコーディング(UTF-8):i-modeメール送信用。
     */
    public static final String OUT_ENCODE_UTF8 = "UTF-8";
    //CWK2-0001SI4 追加終了

    //CW42-1244SI 修正開始
    //CWK2-0033PT3 追加開始
    /**
     * 出力するエンコーディング(Shift_JIS):HTML履歴送信/登録用。
     */
    //public static final String OUT_ENCODE_SHIFT_JIS = "Shift_JIS";
    public static final String OUT_ENCODE_WINDOWS31J = "Windows-31J";
    //CWK2-0033PT3 追加終了
    //CW42-1244SI 修正終了

    // CWK2-0300 SI4 追加開始
    /**
     * HTMLの形式（テキスト形式）です。
     */
    private static final int HTML_FORM_TEXT = 1;

    /**
     * HTMLの形式（HTML形式）です。
     */
    private static final int HTML_FORM_HTML = 2;
    // CWK2-0300 SI4 追加終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MailEntryBC(BusinessComponentContext context) {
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
        // CWK2-0145 SI4 修正開始
//        //ユーザーID格納用です。
//        String userId = "";
//
//        //リクエストBOです。
//        MailReqBO req = (MailReqBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
//        //レスポンスBOです。
//        MailResBO res = new MailResBO(req);
//
//        //開始ログを出力します。
//        writeLog(context, FUNCTION_NAME, START_MESSAGE, CLASS_NAME, userId);
//
//        //共通部品用リクエストBO(対応基本有無判断処理)です。
//        SComSupportBasicCheckBO taiouUmuBo = null;
//        //共通部品用リクエストBO(情報配信履歴)です。
//        SComPublishHistoryAndDispEntryBO haisinBo = null;
//        //共通部品用リクエストBO(対応履歴)です。
//        SComSupportBasicEntryBO taiouREntryBo = null;
//        //共通部品用リクエストBO(対応履歴添付)です。
//        SComSupportAppendEntryBO taiouTempBo = null;
//
//        //連絡･情報配信履歴IDです。
//        long renHaisnSId = NullValueConstants.LONG_NULL;
//        //対応履歴IDです。
//        long taiouRid = NullValueConstants.LONG_NULL;
//        //連絡結果です。
//        int renrakuKeka = NullValueConstants.INT_NULL;
//
//        // コネクションの取得をします。
//        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
//
//        try {
//            //メールアドレスを取得します。
//            String[] mailAddress = req.getMailAddress();
//            //メールアドレスのチェックを取得します。
//            boolean[] mailCheck = req.getSendMailCheck();
//
//            //対応基本有無チェックが行われたかどうか
//            boolean isCheck = false;
//            //メールの送信数
//            int mailCnt = 0;
//
//            //メールアドレス数分実行します。
//            for (int i = 0; i < mailAddress.length; i++) {
//                //チェックされている場合、登録処理を行います。
//                if (mailCheck[i]) {
//                    //メールアドレス数分登録処理を行います。
//                    //ビルが設定されている場合は、ビル数分登録処理を行います。
//                    if (req.getBillList() != null && req.getBillList().size() > 0) {
//                        //ビルの件数を取得します。
//                        int billCount = req.getBillList().size();
//                        //ビルのリストを作成します。
//                        ArrayList billList = (ArrayList)req.getBillList();
//
//                        for (int j = 0; j < billCount; j++) {
//
//                            //ビルの情報を取得します。
//                            HashMap billMap = (HashMap)billList.get(j);
//                            //ビルの対応基本IDを設定します。
//                            if (billMap.get(MailReqBO.TAIOU_ID) != null) {
//                                req.setTaiouId(Long.parseLong((String)billMap.get(MailReqBO.TAIOU_ID)));
//                            } else {
//                                req.setTaiouId(NullValueConstants.LONG_NULL);
//                            }
//                            //ビルの警報IDを設定します。
//                            if (billMap.get(MailReqBO.KEIHO_ID) != null) {
//                                req.setKeihoId(Long.parseLong((String)billMap.get(MailReqBO.KEIHO_ID)));
//                            } else {
//                                req.setKeihoId(NullValueConstants.LONG_NULL);
//                            }
//
//                            //対応基本有無判断処理のリクエストBOの値を設定します。
//                            taiouUmuBo = getSupportBasicCheckReqForEPC(req);
//                            //コンテキストに登録します。
//                            context.put(ICsMessage.REQUEST_MESSAGE_KEY, taiouUmuBo);
//                            //対応基本有無判断処理のインスタンスを生成します。
//                            SComSupportBasicCheckBC taiouUmuBc = new SComSupportBasicCheckBC(context);
//                            //対応基本有無判断処理を実行します。
//                            taiouUmuBc.action();
//
//                            //共通クラスからの返却値を取得します。
//                            taiouUmuBo = (SComSupportBasicCheckBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
//                            //対応基本IDが設定されていない場合は、返却値より対応基本IDを取得して設定します。
//                            if (req.getTaiouId() == NullValueConstants.LONG_NULL
//                                    && taiouUmuBo != null && taiouUmuBo.getTaiouId() != NullValueConstants.LONG_NULL) {
//                                req.setTaiouId(taiouUmuBo.getTaiouId());
//                                if (MHH.isDebug()) {
//                                    MHH.debug(FUNCTION_NAME + ":対応基本有無判断処理からの戻り値(対応基本ID) = " + taiouUmuBo.getTaiouId());
//                                }
//                            }
//
//                            //情報配信処理のリクエストBOの値を設定します。
//                            haisinBo = getHistoryAndDispEntryReq(req, i);
//                            //コンテキストに登録します。
//                            context.put(ICsMessage.REQUEST_MESSAGE_KEY, haisinBo);
//                            //(共通クラス）情報配信処理を呼び出します。
//                            SComPublishHistoryAndDispEntryBC haisinBc = new SComPublishHistoryAndDispEntryBC(context);
//                            haisinBc.action();
//                            //共通クラスからの返却値を取得します。
//                            haisinBo = (SComPublishHistoryAndDispEntryBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
//                            //連絡･情報配信履歴IDを格納します。
//                            renHaisnSId = Long.parseLong(haisinBo.getRenrakuJyouhouHaisinRID());
//                            //戻り値に設定します。
//                            req.setRenHaisnSId(renHaisnSId);
//
//                            if (MHH.isDebug()) {
//                                MHH.debug(FUNCTION_NAME + ":情報配信処理からの戻り値(連絡･情報配信履歴ID) = " + renHaisnSId);
//                            }
//
//                            //メール送信処理は１回のみ行います。
//                            if (j == 0) {
//                                //送信メールアドレスを設定します。
//                                req.setSendMailAddress(mailAddress[i]);
//                                // HTMLファイル内容を取得します。
//                                req.setHtmlOutput(getHtmlText(req));
//                                // ファイル名を作成します。
//                                req.setHtmlOutputFileName(makeHtmlFileName(FUNCTION_NAME));
//                                // 本文用のHTMLを作成します。
//                                req.setHtmlHonbun(getHtmlHonbun(req));
//                                // ファイル名を作成します。
//                                req.setHtmlHonbunFileName(makeHtmlFileName(FUNCTION_NAME + HONBUN_STR));
//
//                                //メール送信処理を行います。
//                                try {
//                                    //コンテキストに登録します。
//                                    context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);
//                                    //メール送信処理を呼び出します。
//                                    MailSendBC mailSendBc = new MailSendBC(context);
//                                    mailSendBc.action();
//
//                                    //連絡結果「正常」を設定します。
//                                    renrakuKeka = RenrakuKekaConstants.SUCCESS;
//                                    //メール送信数をカウントアップします。
//                                    mailCnt++;
//                                } catch (EscapeBusinessComponentException e) {
//                                    //連絡結果「異常」を設定します。
//                                    renrakuKeka = RenrakuKekaConstants.ERROR;
//                                }
//                            }
//
//                            //連絡結果が「異常」の場合、連絡・情報配信テーブルの連絡結果を更新します。
//                            if (renrakuKeka == RenrakuKekaConstants.ERROR) {
//                                updateRenrakuHaishin(context, req);
//                            }
//
//                            //対応履歴IDをクリアします。
//                            taiouRid = NullValueConstants.LONG_NULL;
//                            //連絡結果が「正常」の場合のみ対応基本履歴登録処理を行います。
//                            if (req.getTaiouId() != NullValueConstants.LONG_NULL
//                                    && renrakuKeka == RenrakuKekaConstants.SUCCESS) {
//                                //対応基本IDより対応基本情報を取得します。
//                                SupportEntryReqBO entryReqBo = new SupportEntryReqBO();
//                                //対応情報要求種別CDを設定します。
//                                entryReqBo.setReqSbtCd(SupportInfoReqSbtCdConstants.INSERT_R);
//                                //対応基本IDを設定します。
//                                entryReqBo.setTaiouId(req.getTaiouId());
//                                //コンテキストに登録します。
//                                context.put(ICsMessage.REQUEST_MESSAGE_KEY, entryReqBo);
//                                //共通情報を呼び出します。
//                                SComSupportEntryInitBC sbc = new SComSupportEntryInitBC(context);
//                                sbc.action();
//                                //共通クラスからの返却値を取得します。
//                                SupportEntryResBO entryResBo =
//                                    (SupportEntryResBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
//                                // CWK2-0145SI4 修正開始
//                                // 返却値が存在しない場合(BusinessComponentExceptionの場合はcatch処理に移ります)
//                                if (ProcessResultConstants.ERROR.equals(entryResBo.getProcessResult())) {
//                                    res.setProcessResult(entryResBo.getProcessResult());
//                                    res.setDialogMessage(entryResBo.getDialogMessage());
//                                    res.setDialogMessageId(entryResBo.getDialogMessageId());
//                                    context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
//                                    return;
//                                }
//                                // CWK2-0145SI4 修正終了
//
//                                // 各履歴IDを設定します。
//                                SComSupportBasicEntryBO historyBo = getSupportBasicEntryBO(conn, req, entryResBo);
//
//                                //対応基本履歴のリクエストBOの値を設定します。
//                                taiouREntryBo = getSupportBasicEntryReq(req, historyBo, i);
//                                //コンテキストに登録します。
//                                context.put(ICsMessage.REQUEST_MESSAGE_KEY, taiouREntryBo);
//                                //(共通クラス）対応履歴処理を呼び出します。
//                                SComSupportHistoryEntryBC taiouREntryBc = new SComSupportHistoryEntryBC(context);
//                                taiouREntryBc.action();
//
//                                //共通クラスからの返却値を取得します。
//                                taiouREntryBo = (SComSupportBasicEntryBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
//                                //対応履歴IDを格納します。
//                                taiouRid = taiouREntryBo.getTaiouRId();
//                                if (MHH.isDebug()) {
//                                    MHH.debug(FUNCTION_NAME + ":対応基本履歴処理からの戻り値(対応履歴ID) = " + taiouRid);
//                                }
//
//                                //1件目のみ設定します。
//                                if (mailCnt == 1) {
//                                    //対応履歴登録の結果をレスポンスに設定します。
//                                    res.addHistoryDataBoList(historyBo);
//                                }
//                            }
//
//                            //対応履歴添付処理のリクエストBOの値を設定します。
//                            taiouTempBo = getSupportAppendEntryReq(req, taiouRid, renHaisnSId);
//                            //コンテキストに登録します。
//                            context.put(ICsMessage.REQUEST_MESSAGE_KEY, taiouTempBo);
//                            //(共通クラス）対応履歴添付処理を呼び出します。
//                            SComSupportAppendEntryBC taiouTempBc = new SComSupportAppendEntryBC(context);
//                            taiouTempBc.action();
//
//                            //本文ファイルを登録します。
//                            //対応履歴添付処理のリクエストBOの値を設定します。
//                            taiouTempBo = getSupportAppendEntryReqHtmFile(req, taiouRid, renHaisnSId);
//                            //コンテキストに登録します。
//                            context.put(ICsMessage.REQUEST_MESSAGE_KEY, taiouTempBo);
//                            //(共通クラス）対応履歴添付処理を呼び出します。
//                            taiouTempBc = new SComSupportAppendEntryBC(context);
//                            taiouTempBc.action();
//                        }
//                    } else {
//                    //その他の場合は、１件のみ登録します。
//
//                        //対応基本有無判断処理をおこないます。
//                        if (!isCheck) {
//                            //対応基本有無判断処理のリクエストBOの値を設定します。
//                            taiouUmuBo = getSupportBasicCheckReq(req);
//                            //コンテキストに登録します。
//                            context.put(ICsMessage.REQUEST_MESSAGE_KEY, taiouUmuBo);
//                            //対応基本有無判断処理のインスタンスを生成します。
//                            SComSupportBasicCheckBC taiouUmuBc = new SComSupportBasicCheckBC(context);
//                            //対応基本有無判断処理を実行します。
//                            taiouUmuBc.action();
//
//                            //共通クラスからの返却値を取得します。
//                            taiouUmuBo = (SComSupportBasicCheckBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
//                            //対応基本IDが設定されていない場合は、返却値より対応基本IDを取得して設定します。
//                            if (req.getTaiouId() == NullValueConstants.LONG_NULL
//                                    && taiouUmuBo != null && taiouUmuBo.getTaiouId() != NullValueConstants.LONG_NULL) {
//                                req.setTaiouId(taiouUmuBo.getTaiouId());
//                                if (MHH.isDebug()) {
//                                    MHH.debug(FUNCTION_NAME + ":対応基本有無判断処理からの戻り値(対応基本ID) = "
//                                            + taiouUmuBo.getTaiouId());
//                                }
//                            }
//                            //チェック済みにします。
//                            isCheck = true;
//                        }
//
//                        //情報配信処理のリクエストBOの値を設定します。
//                        haisinBo = getHistoryAndDispEntryReq(req, i);
//                        //コンテキストに登録します。
//                        context.put(ICsMessage.REQUEST_MESSAGE_KEY, haisinBo);
//                        //(共通クラス）情報配信処理を呼び出します。
//                        SComPublishHistoryAndDispEntryBC haisinBc = new SComPublishHistoryAndDispEntryBC(context);
//                        haisinBc.action();
//                        //共通クラスからの返却値を取得します。
//                        haisinBo = (SComPublishHistoryAndDispEntryBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
//                        //連絡･情報配信履歴IDを格納します。
//                        renHaisnSId = Long.parseLong(haisinBo.getRenrakuJyouhouHaisinRID());
//                        //戻り値に設定します。
//                        req.setRenHaisnSId(renHaisnSId);
//
//                        if (MHH.isDebug()) {
//                            MHH.debug(FUNCTION_NAME + ":情報配信処理からの戻り値(連絡･情報配信履歴ID) = " + renHaisnSId);
//                        }
//
//                        // 送信メールアドレスを設定します。
//                        req.setSendMailAddress(mailAddress[i]);
//                        // HTMLファイル内容を取得します。
//                        req.setHtmlOutput(getHtmlText(req));
//                        // ファイル名を作成します。
//                        req.setHtmlOutputFileName(makeHtmlFileName(FUNCTION_NAME));
//                        // 本文用のHTMLを作成します。
//                        req.setHtmlHonbun(getHtmlHonbun(req));
//                        // ファイル名を作成します。
//                        req.setHtmlHonbunFileName(makeHtmlFileName(FUNCTION_NAME + HONBUN_STR));
//
//                        //メール送信処理を行います。
//                        try {
//                            //コンテキストに登録します。
//                            context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);
//                            //メール送信処理を呼び出します。
//                            MailSendBC mailSendBc = new MailSendBC(context);
//                            mailSendBc.action();
//
//                            //連絡結果「正常」を設定します。
//                            renrakuKeka = RenrakuKekaConstants.SUCCESS;
//                            //メール送信数をカウントアップします。
//                            mailCnt++;
//                        } catch (EscapeBusinessComponentException e) {
//                            //連絡結果「異常」を設定します。
//                            renrakuKeka = RenrakuKekaConstants.ERROR;
//                        }
//
//                        //連絡結果が「異常」の場合、連絡・情報配信テーブルの連絡結果を更新します。
//                        if (renrakuKeka == RenrakuKekaConstants.ERROR) {
//                            updateRenrakuHaishin(context, req);
//                        }
//
//                        //対応履歴IDをクリアします。
//                        taiouRid = NullValueConstants.LONG_NULL;
//                        //連絡結果が「正常」の場合のみ対応基本履歴登録処理を行います。
//                        if (req.getTaiouId() != NullValueConstants.LONG_NULL
//                                && renrakuKeka == RenrakuKekaConstants.SUCCESS) {
//                            //対応基本IDより対応基本情報を取得します。
//                            SupportEntryReqBO entryReqBo = new SupportEntryReqBO();
//                            //対応情報要求種別CDを設定します。
//                            entryReqBo.setReqSbtCd(SupportInfoReqSbtCdConstants.INSERT_R);
//                            //対応基本IDを設定します。
//                            entryReqBo.setTaiouId(req.getTaiouId());
//                            //コンテキストに登録します。
//                            context.put(ICsMessage.REQUEST_MESSAGE_KEY, entryReqBo);
//                            //共通情報を呼び出します。
//                            SComSupportEntryInitBC sbc = new SComSupportEntryInitBC(context);
//                            sbc.action();
//                            //共通クラスからの返却値を取得します。
//                            SupportEntryResBO entryResBo =
//                                (SupportEntryResBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
//                            // CWK2-0145SI4 修正開始
//                            // 返却値が存在しない場合(BusinessComponentExceptionの場合はcatch処理に移ります)
//                            if (ProcessResultConstants.ERROR.equals(entryResBo.getProcessResult())) {
//                                res.setProcessResult(entryResBo.getProcessResult());
//                                res.setDialogMessage(entryResBo.getDialogMessage());
//                                res.setDialogMessageId(entryResBo.getDialogMessageId());
//                                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
//                                return;
//                            }
//                            // CWK2-0145SI4 修正終了
//
//                            // 各履歴IDを設定します。
//                            SComSupportBasicEntryBO historyBo = getSupportBasicEntryBO(conn, req, entryResBo);
//
//                            //対応基本履歴のリクエストBOの値を設定します。
//                            taiouREntryBo = getSupportBasicEntryReq(req, historyBo, i);
//                            //コンテキストに登録します。
//                            context.put(ICsMessage.REQUEST_MESSAGE_KEY, taiouREntryBo);
//                            //(共通クラス）対応履歴処理を呼び出します。
//                            SComSupportHistoryEntryBC taiouREntryBc = new SComSupportHistoryEntryBC(context);
//                            taiouREntryBc.action();
//
//                            //共通クラスからの返却値を取得します。
//                            taiouREntryBo = (SComSupportBasicEntryBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
//                            //対応履歴IDを格納します。
//                            taiouRid = taiouREntryBo.getTaiouRId();
//                            if (MHH.isDebug()) {
//                                MHH.debug(FUNCTION_NAME + ":対応基本履歴処理からの戻り値(対応履歴ID) = " + taiouRid);
//                            }
//
//                            //1件目のみ設定します。
//                            if (mailCnt == 1) {
//                                //対応履歴登録の結果をレスポンスに設定します。
//                                res.addHistoryDataBoList(historyBo);
//                            }
//                        }
//
//                        //対応履歴添付処理のリクエストBOの値を設定します。
//                        taiouTempBo = getSupportAppendEntryReq(req, taiouRid, renHaisnSId);
//                        //コンテキストに登録します。
//                        context.put(ICsMessage.REQUEST_MESSAGE_KEY, taiouTempBo);
//                        //(共通クラス）対応履歴添付処理を呼び出します。
//                        SComSupportAppendEntryBC taiouTempBc = new SComSupportAppendEntryBC(context);
//                        taiouTempBc.action();
//
//                        //本文ファイルを登録します。
//                        //対応履歴添付処理のリクエストBOの値を設定します。
//                        taiouTempBo = getSupportAppendEntryReqHtmFile(req, taiouRid, renHaisnSId);
//                        //コンテキストに登録します。
//                        context.put(ICsMessage.REQUEST_MESSAGE_KEY, taiouTempBo);
//                        //(共通クラス）対応履歴添付処理を呼び出します。
//                        taiouTempBc = new SComSupportAppendEntryBC(context);
//                        taiouTempBc.action();
//                    }
//                }
//            }
//
//            //レスポンスBOに正常終了を設定します。
//            res.setProcessResult(ProcessResultConstants.NORMAL);
//            //コンテキストに登録します。
//            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
//
//            //終了ログを出力します。
//            writeLog(context, FUNCTION_NAME, END_MESSAGE, CLASS_NAME, userId);

        // リクエスト
        MailReqBO req = (MailReqBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // レスポンス
        MailResBO res = new MailResBO(req);

        String userId = req.getUserId();

        writeLog(context, FUNCTION_NAME, START_MESSAGE, CLASS_NAME, userId);

        // コネクションの取得をします。
        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

        try {

            // 対応基本登録を行うかを判定する。
            if (checkInsertTaiou(req)) {

                // 【対応基本情報登録処理】
                // 対応基本情報を登録する。
                long taiouId = insertTaiouBasicFromKeihoId(context, req);
                // リクエスト情報に発行された対応基本ＩＤを設定する。
                req.setTaiouId(taiouId);
            }

            if (MHH.isDebug()) {
                MHH.debug("## 発行済み対応基本ＩＤ : " + req.getTaiouId());
            }

            // 対応基本情報を検索する。
            SupportEntryResBO entryResBo = searchTaiouBasic(context, req);

            // 返却値が存在しない場合(BusinessComponentExceptionの場合はcatch処理に移ります)
            if (ProcessResultConstants.ERROR.equals(entryResBo.getProcessResult())) {

                if (MHH.isDebug()) {
                    MHH.debug("## 対応基本情報は削除されていました。 （対応基本ＩＤ："
                            + req.getTaiouId() + "）");
                }
                // 対応基本が削除されていた場合、
                // リクエスト情報の対応基本ＩＤはＮＵＬＬに設定する。
                // その後の連絡配信、関連ファイル登録は対応基本ＩＤ＝ＮＵＬＬ値で実行していく。
                req.setTaiouId(NullValueConstants.LONG_NULL);

            }

            //共通部品用リクエストBO(情報配信履歴)です。
            SComPublishHistoryAndDispEntryBO haisinBo = getHistoryAndDispEntryReq(req);
            //コンテキストに登録します。
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, haisinBo);
            //(共通クラス）情報配信処理を呼び出します。
            SComPublishHistoryAndDispEntryBC haisinBc = new SComPublishHistoryAndDispEntryBC(context);
            haisinBc.action();
            //共通クラスからの返却値を取得します。
            haisinBo = (SComPublishHistoryAndDispEntryBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

            //連絡･情報配信履歴IDです。
            long renHaisnSId = Long.parseLong(haisinBo.getRenrakuJyouhouHaisinRID());
            //戻り値に設定します。
            req.setRenHaisnSId(renHaisnSId);

            if (MHH.isDebug()) {
                MHH.debug(FUNCTION_NAME + ":情報配信処理からの戻り値(連絡･情報配信履歴ID) = " + req.getRenHaisnSId());
            }

            //メール送信処理は１回のみ行います。
            if (req.isFirstSendPros()) {

                //v2_2-25 追加開始
                //起動元画面が監視系の場合、
                if (monitoringGamenFlg(req)) {
                    // HTMLファイル内容は設定しません。
                    req.setHtmlOutput("");

                    // 画面から取得した本文にURLを付加します。
                    req.setHtmlHonbun(editUrl(req, req.getHonbun()));
                } else {
                //v2_2-25 追加終了

                // CWK2-0300 SI4(2) 修正開始
                // HTMLファイル内容を取得します。
//                req.setHtmlOutput(getHtmlText(req));
                // iモードの場合
                if (req.isImode()) {
                    // テキスト形式
                    req.setHtmlOutput(getHtmlText(req, HTML_FORM_TEXT));
                } else {
                    // HTML形式
                    req.setHtmlOutput(getHtmlText(req, HTML_FORM_HTML));
                }
                // CWK2-0300 SI4(2) 修正終了
                // ファイル名を作成します。
                // HTMLファイル名はクライアントにて作成します。
//                req.setHtmlOutputFileName(makeHtmlFileName(FUNCTION_NAME));
                // 本文用のHTMLを作成します。
                // CWK2-0300 SI4 修正開始
                // i-modeへのメール送信では本文を設定しません
                if (req.isImode()) {
                    req.setHtmlHonbun("");
                } else {
                    req.setHtmlHonbun(getHtmlHonbun(req));
                }

                //v2_2-25 追加開始
                }
                //v2_2-25 追加終了

                // CWK2-0300 SI4 修正終了
                // ファイル名を作成します。
                req.setHtmlHonbunFileName(makeHtmlFileName(FUNCTION_NAME + HONBUN_STR));

                //メール送信処理を行います。
                try {
                    //コンテキストに登録します。
                    context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);
                    //メール送信処理を呼び出します。
                    MailSendBC mailSendBc = new MailSendBC(context);
                    mailSendBc.action();
                    //連絡結果「正常」を設定します。
                    req.setRenrakuResut(RenrakuKekaConstants.SUCCESS);

                } catch (EscapeBusinessComponentException e) {
                    //連絡結果「異常」を設定します。
                    req.setRenrakuResut(RenrakuKekaConstants.ERROR);
                }
                // CWK2-0300 SI4(2) 追加開始
                // iモードの場合
                if (req.isImode()) {
                    // HTML形式のHTML内容で上書きします。
                    // 以降の対応履歴添付処理(関連ファイルEn)で使用します。
                    req.setHtmlOutput(getHtmlText(req, HTML_FORM_HTML));
                }
                // CWK2-0300 SI4(2) 追加終了
            }

            // 連絡結果が「異常」の場合、連絡・情報配信テーブルの連絡結果を更新します。
            if (req.getRenrakuResut() == RenrakuKekaConstants.ERROR) {
                updateRenrakuHaishin(context, req);
            }

            // 対応履歴ID
            long taiouRid = NullValueConstants.LONG_NULL;
            //連絡結果が「正常」の場合のみ対応基本履歴登録処理を行います。
            if (req.getTaiouId() != NullValueConstants.LONG_NULL
                    && req.getRenrakuResut() == RenrakuKekaConstants.SUCCESS) {

                // 各履歴IDを設定します。
                SComSupportBasicEntryBO historyBo = getSupportBasicEntryBO(conn, req, entryResBo);

                //共通部品用リクエストBO(対応履歴)です。
                SComSupportBasicEntryBO taiouREntryBo = getSupportBasicEntryReq(req, historyBo);
                //コンテキストに登録します。
                context.put(ICsMessage.REQUEST_MESSAGE_KEY, taiouREntryBo);
                //(共通クラス）対応履歴処理を呼び出します。
                SComSupportHistoryEntryBC taiouREntryBc = new SComSupportHistoryEntryBC(context);
                taiouREntryBc.action();

                //共通クラスからの返却値を取得します。
                taiouREntryBo = (SComSupportBasicEntryBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
                //対応履歴IDを格納します。
                taiouRid = taiouREntryBo.getTaiouRId();
                if (MHH.isDebug()) {
                    MHH.debug(FUNCTION_NAME + ":対応基本履歴処理からの戻り値(対応履歴ID) = " + taiouRid);
                }

                //1件目のみ設定します。
                if (req.isFirstSendPros()) {
                    //対応履歴登録の結果をレスポンスに設定します。
                    res.addHistoryDataBoList(historyBo);
                }
            }

            //対応履歴添付処理のリクエストBOの値を設定します。
            SComSupportAppendEntryBO taiouTempBo = getSupportAppendEntryReq(req, taiouRid);
            //コンテキストに登録します。
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, taiouTempBo);
            //(共通クラス）対応履歴添付処理を呼び出します。
            SComSupportAppendEntryBC taiouTempBc = new SComSupportAppendEntryBC(context);
            taiouTempBc.action();

            //本文ファイルを登録します。
            //対応履歴添付処理のリクエストBOの値を設定します。
            taiouTempBo = getSupportAppendEntryReqHtmFile(req, taiouRid);
            //コンテキストに登録します。
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, taiouTempBo);
            //(共通クラス）対応履歴添付処理を呼び出します。
            taiouTempBc = new SComSupportAppendEntryBC(context);
            taiouTempBc.action();

            res.setProcessResult(ProcessResultConstants.NORMAL);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);

            //終了ログを出力します。
            writeLog(context, FUNCTION_NAME, END_MESSAGE, CLASS_NAME, userId);
            // CWK2-0145 SI4 修正終了

        } catch (BusinessComponentException e) {
            // CWK2-0145 SI4 修正開始
//            throw new BusinessComponentException(e.getMessage(), e);
            throw e;
            // CWK2-0145 SI4 修正終了
        } catch (EscapeBusinessComponentException e) {
            // CWK2-0145 SI4 修正開始
//          throw new BusinessComponentException(e.getMessage(), e);
            throw e;
            // CWK2-0145 SI4 修正終了
        }
    }

    /**
     * <p>[概 要] 対応基本有無判断処理のリクエストBOを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0145 SI4 対応により削除。</p>
     * @param req CS電文
     * @return 共通クラス用のBO
     */
//    public SComSupportBasicCheckBO getSupportBasicCheckReq(MailReqBO req) {
//        //対応基本有無判断処理のリクエストBOです。
//        SComSupportBasicCheckBO taiouUmuBo = new SComSupportBasicCheckBO(req);
//
//        //画面IDを設定します。
//        taiouUmuBo.setGamenId(req.getGamenId());
//        //警報IDを設定します。
//        taiouUmuBo.setKeihoId(req.getKeihoId());
//        //ビルIDを設定します。
//        taiouUmuBo.setBillId(req.getBillId());
//        //監視装置IDを設定します。
//        taiouUmuBo.setSotiId(req.getSotiId());
//
//        //対応基本IDを設定します。
//        taiouUmuBo.setTaiouId(req.getTaiouId());
//        //連絡手段(１:メール)を設定します。
//        taiouUmuBo.setRenrakusCd(RenrakusCdConstants.MAIL);
//        //連絡結果(０：正常)を設定します。
//        taiouUmuBo.setRenrakuKeka(RenrakuKekaConstants.SUCCESS);
//        //対応元担当者名称を設定します。
//        taiouUmuBo.setTaioumotoNm(req.getTaioumotoNm());
//        //対応区分（７：情報配信）を設定します。
//        taiouUmuBo.setTaiouKbn(TaiouKbnConstants.INFO_PUBLISH);
//        //対応画面フラグを設定します。
//        taiouUmuBo.setTaiouGamenFlg(req.isTaiouGamenFlg());
//
//        //自社名称を設定します。
//        taiouUmuBo.setJisya(req.getJikkouCompNm());
//        //自部門名称を設定します。
//        taiouUmuBo.setJiBmn(req.getJikkouBumnNm());
//        //対応者名称を設定します。
//        taiouUmuBo.setTaiouNm(req.getJikkouNm());
//
//        //ユーザ(ブロックCD)を設定します。
//        taiouUmuBo.setHaSitenCd(req.getHaSitenCd());
//        //発行者ユーザ区分コードを設定します。
//        taiouUmuBo.setHaUserKbnCd(req.getHaUserKbnCd());
//
//        if (MHH.isDebug()) {
//            MHH.debug("SComSupportBasicCheckBO(対応基本有無判断処理) = " + taiouUmuBo.toString());
//        }
//
//        return taiouUmuBo;
//    }

    /**
     * <p>[概 要] 対応基本有無判断処理のリクエストBOを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0145 SI4 対応により追加。</p>
     * @param req CS電文
     * @return 共通クラス用のBO
     */
//    private SComSupportBasicCheckBO getSupportBasicCheckReqForEPC(MailReqBO req) {
//        //対応基本有無判断処理のリクエストBOです。
//        SComSupportBasicCheckBO taiouUmuBo = new SComSupportBasicCheckBO(req);
//
//        //警報IDを設定します。
//        taiouUmuBo.setKeihoId(req.getKeihoId());
//        //対応基本IDを設定します。
//        taiouUmuBo.setTaiouId(req.getTaiouId());
//
//        //画面IDを設定します。
//        taiouUmuBo.setGamenId(req.getGamenId());
//        //監視装置IDを設定します。
//        taiouUmuBo.setSotiId(req.getSotiId());
//
//        //連絡手段(１:メール)を設定します。
//        taiouUmuBo.setRenrakusCd(RenrakusCdConstants.MAIL);
//        //連絡結果(０：正常)を設定します。
//        taiouUmuBo.setRenrakuKeka(RenrakuKekaConstants.SUCCESS);
//        //対応元担当者名称を設定します。
//        taiouUmuBo.setTaioumotoNm(req.getTaioumotoNm());
//        //対応区分（７：情報配信）を設定します。
//        taiouUmuBo.setTaiouKbn(TaiouKbnConstants.INFO_PUBLISH);
//        //対応画面フラグを設定します。
//        taiouUmuBo.setTaiouGamenFlg(req.isTaiouGamenFlg());
//
//        //自社名称を設定します。
//        taiouUmuBo.setJisya(req.getJikkouCompNm());
//        //自部門名称を設定します。
//        taiouUmuBo.setJiBmn(req.getJikkouBumnNm());
//        //対応者名称を設定します。
//        taiouUmuBo.setTaiouNm(req.getJikkouNm());
//
//        //ユーザ(ブロックCD)を設定します。
//        taiouUmuBo.setHaSitenCd(req.getHaSitenCd());
//        //発行者ユーザ区分コードを設定します。
//        taiouUmuBo.setHaUserKbnCd(req.getHaUserKbnCd());
//
//        if (MHH.isDebug()) {
//            MHH.debug("SComSupportBasicCheckBO(対応基本有無判断処理) = " + taiouUmuBo.toString());
//        }
//
//        return taiouUmuBo;
//    }

    /**
     * <p>[概 要] 情報配信処理用のリクエストBO作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req CS電文
     * @return 共通クラス用のBO
     */
    // CWK2-0145 SI4 修正開始
//    public SComPublishHistoryAndDispEntryBO getHistoryAndDispEntryReq(MailReqBO req, int index) {
    public SComPublishHistoryAndDispEntryBO getHistoryAndDispEntryReq(MailReqBO req) {
    // CWK2-0145 SI4 修正終了
        //情報配信処理のリクエストBOのインスタンスを生成します。
        SComPublishHistoryAndDispEntryBO scomCEPReqBo = new SComPublishHistoryAndDispEntryBO(req);

        //連絡先表示管理テーブル登録用データです。

        //対応基本IDを設定します。
        scomCEPReqBo.setTaiouId(new Long(req.getTaiouId()));
        //連絡先IDを設定します。
        scomCEPReqBo.setRenrakusakiID(req.getRenrakuId());
        //連絡先区分を設定します。
        scomCEPReqBo.setRenrakusakiKubun(req.getRenrakuKbn());

        //連絡情報配信履歴テーブル登録用データです。
        //連絡・情報配信識別CD(4：情報配信（メール・ＦＡＸ送信時）)を設定します。
        scomCEPReqBo.setRenrakujyouhouHaisinCD(RenHaisnSbtConstants.INFO_PUBLISH);

        //自動／手動区分CD(1：手動)を設定します。
        scomCEPReqBo.setJidouSyudouCD(AutoKbnCdConstants.MANUAL);

        //実行者会社名称を設定します。
        scomCEPReqBo.setJikkousyaKaisyaNm(req.getJikkouCompNm());
        //実行者部署名称を設定します。
        scomCEPReqBo.setJikkousyaBsyoNm(req.getJikkouBumnNm());
        //実行者名称を設定します。
        scomCEPReqBo.setJikkousyaNm(req.getJikkouNm());

        //ユーザ区分名称 = 「端末種別名称」を設定します。
        scomCEPReqBo.setUserKbnNm(req.getTermKindName());

        //対応元会社名称を設定します。
        scomCEPReqBo.setTaiouKNm(req.getTaiouCompNm());
        //対応元部署名称を設定します。
        scomCEPReqBo.setTaiouBS(req.getTaiouBumnNm());
        //対応元担当者名称を設定します。
        scomCEPReqBo.setTaioumotoNm(req.getTaioumotoNm());

        //連絡先会社名称を設定します。
        scomCEPReqBo.setRenrakusakiKNm(req.getRenrakuCompNm());
        //連絡先部署名称を設定します。
        scomCEPReqBo.setRenrakusakiBS(req.getRenrakuBumnNm());
        //連絡先担当者名称を設定します。
        scomCEPReqBo.setRenrakuAiteNm(req.getRenrakuAiteNm());
        //送信手段CD(１:メール)を設定します。
        scomCEPReqBo.setSousinCD(SoshinCdConstants.MAIL);
        //連絡先(メールアドレス)を設定します。
        // CWK2-0145 SI4 修正開始
//        scomCEPReqBo.setRenrakusaki(req.getMailAddress(index));
        scomCEPReqBo.setRenrakusaki(req.getSendMailAddress());
        // CWK2-0145 SI4 修正終了

        //連絡内容(本文)を設定します。
        // CWK2-0106 FC 修正開始
        // 連絡内容は、から文字を設定する（関連ファイルにて確認が可能）。
//        scomCEPReqBo.setRenrakuNaiyou(req.getHonbun());
        scomCEPReqBo.setRenrakuNaiyou(" ");
        // CWK2-0106 FC 修正終了
        //連絡結果(０：正常)を設定します。
        scomCEPReqBo.setRenrakuKekka(RenrakuKekaConstants.SUCCESS);

        //警報IDを設定します。
        // CWK2-0194SI4 削除行
//        scomCEPReqBo.setKeihouID(new Long(req.getKeihoId()));

        //メーカ名CDを設定します。
        scomCEPReqBo.setMakerNmCD(req.getMakerCd());
        //メーカ連絡先CDを設定します。
        scomCEPReqBo.setMakerRenCD(req.getMakerrenCd());

        if (MHH.isDebug()) {
            MHH.debug("SComPublishHistoryAndDispEntryBO(情報配信処理) = " + scomCEPReqBo.toString());
        }

        return scomCEPReqBo;
    }

    /**
     * <p>[概 要] 対応履歴登録用のリクエストBOを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param req CS電文
     * @param entryReqBo 対応基本BO
     * @return 対応履歴BO
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private SComSupportBasicEntryBO getSupportBasicEntryBO(DBConnection conn,
            MailReqBO req, SupportEntryResBO entryReqBo) throws BusinessComponentException {
        // 対応履歴登録用のBOです。
        SComSupportBasicEntryBO historyBo = new SComSupportBasicEntryBO(req);

        //対応基本の情報を設定します。
        SupportEntryBO entryBo = entryReqBo.getWkData();
        if (entryReqBo != null) {
            historyBo.setSitenCd(entryBo.getSitenCd());
            historyBo.setEigyoCd(entryBo.getEigyoCd());
            historyBo.setScCd(entryBo.getScCd());
            historyBo.setBillId(entryBo.getBillId());
            historyBo.setBillNm(entryBo.getBillTaNm());
            historyBo.setFloorCd(entryBo.getFloorCd());
            historyBo.setFloorNm(entryBo.getFloorTaNm());
            historyBo.setTaiouSotiSbtCd(entryBo.getTaiouSotiSbtCd());
            historyBo.setSotiId(entryBo.getSotiId());
            historyBo.setTaiouSotNm(entryBo.getTaiouSotNm());
            historyBo.setSotNm2(entryBo.getSotNm2());
            historyBo.setGoki(entryBo.getGoki());
            historyBo.setSisnkaiSoCd(entryBo.getSisnkaiSotaCd());
            historyBo.setSisnkaiTaNm(entryBo.getSisnkaiTaNm());
            historyBo.setSisnjgshCd(entryBo.getSisnjgshCd());
            historyBo.setSisnjgshNm(entryBo.getSisnjgshNm());
            historyBo.setHatuDt(entryBo.getHatuDt());
            historyBo.setHukuDt(entryBo.getHukuDt());
            historyBo.setKeihouCd(entryBo.getKeihouCd());
            historyBo.setKeihouNm(entryBo.getKeihouTaNm());
            historyBo.setKeihousbtCd(entryBo.getKeihousbtCd());
            historyBo.setKeihousbtNm(entryBo.getKeihousbtNm());
            historyBo.setKeihoSibtCd(entryBo.getKeihoSibtCd());
            historyBo.setKeihoSistCd(entryBo.getKeihoSistCd());
            historyBo.setTaioubunruiCd(entryBo.getTaioubunruiCd());
            historyBo.setTaioubunruiNm(entryBo.getTaioubunruiNm());

            // 対応基本和名取得クラスを呼び出します。
            SComItemNameSetDAO itemDao = new SComItemNameSetDAO();

            // 登録前の名称取得、履歴ID取得用のBO作成
            SComSupportBasicEntryBO nmBo;
            try {
                nmBo = (SComSupportBasicEntryBO)((ArrayList)itemDao.select(conn, historyBo)).get(0);
            } catch (SQLException e) {
                throw new BusinessComponentException(e.getMessage(), e);
            }
            // 各履歴IDを設定します。
            historyBo.setSitenRid(nmBo.getSitenRid());
            historyBo.setEigyoRid(nmBo.getEigyoRid());
            historyBo.setScRid(nmBo.getScRid());
            historyBo.setBillRid(nmBo.getBillRid());
            historyBo.setKsouchiRid(nmBo.getKsouchiRid());
            historyBo.setSisnkaiSoRid(nmBo.getSisnkaiSoRid());
            historyBo.setSisnjgshRid(nmBo.getSisnjgshRid());
            historyBo.setSisnkaiBkRid(nmBo.getSisnkaiBkRid());
        }

        return historyBo;
    }

    /**
     * <p>[概 要] 対応履歴処理用のリクエストBOを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req CS電文
     * @param historyBo 対応履歴登録用のBO
     * @return 共通クラス用のBO
     */
    public SComSupportBasicEntryBO getSupportBasicEntryReq(
            // CWK2-0145 SI4 修正開始
//            MailReqBO req, SComSupportBasicEntryBO historyBo, int index) {
            MailReqBO req, SComSupportBasicEntryBO historyBo) {
            // CWK2-0145 SI4 修正終了

        //対応基本IDを設定します。
        historyBo.setTaiouId(req.getTaiouId());
        //警報IDを設定します。
        historyBo.setKeihoId(req.getKeihoId());

        //対応履歴登録項目です。
        //対応区分（７：情報配信）を設定します。
        historyBo.setTaiouKbn(TaiouKbnConstants.INFO_PUBLISH);
        //連絡手段(２:メール)を設定します。
        historyBo.setRenrakuSCd(RenrakusCdConstants.MAIL);
        //連絡結果(０：正常)を設定します。
        historyBo.setRenrakuKeka(RenrakuKekaConstants.SUCCESS);
        //相手先会社名称を設定します。
        historyBo.setAudiCompNm(req.getRenrakuCompNm());
        //相手先部門名称を設定します。
        historyBo.setAudiBumnNm(req.getRenrakuBumnNm());
        //相手先対応者名を設定します。
        historyBo.setAudiTaioTaNm(req.getRenrakuAiteNm());
        //対応者名称を設定します。
        historyBo.setTaiouHakkouNm(req.getTaioumotoNm());
        //対応内容を設定します。
        historyBo.setTaiouNaiyo(TAIOU_NAIYO);

        //自社名称を設定します。
        historyBo.setJisya(req.getJikkouCompNm());
        //自部門名称を設定します。
        historyBo.setJiBmn(req.getJikkouBumnNm());
        //対応者名称を設定します。
        historyBo.setTaiouNm(req.getJikkouNm());
        //相手先連絡番号を設定します。
        // CWK2-0145 SI4 修正開始
//        historyBo.setAudiTel(req.getMailAddress(index));
        historyBo.setAudiTel(req.getSendMailAddress());
        // CWK2-0145 SI4 修正終了
        //連絡方向を設定します。
        historyBo.setRenrakuDom(RenrakuDomConstants.LEFT);

        //対応情報要求種別CDを設定します。
        historyBo.setReqSbtCd(SupportInfoReqSbtCdConstants.INSERT_R);
        //共通クラスの呼び出し元を設定します。
        historyBo.setCallOrigin(SComSupportBasicEntryBO.CALL_ORIGIN_EVENT);
        //ユーザIDを設定します。
        historyBo.setUserId(req.getUserId());
        //情報区分CDを設定します。
        historyBo.setJohokbnCd(JohoKbnCdConstants.BL_MONITOR_ON);
        //情報種別CDを設定します。
        historyBo.setJohosbtCd(JohosbtCdConstants.ALARM);
        //ユーザ区分を設定します。
        historyBo.setUserKbn(req.getUserKbnCd());

        //対応日時を設定します。
        historyBo.setTaiouMdt(new Timestamp((new Date()).getTime()));
        //連絡・情報配信履歴IDを設定します。
        historyBo.setRenHaisnSId(req.getRenHaisnSId());

        //ユーザ(ブロックCD)を設定します。
        historyBo.setHaSitenCd(req.getHaSitenCd());
        //発行者ユーザ区分コードを設定します。
        historyBo.setHaUserKbnCd(req.getHaUserKbnCd());

        if (MHH.isDebug()) {
            MHH.debug("SComSupportBasicEntryBO(対応履歴処理用) = " + historyBo.toString());
        }

        return historyBo;
    }

    /**
     * <p>[概 要] 対応履歴添付処理用のリクエストBOを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req メール送信リクエストBO
     * @param taiouRid 対応履歴ID
     * @return 共通クラス用のBO
     */
    public SComSupportAppendEntryBO getSupportAppendEntryReq(
            // CWK2-0145 SI4 修正開始
//            MailReqBO req, long taiouRid, long renHaisnSId) {
            MailReqBO req, long taiouRid) {
            // CWK2-0145 SI4 修正終了

        //対応履歴添付処理のインスタンスを生成します。
        SComSupportAppendEntryBO taiouTempBo = new SComSupportAppendEntryBO(req);

        //対応履歴IDを設定します。
        taiouTempBo.setTaiouRID(new Long(taiouRid));
        //連絡配信履歴IDを設定します。
        taiouTempBo.setRenrakuJyouhouHaisinRID(String.valueOf(req.getRenHaisnSId()));
        //ファイル名称を設定します
        taiouTempBo.setFileName(req.getFilename());
        //ファイル実体を設定します
        taiouTempBo.setFile(req.getFile());
        //ファイルサイズを設定します
        taiouTempBo.setFileLength(req.getFileLen());

        if (MHH.isDebug()) {
            MHH.debug("SComSupportAppendEntryBO(対応履歴添付処理) = " + taiouTempBo.toString());
        }

        return taiouTempBo;
    }

    /**
     * <p>[概 要] 対応履歴添付処理用のリクエストBOを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req メール送信リクエストBO
     * @param taiouRid 対応履歴ID
     * @return 共通クラス用のBO
     */
    // CWK2-0145 SI4 修正開始
//    public SComSupportAppendEntryBO getSupportAppendEntryReqHtmFile(
//            MailReqBO req, long taiouRid, long renHaisnSId) {
    private SComSupportAppendEntryBO getSupportAppendEntryReqHtmFile(
            MailReqBO req, long taiouRid) {
    // CWK2-0145 SI4 修正終了

        //対応履歴添付処理のインスタンスを生成します。
        SComSupportAppendEntryBO taiouTempBo = new SComSupportAppendEntryBO(req);

        //対応履歴IDを設定します。
        taiouTempBo.setTaiouRID(new Long(taiouRid));
        //連絡配信履歴IDを設定します。
        taiouTempBo.setRenrakuJyouhouHaisinRID(String.valueOf(req.getRenHaisnSId()));

        //本文内容HTMLです。
        // CWK2-0300 SI4 修正開始
//        String htmlHonbun = req.getHtmlHonbun();
        String htmlHonbun = getHtmlHonbun(req);
        // CWK2-0300 SI4 修正終了
        //XML変換後HTMLです。
        String htmlOutput = req.getHtmlOutput();
        //本文内容HTMLファイル名です。
        String htmlHonbunFileName = req.getHtmlHonbunFileName();
        //XML変換後HTMLファイル名です。
        String htmlOutputFileName = req.getHtmlOutputFileName();
        //ファイル数です。
        int fileCount = 0;
        //ファイル名です。
        ArrayList fileList = new ArrayList();
        //ファイルの実体です。
        // CWK2-0145 SI4 修正開始
        // ファイル名のリストと挿入順番を合わせるため、
        // HashMapからLinkedHashMapに変更する。
//        HashMap fileMap = new HashMap();
        LinkedHashMap fileMap = new LinkedHashMap();
        // CWK2-0145 SI4 修正終了
        //ファイルの長さです。
        int[] fileLen = new int[2];

        //本文内容HTMLを設定します。
        if (htmlHonbun != null && !htmlHonbun.equals("")) {
            //CWK2-0001SI4 修正開始
            //// ファイル名を設定します。
            //fileList.add(htmlHonbunFileName);
            //// ファイルの実体を設定します。
            //fileMap.put(htmlHonbunFileName, htmlHonbun.getBytes());
            //// ファイルの長さ設定を設定します。
            //fileLen[fileCount++] = htmlHonbun.getBytes().length;
            try {
                // ファイルの実体を設定します。
                // CWK2-0053 PT2 修正開始
                fileMap.put(htmlHonbunFileName, htmlHonbun.getBytes(OUT_ENCODE_UTF8));
                // CWK2-0033 PT3 修正終了
                // ファイル名を設定します。
                fileList.add(htmlHonbunFileName);
                // ファイルの長さ設定を設定します。
                // CWK2-0033 PT3 修正開始
                fileLen[fileCount++] = htmlHonbun.getBytes(OUT_ENCODE_UTF8).length;
                // CWK2-0053 PT2 修正終了
//            } catch (UnsupportedEncodingException e) {
            } catch (Exception e) {
                if (MHH.isDebug()) {
                    MHH.debug("本文内容の設定に失敗しました。");
                }
            }
            //CWK2-0001SI4 修正終了
        }

        //XML変換後HTMLを設定します。
        if (htmlOutput != null && !htmlOutput.equals("")) {
            //CWK2-0001SI4 修正開始
            //// ファイル名を設定します。
            //fileList.add(htmlOutputFileName);
            //// ファイルの実体を設定します。
            //fileMap.put(htmlOutputFileName, htmlOutput.getBytes());
            //// ファイルの長さ設定を設定します。
            //fileLen[fileCount++] = htmlOutput.getBytes().length;
            try {
                // ファイルの実体を設定します。
                // CWK2-0033 PT3 修正開始
                if (req.isImode()) {
                    fileMap.put(htmlOutputFileName, htmlOutput.getBytes(OUT_ENCODE_UTF8));
                    // ファイル名を設定します。
                    fileList.add(htmlOutputFileName);
                    // ファイルの長さ設定を設定します。
                    fileLen[fileCount++] = htmlOutput.getBytes(OUT_ENCODE_UTF8).length;
                } else {
                    // 定間隔計測,運転状態,診断情報の場合のみ文字化けが発生する(unicode文字列が送られてくる)ので、対応します。
                    if ("C080100".equals(req.getGamenId())
                     || "C090200".equals(req.getGamenId())
                     || "C100100".equals(req.getGamenId())) {
                        fileMap.put(htmlOutputFileName, htmlOutput.getBytes(OUT_ENCODE_UTF8));
                        // ファイル名を設定します。
                        fileList.add(htmlOutputFileName);
                        // ファイルの長さ設定を設定します。
                        fileLen[fileCount++] = htmlOutput.getBytes(OUT_ENCODE_UTF8).length;
                    } else {
                        // CWK2-0033 PT3 修正開始
//                        fileMap.put(htmlOutputFileName, htmlOutput.getBytes());
                        //CW42-1244SI 修正開始
                        //fileMap.put(htmlOutputFileName, htmlOutput.getBytes(OUT_ENCODE_SHIFT_JIS));
                        fileMap.put(htmlOutputFileName, htmlOutput.getBytes(OUT_ENCODE_WINDOWS31J));
                        //CW42-1244SI 修正終了
                        // ファイル名を設定します。
                        fileList.add(htmlOutputFileName);
                        // ファイルの長さ設定を設定します。
//                        fileLen[fileCount++] = htmlOutput.getBytes().length;
                        //CW42-1244SI 修正開始
                        //fileLen[fileCount++] = htmlOutput.getBytes(OUT_ENCODE_SHIFT_JIS).length;
                        fileLen[fileCount++] = htmlOutput.getBytes(OUT_ENCODE_WINDOWS31J).length;
                        //CW42-1244SI 修正終了
                        // CWK2-0033 PT3 修正終了
                    }
                }
                // CWK2-0053 PT2 修正終了
            } catch (UnsupportedEncodingException e) {
                if (MHH.isDebug()) {
                    MHH.debug("XML変換後HTMLの設定に失敗しました。");
                }
            }
            //CWK2-0001SI4 修正終了
        }
        // ファイル名を設定します。
        // CWK2-0145 SI4 修正開始
//        taiouTempBo.setFileName(fileList);
//        // ファイルの実体を設定します。
//        taiouTempBo.setFile(fileMap);
        taiouTempBo.setFileName((String[]) fileList.toArray(new String[fileList.size()]));
        // ファイルの実体を設定します。
        Set fileSet = fileMap.keySet();
        byte[][] fileJittai = new byte[fileSet.size()][];
        int index = 0;
        for (Iterator itr = fileSet.iterator(); itr.hasNext(); index++) {
            String key = (String) itr.next();
            fileJittai[index] = (byte[]) fileMap.get(key);
        }
        taiouTempBo.setFile(fileJittai);
        // CWK2-0145 SI4 修正終了
        // ファイルの長さ設定
        taiouTempBo.setFileLength(fileLen);

        if (MHH.isDebug()) {
            MHH.debug("SComSupportAppendEntryBO(対応履歴添付処理) = " + taiouTempBo.toString());
        }

        return taiouTempBo;
    }

    /**
     * <p>[概 要] 連絡・情報配信ステータス更新処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト情報
     * @param req CS電文
     * @return 更新結果件数
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private int updateRenrakuHaishin(BusinessComponentContext context,
            MailReqBO req) throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("▲▲▲連絡情報配信更新開始");
        }

        UpdateClause updClause = new UpdateClause();
        WhereClause where = new WhereClause();
        // コネクションの取得をします。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        int iReturn = NullValueConstants.INT_NULL;

        // ヒント句の設定
        HintClause hintClauseUpd = new HintClause();
        hintClauseUpd.clear();
        hintClauseUpd.setComment(HINT_UPD);

        try {
            updClause.clear();
            where.clear();

            // 更新項目
            updClause.intColumn("A_RENRAKU_KEKA").setValue(RenrakuKekaConstants.ERROR);
            updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();

            // 更新者を登録します。個人ユーザIDが登録されていない場合はユーザIDを登録します。
            if (req.getPersonalUserId() != null && !req.getPersonalUserId().equals("")) {
                // 個人ユーザID
                updClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getPersonalUserId());
            } else if (req.getUserId() != null && !req.getUserId().equals("")) {
                // ユーザID
                updClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getUserId());
            } else {
                // どちらも取得できない場合、対応者名称を設定します。
                updClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getTaioumotoNm());
            }

            // 検索条件
            where.longColumn("A_REN_HAISN_S_ID").equal(req.getRenHaisnSId());

            // 処理実行
            iReturn = SimpleSQLExecuter.update(conn, "E_REN_HAISN_S", updClause, where, hintClauseUpd, false);

            if (MHH.isDebug()) {
                MHH.debug("▲▲▲連絡情報配信更新終了：" + iReturn);
            }

            return iReturn;

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (Exception e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] iモードかどうか確認します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0145 SI4 対応により削除。</p>
     * @param toAddress 送信先アドレスです。
     * @return iモード確認フラグ
     */
//    private boolean isImode(String toAddress) {
//        return (toAddress.indexOf(MailReqBO.IMODE_DOMAIN) != -1);
//    }

    /**
     * <p>[概 要] 警報メールURLを付加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req リクエストBO
     * @param form HTMLの形式(CWK2-0300 SI4(2) 対応により追加)
     * @return 警報メールURLを付加したHTML内容
     */
    // CWK2-0300 SI4(2) 修正開始
    //    private String getHtmlText(MailReqBO req) {
    private String getHtmlText(MailReqBO req, int form) {
    // CWK2-0300 SI4(2) 修正終了
        StringBuffer result = new StringBuffer();
        String strURL = null;
        String htmlText = null;

        // HTMLファイル内容を取得します。
        if (req.isImode()) {
            // iモードの場合です。
            // CWK2-0300 SI4(2) 修正開始
//            htmlText = req.getHtmlTextIMode();

            // テキスト形式指定の場合
            if (form == HTML_FORM_TEXT) {
                // テキスト形式用のHTML内容をセットします。
                htmlText = req.getTextFrmHtmlTextIMode();
            } else {
                // HTML形式用のHTML内容をセットします。
                htmlText = req.getHtmlTextIMode();
            }
            // CWK2-0300 SI4(2) 修正終了

        } else {
            // その他の場合です。
            htmlText = req.getHtmlText();
        }

        // HTML内容がない場合、nullを返します。
        if (htmlText == null || htmlText.equals("")) {
            return null;
        } else {
            result.append(htmlText);
        }


        // 受領確認の場合はHTMLにURLを設定します。
        if (req.getJyuryouCheck() && req.isImode()) {
            // 警報メールURLを取得します。
            strURL = getWebUrl(req);

            // CWK2-0300 SI4(2) 開始終了
            if (MHH.isDebug()) {
                MHH.debug("警報メールURL：" + strURL);
                MHH.debug("result.indexOf(MailReqBO.ALARM_MAIL_URL)：" + result.indexOf(MailReqBO.ALARM_MAIL_URL));
                MHH.debug("MailReqBO.ALARM_MAIL_URL：" + MailReqBO.ALARM_MAIL_URL.length());
            }
            // CWK2-0300 SI4(2) 追加終了

            // URLを埋め込みます。
            while (result.indexOf(MailReqBO.ALARM_MAIL_URL) != -1) {
                result.replace(result.indexOf(MailReqBO.ALARM_MAIL_URL),
                        result.indexOf(MailReqBO.ALARM_MAIL_URL) + MailReqBO.ALARM_MAIL_URL.length(),
                        strURL);
            }
        }

        // 文字が開始する前の改行を外します。
        while (result.indexOf("\n") == 0) {
            result.delete(0, 1);
        }

        return result.toString();
    }

    /**
     * <p>[概 要] 警報メールURLを付加します(監視系画面用)。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-25 対応により追加。</p>
     * @param req リクエストBO
     * @param htmlText 警報メールURLを付加するHTML内容
     * @return 警報メールURLを付加したHTML内容
     */
    private String editUrl(MailReqBO req, String htmlText) {
        StringBuffer result = new StringBuffer();
        String strURL = null;

        // HTML内容がない場合、nullを返します。
        //CW22-0258SI 修正開始
        //if (htmlText == null || htmlText.equals("")) {
        //    return null;
        //} else {
        //    result.append(htmlText);
        //}
        if (htmlText == null || htmlText.equals("")) {
            return null;
        }
        //CW22-0258SI 修正終了

        // 受領確認の場合はHTMLにURLを設定します。
        if (req.getJyuryouCheck()) {
            // 警報メールURLを取得します。
            strURL = getWebUrl(req);

            //B系警報発生状況一覧の場合、
            if ("A020700".equals(req.getGamenId()) || "A020800".equals(req.getGamenId())) {
                //URLを埋め込みます。
                //CW22-0258SI 修正開始
                //result.replace(0, 1, strURL + "\n" + "\n");
                result.append(strURL + "\n" + "\n");
                //CW22-0258SI 修正終了
            } else {
                //メール受領ヘッダ、URLタイトル、URL、メール受領フッタを埋め込みます。
                //CW22-0258SI 修正開始
                //result.replace(0, 1, "<<メール受領>>\n" + URL_TITLE + "\n" + strURL + "\n" + "\n");
                result.append("<<メール受領>>\n" + URL_TITLE + "\n" + strURL + "\n" + "\n");
                //CW22-0258SI 修正終了
            }
        }

        //CW22-0258SI 追加開始
        result.append(htmlText);
        //CW22-0258SI 追加終了

        // 文字が開始する前の改行を外します。
        while (result.indexOf("\n") == 0) {
            result.delete(0, 1);
        }

        return result.toString();
    }

    /**
     * <p>[概 要] 本文をHTMLに変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req リクエストBO
     * @return HTMLに変換された本文
     */
    private String getHtmlHonbun(MailReqBO req) {

        StringBuffer htmlText = new StringBuffer();

        htmlText.append("<html>");
        // CWK2-0053 PT2 追加開始
        htmlText.append("<head>");
        htmlText.append("<META http-equiv=\"Content-Type\" content=\"text/html; charset=UTF-8\">");
        htmlText.append("</head>");
        // CWK2-0053 PT2 追加終了
        htmlText.append("<body>");


        // 受領確認の場合はHTMLにURLを設定します。
        if (req.getJyuryouCheck()) {
            // 警報メールURLを取得します。
            String webUrl = getWebUrl(req);

            // URLを埋め込みます。
            //v2_2-25 追加開始
            //起動元画面が監視系(B系警報発生状況一覧以外)の場合、
            if (monitoringGamenFlg(req)
                    && !("A020700".equals(req.getGamenId()) || "A020800".equals(req.getGamenId()))) {
                htmlText.append("<<メール受領>><br/>");
                htmlText.append(URL_TITLE + "<br/>");
                htmlText.append("<a href=\"" + webUrl + "\">" + webUrl + "</a><br/><br/>");
            } else {
            //v2_2-25 追加終了

            // CWK2-0300SI4 修正開始
            if (req.isImode()) {
                htmlText.append("<a href=\"" + webUrl + "\">" + webUrl + "</a><br/><br/>");
            } else {
            htmlText.append("<a href=\"" + webUrl + "\">" + URL_STR + "</a><br/><br/>");
            }
            // CWK2-0300SI4 修正終了

            //v2_2-25 追加開始
            }
            //v2_2-25 追加終了
        }

        // 本文を設定します。
        htmlText.append("<p>" + replaceLineSeparator(req.getHonbun()) + "</p>");

        htmlText.append("</body>");
        htmlText.append("</html>");

        if (MHH.isDebug()) {
            MHH.debug("メール本文HTML" + htmlText.toString());
        }
        return htmlText.toString();

    }

    /**
     * <p>[概 要] 改行コードを置き換えます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param honbun 本文
     * @return 置き換え後本文
     */
    private String replaceLineSeparator(String honbun) {
        // 改行コードを置き換えます。
        Pattern objPtn = Pattern.compile("\n");
        Matcher objMch = objPtn.matcher(honbun);
        return objMch.replaceAll("<br/>");
    }

    /**
     * <p>[概 要] 警報メールURLを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req リクエストBO
     * @return 警報メールURL
     */
    private String getWebUrl(MailReqBO req) {

        // URL格納用です。
        StringBuffer strURL = new StringBuffer();
        // 保守支援WebシステムURLを設定します。
        strURL.append(getMaintenanceSupportWebUrl());
        // URL固定のパラメータを設定します。
        strURL.append(URL_PARAM);
        // 受領確認用URLのパラメータ(連絡・情報配信識別ＣＤ)を設定します。
        strURL.append(PARAM_REN_HAISN_S_ID);
        strURL.append(req.getRenHaisnSId());
        // 受領確認用URLのパラメータ(OPC識別ＣＤ)を設定します。
        strURL.append(PARAM_OPCSBT_CD);
        strURL.append(req.getOpcSbtCd());

        if (MHH.isDebug()) {
            MHH.debug("警報メールURL:" + strURL.toString());
        }

        return strURL.toString();
    }

    /**
     * <p>[概 要] 保守支援WebシステムURLを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  保守支援WebシステムURL
     */
    public String getMaintenanceSupportWebUrl() {
        return AdhocConfigMap.get(AdhocConfigMapKeys.MAINTENANCE_SUPPORT_WEB_URL);
    }

    /**
     * <p>[概 要] htmlファイルの名称を生成し返します。</p>
     * <p>[詳 細] 引数のfunctionNameがnullの場合空文字として扱い、ファイル名を生成します。
     *            例外としては扱いません。
     *            返されるファイル名形式は"functionName-yyyyMMddHHmmss.html"です｡
     *            (yyyyMMddHHmmssは現在日時 例:20050425)</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 機能名称
     * @return htmlファイル名
     */
    public static String makeHtmlFileName(String functionName) {

        // 引数チェック処理
        if (functionName == null) {
            // 引数がnullなら空文字とする
            functionName = "";
        }

        // 現在日時の文字列生成
        String dateString
            = new SimpleDateFormat(DATE_FORMAT).format(Calendar.getInstance().getTime());

        // "機能名称" + "-" + "現在日時" + ".html"の文字列を戻す
        return functionName + FILE_SEPARATOR + dateString + EXTENSION_HTML;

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
     * <p>[概 要] 対応基本登録が必要か否かを判定します。</p>
     * <p>[詳 細] 項目１～５の項目を判定する。</p>
     * <p>        １．対応基本ＩＤ</p>
     * <p>        ２．警報ＩＤ</p>
     * <p>        ３．ユーザ区分</p>
     * <p>        ４．遷移元画面ＩＤ</p>
     * <p>        ５．対応画面フラグ</p>
     * <p>        ６．対応基本初回発行フラグ</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0145 SI4 対応により追加。</p>
     * @param req メール送信登録のリクエスト情報
     * @return 登録可否（ true 或いは、 false ）
     */
    private boolean checkInsertTaiou(MailReqBO req) {

        // １．対応基本ＩＤをチェック
        // ２．警報ＩＤをチェック
        // ３．ユーザ区分をチェック（監視端末、統制措置端末、お客様監視端末）
        // ４．遷移元画面ＩＤをチェック
        // ５．対応画面フラグをチェック
        // ６．対応基本初回発行フラグ
        return req.getTaiouId() == NullValueConstants.LONG_NULL
                && req.getKeihoId() != NullValueConstants.LONG_NULL
                && (req.getUserKbnCd() == UserDivCdConstants.MONITORING_TERMINAL_USER
                        || req.getUserKbnCd() == UserDivCdConstants.REGULATION_TERMINAL_USER
                        || req.getUserKbnCd() == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER)
                && checkGamenId(req.getGamenId())
                && req.isTaiouGamenFlg()
                && req.isFirstInsertPros();
    }

    /**
     * <p>[概 要] 遷移元画面が監視系画面が判定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0145 SI4 対応により追加。</p>
     * @param gamenId 画面ＩＤ
     * @return チェック結果
     */
    private boolean checkGamenId(String gamenId) {
        int len = CHECK_GAMENID_ARRAY.length;
        for (int i = 0; i < len; i++) {
            if (CHECK_GAMENID_ARRAY[i].equals(gamenId)) {
                // 監視系画面である。
                return true;
            }
        }
        // 監視系画面でない。
        return false;
    }

    /**
     * <p>[概 要] 発生警報から対応基本情報を登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0145 SI4 対応により追加。</p>
     * @param context コンテキスト情報
     * @param mailReq メール登録リクエスト情報
     * @return 対応基本ＩＤ
     * @throws EscapeBusinessComponentException 業務ロジックに失敗した場合
     * @throws BusinessComponentException 業務ロジックに失敗した場合
     */
    private long insertTaiouBasicFromKeihoId(BusinessComponentContext context, MailReqBO mailReq)
            throws BusinessComponentException,
                    EscapeBusinessComponentException {

        // リクエスト情報の設定
        SupportBasicEntryFromKeihoReqBO taiouTourokuBO
                = new SupportBasicEntryFromKeihoReqBO(mailReq);
        // 自社名称
        taiouTourokuBO.setJisya(mailReq.getJikkouCompNm());
        // 自部門名称
        taiouTourokuBO.setJiBmn(mailReq.getJikkouBumnNm());
        // 対応者名称
        taiouTourokuBO.setTaiouNm(mailReq.getJikkouNm());
        // 発行者ブロック支店ＣＤ
        taiouTourokuBO.setHaSitenCd(mailReq.getHaSitenCd());
        // 発行者ユーザ区分ＣＤ
        taiouTourokuBO.setHaUserKbnCd(mailReq.getHaUserKbnCd());
        // 警報ＩＤ
        taiouTourokuBO.setKeihoId(mailReq.getKeihoId());
        context.put(SupportBasicEntryFromKeihoReqBO.CONTEXT_KEY, taiouTourokuBO);

        SupportBasicEntryFromKeihoBC bc = new SupportBasicEntryFromKeihoBC(context);
        bc.action();

        SupportBasicEntryFromKeihoResBO resBO
                = (SupportBasicEntryFromKeihoResBO) context.get(SupportBasicEntryFromKeihoResBO.CONTEXT_KEY);

        if (MHH.isDebug()) {
            MHH.debug("新たに発行された対応基本ＩＤ : " + resBO.getTaiouId());
        }

        return resBO.getTaiouId();
    }

    /**
     * <p>[概 要] 対応履歴情報登録のため、対応基本情報を検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0145 SI4 対応により追加。</p>
     * @param context コンテキスト情報
     * @param req リクエスト情報
     * @return 対応基本登録情報
     * @throws BusinessComponentException 業務ロジックに失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジックに失敗した場合
     */
    private SupportEntryResBO searchTaiouBasic(
            BusinessComponentContext context, MailReqBO req)
                throws BusinessComponentException, EscapeBusinessComponentException {
        // 対応基本情報を検索する。
        // 画面から渡ってきた対応基本ＩＤ、
        // 発行した対応基本が存在する（この場合はある）かを判定する。
        //対応基本IDより対応基本情報を取得します。
        SupportEntryReqBO entryReqBo = new SupportEntryReqBO();

        //対応情報要求種別CD
        entryReqBo.setReqSbtCd(SupportInfoReqSbtCdConstants.INSERT_R);
        //対応基本ID
        entryReqBo.setTaiouId(req.getTaiouId());
        context.put(ICsMessage.REQUEST_MESSAGE_KEY, entryReqBo);
        //共通情報を呼び出します。
        SComSupportEntryInitBC sbc = new SComSupportEntryInitBC(context);
        sbc.action();

        //共通クラスからの返却値を取得します。
        SupportEntryResBO entryResBo = (SupportEntryResBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
        return entryResBo;
    }

    /**
     * <p>[概 要] 起動元画面が監視系であるかの判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-25 対応により追加。</p>
     * @param req リクエスト情報
     * @return チェック結果
     */
    private boolean monitoringGamenFlg(MailReqBO req) {

        String gamenId = req.getGamenId();
        // 起動元画面が監視系であるか判定
        if (gamenId != null
                && (gamenId.equals("A010200")           // A010200 警報確認詳細
                        || gamenId.equals("A020100")    // A020100 故障発生状況一覧
                        || gamenId.equals("A020200")    // A020200 故障発生状況一覧（フィルタ）
                        || gamenId.equals("A020500")    // A020500 通信異常発生状況一覧
                        || gamenId.equals("A020600")    // A020600 通信異常発生状況一覧（フィルタ）
                        || gamenId.equals("A020700")    // A020700 B系警報発生状況一覧
                        || gamenId.equals("A020800")    // A020800 B系警報発生状況一覧（フィルタ）
                        //v2_2-18 修正開始
                        //|| gamenId.equals("A021200"))    // A021200 ビル状況詳細
                        || gamenId.equals("A021200")    // A021200 ビル状況詳細
                        || gamenId.equals("A280100"))   // A280100 停電監視表示
                        //v2_2-18 修正終了
        ) {
            return true;
        }
        return false;
    }
}

/*
 * $Log: MailEntryBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */