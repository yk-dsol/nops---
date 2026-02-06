package jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.faxcontact;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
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
import jp.co.ntt_f.ops.message.cs.support.supportcontact.faxcontact.FaxReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.faxcontact.FaxResBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.common.SupportBasicEntryFromKeihoBC;
import jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.common.SupportBasicEntryFromKeihoReqBO;
import jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.common.SupportBasicEntryFromKeihoResBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] FAX送信情報の登録を行うビジネスコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/29 CWK2-0145 SI4</p>
 * <p>        2006/05/03 CWK2-0194 SI4</p>
 * <p>        2006/05/11 CWK2-0145 SI4</p>
 * <p>        2007/02/16 v2_2-18 変更。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田尻 秀信 初版
 * @author 2006/04/29 武正 貴嗣 CWK2-0145 SI4 対応
 * @author 2006/05/03 森 美也子 CWK2-0194 SI4 対応
 * @author 2006/05/11 辻本 雅章 CWK2-0145 SI4 対応
 * @author 2997/02/16 松島 寿   v2_2-18 変更
 */
public class FaxEntryBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FaxEntryBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "FAX情報登録ビジネスコンポーネントクラス";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "FaxEntryBC";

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
     * 対応履歴登録時の対応内容です。
     */
    private static final String TAIOU_NAIYO = "手動情報配信";

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHintComment("FaxEntryBC");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(FaxEntryBC.class);

    // CWK2-0145 SI4 修正開始
    /**
     * 対応基本登録を行うか否かを判定する画面ＩＤです。
     * (警報確認詳細)、(故障発生状況一覧)、(故障発生状況一覧(フィルタ))
     * (停電発生状況一覧)、(停電発生状況一覧(フィルタ))、(通信異常発生状況一覧)
     * (通信異常発生状況一覧(フィルタ))、(B系警報発生状況一覧)、(B系警報発生状況一覧(フィルタ))
     * (ビル状況詳細)
     */
    private static final String[] CHECK_GAMENID_ARRAY = {
            // v2_2-18 変更開始
            //"A010200", "A020100", "A020200", "A020300", "A020400", "A020500"
            "A010200", "A020100", "A020200", "A280100", "A020500"
            // v2_2-18 変更終了
            , "A020600", "A020700", "A020800", "A021200"};
    // CWK2-0145 SI4 修正終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public FaxEntryBC(BusinessComponentContext context) {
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
//        FaxReqBO req = (FaxReqBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
//        //レスポンスBOです。
//        FaxResBO res = new FaxResBO(req);
//
//        //開始ログを出力する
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
//        //ビルが設定されている場合は、ビル数分登録処理を行います。
//        if (req.getBillList() != null && req.getBillList().size() > 0) {
//            //ビルの件数を取得します。
//            int billCount = req.getBillList().size();
//            //ビルのリストを作成します。
//            ArrayList billList = (ArrayList)req.getBillList();
//
//            for (int i = 0; i < billCount; i++) {
//
//                //ビルの情報を取得します。
//                HashMap billMap = (HashMap)billList.get(i);
//                //ビルの対応基本IDを設定します。
//                if (billMap.get(FaxReqBO.TAIOU_ID) != null) {
//                    req.setTaiouId(Long.parseLong((String)billMap.get(FaxReqBO.TAIOU_ID)));
//                } else {
//                    req.setTaiouId(NullValueConstants.LONG_NULL);
//                }
//                //ビルの警報IDを設定します。
//                if (billMap.get(FaxReqBO.KEIHO_ID) != null) {
//                    req.setKeihoId(Long.parseLong((String)billMap.get(FaxReqBO.KEIHO_ID)));
//                } else {
//                    req.setKeihoId(NullValueConstants.LONG_NULL);
//                }
//
//                //対応基本有無判断処理のリクエストBOの値を設定します。
//                taiouUmuBo = getSupportBasicCheckReqForEPC(req);
//                //コンテキストに登録します。
//                context.put(ICsMessage.REQUEST_MESSAGE_KEY, taiouUmuBo);
//                //対応基本有無判断処理のインスタンスを生成します。
//                SComSupportBasicCheckBC taiouUmuBc = new SComSupportBasicCheckBC(context);
//                //対応基本有無判断処理を実行します。
//                taiouUmuBc.action();
//
//                //共通クラスからの返却値を取得します。
//                taiouUmuBo = (SComSupportBasicCheckBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
//                //対応基本IDが設定されていない場合は、返却値より対応基本IDを取得して設定します。
//                if (req.getTaiouId() == NullValueConstants.LONG_NULL
//                        && taiouUmuBo != null && taiouUmuBo.getTaiouId() != NullValueConstants.LONG_NULL) {
//                    req.setTaiouId(taiouUmuBo.getTaiouId());
//                    if (MHH.isDebug()) {
//                        MHH.debug(FUNCTION_NAME + ":対応基本有無判断処理からの戻り値(対応基本ID) = " + taiouUmuBo.getTaiouId());
//                    }
//                }
//                //情報配信処理のリクエストBOの値を設定します。
//                haisinBo = getHistoryAndDispEntryReq(req);
//                //コンテキストに登録します。
//                context.put(ICsMessage.REQUEST_MESSAGE_KEY, haisinBo);
//                //(共通クラス）情報配信処理を呼び出します。
//                SComPublishHistoryAndDispEntryBC haisinBc = new SComPublishHistoryAndDispEntryBC(context);
//                haisinBc.action();
//                //共通クラスからの返却値を取得します。
//                haisinBo = (SComPublishHistoryAndDispEntryBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
//                //連絡･情報配信履歴IDを格納します。
//                renHaisnSId = Long.parseLong(haisinBo.getRenrakuJyouhouHaisinRID());
//                //戻り値に設定します。
//                req.setRenHaisnSId(renHaisnSId);
//
//                if (MHH.isDebug()) {
//                    MHH.debug(FUNCTION_NAME + ":情報配信処理からの戻り値(連絡･情報配信履歴ID) = " + renHaisnSId);
//                }
//                //FAX送信処理は１回のみ行います。
//                if (i == 0) {
//                    //FAX送信処理を行います。
//                    try {
//                        // コンテキストに登録します。
//                        context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);
//                        // FAX送信処理を呼び出します。
//                        FaxSendBC faxSendBc = new FaxSendBC(context);
//                        faxSendBc.action();
//                        //連絡結果「正常」を設定します。
//                        renrakuKeka = RenrakuKekaConstants.SUCCESS;
//                    } catch (EscapeBusinessComponentException e) {
//                        //連絡結果「異常」を設定します。
//                        renrakuKeka = RenrakuKekaConstants.ERROR;
//                    }
//                }
//
//                //連絡結果が「異常」の場合、連絡・情報配信テーブルの連絡結果を更新します。
//                if (renrakuKeka == RenrakuKekaConstants.ERROR) {
//                    updateRenrakuHaishin(context, req);
//                }
//
//                //対応履歴IDをクリアします。
//                taiouRid = NullValueConstants.LONG_NULL;
//                //連絡結果が「正常」の場合のみ対応基本履歴登録処理を行います。
//                if (req.getTaiouId() != NullValueConstants.LONG_NULL
//                        && renrakuKeka == RenrakuKekaConstants.SUCCESS) {
//                    //対応基本IDより対応基本情報を取得します。
//                    SupportEntryReqBO entryReqBo = new SupportEntryReqBO();
//                    //対応情報要求種別CDを設定します。
//                    entryReqBo.setReqSbtCd(SupportInfoReqSbtCdConstants.INSERT_R);
//                    //対応基本IDを設定します。
//                    entryReqBo.setTaiouId(req.getTaiouId());
//                    //コンテキストに登録します。
//                    context.put(ICsMessage.REQUEST_MESSAGE_KEY, entryReqBo);
//                    //共通情報を呼び出します。
//                    SComSupportEntryInitBC sbc = new SComSupportEntryInitBC(context);
//                    sbc.action();
//                    //共通クラスからの返却値を取得します。
//                    SupportEntryResBO entryResBo = (SupportEntryResBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
//
//                    // CWK2-0145SI4 修正開始
//                    // 返却値が存在しない場合(BusinessComponentExceptionの場合はcatch処理に移ります)
//                    if (ProcessResultConstants.ERROR.equals(entryResBo.getProcessResult())) {
//                        res.setProcessResult(entryResBo.getProcessResult());
//                        res.setDialogMessage(entryResBo.getDialogMessage());
//                        res.setDialogMessageId(entryResBo.getDialogMessageId());
//                        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
//                        return;
//                    }
//                    // CWK2-0145SI4 修正終了
//                    // 各履歴IDを設定します。
//                    SComSupportBasicEntryBO historyBo = getSupportBasicEntryBO(conn, req, entryResBo);
//
//                    //対応基本履歴のリクエストBOの値を設定します。
//                    taiouREntryBo = getSupportBasicEntryReq(req, historyBo);
//                    //コンテキストに登録します。
//                    context.put(ICsMessage.REQUEST_MESSAGE_KEY, taiouREntryBo);
//                    //(共通クラス）対応履歴処理を呼び出します。
//                    SComSupportHistoryEntryBC taiouREntryBc = new SComSupportHistoryEntryBC(context);
//                    taiouREntryBc.action();
//
//                    //共通クラスからの返却値を取得します。
//                    taiouREntryBo = (SComSupportBasicEntryBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
//                    //対応履歴IDを格納します。
//                    taiouRid = taiouREntryBo.getTaiouRId();
//                    if (MHH.isDebug()) {
//                        MHH.debug(FUNCTION_NAME + ":対応基本履歴処理からの戻り値(対応履歴ID) = " + taiouRid);
//                    }
//
//                    //対応履歴登録の結果をレスポンスに設定します。
//                    res.addHistoryDataBoList(historyBo);
//                }
//
//                //対応履歴添付処理のリクエストBOの値を設定します。
//                taiouTempBo = getSupportAppendEntryReq(req, taiouRid, renHaisnSId);
//                //コンテキストに登録します。
//                context.put(ICsMessage.REQUEST_MESSAGE_KEY, taiouTempBo);
//                //(共通クラス）対応履歴添付処理を呼び出します。
//                SComSupportAppendEntryBC taiouTempBc = new SComSupportAppendEntryBC(context);
//                taiouTempBc.action();
//            }
//        } else {
//        //その他の場合は、１件のみ登録します。
//            //対応基本有無判断処理のリクエストBOの値を設定します。
//            taiouUmuBo = getSupportBasicCheckReq(req);
//            //コンテキストに登録します。
//            context.put(ICsMessage.REQUEST_MESSAGE_KEY, taiouUmuBo);
//            //対応基本有無判断処理のインスタンスを生成します。
//            SComSupportBasicCheckBC taiouUmuBc = new SComSupportBasicCheckBC(context);
//            //対応基本有無判断処理を実行します。
//            taiouUmuBc.action();
//
//            //共通クラスからの返却値を取得します。
//            taiouUmuBo = (SComSupportBasicCheckBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
//            //対応基本IDが設定されていない場合は、返却値より対応基本IDを取得して設定します。
//            if (req.getTaiouId() == NullValueConstants.LONG_NULL
//                    && taiouUmuBo != null && taiouUmuBo.getTaiouId() != NullValueConstants.LONG_NULL) {
//                req.setTaiouId(taiouUmuBo.getTaiouId());
//                if (MHH.isDebug()) {
//                    MHH.debug(FUNCTION_NAME + ":対応基本有無判断処理からの戻り値(対応基本ID) = " + taiouUmuBo.getTaiouId());
//                }
//            }
//
//            //情報配信処理のリクエストBOの値を設定します。
//            haisinBo = getHistoryAndDispEntryReq(req);
//            //コンテキストに登録します。
//            context.put(ICsMessage.REQUEST_MESSAGE_KEY, haisinBo);
//            //(共通クラス）情報配信処理を呼び出します。
//            SComPublishHistoryAndDispEntryBC haisinBc = new SComPublishHistoryAndDispEntryBC(context);
//            haisinBc.action();
//            //共通クラスからの返却値を取得します。
//            haisinBo = (SComPublishHistoryAndDispEntryBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
//            //連絡･情報配信履歴IDを格納します。
//            renHaisnSId = Long.parseLong(haisinBo.getRenrakuJyouhouHaisinRID());
//            //戻り値に設定します。
//            req.setRenHaisnSId(renHaisnSId);
//
//            if (MHH.isDebug()) {
//                MHH.debug(FUNCTION_NAME + ":情報配信処理からの戻り値(連絡･情報配信履歴ID) = " + renHaisnSId);
//            }
//
//            //FAX送信処理を行います。
//            try {
//                // コンテキストに登録します。
//                context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);
//
//                // FAX送信処理を呼び出します。
//                FaxSendBC faxSendBc = new FaxSendBC(context);
//                faxSendBc.action();
//
//                //連絡結果「正常」を設定します。
//                renrakuKeka = RenrakuKekaConstants.SUCCESS;
//            } catch (EscapeBusinessComponentException e) {
//                //連絡結果「異常」を設定します。
//                renrakuKeka = RenrakuKekaConstants.ERROR;
//            }
//
//            //連絡結果が「異常」の場合、連絡・情報配信テーブルの連絡結果を更新します。
//            if (renrakuKeka == RenrakuKekaConstants.ERROR) {
//                updateRenrakuHaishin(context, req);
//            }
//
//            //連絡結果が「正常」の場合のみ対応基本履歴登録処理を行います。
//            if (req.getTaiouId() != NullValueConstants.LONG_NULL
//                    && renrakuKeka == RenrakuKekaConstants.SUCCESS) {
//                //対応基本IDより対応基本情報を取得します。
//                SupportEntryReqBO entryReqBo = new SupportEntryReqBO();
//                //対応情報要求種別CDを設定します。
//                entryReqBo.setReqSbtCd(SupportInfoReqSbtCdConstants.INSERT_R);
//                //対応基本IDを設定します。
//                entryReqBo.setTaiouId(req.getTaiouId());
//                //コンテキストに登録します。
//                context.put(ICsMessage.REQUEST_MESSAGE_KEY, entryReqBo);
//                //共通情報を呼び出します。
//                SComSupportEntryInitBC sbc = new SComSupportEntryInitBC(context);
//                sbc.action();
//                //共通クラスからの返却値を取得します。
//                SupportEntryResBO entryResBo = (SupportEntryResBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
//
//                // CWK2-0145SI4 修正開始
//                // 返却値が存在しない場合(BusinessComponentExceptionの場合はcatch処理に移ります)
//                if (ProcessResultConstants.ERROR.equals(entryResBo.getProcessResult())) {
//                    res.setProcessResult(entryResBo.getProcessResult());
//                    res.setDialogMessage(entryResBo.getDialogMessage());
//                    res.setDialogMessageId(entryResBo.getDialogMessageId());
//                    context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
//                    return;
//                }
//                // CWK2-0145SI4 修正終了
//                // 各履歴IDを設定します。
//                SComSupportBasicEntryBO historyBo = getSupportBasicEntryBO(conn, req, entryResBo);
//
//                //対応基本履歴のリクエストBOの値を設定します。
//                taiouREntryBo = getSupportBasicEntryReq(req, historyBo);
//                //コンテキストに登録します。
//                context.put(ICsMessage.REQUEST_MESSAGE_KEY, taiouREntryBo);
//                //(共通クラス）対応履歴処理を呼び出します。
//                SComSupportHistoryEntryBC taiouREntryBc = new SComSupportHistoryEntryBC(context);
//                taiouREntryBc.action();
//
//                //共通クラスからの返却値を取得します。
//                taiouREntryBo = (SComSupportBasicEntryBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
//                //対応履歴IDを格納します。
//                taiouRid = taiouREntryBo.getTaiouRId();
//                if (MHH.isDebug()) {
//                    MHH.debug(FUNCTION_NAME + ":対応基本履歴処理からの戻り値(対応履歴ID) = " + taiouRid);
//                }
//
//                //対応履歴登録の結果をレスポンスに設定します。
//                res.addHistoryDataBoList(historyBo);
//            }
//
//            //対応履歴添付処理のリクエストBOの値を設定します。
//            taiouTempBo = getSupportAppendEntryReq(req, taiouRid, renHaisnSId);
//            //コンテキストに登録します。
//            context.put(ICsMessage.REQUEST_MESSAGE_KEY, taiouTempBo);
//            //(共通クラス）対応履歴添付処理を呼び出します。
//            SComSupportAppendEntryBC taiouTempBc = new SComSupportAppendEntryBC(context);
//            taiouTempBc.action();
//        }
//
//        //レスポンスBOに正常終了を設定します。
//        res.setProcessResult(ProcessResultConstants.NORMAL);
//
//        //コンテキストに登録します。
//        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);

        // ＦＡＸ登録リクエスト情報
        FaxReqBO req = (FaxReqBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // ユーザーID格納用です。
        String userId = req.getUserId();

        // コネクション
        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

        // 開始ログを出力する
        writeLog(context, FUNCTION_NAME, START_MESSAGE, CLASS_NAME, userId);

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

        // 【連絡情報配信履歴登録処理】
        long renHaisnSId = insertRenHaisn(context, req);
        // リクエスト情報に連絡情報配信履歴ＩＤを設定する。
        req.setRenHaisnSId(renHaisnSId);
        // 発行される対応履歴ＩＤを保持
        long taiouRId = NullValueConstants.LONG_NULL;

        // 【対応履歴登録処理】
        // ＦＡＸ連絡の結果が成功の場合、対応履歴を登録します。
        // ※追加条件：対応基本が発行済みであること
        if (req.getRenrakuResut() == RenrakuKekaConstants.SUCCESS
                    && req.getTaiouId() != NullValueConstants.LONG_NULL) {

            // 各履歴ID
            SComSupportBasicEntryBO historyBo = getSupportBasicEntryBO(conn, req, entryResBo);

            //対応基本履歴のリクエストBOの値
            SComSupportBasicEntryBO taiouREntryBo = getSupportBasicEntryReq(req, historyBo);
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, taiouREntryBo);
            //(共通クラス）対応履歴処理を呼び出します。
            SComSupportHistoryEntryBC taiouREntryBc = new SComSupportHistoryEntryBC(context);
            taiouREntryBc.action();

            //共通クラスからの返却値を取得します。
            taiouREntryBo = (SComSupportBasicEntryBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
            //対応履歴IDを格納します。
            taiouRId = taiouREntryBo.getTaiouRId();

            if (MHH.isDebug()) {
                MHH.debug(FUNCTION_NAME + ":対応基本履歴処理からの戻り値(対応履歴ID) = " + taiouRId);
            }
        }

        //対応履歴添付処理のリクエストBOの値を設定します。
        SComSupportAppendEntryBO taiouTempBo = getSupportAppendEntryReq(req, taiouRId, renHaisnSId);
        //コンテキストに登録します。
        context.put(ICsMessage.REQUEST_MESSAGE_KEY, taiouTempBo);
        //(共通クラス）対応履歴添付処理を呼び出します。
        SComSupportAppendEntryBC taiouTempBc = new SComSupportAppendEntryBC(context);
        taiouTempBc.action();

        // レスポンスの編集
        FaxResBO res = new FaxResBO(req);
        // 処理結果正常
        res.setProcessResult(ProcessResultConstants.NORMAL);
        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
        // CWK2-0145 SI4 修正終了

        //終了ログを出力する
        writeLog(context, FUNCTION_NAME, END_MESSAGE, CLASS_NAME, userId);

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
            BusinessComponentContext context, FaxReqBO req)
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
     * <p>[概 要] 発生警報から対応基本情報を登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0145 SI4 対応により追加。</p>
     * @param context コンテキスト情報
     * @param faxReq ＦＡＸ登録リクエスト情報
     * @return 対応基本ＩＤ
     * @throws EscapeBusinessComponentException 業務ロジックに失敗した場合
     * @throws BusinessComponentException 業務ロジックに失敗した場合
     */
    private long insertTaiouBasicFromKeihoId(BusinessComponentContext context, FaxReqBO faxReq)
            throws BusinessComponentException,
                    EscapeBusinessComponentException {

        // リクエスト情報の設定
        SupportBasicEntryFromKeihoReqBO taiouTourokuBO
                = new SupportBasicEntryFromKeihoReqBO(faxReq);
        // 自社名称
        taiouTourokuBO.setJisya(faxReq.getJikkouCompNm());
        // 自部門名称
        taiouTourokuBO.setJiBmn(faxReq.getJikkouBumnNm());
        // 対応者名称
        taiouTourokuBO.setTaiouNm(faxReq.getJikkouNm());
        // 発行者ブロック支店ＣＤ
        taiouTourokuBO.setHaSitenCd(faxReq.getHaSitenCd());
        // 発行者ユーザ区分ＣＤ
        taiouTourokuBO.setHaUserKbnCd(faxReq.getHaUserKbnCd());
        // 警報ＩＤ
        taiouTourokuBO.setKeihoId(faxReq.getKeihoId());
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
     * <p>[概 要] 連絡情報配信履歴登録を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0145 SI4 対応により追加。</p>
     * @param context コンテキスト情報
     * @param req ＦＡＸ登録情報
     * @return 連絡情報配信履歴ＩＤ
     * @throws BusinessComponentException 業務ロジックに失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジックに失敗した場合
     */
    private long insertRenHaisn(
            BusinessComponentContext context, FaxReqBO req)
                throws BusinessComponentException, EscapeBusinessComponentException {

        SComPublishHistoryAndDispEntryBO haisinBo = getHistoryAndDispEntryReq(req);
        context.put(ICsMessage.REQUEST_MESSAGE_KEY, haisinBo);

        // 情報配信処理(共通クラス）
        SComPublishHistoryAndDispEntryBC haisinBc = new SComPublishHistoryAndDispEntryBC(context);
        haisinBc.action();

        //共通クラスからの返却値を取得します。
        haisinBo = (SComPublishHistoryAndDispEntryBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        //連絡･情報配信履歴IDを格納します。
        long renHaisnSId = Long.parseLong(haisinBo.getRenrakuJyouhouHaisinRID());

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + ":情報配信処理からの戻り値(連絡･情報配信履歴ID) = " + renHaisnSId);
        }

        return renHaisnSId;
    }

    /**
     * <p>[概 要] 対応基本登録が必要か否かを判定します。</p>
     * <p>[詳 細] 項目１～５の項目を判定する。</p>
     * <p>        １．対応基本ＩＤ</p>
     * <p>        ２．警報ＩＤ</p>
     * <p>        ３．ユーザ区分</p>
     * <p>        ４．遷移元画面ＩＤ</p>
     * <p>        ５．対応画面フラグ</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0145 SI4 対応により追加。</p>
     * @param req ＦＡＸ送信登録のリクエスト情報
     * @return 登録可否（ true 或いは、 false ）
     */
    private boolean checkInsertTaiou(FaxReqBO req) {

        // １．対応基本ＩＤをチェック
        // ２．警報ＩＤをチェック
        // ３．ユーザ区分をチェック（監視端末、統制措置端末、お客様監視端末）
        // ４．遷移元画面ＩＤをチェック
        // ５．対応画面フラグをチェック
        return req.getTaiouId() == NullValueConstants.LONG_NULL
                && req.getKeihoId() != NullValueConstants.LONG_NULL
                && (req.getUserKbnCd() == UserDivCdConstants.MONITORING_TERMINAL_USER
                        || req.getUserKbnCd() == UserDivCdConstants.REGULATION_TERMINAL_USER
                        || req.getUserKbnCd() == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER)
                && checkGamenId(req.getGamenId())
                && req.isTaiouGamenFlg();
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
     * <p>[概 要] 対応基本有無判断処理のリクエストBOを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0145 SI4 対応により削除。</p>
     * @param req CS電文
     * @return 共通クラス用のBO
     */
//    private SComSupportBasicCheckBO getSupportBasicCheckReqForEPC(FaxReqBO req) {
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
//        //連絡手段(２:ＦＡＸ)を設定します。
//        taiouUmuBo.setRenrakusCd(RenrakusCdConstants.FAX);
//        //連絡結果(０：正常)を設定します。
//        taiouUmuBo.setRenrakuKeka(RenrakuKekaConstants.SUCCESS);
//        //対応元担当者名称を設定します。
//        taiouUmuBo.setTaioumotoNm(req.getTaioumotoNm());
//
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
     * <p>[履 歴] CWK2-0145 SI4 対応により削除。</p>
     * @param req CS電文
     * @return 共通クラス用のBO
     */
//    public SComSupportBasicCheckBO getSupportBasicCheckReq(FaxReqBO req) {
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
//        //連絡手段(２:ＦＡＸ)を設定します。
//        taiouUmuBo.setRenrakusCd(RenrakusCdConstants.FAX);
//        //連絡結果(０：正常)を設定します。
//        taiouUmuBo.setRenrakuKeka(RenrakuKekaConstants.SUCCESS);
//        //対応元担当者名称を設定します。
//        taiouUmuBo.setTaioumotoNm(req.getTaioumotoNm());
//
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
    public SComPublishHistoryAndDispEntryBO getHistoryAndDispEntryReq(FaxReqBO req) {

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
        //送信手段CD(２:ＦＡＸ)を設定します。
        scomCEPReqBo.setSousinCD(SoshinCdConstants.FAX);
        //連絡先(FAX番号)を設定します。
        scomCEPReqBo.setRenrakusaki(req.getFaxNum());

        //連絡内容(記事)を設定します。
        scomCEPReqBo.setRenrakuNaiyou(req.getKiji());
        //連絡結果(０：正常)を設定します。
        // CWK2-0145 SI4 修正開始
//        scomCEPReqBo.setRenrakuKekka(RenrakuKekaConstants.SUCCESS);
        scomCEPReqBo.setRenrakuKekka(req.getRenrakuResut());
        // CWK2-0145 SI4 修正終了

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
            FaxReqBO req, SupportEntryResBO entryReqBo) throws BusinessComponentException {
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
     * @return 対応履歴登録用のBO
     */
    public SComSupportBasicEntryBO getSupportBasicEntryReq(
            FaxReqBO req, SComSupportBasicEntryBO historyBo) {

        //対応基本IDを設定します。
        historyBo.setTaiouId(req.getTaiouId());
        //警報IDを設定します。
        historyBo.setKeihoId(req.getKeihoId());

        //対応履歴登録項目です。
        //対応区分（７：情報配信）を設定します。
        historyBo.setTaiouKbn(TaiouKbnConstants.INFO_PUBLISH);
        //連絡手段(２:ＦＡＸ)を設定します。
        historyBo.setRenrakuSCd(RenrakusCdConstants.FAX);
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
        historyBo.setAudiTel(req.getFaxNum());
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
        historyBo.setUserId(req.getUserId());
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
     * @param req CS電文
     * @param taiouRid 対応履歴ID
     * @param renHaisnSId 連絡配信履歴ID
     * @return 共通クラス用のBO
     */
    public SComSupportAppendEntryBO getSupportAppendEntryReq(FaxReqBO req, long taiouRid, long renHaisnSId) {
        //対応履歴添付処理のインスタンスを生成します。
        SComSupportAppendEntryBO taiouTempBo = new SComSupportAppendEntryBO(req);

        //対応履歴IDを設定します。
        taiouTempBo.setTaiouRID(new Long(taiouRid));
        //連絡配信履歴IDを設定します。
        taiouTempBo.setRenrakuJyouhouHaisinRID(String.valueOf(renHaisnSId));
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
     * <p>[概 要] 連絡・情報配信ステータス更新処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0145 SI4 対応により削除。</p>
     * @param context コンテキスト情報
     * @param req CS電文
     * @return 更新結果件数
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
//    private int updateRenrakuHaishin(BusinessComponentContext context,
//            FaxReqBO req) throws BusinessComponentException {
//
//        if (MHH.isDebug()) {
//            MHH.debug("▲▲▲連絡情報配信更新開始");
//        }
//
//        UpdateClause updClause = new UpdateClause();
//        WhereClause where = new WhereClause();
//        // コネクションの取得をします。
//        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
//        int iReturn = NullValueConstants.INT_NULL;
//
//        // ヒント句の設定
//        HintClause hintClauseUpd = new HintClause();
//        hintClauseUpd.clear();
//        hintClauseUpd.setComment(HINT_UPD);
//
//        try {
//            updClause.clear();
//            where.clear();
//
//            // 更新項目
//            updClause.intColumn("A_RENRAKU_KEKA").setValue(RenrakuKekaConstants.ERROR);
//            updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
//
//            // 更新者を登録します。個人ユーザIDが登録されていない場合はユーザIDを登録します。
//            if (req.getPersonalUserId() != null && !req.getPersonalUserId().equals("")) {
//                // 個人ユーザID
//                updClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getPersonalUserId());
//            } else if (req.getUserId() != null && !req.getUserId().equals("")) {
//                // ユーザID
//                updClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getUserId());
//            } else {
//                // どちらも取得できない場合、対応者名称を設定します。
//                updClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getTaioumotoNm());
//            }
//
//            // 検索条件
//            where.longColumn("A_REN_HAISN_S_ID").equal(req.getRenHaisnSId());
//
//            // 処理実行
//            iReturn = SimpleSQLExecuter.update(conn, "E_REN_HAISN_S", updClause, where, hintClauseUpd, false);
//
//            if (MHH.isDebug()) {
//                MHH.debug("▲▲▲連絡情報配信更新終了：" + iReturn);
//            }
//
//            return iReturn;
//
//        } catch (SQLException e) {
//            throw new BusinessComponentException(e.getMessage(), e);
//        } catch (Exception e) {
//            throw new BusinessComponentException(e.getMessage(), e);
//        }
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
 * $Log: FaxEntryBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */