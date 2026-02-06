package jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.telcontact;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.reportinfo.SComPublishHistoryAndDispEntryBC;
import jp.co.ntt_f.ops.common.bizcomponent.reportinfo.SComPublishHistoryAndDispEntryBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComItemNameSetDAO;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComSupportBasicCheckBC;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComSupportBasicCheckBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComSupportEntryInitBC;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComSupportHistoryEntryBC;
import jp.co.ntt_f.ops.common.constants.AutoKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.JohoKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.JohosbtCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OracleErrCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.RenEndCdConstants;
import jp.co.ntt_f.ops.common.constants.RenHaisnSbtConstants;
import jp.co.ntt_f.ops.common.constants.RenrakuDomConstants;
import jp.co.ntt_f.ops.common.constants.RenrakuKekaConstants;
import jp.co.ntt_f.ops.common.constants.RenrakusCdConstants;
import jp.co.ntt_f.ops.common.constants.SoshinCdConstants;
import jp.co.ntt_f.ops.common.constants.SupportInfoReqSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.SupportRenrakuKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouJyoutaiCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouKbnConstants;
import jp.co.ntt_f.ops.common.constants.ZerohouCdConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.support.common.SComSupportBasicEntryBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryResBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.telcontact.TelContactEntryReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.telcontact.TelContactEntryResBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 電話登録処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/15 CWK2-0050 PT  対応。</p>
 * <p>        2006/03/24 CWK2-0321 PT  対応。</p>
 * <p>        2006/04/29 CWK2-0145 SI4 対応。</p>
 * <p>        2006/05/03 CWK2-0194 SI4 対応。</p>
 * <p>        2006/05/31 CWK2-0154 FC  対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田尻 秀信 初版
 * @author 2006/03/24 辻本 雅章 CWK2-0321 PT  故障対応
 * @author 2006/04/29 武正 貴嗣 CWK2-0145 SI4 故障対応
 * @author 2006/05/03 森 美也子 CWK2-0194 SI4 故障対応
 * @author 2006/05/31 武正 貴嗣 CWK2-0154 FC  故障対応
 */
public class TelContactEntryBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TelContactEntryBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "電話登録処理BC";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "TelContactEntryBC";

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
     * SQLエラーメッセージIDです。
     */
    private static final String SQL_ERROR = "CZ00101";

    /**
     * 排他エラーメッセージIDです。
     */
    private static final String LOCK_ERROR = "CZ00120";

    // CWK2-0321PT 削除開始
//    /**
//     * 対応履歴登録時の対応内容です。
//     */
//    private static final String TAIOU_NAIYO = "手動情報配信";
    // CWK2-0321PT 削除終了

    /**
     * ヒント句です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment("TelContactEntryBC");

    /**
     * ヒント句です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHintComment("TelContactEntryBC");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(TelContactEntryBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public TelContactEntryBC(BusinessComponentContext context) {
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
        TelContactEntryReqBO req = (TelContactEntryReqBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // レスポンスBOです。
        TelContactEntryResBO res = new TelContactEntryResBO(req);

        // 開始ログを出力する
        writeLog(context, FUNCTION_NAME, START_MESSAGE, CLASS_NAME, userId);

        // コネクションの取得をします。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 共通部品用リクエストBO(対応基本有無判断処理)です。
        SComSupportBasicCheckBO taiouUmuBo = null;
        // 共通部品用リクエストBO(情報配信履歴)です。
        SComPublishHistoryAndDispEntryBO haisinBo = null;
        // 共通部品用リクエストBO(対応履歴)です。
        SComSupportBasicEntryBO taiouREntryBo = null;

        // 連絡･情報配信履歴IDです。
        long renHaisnSId = NullValueConstants.LONG_NULL;
        // 対応履歴IDです。
        long taiouRid = NullValueConstants.LONG_NULL;

        // 対応基本有無判断処理のリクエストBOの値を設定します。
        taiouUmuBo = getSupportBasicCheckReq(req);
        // コンテキストに登録します。
        context.put(ICsMessage.REQUEST_MESSAGE_KEY, taiouUmuBo);
        // 対応基本有無判断処理のインスタンスを生成します。
        SComSupportBasicCheckBC taiouUmuBc = new SComSupportBasicCheckBC(context);
        // 対応基本有無判断処理を実行します。
        taiouUmuBc.action();

        // 共通クラスからの返却値を取得します。
        taiouUmuBo = (SComSupportBasicCheckBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
        // 対応基本IDが設定されていない場合は、返却値より対応基本IDを取得して設定します。
        if (req.getTaiouId() == NullValueConstants.LONG_NULL
                && taiouUmuBo != null && taiouUmuBo.getTaiouId() != NullValueConstants.LONG_NULL) {
            req.setTaiouId(taiouUmuBo.getTaiouId());
            if (MHH.isDebug()) {
                MHH.debug(FUNCTION_NAME + ":対応基本有無判断処理からの戻り値(対応基本ID) = " + taiouUmuBo.getTaiouId());
            }
        }

        // 連絡結果がOKで０報・終報連絡必要数が設定されている場合です。
        if (req.getTaiouId() != NullValueConstants.LONG_NULL && req.getZerohouSu() > 0
                && req.getRenrakuKekka() == RenrakuKekaConstants.SUCCESS) {
            try {
                // 対応基本テーブルの最新ステータスを取得します。
                getZerohouE(conn, req);
                // 対応基本テーブルを更新します。
                updateZerohouSu(conn, req);
            } catch (SQLException e) {
                // データベース異常
                res.setProcessResult(ProcessResultConstants.ERROR);
                if (e.getErrorCode() == OracleErrCdConstants.ORA_00054) {
                    // 排他中の場合の処理をここに書きます。
                    res.setDialogMessageId(LOCK_ERROR);
                    res.setDialogMessage(MessageHandlerUtil.getMessage(LOCK_ERROR));
                    // メッセージ種別を設定します。
                    res.setMessageKind(AbstractSupportRequestMsgBO.MESSAGE_KIND_WARNING);
                    if (MHH.isDebug()) {
                        MHH.debug("#####ERR :更新 排他エラー");
                    }
                } else {
                    res.setDialogMessageId(SQL_ERROR);
                    res.setDialogMessage(MessageHandlerUtil.getMessage(SQL_ERROR));
                    if (MHH.isDebug()) {
                        MHH.debug("#####ERR :更新 SQLエラー");
                    }
                }
                // コンテキストに登録
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
                throw new EscapeBusinessComponentException();
            }
        }

        // 情報配信処理のリクエストBOの値を設定します。
        haisinBo = getHistoryAndDispEntryReq(conn, req);
        // コンテキストに登録します。
        context.put(ICsMessage.REQUEST_MESSAGE_KEY, haisinBo);
        // (共通クラス）情報配信処理を呼び出します。
        SComPublishHistoryAndDispEntryBC haisinBc = new SComPublishHistoryAndDispEntryBC(context);
        haisinBc.action();
        // 共通クラスからの返却値を取得します。
        haisinBo = (SComPublishHistoryAndDispEntryBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // 連絡･情報配信履歴IDを格納します。
        renHaisnSId = Long.parseLong(haisinBo.getRenrakuJyouhouHaisinRID());
        // 戻り値に設定します。
        req.setRenHaisnSId(renHaisnSId);
        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + ":情報配信処理からの戻り値(連絡･情報配信履歴ID) = " + renHaisnSId);
        }

        // 連絡結果がOKの場合のみ対応基本履歴登録処理を行います。
        if (req.getRenrakuKekka() == RenrakuKekaConstants.SUCCESS
                && req.getTaiouId() != NullValueConstants.LONG_NULL) {
            // 対応基本IDより対応基本情報を取得します。
            SupportEntryReqBO entryReqBo = new SupportEntryReqBO();
            // 対応情報要求種別CDを設定します。
            entryReqBo.setReqSbtCd(SupportInfoReqSbtCdConstants.INSERT_R);
            // 対応基本IDを設定します。
            entryReqBo.setTaiouId(req.getTaiouId());
            // コンテキストに登録します。
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, entryReqBo);
            // 共通情報を呼び出します。
            SComSupportEntryInitBC sbc = new SComSupportEntryInitBC(context);
            sbc.action();
            // 共通クラスからの返却値を取得します。
            SupportEntryResBO entryResBo = (SupportEntryResBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

            // CWK2-0145SI4 修正開始  
            // 返却値が存在しない場合(BusinessComponentExceptionの場合はcatch処理に移ります)
            if (ProcessResultConstants.ERROR.equals(entryResBo.getProcessResult())) {
                res.setProcessResult(entryResBo.getProcessResult());
                res.setDialogMessage(entryResBo.getDialogMessage());
                res.setDialogMessageId(entryResBo.getDialogMessageId());
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
                return;
            }
            // CWK2-0145SI4 修正終了 
            // 各履歴IDを設定します。
            SComSupportBasicEntryBO historyBo = getSupportBasicEntryBO(conn, req, entryResBo);

            // 対応基本履歴のリクエストBOの値を設定します。
            taiouREntryBo = getSupportBasicEntryReq(req, historyBo);
            // コンテキストに登録します。
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, taiouREntryBo);
            // (共通クラス）対応履歴処理を呼び出します。
            SComSupportHistoryEntryBC taiouREntryBc = new SComSupportHistoryEntryBC(context);
            taiouREntryBc.action();

            // 共通クラスからの返却値を取得します。
            taiouREntryBo = (SComSupportBasicEntryBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
            // 対応履歴IDを格納します。
            taiouRid = taiouREntryBo.getTaiouRId();
            if (MHH.isDebug()) {
                    MHH.debug(FUNCTION_NAME + ":対応基本履歴処理からの戻り値(対応履歴ID) = " + taiouRid);
            }

            //対応履歴登録の結果をレスポンスに設定します。
            res.addHistoryDataBoList(historyBo);
        }

        // レスポンスBOに正常終了を設定します。
        res.setProcessResult(ProcessResultConstants.NORMAL);

        // コンテキストに登録します。
        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);

        // 終了ログを出力する
        writeLog(context, FUNCTION_NAME, END_MESSAGE, CLASS_NAME, userId);

    }

    /**
     * <p>[概 要] 対応基本有無判断処理のリクエストBOを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req CS電文
     * @return 共通クラス用のBO
     */
    public SComSupportBasicCheckBO getSupportBasicCheckReq(TelContactEntryReqBO req) {
        // 対応基本有無判断処理のリクエストBOです。
        SComSupportBasicCheckBO taiouUmuBo = new SComSupportBasicCheckBO(req);

        // 画面IDを設定します。
        taiouUmuBo.setGamenId(req.getGamenId());
        // 警報IDを設定します。
        taiouUmuBo.setKeihoId(req.getKeihoId());
        // ビルIDを設定します。
        taiouUmuBo.setBillId(req.getBillId());
        // 監視装置IDを設定します。
        taiouUmuBo.setSotiId(req.getSotiId());

        // 対応基本IDを設定します。
        taiouUmuBo.setTaiouId(req.getTaiouId());
        // 連絡手段(３:電話)を設定します。
        taiouUmuBo.setRenrakusCd(RenrakusCdConstants.TEL);
        // 連絡結果を設定します。
        taiouUmuBo.setRenrakuKeka(req.getRenrakuKekka());
        // 対応元担当者名称を設定します。
        taiouUmuBo.setTaioumotoNm(req.getTaioumotoNm());
        // 対応区分を設定します。
        taiouUmuBo.setTaiouKbn(getTaiouKbn(req));
        // 対応画面フラグを設定します。
        taiouUmuBo.setTaiouGamenFlg(req.isTaiouGamenFlg());

        // 自社名称を設定します。
        taiouUmuBo.setJisya(req.getJikkouCompNm());
        // 自部門名称を設定します。
        taiouUmuBo.setJiBmn(req.getJikkouBumnNm());
        // 対応者名称を設定します。
        taiouUmuBo.setTaiouNm(req.getJikkouNm());

        // ユーザ(ブロックCD)を設定します。
        taiouUmuBo.setHaSitenCd(req.getHaSitenCd());
        // 発行者ユーザ区分コードを設定します。
        taiouUmuBo.setHaUserKbnCd(req.getHaUserKbnCd());

        if (MHH.isDebug()) {
            MHH.debug("SComSupportBasicCheckBO(対応基本有無判断処理) = " + taiouUmuBo.toString());
        }

        return taiouUmuBo;
    }

    /**
     * <p>[概 要] 情報配信処理用のリクエストBO作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req CS電文
     * @return 共通クラス用のBO
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    public SComPublishHistoryAndDispEntryBO getHistoryAndDispEntryReq(
            DBConnection conn, TelContactEntryReqBO req) throws BusinessComponentException {

        // 情報配信処理のリクエストBOのインスタンスを生成します。
        SComPublishHistoryAndDispEntryBO scomCEPReqBo = new SComPublishHistoryAndDispEntryBO(req);

        // 連絡先表示管理テーブル登録用データです。
        // 対応基本IDを設定します。
        scomCEPReqBo.setTaiouId(new Long(req.getTaiouId()));
        // 連絡先IDを設定します。
        scomCEPReqBo.setRenrakusakiID(req.getRenrakuId());
        // 連絡先区分を設定します。
        scomCEPReqBo.setRenrakusakiKubun(req.getRenrakuKbn());

        // 連絡情報配信履歴テーブル登録用データです。
        // 連絡・情報配信識別CDを設定します。
        scomCEPReqBo.setRenrakujyouhouHaisinCD(req.getRenHaisnSbt());

        // 自動／手動区分CD(1：手動)を設定します。
        scomCEPReqBo.setJidouSyudouCD(AutoKbnCdConstants.MANUAL);

        // 実行者会社名称を設定します。
        scomCEPReqBo.setJikkousyaKaisyaNm(req.getJikkouCompNm());
        // 実行者部署名称を設定します。
        scomCEPReqBo.setJikkousyaBsyoNm(req.getJikkouBumnNm());
        // 実行者名称を設定します。
        scomCEPReqBo.setJikkousyaNm(req.getJikkouNm());

        // ユーザ区分名称 = 「端末種別名称」を設定します。
        scomCEPReqBo.setUserKbnNm(req.getTermKindName());

        // 対応元会社名称を設定します。
        scomCEPReqBo.setTaiouKNm(req.getTaiouCompNm());
        // 対応元部署名称を設定します。
        scomCEPReqBo.setTaiouBS(req.getTaiouBumnNm());
        // 対応元担当者名称を設定します。
        scomCEPReqBo.setTaioumotoNm(req.getTaioumotoNm());

        // 連絡先会社名称を設定します。
        scomCEPReqBo.setRenrakusakiKNm(req.getRenrakuCompNm());
        // 連絡先部署名称を設定します。
        scomCEPReqBo.setRenrakusakiBS(req.getRenrakuBumnNm());
        // 連絡先担当者名称を設定します。
        scomCEPReqBo.setRenrakuAiteNm(req.getRenrakuAiteNm());
        // 送信手段CD(３:電話)を設定します。
        scomCEPReqBo.setSousinCD(SoshinCdConstants.TEL);
        // 連絡先(電話番号)を設定します。
        scomCEPReqBo.setRenrakusaki(req.getTelNumber());

        // 連絡内容を設定します。
        scomCEPReqBo.setRenrakuNaiyou(req.getRenrakuText());
        // 連絡結果を設定します。
        scomCEPReqBo.setRenrakuKekka(req.getRenrakuKekka());

        // 警報IDを設定します。
        // CWK2-0194SI4 削除行
//        scomCEPReqBo.setKeihouID(new Long(req.getKeihoId()));

        // メーカ名CDを設定します。
        scomCEPReqBo.setMakerNmCD(req.getMakerCd());
        // メーカ連絡先CDを設定します。
        scomCEPReqBo.setMakerRenCD(req.getMakerrenCd());

        // NG要因を設定します。
        // 結果がOKの場合はNG要因にnullを設定します。
        if (req.getRenrakuKekka() == RenrakuKekaConstants.SUCCESS
                || req.getNgYouinCd().equals(String.valueOf(RenrakuKekaConstants.SUCCESS))) {
            scomCEPReqBo.setNGyouin(null);
        } else {
            // 結果がNGの場合はNG要因を取得し設定します。
            scomCEPReqBo.setNGyouin(getNgYouin(conn, req));
        }

        if (MHH.isDebug()) {
            MHH.debug("SComPublishHistoryAndDispEntryBO(情報配信処理) = " + scomCEPReqBo.toString());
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
    public String getNgYouin(DBConnection conn, TelContactEntryReqBO req)
                                             throws BusinessComponentException {
        try {
            // NG要因です。
            String ngYouin = null;
            // NG要因コードを取得します。
            String ngYouinCd = req.getNgYouinCd();

            // NG要因を取得します。
            // 汎用コードマスタクラスを使用してタイマー値を取得します。
            ngYouin = MultipurpCodeManager.getMultipurpCode(conn,
                                                             MultipurpCodeManager.NG_CAUSE,
                                                             ngYouinCd,
                                                             MultipurpCodeManager.CODE_PROP_NM);
            // NG要因を返します。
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
            TelContactEntryReqBO req, SupportEntryResBO entryReqBo) throws BusinessComponentException {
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
     * @param historyBo 対応基本の情報
     * @return 対応履歴登録用のBO
     */
    public SComSupportBasicEntryBO getSupportBasicEntryReq(
            TelContactEntryReqBO req, SComSupportBasicEntryBO historyBo) {

        // 対応基本IDを設定します。
        historyBo.setTaiouId(req.getTaiouId());
        // 警報IDを設定します。
        historyBo.setKeihoId(req.getKeihoId());

        // 対応履歴登録項目です。
        // 対応区分を設定します。
        historyBo.setTaiouKbn(getTaiouKbn(req));
        // 連絡手段(３:電話)を設定します。
        historyBo.setRenrakuSCd(RenrakusCdConstants.TEL);
        // 連絡結果を設定します。
        historyBo.setRenrakuKeka(req.getRenrakuKekka());
        // 相手先会社名称を設定します。
        historyBo.setAudiCompNm(req.getRenrakuCompNm());
        // 相手先部門名称を設定します。
        historyBo.setAudiBumnNm(req.getRenrakuBumnNm());
        // 相手先対応者名を設定します。
        historyBo.setAudiTaioTaNm(req.getRenrakuAiteNm());
        // 対応者名称を設定します。
        historyBo.setTaiouHakkouNm(req.getTaioumotoNm());
        // 対応内容を設定します。
        // CWK2-0321PT 修正開始
//        historyBo.setTaiouNaiyo(TAIOU_NAIYO);
        historyBo.setTaiouNaiyo(req.getRenrakuText());
        // CWK2-0321PT 修正終了

        // 自社名称を設定します。
        historyBo.setJisya(req.getJikkouCompNm());
        // 自部門名称を設定します。
        historyBo.setJiBmn(req.getJikkouBumnNm());
        // 対応者名称を設定します。
        historyBo.setTaiouNm(req.getJikkouNm());
        // 相手先連絡番号を設定します。
        historyBo.setAudiTel(req.getTelNumber());
        // 連絡方向を設定します。
        historyBo.setRenrakuDom(RenrakuDomConstants.LEFT);

        // 対応情報要求種別CDを設定します。
        historyBo.setReqSbtCd(SupportInfoReqSbtCdConstants.INSERT_R);
        // 共通クラスの呼び出し元を設定します。
        historyBo.setCallOrigin(SComSupportBasicEntryBO.CALL_ORIGIN_EVENT);
        // ユーザIDを設定します。
        historyBo.setUserId(req.getUserId());
        // 情報区分CDを設定します。
        historyBo.setJohokbnCd(JohoKbnCdConstants.BL_MONITOR_ON);
        // 情報種別CDを設定します。
        historyBo.setJohosbtCd(JohosbtCdConstants.ALARM);
        // ユーザ区分を設定します。
        historyBo.setUserKbn(req.getUserKbnCd());

        // 対応日時を設定します。
        historyBo.setTaiouMdt(new Timestamp((new Date()).getTime()));
        // 連絡・情報配信履歴IDを設定します。
        historyBo.setRenHaisnSId(req.getRenHaisnSId());

        // ユーザ(ブロックCD)を設定します。
        historyBo.setHaSitenCd(req.getHaSitenCd());
        // 発行者ユーザ区分コードを設定します。
        historyBo.setHaUserKbnCd(req.getHaUserKbnCd());

        if (MHH.isDebug()) {
            MHH.debug("SComSupportBasicEntryBO(対応履歴処理用) = " + historyBo.toString());
        }

        return historyBo;
    }

    /**
     * <p>[概 要] 対応区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req CS電文
     * @return 対応区分
     */
    public int getTaiouKbn(TelContactEntryReqBO req) {
        int result = 0;

        // 連絡先区分によって分岐します。
        if (req.getRenrakuKbn() == SupportRenrakuKbnCdConstants.CUSTOMER) {
            if (req.getRenHaisnSbt() == RenHaisnSbtConstants.ZEROHOU_CONTACT) {
                // ０報連絡
                result = TaiouKbnConstants.ZEROHOU_CONTACT;
            } else if (req.getRenHaisnSbt() == RenHaisnSbtConstants.REN_END_CONTACT) {
                // 終報連絡
                result = TaiouKbnConstants.REN_END_CONTACT;
            } else {
                // お客様連絡
                result = TaiouKbnConstants.CUSTOMER_SRCH;
            }
        } else if (req.getRenrakuKbn() == SupportRenrakuKbnCdConstants.EPC) {
            // 電力会社連絡を設定します。
            result = TaiouKbnConstants.REN_DEN;
        } else if (req.getRenrakuKbn() == SupportRenrakuKbnCdConstants.MAKER) {
            // メーカ連絡を設定します。
            result = TaiouKbnConstants.MAKERREN;
        } else if (req.getRenrakuKbn() == SupportRenrakuKbnCdConstants.NTTFFE_ORGANIZATION
                || req.getRenrakuKbn() == SupportRenrakuKbnCdConstants.NTTFFE_INDIVIDUAL) {
            // NTT/FEの場合は、連絡・情報配信識別CDで分岐します。
            if (req.getRenHaisnSbt() == RenHaisnSbtConstants.KAKETUKE_RE) {
                // 駆け付け要請を設定します。
                result = TaiouKbnConstants.KAKETUKE_RE;
            } else {
                // 情報連絡を設定します。
                result = TaiouKbnConstants.INFO_CONTACT;
            }
        } else {
            // 情報連絡を設定します。
            result = TaiouKbnConstants.INFO_CONTACT;
        }
        return result;
    }

    /**
     * <p>[概 要] 対応基本より０報・終報連絡終了数の取得を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req リクエストBO
     * @throws SQLException SQL例外です。
     */
    private void getZerohouE(DBConnection conn, TelContactEntryReqBO req)
                throws SQLException {

        // SELECT
        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        HashMap data = null;

        // ヒント句の設定
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.clear();
        hintClauseSel.setComment(HINT_SEL);

        selClause.clear();
        where.clear();
        // 項目
        selClause.setDistinct(true);

        selClause.column("A_ZEROHOU_E");
        selClause.column("A_REN_END_E");
        selClause.column("A_TAIOU_JYOUTAI");

        // 検索条件
        where.longColumn("A_TAIOU_ID").equal(req.getTaiouId());
        // 処理実行
        Iterator it = SimpleSQLExecuter.select(conn, "E_TAIOU", selClause, where
                , hintClauseSel).iterator();
        if (it.hasNext()) {
            data = (HashMap)it.next();

            if (data.get("A_ZEROHOU_E") != null) {
                req.setZerohouE(Integer.parseInt(String.valueOf(data.get("A_ZEROHOU_E"))));
            }
            if (data.get("A_REN_END_E") != null) {
                req.setRenEndE(Integer.parseInt(String.valueOf(data.get("A_REN_END_E"))));
            }
            if (data.get("A_TAIOU_JYOUTAI") != null) {
                req.setTaiouJyoutai(Integer.parseInt(String.valueOf(data.get("A_TAIOU_JYOUTAI"))));
            }

        } else {
            if (MHH.isDebug()) {
                MHH.debug("#####更新対象レコードなし");
            }
        }
    }

    /**
     * <p>[概 要] 対応基本の更新(SQL実行)を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req リクエストBO
     * @return 更新結果件数
     * @throws SQLException SQL例外です。
     */
    private int updateZerohouSu(DBConnection conn, TelContactEntryReqBO req)
                                                 throws SQLException {

        // ヒント句の設定
        HintClause hintClauseUpd = new HintClause();
        hintClauseUpd.clear();
        hintClauseUpd.setComment(HINT_UPD);

        // 更新値
        UpdateClause updClause = new UpdateClause();
        WhereClause where = new WhereClause();

        int count = 0; // 更新結果件数

        updClause.clear();
        where.clear();

        // ０報・終報連絡必要数を更新します。
        updClause.intColumn("A_ZEROHOU_SU").setValue(req.getZerohouSu());
        boolean isTaiouJotaiFlg = false;
        if (req.getZerohouSu() > 0) {
            // ０報連絡
            if (req.getZerohouE() > 0) {
                isTaiouJotaiFlg = true;
                if (req.getZerohouE() >= req.getZerohouSu()) {
                    // ０報連絡数が必要数を超えた場合。
                    updClause.intColumn("A_ZEROHOU_CD").setValue(ZerohouCdConstants.FIN);
                } else {
                    // ０報連絡数が必要数未満の場合。
                    updClause.intColumn("A_ZEROHOU_CD").setValue(ZerohouCdConstants.EXECUTING);
                }
            }
            // 終報連絡
            if (req.getRenEndE() > 0) {
                isTaiouJotaiFlg = true;
                if (req.getRenEndE() >= req.getZerohouSu()) {
                    // 終報連絡数が必要数を超えた場合。
                    updClause.intColumn("A_REN_END_CD").setValue(RenEndCdConstants.FIN);
                } else {
                    // 終報連絡数が必要数未満の場合。
                    updClause.intColumn("A_REN_END_CD").setValue(RenEndCdConstants.EXECUTING);
                }
            }
            if (isTaiouJotaiFlg) {
                if (req.getTaiouJyoutai() == TaiouJyoutaiCdConstants.YET) {
                    // どちらかのステータスを変更した場合、対応状態を「対応中」とする。
                    updClause.intColumn("A_TAIOU_JYOUTAI").setValue(TaiouJyoutaiCdConstants.EXECUTING);
                    // CWK2-0154 FC 追加開始
                    updClause.intColumn("A_TAIOCYU_FLG").setValue(TaiouJyoutaiCdConstants.EXECUTING);
                // CWK2-0154 FC 修正開始
                } else if (req.getTaiouJyoutai() == TaiouJyoutaiCdConstants.FIN) {
                    // 対応完了されているときに進捗があがる場合は、無条件に対応中にします。
                    updClause.intColumn("A_TAIOCYU_FLG").setValue(TaiouJyoutaiCdConstants.EXECUTING);
                }
                // CWK2-0154 FC 修正終了
            }
        }

        // 更新条件
        where.longColumn("A_TAIOU_ID").equal(req.getTaiouId());
        // 以下の条件の場合、更新対象とします。
        // ０報・終報連絡必要数が０
        where.intColumn("A_ZEROHOU_SU").equal(0);
        // ０報連絡状態ＣＤ:未実施（初期状態）
        where.intColumn("A_ZEROHOU_CD").equal(ZerohouCdConstants.YET);
        // 終報連絡状態ＣＤ:未実施（初期状態）
        where.intColumn("A_REN_END_CD").equal(RenEndCdConstants.YET);

        // 更新日時を設定します。
        updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        // 更新者を設定します。
        if (req.getPersonalUserId() != null) {
            updClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getPersonalUserId());
        } else {
            updClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getUserId());
        }

        // 処理実行
        count = SimpleSQLExecuter.update(conn, "E_TAIOU", updClause, where, hintClauseUpd, true);

        if (MHH.isDebug()) {
            MHH.debug("対応基本の更新数" + count);
        }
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
     * @param functionName 実行機能名。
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
 * $Log: TelContactEntryBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
