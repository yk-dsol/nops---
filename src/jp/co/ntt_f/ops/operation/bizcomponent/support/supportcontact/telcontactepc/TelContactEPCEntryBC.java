package jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.telcontactepc;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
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
import jp.co.ntt_f.ops.common.constants.SupportRenrakuKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouKbnConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.cs.support.common.SComSupportBasicEntryBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryResBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.telcontactepc.TelContactEPCDataBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.telcontactepc.TelContactEPCReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.telcontactepc.TelContactEPCResBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.common.SupportBasicEntryFromKeihoBC;
import jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.common.SupportBasicEntryFromKeihoReqBO;
import jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.common.SupportBasicEntryFromKeihoResBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 電話登録処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/02/21 CWK2-0089 SI3 対応。</p>
 * <p>        2006/03/24 CWK2-0321 PT  対応。</p>
 * <p>        2006/05/03 CWK2-0194 SI4 対応。</p>
 * <p>        2006/05/20 CWK2-0145 SI4 対応。</p>
 * <p>        2007/02/16 v2_2-18 変更。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 柳 立川 初版
 * @author 2006/02/21 武正 貴嗣 CWK2-0089 SI3
 * @author 2006/03/24 辻本 雅章 CWK2-0321PT 故障対応
 * @author 2006/05/03 森 美也子 CWK2-0194 SI4 対応
 * @author 2006/05/20 辻本 雅章 CWK2-0145 SI4 対応
 * @author 2007/02/16 松島 寿   v2_2-18
 */
public class TelContactEPCEntryBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TelContactEPCEntryBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "電話登録処理BC";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "TelContactEPCEntryBC";

    /**
     * 開始ログのメッセージ ID です。
     */
    private static final String START_MESSAGE = "LZ00106";

    /**
     * 終了ログのメッセージ ID です。
     */
    private static final String END_MESSAGE = "LZ00107";

    // CWK2-0145 SI4 削除開始
//    /**
//     * システム異常ログのメッセージ ID です。
//     */
//    private static final String SYSTEM_ERROR = "LZ00104";
//
//    /**
//     * SQLエラーメッセージIDです。
//     */
//    private static final String SQL_ERROR = "CZ00101";
//
//    /**
//     * 排他エラーメッセージIDです。
//     */
//    private static final String LOCK_ERROR = "CZ00120";
    // CWK2-0145 SI4 削除終了

    // CWK2-0321PT 削除開始
//    /**
//     * 対応履歴登録時の対応内容です。
//     */
//    private static final String TAIOU_NAIYO = "手動情報配信";
    // CWK2-0321PT 削除終了

    // CWK2-0145 SI4 削除開始
    /**
     * 汎用マスタのNG要因のキーです
     */
//    private static final String HANYOU_ID_NG_YOUIN = "003012";
//
//    /**
//     * NG要因のコードを取得するキーです。
//     */
//    private static final String A_CODE_PROP_KEY = "A_CODE_PROP";
//
//    /**
//     * NG要因の名称を取得するキーです。
//     */
//    private static final String A_CODE_PROP_NM_KEY = "A_CODE_PROP_NM";
//
//    /**
//     * NG要因「話中」です。
//     */
//    private static final String NG_YOUIN_1 = "1";
//
//    /**
//     * NG要因「不出」です。
//     */
//    private static final String NG_YOUIN_2 = "2";
//
//    /**
//     * ヒント句 (SELECT) です。
//     */
//    private static final String HINT_SEL = DBUtil.createSelHintComment(CLASS_NAME);
    // CWK2-0145 SI4 削除終了

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(TelContactEPCEntryBC.class);

    /**
     * ヒント句 (BL_MONITOR_OFF) です。
     */
    private static final String HINT = DBUtil.createUpdHintComment("TelContactEPCEntryBC");

    // CWK2-0145 SI4 修正開始
    /**
     * 対応基本登録を行うか否かを判定する画面ＩＤです。
     * (警報確認詳細)、(故障発生状況一覧)、(故障発生状況一覧(フィルタ))
     * (停電監視)、(通信異常発生状況一覧)
     * (通信異常発生状況一覧(フィルタ))、(B系警報発生状況一覧)、(B系警報発生状況一覧(フィルタ))
     * (ビル状況詳細)
     */
    private static final String[] CHECK_GAMENID_ARRAY = {
            // v2_2-18 変更開始
            //"A010200", "A020100", "A020200", "A020300", "A020400", "A020500"
            "A010200", "A020100", "A020200", "A280100", "A020500"
            // v2_2-18 変更開始
            , "A020600", "A020700", "A020800", "A021200"};
    // CWK2-0145 SI4 修正終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public TelContactEPCEntryBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * CWK2-0089 SI3により修正 OPT.CIO-1
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {
        // CWK2-0145 SI4 修正開始
//        // ユーザーID格納用です。
//        String userId = "";
//
//        // データコネクション
//        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
//        // リクエストBOです。
//        TelContactEPCReqBO req = (TelContactEPCReqBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
//        // レスポンスBOです。
//        TelContactEPCResBO res = new TelContactEPCResBO(req);
//
//        //開始ログを出力する
//        writeLog(context, FUNCTION_NAME, START_MESSAGE, CLASS_NAME, userId);
//
//        //共通部品用リクエストBO(対応基本有無判断処理)です。
//        SComSupportBasicCheckBO taiouUmuBo = null;
//        // 共通部品用リクエストBO(情報配信履歴)です。
//        SComPublishHistoryAndDispEntryBO haisinBo = null;
//        // 共通部品用リクエストBO(対応履歴)です。
//        SComSupportBasicEntryBO taiouREntryBo = null;
//
//        //連絡･情報配信履歴IDです。
//        long renHaisnSId = NullValueConstants.LONG_NULL;
//        //対応履歴IDです。
//        long taiouRid = NullValueConstants.LONG_NULL;
//
//        int count = req.getTelContactEntryList().size();
//
//        // CWK2-0089 SI3 修正開始
//        try {
//        // CWK2-0089 SI3 修正終了
//            for (int i = 0; i < count; i++) {
//
//                TelContactEPCDataBO dataBO = (TelContactEPCDataBO) req
//                        .getTelContactEntryList().get(i);
//
//                //対応基本有無判断処理のリクエストBOの値を設定します。
//                taiouUmuBo = getSupportBasicCheckReq(req, dataBO);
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
//                if (dataBO.getTaiouId() == NullValueConstants.LONG_NULL
//                        && taiouUmuBo != null && taiouUmuBo.getTaiouId() != NullValueConstants.LONG_NULL) {
//                    dataBO.setTaiouId(taiouUmuBo.getTaiouId());
//                    if (MHH.isDebug()) {
//                        MHH.debug(FUNCTION_NAME + ":対応基本有無判断処理からの戻り値(対応基本ID) = " + taiouUmuBo.getTaiouId());
//                    }
//                }
//
//                //情報配信処理のリクエストBOの値を設定します。
//                haisinBo = getHistoryAndDispEntryReq(conn, req, dataBO);
//                //コンテキストに登録します。
//                context.put(ICsMessage.REQUEST_MESSAGE_KEY, haisinBo);
//                //(共通クラス）情報配信処理を呼び出します。
//                SComPublishHistoryAndDispEntryBC haisinBc = new SComPublishHistoryAndDispEntryBC(
//                        context);
//                haisinBc.action();
//                //共通クラスからの返却値を取得します。
//                haisinBo = (SComPublishHistoryAndDispEntryBO) context
//                        .get(ICsMessage.REQUEST_MESSAGE_KEY);
//                //連絡･情報配信履歴IDを格納します。
//                renHaisnSId = Long.parseLong(haisinBo
//                        .getRenrakuJyouhouHaisinRID());
//                //戻り値に設定します。
//                req.setRenHaisnSId(renHaisnSId);
//                if (MHH.isDebug()) {
//                    MHH.debug(FUNCTION_NAME + ":情報配信処理からの戻り値(連絡･情報配信履歴ID) = " + renHaisnSId);
//                }
//
//                //連絡結果がOKの場合のみ対応基本履歴登録処理を行います。
//                if (req.getRenrakuKekaCd() == RenrakuKekaConstants.SUCCESS
//                        && dataBO.getTaiouId() != NullValueConstants.LONG_NULL) {
//                    //対応基本IDより対応基本情報を取得します。
//                    SupportEntryReqBO entryReqBo = new SupportEntryReqBO();
//                    //対応情報要求種別CDを設定します。
//                    entryReqBo.setReqSbtCd(SupportInfoReqSbtCdConstants.INSERT_R);
//                    //対応基本IDを設定します。
//                    entryReqBo.setTaiouId(dataBO.getTaiouId());
//                    //コンテキストに登録します。
//                    context.put(ICsMessage.REQUEST_MESSAGE_KEY, entryReqBo);
//                    //共通情報を呼び出します。
//                    SComSupportEntryInitBC sbc = new SComSupportEntryInitBC(context);
//                    sbc.action();
//                    //共通クラスからの返却値を取得します。
//                    SupportEntryResBO entryResBo = (SupportEntryResBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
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
//
//                    // 各履歴IDを設定します。
//                    SComSupportBasicEntryBO historyBo = getSupportBasicEntryBO(conn, req, entryResBo);
//
//                    //対応基本履歴のリクエストBOの値を設定します。
//                    taiouREntryBo = getSupportBasicEntryReq(req, dataBO, historyBo);
//                    //コンテキストに登録します。
//                    context.put(ICsMessage.REQUEST_MESSAGE_KEY, taiouREntryBo);
//                    //(共通クラス）対応履歴処理を呼び出します。
//                    SComSupportHistoryEntryBC taiouREntryBc = new SComSupportHistoryEntryBC(
//                            context);
//                    taiouREntryBc.action();
//
//                    //共通クラスからの返却値を取得します。
//                    taiouREntryBo = (SComSupportBasicEntryBO) context
//                            .get(ICsMessage.RESPONSE_MESSAGE_KEY);
//                    //対応履歴IDを格納します。
//                    taiouRid = taiouREntryBo.getTaiouRId();
//                    if (MHH.isDebug()) {
//                        MHH.debug(FUNCTION_NAME + ":対応基本履歴処理からの戻り値(対応履歴ID) = " + taiouRid);
//                    }
//
//                    //対応履歴登録の結果をレスポンスに設定します。
//                    res.addHistoryDataBoList(historyBo);
//                }
//                // 停電原因が選択されていない場合は、更新を行いません。
//                if (req.getTidenGeinCd() != NullValueConstants.INT_NULL
//                        && dataBO.getTaiouId() != NullValueConstants.LONG_NULL) {
//                    // CWK2-0089 SI3 修正開始
////                    try {
//                    // CWK2-0089 SI3 修正終了
//                        //対応基本の停電原因を更新します。
//                        update(conn, req, dataBO);
//                    // CWK2-0089 SI3 修正開始
////                    } catch (SQLException e) {
////                        // データベース異常
////                        res.setProcessResult(ProcessResultConstants.ERROR);
////                        if (e.getErrorCode() == OracleErrCdConstants.ORA_00054) {
////                            // 排他中の場合の処理をここに書きます。
////                            res.setDialogMessageId(LOCK_ERROR);
////                            res.setDialogMessage(MessageHandlerUtil.getMessage(LOCK_ERROR));
////                            // メッセージ種別を設定します。
////                            res.setMessageKind(AbstractSupportRequestMsgBO.MESSAGE_KIND_WARNING);
////                            if (MHH.isDebug()) {
////                                MHH.debug("#####ERR :更新 排他エラー");
////                            }
////                        } else {
////                            res.setDialogMessageId(SQL_ERROR);
////                            res.setDialogMessage(MessageHandlerUtil.getMessage(SQL_ERROR));
////                            if (MHH.isDebug()) {
////                                MHH.debug("#####ERR :更新 SQLエラー");
////                            }
////                        }
////                        // コンテキストに登録
////                        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
////                        throw new EscapeBusinessComponentException();
////                    }
//                    // CWK2-0089 SI3 修正終了
//                }
//            }
//
//        // CWK2-0089 SI3 修正開始
//        } catch (SQLException e) {
//            // データベース異常
//            res.setProcessResult(ProcessResultConstants.ERROR);
//            if (e.getErrorCode() == OracleErrCdConstants.ORA_00054) {
//                // 排他中の場合の処理をここに書きます。
//                res.setDialogMessageId(LOCK_ERROR);
//                res.setDialogMessage(MessageHandlerUtil.getMessage(LOCK_ERROR));
//                // メッセージ種別を設定します。
//                res.setMessageKind(AbstractSupportRequestMsgBO.MESSAGE_KIND_WARNING);
//                if (MHH.isDebug()) {
//                    MHH.debug("#####ERR :更新 排他エラー");
//                }
//            } else {
//                res.setDialogMessageId(SQL_ERROR);
//                res.setDialogMessage(MessageHandlerUtil.getMessage(SQL_ERROR));
//                if (MHH.isDebug()) {
//                    MHH.debug("#####ERR :更新 SQLエラー");
//                }
//            }
//            // コンテキストに登録
//            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
//            throw new EscapeBusinessComponentException();
//        }
//        // CWK2-0089 SI3 修正終了
//        //レスポンスBOに正常終了を設定します。
//        res.setProcessResult(ProcessResultConstants.NORMAL);
//
//        //コンテキストに登録します。
//        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
//
//        //終了ログを出力する
//        writeLog(context, FUNCTION_NAME, END_MESSAGE, CLASS_NAME, userId);

        // Connection
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        // 電話連絡リクエスト情報
        TelContactEPCReqBO req = (TelContactEPCReqBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // 登録ビル情報
        TelContactEPCDataBO dataBO = (TelContactEPCDataBO) context.get(TelContactEPCDataBO.CONTEXT_KEY);

        TelContactEPCResBO res = new TelContactEPCResBO(req);

        String userId = req.getUserId();
        // 開始ログ
        writeLog(context, FUNCTION_NAME, START_MESSAGE, CLASS_NAME, userId);

        try {
            // 対応基本登録を行うかを判定する。
            if (checkInsertTaiou(req, dataBO)) {

                // 【対応基本情報登録処理】
                // 対応基本情報を登録する。
                long taiouId = insertTaiouBasicFromKeihoId(context, req, dataBO);
                // リクエスト情報に発行された対応基本ＩＤを設定する。
                dataBO.setTaiouId(taiouId);
            }

            if (MHH.isDebug()) {
                MHH.debug("## 発行済み対応基本ＩＤ : " + dataBO.getTaiouId());
            }

            // 対応基本情報を検索する。
            SupportEntryResBO entryResBo = searchTaiouBasic(context, dataBO);

            // 返却値が存在しない場合(BusinessComponentExceptionの場合はcatch処理に移ります)
            if (ProcessResultConstants.ERROR.equals(entryResBo.getProcessResult())) {

                if (MHH.isDebug()) {
                    MHH.debug("## 対応基本情報は削除されていました。 （対応基本ＩＤ："
                            + dataBO.getTaiouId() + "）");
                }
                // 対応基本が削除されていた場合、
                // リクエスト情報の対応基本ＩＤはＮＵＬＬに設定する。
                // その後の連絡配信、関連ファイル登録は対応基本ＩＤ＝ＮＵＬＬ値で実行していく。
                dataBO.setTaiouId(NullValueConstants.LONG_NULL);

            }

            //情報配信処理のリクエストBOの値を設定します。
            long renHaisnSId = insertRenHaisn(context, conn, req, dataBO);

            //戻り値に設定します。
            req.setRenHaisnSId(renHaisnSId);
            if (MHH.isDebug()) {
                MHH.debug(FUNCTION_NAME + ":情報配信処理からの戻り値(連絡･情報配信履歴ID) = " + renHaisnSId);
            }

            //連絡結果がOKの場合のみ対応基本履歴登録処理を行います。
            if (req.getRenrakuKekaCd() == RenrakuKekaConstants.SUCCESS
                        && dataBO.getTaiouId() != NullValueConstants.LONG_NULL) {

                // 各履歴IDを設定します。
                SComSupportBasicEntryBO historyBo = getSupportBasicEntryBO(conn, req, entryResBo);

                //対応基本履歴のリクエストBOの値を設定します。
                SComSupportBasicEntryBO taiouREntryBo = getSupportBasicEntryReq(req, dataBO, historyBo);
                //コンテキストに登録します。
                context.put(ICsMessage.REQUEST_MESSAGE_KEY, taiouREntryBo);
                //(共通クラス）対応履歴処理を呼び出します。
                SComSupportHistoryEntryBC taiouREntryBc = new SComSupportHistoryEntryBC(context);
                taiouREntryBc.action();

                //共通クラスからの返却値を取得します。
                taiouREntryBo = (SComSupportBasicEntryBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
                //対応履歴IDを格納します。
                long taiouRid = taiouREntryBo.getTaiouRId();

                if (MHH.isDebug()) {
                    MHH.debug(FUNCTION_NAME + ":対応基本履歴処理からの戻り値(対応履歴ID) = " + taiouRid);
                }

                //対応履歴登録の結果をレスポンスに設定します。
                res.addHistoryDataBoList(historyBo);
            }

            // 停電原因が選択されていない場合は、更新を行いません。
            if (req.getTidenGeinCd() != NullValueConstants.INT_NULL
                    && dataBO.getTaiouId() != NullValueConstants.LONG_NULL) {
                //対応基本の停電原因を更新します。
                update(conn, req, dataBO);
            }

        } catch (SQLException e) {
            // SQLExceptionが発生した場合はBTクラスに引き渡す。
            if (MHH.isDebug()) {
                MHH.debug("## SQL例外が発生しました。(対応基本ＩＤ：" + dataBO.getTaiouId() + ")");
            }
            throw new BusinessComponentException(e.getMessage(), e);
        }

        //レスポンスBOに正常終了を設定＆コンテキストに設定。
        res.setProcessResult(ProcessResultConstants.NORMAL);
        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);

        // 終了ログ
        writeLog(context, FUNCTION_NAME, END_MESSAGE, CLASS_NAME, userId);
        // CWK2-0145 SI4 修正終了
    }

    /**
     * <p>[概 要] 対応基本有無判断処理のリクエストBOを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0145 SI4 対応により削除。</p>
     * @param req CS電文
     * @param dataBO ビル情報
     * @return 共通クラス用のBO
     */
//    public SComSupportBasicCheckBO getSupportBasicCheckReq(TelContactEPCReqBO req, TelContactEPCDataBO dataBO) {
//        //対応基本有無判断処理のリクエストBOです。
//        SComSupportBasicCheckBO taiouUmuBo = new SComSupportBasicCheckBO(req);
//
//        //警報IDを設定します。
//        taiouUmuBo.setKeihoId(dataBO.getKeihoId());
//        //ビルIDを設定します。
//        taiouUmuBo.setBillId(dataBO.getBillId());
//        //対応基本IDを設定します。
//        taiouUmuBo.setTaiouId(dataBO.getTaiouId());
//
//        //画面IDを設定します。
//        taiouUmuBo.setGamenId(req.getGamenId());
//        //連絡手段(３:電話)を設定します。
//        taiouUmuBo.setRenrakusCd(RenrakusCdConstants.TEL);
//        //連絡結果を設定します。
//        taiouUmuBo.setRenrakuKeka(req.getRenrakuKekaCd());
//        //対応元担当者名称を設定します。
//        taiouUmuBo.setTaioumotoNm(req.getTaioumotoNm());
//        //対応区分を設定します。
//        taiouUmuBo.setTaiouKbn(TaiouKbnConstants.REN_DEN);
//        //対応画面フラグを設定します。
//        taiouUmuBo.setTaiouGamenFlg(req.getIsTaiouGamenFlg());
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
     * <p>[概 要] 対応履歴情報登録のため、対応基本情報を検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0145 SI4 対応により追加。</p>
     * @param context コンテキスト情報
     * @param conn コネクション
     * @param req 電話登録リクエスト情報
     * @param dataBO 電話連絡（電力会社）の詳細データＢＯ
     * @return 連絡・情報配信履歴ＩＤ
     * @throws BusinessComponentException 業務ロジックに失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジックに失敗した場合
     */
    private long insertRenHaisn(
            BusinessComponentContext context,
            DBConnection conn,
            TelContactEPCReqBO req,
            TelContactEPCDataBO dataBO)
                throws BusinessComponentException,
                        EscapeBusinessComponentException {

        SComPublishHistoryAndDispEntryBO haisinBo = getHistoryAndDispEntryReq(conn, req, dataBO);
        context.put(ICsMessage.REQUEST_MESSAGE_KEY, haisinBo);
        //(共通クラス）情報配信処理を呼び出します。
        SComPublishHistoryAndDispEntryBC haisinBc
                = new SComPublishHistoryAndDispEntryBC(context);
        haisinBc.action();
        //共通クラスからの返却値を取得します。
        haisinBo = (SComPublishHistoryAndDispEntryBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        //連絡･情報配信履歴IDを格納します。
        return Long.parseLong(haisinBo.getRenrakuJyouhouHaisinRID());
    }

    /**
     * <p>[概 要] 情報配信処理用のリクエストBO作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req CS電文
     * @param dataBO CS電文
     * @return 共通クラス用のBO
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    public SComPublishHistoryAndDispEntryBO getHistoryAndDispEntryReq(
            DBConnection conn, TelContactEPCReqBO req, TelContactEPCDataBO dataBO) throws BusinessComponentException {

        //情報配信処理のリクエストBOのインスタンスを生成します。
        SComPublishHistoryAndDispEntryBO scomCEPReqBo = new SComPublishHistoryAndDispEntryBO(
                req);

        //連絡先表示管理テーブル登録用データです。
        //対応基本IDを設定します。
        scomCEPReqBo.setTaiouId(new Long(dataBO.getTaiouId()));
        //連絡先IDを設定します。
        scomCEPReqBo.setRenrakusakiID(req.getEpcCompanyId());
        //連絡先区分を設定します。
        scomCEPReqBo.setRenrakusakiKubun(SupportRenrakuKbnCdConstants.EPC);

        //連絡情報配信履歴テーブル登録用データです。
        //連絡・情報配信識別CDを設定します。
        scomCEPReqBo.setRenrakujyouhouHaisinCD(RenHaisnSbtConstants.REN_DEN);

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
        //送信手段CD(３:電話)を設定します。
        scomCEPReqBo.setSousinCD(SoshinCdConstants.TEL);
        //連絡先(電話番号)を設定します。
        scomCEPReqBo.setRenrakusaki(req.getTelNumber());

        //連絡日時
        scomCEPReqBo.setRenrakuNitiji(req.getRenrakuDt());

        //連絡内容を設定します。
        scomCEPReqBo.setRenrakuNaiyou(req.getRenrakuNaiyo());
        //連絡結果を設定します。
        scomCEPReqBo.setRenrakuKekka(req.getRenrakuKekaCd());

        //警報IDを設定します。
        // CWK2-0194SI4 削除行
//        scomCEPReqBo.setKeihouID(new Long(dataBO.getKeihoId()));

        //NG要因を設定します。
        //結果がOKの場合はNG要因にnullを設定します。
        if (req.getRenrakuKekaCd() == RenrakuKekaConstants.SUCCESS
                || req.getNgYouinCd().equals(String.valueOf(RenrakuKekaConstants.SUCCESS))) {
            scomCEPReqBo.setNGyouin(null);
        } else {
            //結果がNGの場合はNG要因を取得し設定します。
            scomCEPReqBo.setNGyouin(getNgYouin(conn, req));
        }

        return scomCEPReqBo;
    }

    /**
     * <p>[概 要] NG要因を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req CS電文
     * @return NG要因
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    public String getNgYouin(DBConnection conn, TelContactEPCReqBO req)
                                             throws BusinessComponentException {
        try {
            //NG要因です。
            String ngYouin = null;
            //NG要因コードを取得します。
            String ngYouinCd = req.getNgYouinCd();

            //NG要因を取得します。
            //汎用コードマスタクラスを使用してタイマー値を取得します。
            ngYouin = MultipurpCodeManager.getMultipurpCode(conn,
                                                             MultipurpCodeManager.NG_CAUSE,
                                                             ngYouinCd,
                                                             MultipurpCodeManager.CODE_PROP_NM);
            //NG要因を返します。
            return ngYouin;

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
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
            TelContactEPCReqBO req, SupportEntryResBO entryReqBo) throws BusinessComponentException {
        // 対応履歴登録用のBOです。
        SComSupportBasicEntryBO historyBo = new SComSupportBasicEntryBO(req);

        // 対応基本の情報を設定します。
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
     * @param dataBO CS電文
     * @param historyBo 対応基本の情報
     * @return 共通クラス用のBO
     */
    public SComSupportBasicEntryBO getSupportBasicEntryReq(
            TelContactEPCReqBO req, TelContactEPCDataBO dataBO, SComSupportBasicEntryBO historyBo) {

        // 対応基本IDを設定します。
        historyBo.setTaiouId(dataBO.getTaiouId());
        // 警報IDを設定します。
        historyBo.setKeihoId(dataBO.getKeihoId());

        //対応履歴登録項目です。
        //対応区分を設定します。
        historyBo.setTaiouKbn(TaiouKbnConstants.REN_DEN);
        //連絡手段(３:電話)を設定します。
        historyBo.setRenrakuSCd(RenrakusCdConstants.TEL);
        //連絡結果を設定します。
        historyBo.setRenrakuKeka(req.getRenrakuKekaCd());
        //相手先会社名称を設定します。
        historyBo.setAudiCompNm(req.getRenrakuCompNm());
        //相手先部門名称を設定します。
        historyBo.setAudiBumnNm(req.getRenrakuBumnNm());
        //相手先対応者名を設定します。
        historyBo.setAudiTaioTaNm(req.getRenrakuAiteNm());
        //対応者名称を設定します。
        historyBo.setTaiouHakkouNm(req.getTaioumotoNm());
        //対応内容を設定します。
        // CWK2-0321PT 修正開始
//        historyBo.setTaiouNaiyo(TAIOU_NAIYO);
        historyBo.setTaiouNaiyo(req.getRenrakuNaiyo());
        // CWK2-0321PT 修正終了

        //自社名称を設定します。
        historyBo.setJisya(req.getJikkouCompNm());
        //自部門名称を設定します。
        historyBo.setJiBmn(req.getJikkouBumnNm());
        //対応者名称を設定します。
        historyBo.setTaiouNm(req.getJikkouNm());
        //相手先連絡番号を設定します。
        historyBo.setAudiTel(req.getTelNumber());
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
        // ユーザ区分を設定します。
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
     * <p>[概 要] 対応基本の更新(SQL実行)を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req リクエストBO
     * @param dataBO リクエストBO
     * @return 更新結果件数
     * @throws SQLException SQLエラー
     */
    private int update(DBConnection conn, TelContactEPCReqBO req, TelContactEPCDataBO dataBO)
        throws SQLException  {

        int count = 0; //更新結果件数

        //ヒント句の設定
        HintClause hintClauseUpd = new HintClause();
        hintClauseUpd.clear();
        hintClauseUpd.setComment(HINT);

        // 更新値
        UpdateClause updClause = new UpdateClause();
        WhereClause where = new WhereClause();

        updClause.clear();
        where.clear();

        // 停電原因を更新します。
        updClause.intColumn("A_TIDEN_GEIN_CD").setValue(req.getTidenGeinCd());

        // 更新日時を設定します。
        updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        // 更新者を設定します。
        if (req.getPersonalUserId() != null) {
            updClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getPersonalUserId());
        } else {
            updClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getUserId());
        }

        // 更新条件
        where.longColumn("A_TAIOU_ID").equal(dataBO.getTaiouId());

        // 処理実行
        count = SimpleSQLExecuter.update(conn, "E_TAIOU", updClause, where, hintClauseUpd, true);

        return count;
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
     * <p>[備 考] 必要に応じて実装して下さい。</p>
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
     * <p>[概 要] 例外発生時の処理を実行します。</p>
     * <p>[詳 細] 例外発生時の処理を行います。</p>
     * <p>[備 考] 必要に応じて実装して下さい。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param e Exceptionから派生した例外
     * @throws BusinessComponentException 例外発生時処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 例外発生時処理の実行に失敗した場合
     */
    protected void doCatch(BusinessComponentContext context, Exception e)
            throws BusinessComponentException, EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug(getFunctionName() + " ###### 例外 #####");
            MHH.debug(e);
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
     * @param req 電話連絡送信登録のリクエスト情報
     * @param dataBO 電話連絡（電力会社）の詳細データBO
     * @return 登録可否（ true 或いは、 false ）
     */
    private boolean checkInsertTaiou(TelContactEPCReqBO req, TelContactEPCDataBO dataBO) {

        // １．対応基本ＩＤをチェック
        // ２．警報ＩＤをチェック
        // ３．ユーザ区分をチェック（監視端末、統制措置端末、お客様監視端末）
        // ４．遷移元画面ＩＤをチェック
        // ５．対応画面フラグをチェック
        return dataBO.getTaiouId() == NullValueConstants.LONG_NULL
                && dataBO.getKeihoId() != NullValueConstants.LONG_NULL
                && (req.getUserKbnCd() == UserDivCdConstants.MONITORING_TERMINAL_USER
                        || req.getUserKbnCd() == UserDivCdConstants.REGULATION_TERMINAL_USER
                        || req.getUserKbnCd() == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER)
                && checkGamenId(req.getGamenId())
                && req.getIsTaiouGamenFlg();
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
     * @param req 電話登録リクエスト情報
     * @param dataBO 電話連絡（電力会社）の詳細データBO
     * @return 対応基本ＩＤ
     * @throws EscapeBusinessComponentException 業務ロジックに失敗した場合
     * @throws BusinessComponentException 業務ロジックに失敗した場合
     */
    private long insertTaiouBasicFromKeihoId(BusinessComponentContext context,
            TelContactEPCReqBO req,
            TelContactEPCDataBO dataBO)
            throws BusinessComponentException,
                    EscapeBusinessComponentException {

        // リクエスト情報の設定
        SupportBasicEntryFromKeihoReqBO taiouTourokuBO
                = new SupportBasicEntryFromKeihoReqBO(req);
        // 自社名称
        taiouTourokuBO.setJisya(req.getJikkouCompNm());
        // 自部門名称
        taiouTourokuBO.setJiBmn(req.getJikkouBumnNm());
        // 対応者名称
        taiouTourokuBO.setTaiouNm(req.getJikkouNm());
        // 発行者ブロック支店ＣＤ
        taiouTourokuBO.setHaSitenCd(req.getHaSitenCd());
        // 発行者ユーザ区分ＣＤ
        taiouTourokuBO.setHaUserKbnCd(req.getHaUserKbnCd());
        // 警報ＩＤ
        taiouTourokuBO.setKeihoId(dataBO.getKeihoId());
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
     * @param dataBO 電話連絡（電力会社）の詳細データBO
     * @return 対応基本登録情報
     * @throws BusinessComponentException 業務ロジックに失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジックに失敗した場合
     */
    private SupportEntryResBO searchTaiouBasic(
            BusinessComponentContext context, TelContactEPCDataBO dataBO)
                throws BusinessComponentException, EscapeBusinessComponentException {
        // 対応基本情報を検索する。
        // 画面から渡ってきた対応基本ＩＤ、
        // 発行した対応基本が存在する（この場合はある）かを判定する。
        //対応基本IDより対応基本情報を取得します。
        SupportEntryReqBO entryReqBo = new SupportEntryReqBO();

        //対応情報要求種別CD
        entryReqBo.setReqSbtCd(SupportInfoReqSbtCdConstants.INSERT_R);
        //対応基本ID
        entryReqBo.setTaiouId(dataBO.getTaiouId());
        context.put(ICsMessage.REQUEST_MESSAGE_KEY, entryReqBo);
        //共通情報を呼び出します。
        SComSupportEntryInitBC sbc = new SComSupportEntryInitBC(context);
        sbc.action();

        //共通クラスからの返却値を取得します。
        SupportEntryResBO entryResBo = (SupportEntryResBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
        return entryResBo;
    }
}

/*
 * $Log: TelContactEPCEntryBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */