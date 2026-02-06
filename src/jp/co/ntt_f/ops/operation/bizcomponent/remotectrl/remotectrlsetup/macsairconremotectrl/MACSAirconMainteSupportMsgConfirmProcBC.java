package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiRequestMessage;
import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiResponseMessage;
import jp.co.ntt_f.ops.base.message.rmi.IRmiMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
// CWK2-0024FC2 追加開始
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
// CWK2-0024FC2 追加終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.InputChecker;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.bizcomponent.rmi.AbstractRmiCheckBusinessComponent;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.util.db.OpcStateManager;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.util.db.OperatingSiteStateManager;
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ReqDoAirconEquipRemoteCtrl;
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ReqDoAirconEquipTemptSetupValChg;
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ReqEndRemoteCtrl;
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ReqEndTemptSetupValGet;
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ReqStartRemoteCtrl;
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ReqStartTemptSetupValGet;
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ResDoAirconEquipRemoteCtrl;
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ResDoAirconEquipTemptSetupValChg;
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ResEndRemoteCtrl;
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ResEndTemptSetupValGet;
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ResStartRemoteCtrl;
import jp.co.ntt_f.ops.operation.rmi.remotoctrl.ResStartTemptSetupValGet;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 保守支援電文チェック処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8</p>
 * <p>[履 歴] 2006/08/16 CWK2-0024 FC2, CWK2-0026 FC2, CWK2-0034 FC2 対応。<br>
 *            2017/05/15 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 中嶋 崇明
 * @author 2006/08/16 野崎 啓史 CWK2-0024 FC2, CWK2-0026 FC2, CWK2-0034 FC2 故障対応
 * @author 2017/05/15 李 恵真 III-V1-5-1 変更
 */
public final class MACSAirconMainteSupportMsgConfirmProcBC
extends AbstractRmiCheckBusinessComponent {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconMainteSupportMsgConfirmProcBC.java,v 1.4 2017/05/24 07:58:18 h-lee Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＭＡＣＳ空調遠隔制御";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
    = MessageHandlerUtil.getMessageHandlingHelper(MACSAirconMainteSupportMsgConfirmProcBC.class);

    /**
     * 不正な電文を受信した場合に出力するメッセージＩＤです。
     */
    public static final String ABNORMAL_MSG_ERROR = "LZ00105";

    /**
     * 激甚状態チェックエラーの場合に出力するメッセージＩＤです。
     */
    public static final String GEKIJIN_ERROR = "LZ00114";

    /**
     * 温度設定値取得開始要求済みの場合に出力するメッセージＩＤです。
     */
    public static final String TEMPT_SETUP_REQ_CONFIRM_ERROR = "LD04001";

    /**
     * 設備状態が遠方以外の場合に出力するメッセージＩＤです。
     */
    public static final String OPE_STAT_CHG_REQ_CONFIRM_ERROR = "LD04003";

    /**
     * 情報取得フラグ（定間隔計測）です。
     */
    public static final String INFOGETFLAG_REGULAR_INTERVALS_MEASUREMENT = "0";

    /**
     * 情報取得フラグ（運転状態）です。
     */
    public static final String INFOGETFLAG_OPERATION_STATE = "1";

    /**
     * ＭＡＣＳ装置判定区分（ＭＡＣＳIV）
     */
    public static final String MACS_EQUIPMENT_JUDGE_KBN_4 = "4";

    /**
     * 強制フラグ（通常実行）です。
     */
    public static final String COMPULACTFLAG_NORMAL = "0";

    /**
     * 強制フラグ（強制実行）です。
     */
    public static final String COMPULACTFLAG_COMPUL = "1";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment("MainteSupportMsgConfirmBC");

    /**
     * WHERE句格納オブジェクトです。
     */
    private WhereClause where = new WhereClause();

    /**
     * HINT句格納オブジェクトです。
     */
    private HintClause hintClauseSel = new HintClause();


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MACSAirconMainteSupportMsgConfirmProcBC(BusinessComponentContext context) {

        super(context);
    }


    //--------------------------------------------------------------------------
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
            MHH.debug("保守支援電文チェック処理（開始）");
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
            MHH.debug("保守支援電文チェック処理（終了）");
        }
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

        // DBコネクション
        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
        // 要求電文（保守支援Ｗｅｂ）
        AbstractRmiRequestMessage reqMessage
        = (AbstractRmiRequestMessage) context.get(IRmiMessage.REQUEST_MESSAGE_KEY);
        // 応答電文（保守支援Ｗｅｂ）
        AbstractRmiResponseMessage replyMessage
        = (AbstractRmiResponseMessage) context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);

        hintClauseSel.setComment(HINT_SEL);

        // 入力内容のチェック
        if (reqMessage instanceof ReqStartRemoteCtrl) {
            // （遠隔制御開始要求電文）の場合
            ReqStartRemoteCtrl req = (ReqStartRemoteCtrl) reqMessage;
            ResStartRemoteCtrl reply = (ResStartRemoteCtrl) replyMessage;
            // 個別パラメータチェック処理
            doParamCheck(req, reply, conn);

        } else if (reqMessage instanceof ReqEndRemoteCtrl) {
            // （遠隔制御終了要求電文）の場合
            ReqEndRemoteCtrl req = (ReqEndRemoteCtrl) reqMessage;
            ResEndRemoteCtrl reply = (ResEndRemoteCtrl) replyMessage;
            // 個別パラメータチェック処理
            doParamCheck(req, reply, conn);

        } else if (reqMessage instanceof ReqStartTemptSetupValGet) {
            // （温度設定値取得開始要求電文）の場合
            ReqStartTemptSetupValGet req = (ReqStartTemptSetupValGet) reqMessage;
            ResStartTemptSetupValGet reply = (ResStartTemptSetupValGet) replyMessage;
            // 個別パラメータチェック処理
            doParamCheck(req, reply, conn);

        } else if (reqMessage instanceof ReqEndTemptSetupValGet) {
            // （温度設定値取得終了要求電文）の場合
            ReqEndTemptSetupValGet req = (ReqEndTemptSetupValGet) reqMessage;
            ResEndTemptSetupValGet reply = (ResEndTemptSetupValGet) replyMessage;
            // 個別パラメータチェック処理
            doParamCheck(req, reply, conn);

        } else if (reqMessage instanceof ReqDoAirconEquipRemoteCtrl) {
            // （ＭＡＣＳIV空調設備用遠隔制御要求電文）の場合
            ReqDoAirconEquipRemoteCtrl req = (ReqDoAirconEquipRemoteCtrl) reqMessage;
            ResDoAirconEquipRemoteCtrl reply = (ResDoAirconEquipRemoteCtrl) replyMessage;
            // 個別パラメータチェック処理
            doParamCheck(req, reply, conn);

        } else if (reqMessage instanceof ReqDoAirconEquipTemptSetupValChg) {
            // （ＭＡＣＳ空調設備用温度設定値変更要求電文）の場合
            ReqDoAirconEquipTemptSetupValChg req = (ReqDoAirconEquipTemptSetupValChg) reqMessage;
            ResDoAirconEquipTemptSetupValChg reply = (ResDoAirconEquipTemptSetupValChg) replyMessage;
            // 個別パラメータチェック処理
            doParamCheck(req, reply, conn);

        } else {
            // 上記以外の場合
            // エラーログ出力
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId(reqMessage.getUserId());
            logHelper.setMessageId(ABNORMAL_MSG_ERROR);
            logHelper.writeLog();
            replyMessage.editAsFatalErrorMessage();

            throw new EscapeBusinessComponentException();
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
     * <p>[概 要] RMI要求パラメータクラスのクラス名を取得して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message RMI要求パラメータ
     * @return RMI要求パラメータのクラス名
     */
    private String getRequestClassName(AbstractRmiRequestMessage message) {
        String className = message.getClass().getName();
        return className.substring(className.lastIndexOf(".") + 1);
    }


    /**
     * <p>[概 要] 「遠隔制御開始要求電文」の個別パラメータチェック処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 遠隔制御開始要求電文
     * @param reply 遠隔制御開始応答電文
     * @param conn DBコネクション
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void doParamCheck(ReqStartRemoteCtrl req, ResStartRemoteCtrl reply,
            DBConnection conn)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        try {
            // III-V1-5-1 変更開始
            //// 激甚状態
            //String opcSbtCd = req.getOpcSbtCd();
            //if (!isValidOpcSbtCd(conn, req.getUserId(), opcSbtCd)) {
            if (!OperatingSiteStateManager.isOperatingSite(conn)) {
                // 自サーバが運用中サイトではない場合
            // III-V1-5-1 変更終了    
                // CWK2-0034FC2 修正開始
                //// エラーログ出力
                //writeErrorLog(FUNCTION_NAME, req.getUserId(), GEKIJIN_ERROR);
                // 情報ログ出力
                writeInformationLog(FUNCTION_NAME, req.getUserId(), GEKIJIN_ERROR);
                // CWK2-0034FC2 修正終了
                reply.editAsFatalErrorMessage();

                throw new EscapeBusinessComponentException();
            }

            // 監視装置ＩＤ
            String sotiId = req.getSotiId();
            // 必須チェック
            if (!isNotBlankSotiId(sotiId)) {
                // エラーログ出力
                writeErrorLogParam(FUNCTION_NAME, req.getUserId(),
                        new String[]{getRequestClassName(req), "sotiId = " + req.getSotiId()});
                // ステータス（異常）
                reply.setStat(ResDoAirconEquipTemptSetupValChg.STAT_ERROR);
                // エラー内容（対象監視装置なし）
                reply.setErrorNaiyo(ResDoAirconEquipTemptSetupValChg.ERRORNAIYO_NO_TARGET);

                throw new EscapeBusinessComponentException();
            }
            // 個別チェック
            if (!isValidSotiId(sotiId)) {
                // エラーログ出力
                writeErrorLogParam(FUNCTION_NAME, req.getUserId(),
                        new String[]{getRequestClassName(req), "sotiId = " + req.getSotiId()});
                reply.editAsFatalErrorMessage();

                throw new EscapeBusinessComponentException();
            }
            // 存在チェック
            if (!isExistSotiId(sotiId, conn)) {
                // エラーログ出力
                writeErrorLogParam(FUNCTION_NAME, req.getUserId(),
                        new String[]{getRequestClassName(req), "sotiId = " + req.getSotiId()});
                // ステータス（異常）
                reply.setStat(ResStartRemoteCtrl.STAT_ERROR);
                // エラー内容（対象監視装置なし）
                reply.setErrorNaiyo(ResStartRemoteCtrl.ERRORNAIYO_NO_TARGET);

                throw new EscapeBusinessComponentException();
            }

            // 情報取得フラグ
            String infoGetFlag = req.getInfoGetFlag();
            if (!isValidInfoGetFlag(infoGetFlag)) {
                // エラーログ出力
                writeErrorLogParam(FUNCTION_NAME, req.getUserId(),
                        new String[]{getRequestClassName(req), "infoGetFlag = " + req.getInfoGetFlag()});
                reply.editAsFatalErrorMessage();

                throw new EscapeBusinessComponentException();
            }
        } catch (SQLException e) {
            // データベースアクセスエラー
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }


    /**
     * <p>[概 要] 「遠隔制御終了要求電文」の個別パラメータチェック処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 遠隔制御終了要求電文
     * @param reply 遠隔制御終了応答電文
     * @param conn DBコネクション
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void doParamCheck(ReqEndRemoteCtrl req, ResEndRemoteCtrl reply,
            DBConnection conn)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        try {
            // III-V1-5-1 変更開始
            //// 激甚状態
            //String opcSbtCd = req.getOpcSbtCd();
            //if (!isValidOpcSbtCd(conn, req.getUserId(), opcSbtCd)) {
            if (!OperatingSiteStateManager.isOperatingSite(conn)) {
                // 自サーバが運用中サイトではない場合
            // III-V1-5-1 変更終了  
                // CWK2-0034FC2 修正開始
                //// エラーログ出力
                //writeErrorLog(FUNCTION_NAME, req.getUserId(), GEKIJIN_ERROR);
                // 情報ログ出力
                writeInformationLog(FUNCTION_NAME, req.getUserId(), GEKIJIN_ERROR);
                // CWK2-0034FC2 修正終了
                reply.editAsFatalErrorMessage();

                throw new EscapeBusinessComponentException();
            }

            // 要求管理ＩＤ
            String youkyukId = req.getYoukyukId();
            if (!isValidYoukyukId(youkyukId)) {
                // エラーログ出力
                writeErrorLogParam(FUNCTION_NAME, req.getUserId(),
                        new String[]{getRequestClassName(req), "youkyukId = " + req.getYoukyukId()});
                reply.editAsFatalErrorMessage();

                throw new EscapeBusinessComponentException();
            }

            // 遠隔制御設定ＩＤ
            String enkseId = req.getEnkseId();
            if (!isValidEnkseId(enkseId)) {
                // エラーログ出力
                writeErrorLogParam(FUNCTION_NAME, req.getUserId(),
                        new String[]{getRequestClassName(req), "enkseId = " + req.getEnkseId()});
                reply.editAsFatalErrorMessage();

                throw new EscapeBusinessComponentException();
            }

            // 要求管理ＩＤ＋遠隔制御設定ＩＤ
            // 存在チェック
            if (!isValidReqEndRemoteCtrlYoukyukIdEnkseId(youkyukId, enkseId, conn)) {
                // エラーログ出力
                writeErrorLogParam(FUNCTION_NAME, req.getUserId(),
                        new String[]{getRequestClassName(req),
                                "youkyukId = " + req.getYoukyukId() + "," + "enkseId = " + req.getEnkseId()});
                reply.editAsFatalErrorMessage();

                throw new EscapeBusinessComponentException();
            }
        } catch (SQLException e) {
            // データベースアクセスエラー
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }


    /**
     * <p>[概 要] 「温度設定値取得開始要求電文」の個別パラメータチェック処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 温度設定値取得開始要求電文
     * @param reply 温度設定値取得開始応答電文
     * @param conn DBコネクション
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void doParamCheck(ReqStartTemptSetupValGet req, ResStartTemptSetupValGet reply,
            DBConnection conn)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        try {
            // III-V1-5-1 変更開始
            //// 激甚状態
            //String opcSbtCd = req.getOpcSbtCd();
            //if (!isValidOpcSbtCd(conn, req.getUserId(), opcSbtCd)) {
            if (!OperatingSiteStateManager.isOperatingSite(conn)) {
                // 自サーバが運用中サイトではない場合
            // III-V1-5-1 変更終了   
                // CWK2-0034FC2 修正開始
                //// エラーログ出力
                //writeErrorLog(FUNCTION_NAME, req.getUserId(), GEKIJIN_ERROR);
                // 情報ログ出力
                writeInformationLog(FUNCTION_NAME, req.getUserId(), GEKIJIN_ERROR);
                // CWK2-0034FC2 修正終了
                reply.editAsFatalErrorMessage();

                throw new EscapeBusinessComponentException();
            }

            // 監視装置ＩＤ
            String sotiId = req.getSotiId();
            // 必須チェック
            if (!isNotBlankSotiId(sotiId)) {
                // エラーログ出力
                writeErrorLogParam(FUNCTION_NAME, req.getUserId(),
                        new String[]{getRequestClassName(req), "sotiId = " + req.getSotiId()});
                // ステータス（異常）
                reply.setStat(ResDoAirconEquipTemptSetupValChg.STAT_ERROR);
                // エラー内容（対象監視装置なし）
                reply.setErrorNaiyo(ResDoAirconEquipTemptSetupValChg.ERRORNAIYO_NO_TARGET);

                throw new EscapeBusinessComponentException();
            }
            // 個別チェック
            if (!isValidSotiId(sotiId)) {
                // エラーログ出力
                writeErrorLogParam(FUNCTION_NAME, req.getUserId(),
                        new String[]{getRequestClassName(req), "sotiId = " + req.getSotiId()});
                reply.editAsFatalErrorMessage();

                throw new EscapeBusinessComponentException();
            }
            // 存在チェック
            if (!isExistSotiId(sotiId, conn)) {
                // エラーログ出力
                writeErrorLogParam(FUNCTION_NAME, req.getUserId(),
                        new String[]{getRequestClassName(req), "sotiId = " + req.getSotiId()});
                // ステータス（異常）
                reply.setStat(ResStartTemptSetupValGet.STAT_ERROR);
                // エラー内容（対象監視装置なし）
                reply.setErrorNaiyo(ResStartTemptSetupValGet.ERRORNAIYO_NO_TARGET);

                throw new EscapeBusinessComponentException();
            }

            // ゾーン番号
            String zoneNo = req.getZoneNo();
            if (!isValidZoneNo(zoneNo, true)) {
                // エラーログ出力
                writeErrorLogParam(FUNCTION_NAME, req.getUserId(),
                        new String[]{getRequestClassName(req), "zoneNo = " + req.getZoneNo()});
                reply.editAsFatalErrorMessage();

                throw new EscapeBusinessComponentException();
            }
            // 関連チェック
            String ondgId = chkReqStartTemptSetupValGetSotiIdZoneNo(sotiId, zoneNo, req, conn);
            if (ondgId != null) {
                // CWK2-0024FC2 修正開始
                // エラーログ出力
                //writeErrorLog(FUNCTION_NAME, req.getUserId(),
                //        TEMPT_SETUP_REQ_CONFIRM_ERROR, new String[] {ondgId});
                writeInformationLog(FUNCTION_NAME, req.getUserId(),
                        TEMPT_SETUP_REQ_CONFIRM_ERROR, new String[] {ondgId});
                // CWK2-0024FC2 修正終了
                reply.editAsFatalErrorMessage();

                throw new EscapeBusinessComponentException();
            }
        } catch (SQLException e) {
            // データベースアクセスエラー
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }


    /**
     * <p>[概 要] 「温度設定値取得終了要求電文」の個別パラメータチェック処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 温度設定値取得終了要求電文
     * @param reply 温度設定値取得終了応答電文
     * @param conn DBコネクション
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void doParamCheck(ReqEndTemptSetupValGet req, ResEndTemptSetupValGet reply,
            DBConnection conn)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        try {
            // III-V1-5-1 変更開始
            //// 激甚状態
            //String opcSbtCd = req.getOpcSbtCd();
            //if (!isValidOpcSbtCd(conn, req.getUserId(), opcSbtCd)) {
            if (!OperatingSiteStateManager.isOperatingSite(conn)) {
                // 自サーバが運用中サイトではない場合
            // III-V1-5-1 変更終了
                // CWK2-0034FC2 修正開始
                //// エラーログ出力
                //writeErrorLog(FUNCTION_NAME, req.getUserId(), GEKIJIN_ERROR);
                // 情報ログ出力
                writeInformationLog(FUNCTION_NAME, req.getUserId(), GEKIJIN_ERROR);
                // CWK2-0034FC2 修正終了
                reply.editAsFatalErrorMessage();

                throw new EscapeBusinessComponentException();
            }

            // 温度情報グループＩＤ
            String ondgId = req.getOndgId();
            if (!isValidOndgId(ondgId)) {
                // エラーログ出力
                writeErrorLogParam(FUNCTION_NAME, req.getUserId(),
                        new String[]{getRequestClassName(req), "ondgId = " + req.getOndgId()});
                reply.editAsFatalErrorMessage();

                throw new EscapeBusinessComponentException();
            }
            // 存在チェック
            if (!isValidReqEndTemptSetupValGetOndgId(ondgId, conn)) {
                // エラーログ出力
                writeErrorLogParam(FUNCTION_NAME, req.getUserId(),
                        new String[]{getRequestClassName(req), "ondgId = " + req.getOndgId()});
                reply.editAsFatalErrorMessage();

                throw new EscapeBusinessComponentException();
            }
        } catch (SQLException e) {
            // データベースアクセスエラー
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }


    /**
     * <p>[概 要] 「ＭＡＣＳIV空調設備用遠隔制御要求電文」の個別パラメータチェック処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req ＭＡＣＳIV空調設備用遠隔制御要求電文
     * @param reply ＭＡＣＳIV空調設備用遠隔制御応答電文
     * @param conn DBコネクション
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void doParamCheck(ReqDoAirconEquipRemoteCtrl req, ResDoAirconEquipRemoteCtrl reply,
            DBConnection conn)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        try {
            // III-V1-5-1 変更開始
            //// 激甚状態
            //String opcSbtCd = req.getOpcSbtCd();
            //if (!isValidOpcSbtCd(conn, req.getUserId(), opcSbtCd)) {
            if (!OperatingSiteStateManager.isOperatingSite(conn)) {
                // 自サーバが運用中サイトではない場合
            // III-V1-5-1 変更終了
                // CWK2-0034FC2 修正開始
                //// エラーログ出力
                //writeErrorLog(FUNCTION_NAME, req.getUserId(), GEKIJIN_ERROR);
                // 情報ログ出力
                writeInformationLog(FUNCTION_NAME, req.getUserId(), GEKIJIN_ERROR);
                // CWK2-0034FC2 修正終了
                reply.editAsFatalErrorMessage();

                throw new EscapeBusinessComponentException();
            }

            // 監視装置ＩＤ
            String sotiId = req.getSotiId();
            // 必須チェック
            if (!isNotBlankSotiId(sotiId)) {
                // エラーログ出力
                writeErrorLogParam(FUNCTION_NAME, req.getUserId(),
                        new String[]{getRequestClassName(req), "sotiId = " + req.getSotiId()});
                // ステータス（異常）
                reply.setStat(ResDoAirconEquipTemptSetupValChg.STAT_ERROR);
                // エラー内容（対象監視装置なし）
                reply.setErrorNaiyo(ResDoAirconEquipTemptSetupValChg.ERRORNAIYO_NO_TARGET);

                throw new EscapeBusinessComponentException();
            }
            // 個別チェック
            if (!isValidSotiId(sotiId)) {
                // エラーログ出力
                writeErrorLogParam(FUNCTION_NAME, req.getUserId(),
                        new String[]{getRequestClassName(req), "sotiId = " + req.getSotiId()});
                reply.editAsFatalErrorMessage();

                throw new EscapeBusinessComponentException();
            }
            // 存在チェック
            if (!isExistSotiId(sotiId, conn)) {
                // エラーログ出力
                writeErrorLogParam(FUNCTION_NAME, req.getUserId(),
                        new String[]{getRequestClassName(req), "sotiId = " + req.getSotiId()});
                // ステータス（異常）
                reply.setStat(ResDoAirconEquipRemoteCtrl.STAT_ERROR);
                // エラー内容（対象監視装置なし）
                reply.setErrorNaiyo(ResDoAirconEquipRemoteCtrl.ERRORNAIYO_NO_TARGET);

                throw new EscapeBusinessComponentException();
            }
            // ＭＡＣＳ装置判定区分チェック
            if (!isValidReqDoAirconEquipRemoteCtrlSotiId(sotiId, req, conn)) {
                // エラーログ出力
                writeErrorLogParam(FUNCTION_NAME, req.getUserId(),
                        new String[]{getRequestClassName(req), "sotiId = " + req.getSotiId()});
                reply.editAsFatalErrorMessage();

                throw new EscapeBusinessComponentException();
            }

            // 繰り返し数
            String roopCount = req.getRoopCount();
            if (!isValidRoopCount(roopCount)) {
                // エラーログ出力
                writeErrorLogParam(FUNCTION_NAME, req.getUserId(),
                        new String[]{getRequestClassName(req), "roopCount = " + req.getRoopCount()});
                reply.editAsFatalErrorMessage();

                throw new EscapeBusinessComponentException();
            }
            // 存在チェック
            if (!isValidReqDoAirconEquipRemoteCtrlRoopCount(req)) {
                // エラーログ出力
                String zoneNoLength
                = (req.getZoneNo() == null ? "null" : "" + req.getZoneNo().length);
                String unitNoLength
                = (req.getUnitNo() == null ? "null" : "" + req.getUnitNo().length);
                String seigyoNaiyoLength
                = (req.getSeigyoNaiyo() == null ? "null" : "" + req.getSeigyoNaiyo().length);
                writeErrorLogParam(FUNCTION_NAME, req.getUserId(),
                        new String[]{getRequestClassName(req),
                                "roopCount = " + req.getRoopCount() + ","
                                        + "zoneNo[].length = " + zoneNoLength + ","
                                        + "unitNo[].length = " + unitNoLength + ","
                                        + "seigyoNaiyo[].length = " + seigyoNaiyoLength
                });
                reply.editAsFatalErrorMessage();

                throw new EscapeBusinessComponentException();
            }

            int count = Integer.parseInt(req.getRoopCount());
            // ゾーン番号
            for (int i = 0; i < count; i++) {
                String zoneNo = req.getZoneNo()[i];
                if (!isValidZoneNo(zoneNo, false)) {
                    // エラーログ出力
                    writeErrorLogParam(FUNCTION_NAME, req.getUserId(),
                            new String[]{getRequestClassName(req), "zoneNo[" + i + "] = " + req.getZoneNo()[i]});
                    reply.editAsFatalErrorMessage();

                    throw new EscapeBusinessComponentException();
                }
            }

            // ユニット番号
            for (int i = 0; i < count; i++) {
                String unitNo = req.getUnitNo()[i];
                if (!isValidUnitNo(unitNo)) {
                    // エラーログ出力
                    writeErrorLogParam(FUNCTION_NAME, req.getUserId(),
                            new String[]{getRequestClassName(req), "unitNo[" + i + "] = " + req.getUnitNo()[i]});
                    reply.editAsFatalErrorMessage();

                    throw new EscapeBusinessComponentException();
                }
            }

            // 制御内容
            for (int i = 0; i < count; i++) {
                String seigyoNaiyo = req.getSeigyoNaiyo()[i];
                if (!isValidSeigyoNaiyo(seigyoNaiyo)) {
                    // エラーログ出力
                    writeErrorLogParam(FUNCTION_NAME, req.getUserId(),
                            new String[]{getRequestClassName(req),
                                    "seigyoNaiyo[" + i + "] = " + req.getSeigyoNaiyo()[i]});
                    reply.editAsFatalErrorMessage();

                    throw new EscapeBusinessComponentException();
                }

                // 監視装置ＩＤ＋制御内容
                // 存在チェック
                if (!isValidReqDoAirconEquipRemoteCtrlSotiIdSeigyoNaiyo(sotiId, seigyoNaiyo, req, conn)) {
                    // エラーログ出力
                    writeErrorLogParam(FUNCTION_NAME, req.getUserId(),
                            new String[]{getRequestClassName(req),
                                    "sotiId = " + req.getSotiId()
                                    + "," + "seigyoNaiyo[" + i + "] = " + req.getSeigyoNaiyo()[i]});
                    reply.editAsFatalErrorMessage();

                    throw new EscapeBusinessComponentException();
                }
            }

            // 強制フラグ
            String compulActFlag = req.getCompulActFlag();
            if (!isValidCompulActFlag(compulActFlag)) {
                // エラーログ出力
                writeErrorLogParam(FUNCTION_NAME, req.getUserId(),
                        new String[]{getRequestClassName(req), "compulActFlag = " + req.getCompulActFlag()});
                reply.editAsFatalErrorMessage();

                throw new EscapeBusinessComponentException();
            }

            // 要求デバイス元
            String divSbtFlag = req.getDivSbtFlag();
            if (!isValidDivSbtFlag(divSbtFlag)) {
                // エラーログ出力
                writeErrorLogParam(FUNCTION_NAME, req.getUserId(),
                        new String[]{getRequestClassName(req), "divSbtFlag = " + req.getDivSbtFlag()});
                reply.editAsFatalErrorMessage();

                throw new EscapeBusinessComponentException();
            }
        } catch (SQLException e) {
            // データベースアクセスエラー
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }


    /**
     * <p>[概 要] 「ＭＡＣＳ空調設備用温度設定値変更要求電文」の個別パラメータチェック処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req ＭＡＣＳ空調設備用温度設定値変更要求電文
     * @param reply ＭＡＣＳ空調設備用温度設定値変更応答電文
     * @param conn DBコネクション
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void doParamCheck(ReqDoAirconEquipTemptSetupValChg req, ResDoAirconEquipTemptSetupValChg reply,
            DBConnection conn)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        try {
            // III-V1-5-1 変更開始
            //// 激甚状態
            //String opcSbtCd = req.getOpcSbtCd();
            //if (!isValidOpcSbtCd(conn, req.getUserId(), opcSbtCd)) {
            if (!OperatingSiteStateManager.isOperatingSite(conn)) {
                // 自サーバが運用中サイトではない場合
            // III-V1-5-1 変更終了
                // CWK2-0034FC2 修正開始
                //// エラーログ出力
                //writeErrorLog(FUNCTION_NAME, req.getUserId(), GEKIJIN_ERROR);
                // 情報ログ出力
                writeInformationLog(FUNCTION_NAME, req.getUserId(), GEKIJIN_ERROR);
                // CWK2-0034FC2 修正終了
                reply.editAsFatalErrorMessage();

                throw new EscapeBusinessComponentException();
            }

            // 監視装置ＩＤ
            String sotiId = req.getSotiId();
            // 必須チェック
            if (!isNotBlankSotiId(sotiId)) {
                // エラーログ出力
                writeErrorLogParam(FUNCTION_NAME, req.getUserId(),
                        new String[]{getRequestClassName(req), "sotiId = " + req.getSotiId()});
                // ステータス（異常）
                reply.setStat(ResDoAirconEquipTemptSetupValChg.STAT_ERROR);
                // エラー内容（対象監視装置なし）
                reply.setErrorNaiyo(ResDoAirconEquipTemptSetupValChg.ERRORNAIYO_NO_TARGET);

                throw new EscapeBusinessComponentException();
            }
            // 個別チェック
            if (!isValidSotiId(sotiId)) {
                // エラーログ出力
                writeErrorLogParam(FUNCTION_NAME, req.getUserId(),
                        new String[]{getRequestClassName(req), "sotiId = " + req.getSotiId()});
                reply.editAsFatalErrorMessage();

                throw new EscapeBusinessComponentException();
            }
            // 存在チェック
            if (!isExistSotiId(sotiId, conn)) {
                // エラーログ出力
                writeErrorLogParam(FUNCTION_NAME, req.getUserId(),
                        new String[]{getRequestClassName(req), "sotiId = " + req.getSotiId()});
                // ステータス（異常）
                reply.setStat(ResDoAirconEquipTemptSetupValChg.STAT_ERROR);
                // エラー内容（対象監視装置なし）
                reply.setErrorNaiyo(ResDoAirconEquipTemptSetupValChg.ERRORNAIYO_NO_TARGET);

                throw new EscapeBusinessComponentException();
            }

            // 繰り返し数
            String roopCount = req.getRoopCount();
            if (!isValidRoopCount(roopCount)) {
                // エラーログ出力
                writeErrorLogParam(FUNCTION_NAME, req.getUserId(),
                        new String[]{getRequestClassName(req), "roopCount = " + req.getRoopCount()});
                reply.editAsFatalErrorMessage();

                throw new EscapeBusinessComponentException();
            }
            // 存在チェック
            if (!isValidReqDoAirconEquipTemptSetupValChgRoopCount(req)) {
                // エラーログ出力
                String zoneNoLength = (req.getZoneNo() == null ? "null" : "" + req.getZoneNo().length);
                String unitNoLength = (req.getUnitNo() == null ? "null" : "" + req.getUnitNo().length);
                String ondoSetLength = (req.getOndoSet() == null ? "null" : "" + req.getOndoSet().length);
                writeErrorLogParam(FUNCTION_NAME, req.getUserId(),
                        new String[]{getRequestClassName(req),
                                "roopCount = " + req.getRoopCount() + ","
                                        + "zoneNo[].length = " + zoneNoLength + ","
                                        + "unitNo[].length = " + unitNoLength + ","
                                        + "ondoSet[].length = " + ondoSetLength
                });
                reply.editAsFatalErrorMessage();

                throw new EscapeBusinessComponentException();
            }

            int count = Integer.parseInt(req.getRoopCount());
            // ゾーン番号
            for (int i = 0; i < count; i++) {
                String zoneNo = req.getZoneNo()[i];
                if (!isValidZoneNo(zoneNo, false)) {
                    // エラーログ出力
                    writeErrorLogParam(FUNCTION_NAME, req.getUserId(),
                            new String[]{getRequestClassName(req), "zoneNo = " + req.getZoneNo()[i]});
                    reply.editAsFatalErrorMessage();

                    throw new EscapeBusinessComponentException();
                }
            }

            // ユニット番号
            for (int i = 0; i < count; i++) {
                String untiNo = req.getUnitNo()[i];
                if (!isValidUnitNo(untiNo)) {
                    // エラーログ出力
                    writeErrorLogParam(FUNCTION_NAME, req.getUserId(),
                            new String[]{getRequestClassName(req), "unitNo = " + req.getUnitNo()[i]});
                    reply.editAsFatalErrorMessage();

                    throw new EscapeBusinessComponentException();
                }
            }

            // ゾーン番号・ユニット番号
            String prevZoneNo = null;
            String prevUnitNo = null;
            String zoneNo = null;
            String unitNo = null;
            for (int i = 0; i < count; i++) {
                zoneNo = req.getZoneNo()[i];
                unitNo = req.getUnitNo()[i];

                if (!isValidZoneNoUnitNo(prevZoneNo, prevUnitNo, zoneNo, unitNo)) {
                    // エラーログ出力
                    writeErrorLogParam(FUNCTION_NAME, req.getUserId(),
                            new String[]{getRequestClassName(req),
                                    "prevZoneNo = " + prevZoneNo + ","
                                            + "prevUnitNo = " + prevUnitNo + ","
                                            + "zoneNo = " + zoneNo + ","
                                            + "unitNo = " + unitNo});
                    reply.editAsFatalErrorMessage();

                    throw new EscapeBusinessComponentException();
                }

                prevZoneNo = zoneNo;
                prevUnitNo = unitNo;
            }


            // 温度設定値
            for (int i = 0; i < count; i++) {
                String ondoSet = req.getOndoSet()[i];
                if (!isValidOndoSet(ondoSet)) {
                    // エラーログ出力
                    writeErrorLogParam(FUNCTION_NAME, req.getUserId(),
                            new String[]{getRequestClassName(req), "ondoSet = " + req.getOndoSet()[i]});
                    reply.editAsFatalErrorMessage();

                    throw new EscapeBusinessComponentException();
                }
                // 存在チェック
                if (!isValidReqDoAirconEquipTemptSetupValChgOndoSet(i, req, conn)) {
                    // エラーログ出力
                    writeErrorLogParam(FUNCTION_NAME, req.getUserId(),
                            new String[]{getRequestClassName(req), "ondoSet = " + req.getOndoSet()[i]});
                    reply.editAsFatalErrorMessage();

                    throw new EscapeBusinessComponentException();
                }
            }

            // 強制フラグ
            String compulActFlag = req.getCompulActFlag();
            if (!isValidCompulActFlag(compulActFlag)) {
                // エラーログ出力
                writeErrorLogParam(FUNCTION_NAME, req.getUserId(),
                        new String[]{getRequestClassName(req), "compulActFlag = " + req.getCompulActFlag()});
                reply.editAsFatalErrorMessage();

                throw new EscapeBusinessComponentException();
            }

            // 要求デバイス元
            String divSbtFlag = req.getDivSbtFlag();
            if (!isValidDivSbtFlag(divSbtFlag)) {
                // エラーログ出力
                writeErrorLogParam(FUNCTION_NAME, req.getUserId(),
                        new String[]{getRequestClassName(req), "divSbtFlag = " + req.getDivSbtFlag()});
                reply.editAsFatalErrorMessage();

                throw new EscapeBusinessComponentException();
            }

            // 制御可能判定（運転状態変更可否のチェック）
            for (int i = 0; i < count; i++) {
                zoneNo = req.getZoneNo()[i];
                unitNo = req.getUnitNo()[i];
                String ondoSet = req.getOndoSet()[i];
                if (!isValidReqDoAirconEquipRemoteCtrlTemptSetuoChgConfirm(sotiId, zoneNo, unitNo, ondoSet,
                        req, conn)) {
                    // CWK2-0026FC2 修正開始
                    // エラーログ出力
                    //writeErrorLog(FUNCTION_NAME, req.getUserId(),
                    //        OPE_STAT_CHG_REQ_CONFIRM_ERROR, new String[] {sotiId, zoneNo, unitNo});
                    writeInformationLog(FUNCTION_NAME, req.getUserId(),
                            OPE_STAT_CHG_REQ_CONFIRM_ERROR, new String[] {sotiId, zoneNo, unitNo});
                    // CWK2-0026FC2 修正終了
                    reply.editAsFatalErrorMessage();

                    throw new EscapeBusinessComponentException();
                }
            }
        } catch (SQLException e) {
            // データベースアクセスエラー
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    // III-V1-5-1 削除開始
    ///**
    // * <p>[概 要] 東西ＯＰＣ識別ＣＤの入力チェックを行います。</p>
    // * <p>[詳 細] 激甚状態チェック を行います。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param conn ＤＢコネクション
    // * @param userId ユーザＩＤ
    // * @param opcSbtCd 東西ＯＰＣ識別ＣＤ
    // * @return 正しい値なら true、そうでなければ false
    // * @throws SQLException データベースアクセスエラーが発生した場合
    //*/
    //private boolean isValidOpcSbtCd(DBConnection conn, String userId, String opcSbtCd)
    //        throws SQLException {

        //// 激甚状態を取得
        //int gekijin = OpcStateManager.getGekijinFlg(conn, Integer.parseInt(opcSbtCd));
        //if ((gekijin == GekijinFlgConstants.CHANGE_DELIVERY)
        //        || (gekijin == GekijinFlgConstants.RETURN_RECEIPT)) {
        //    return false;
        //}
        //
        //return true;
    //}    
    // III-V1-5-1 削除終了


    /**
     * <p>[概 要] 監視装置ＩＤの必須チェックを行います。</p>
     * <p>[詳 細] 必須チェックを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sotiId 監視装置ＩＤ
     * @return 正しい値なら true、そうでなければ false
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private boolean isNotBlankSotiId(String sotiId)
            throws SQLException {

        // 必須チェック
        if (!InputChecker.necessityCheck(sotiId)) {
            return false;
        }

        return true;
    }


    /**
     * <p>[概 要] 監視装置ＩＤの入力チェックを行います。</p>
     * <p>[詳 細] 英数字チェック、桁数チェック を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sotiId 監視装置ＩＤ
     * @return 正しい値なら true、そうでなければ false
     */
    private boolean isValidSotiId(String sotiId) {

        // 英数字チェック
        if (!InputChecker.alphaNumericCheck(sotiId)) {
            return false;
        }

        // 桁数チェック
        if (sotiId.length() != 32) {
            return false;
        }

        return true;
    }


    /**
     * <p>[概 要] 監視装置ＩＤの存在チェックを行います。</p>
     * <p>[詳 細] 必須チェック、監視装置エンティティにアクセスを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sotiId 監視装置ＩＤ
     * @param conn DBコネクション
     * @return 監視装置エンティティに存在しているなら true、そうでなければ false
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private boolean isExistSotiId(String sotiId, DBConnection conn)
            throws SQLException {

        // 検索条件
        where.clear();
        where.stringColumn("A_SOTI_ID").equal(sotiId);
        where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);
        where.intColumn("A_SOTI_IF_CD").notEqual(SotiIfCdConstants.SNMP);
        // 検索実行、エラー判定
        if (SimpleSQLExecuter.selectCount(conn, "E_SOTI", where, hintClauseSel) == 0) {
            return false;
        }

        return true;
    }


    /**
     * <p>[概 要] 情報取得フラグの入力チェックを行います。</p>
     * <p>[詳 細] 必須チェック、範囲チェック を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param infoGetFlag 情報取得フラグ
     * @return 正しい値なら true、そうでなければ false
     */
    private boolean isValidInfoGetFlag(String infoGetFlag) {

        // 必須チェック
        if (!InputChecker.necessityCheck(infoGetFlag)) {
            return false;
        }

        // 範囲チェック
        if (!INFOGETFLAG_OPERATION_STATE.equals(infoGetFlag)) {
            return false;
        }

        return true;
    }


    /**
     * <p>[概 要] 要求管理ＩＤの入力チェックを行います。</p>
     * <p>[詳 細] 必須チェック、数字チェック、桁数チェック を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param youkyukId 要求管理ＩＤ
     * @return 正しい値なら true、そうでなければ false
     */
    private boolean isValidYoukyukId(String youkyukId) {

        // 必須チェック
        if (!InputChecker.necessityCheck(youkyukId)) {
            return false;
        }

        // 数字チェック
        if (!InputChecker.numericCheck(youkyukId)) {
            return false;
        }

        // 桁数チェック
        if (youkyukId.length() != 16) {
            return false;
        }

        return true;
    }


    /**
     * <p>[概 要] 遠隔制御設定ＩＤの入力チェックを行います。</p>
     * <p>[詳 細] 必須チェック、数字チェック、桁数チェック を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param enkseId 遠隔制御設定ＩＤ
     * @return 正しい値なら true、そうでなければ false
     */
    private boolean isValidEnkseId(String enkseId) {

        // 必須チェック
        if (!InputChecker.necessityCheck(enkseId)) {
            return false;
        }

        // 数字チェック
        if (!InputChecker.numericCheck(enkseId)) {
            return false;
        }

        // 桁数チェック
        if (enkseId.length() != 16) {
            return false;
        }

        return true;
    }


    /**
     * <p>[概 要] ゾーン番号の入力チェックを行います。</p>
     * <p>[詳 細] 必須チェック、数字チェック、桁数チェック、範囲チェック を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param zoneNo ゾーン番号
     * @param zoneFlg 全ゾーンを許可するなら true、許可しないならば false
     * @return 正しい値なら true、そうでなければ false
     */
    private boolean isValidZoneNo(String zoneNo, boolean zoneFlg) {

        // 必須チェック
        if (!InputChecker.necessityCheck(zoneNo)) {
            return false;
        }

        // 数字チェック
        if (!InputChecker.numericCheck(zoneNo)) {
            return false;
        }

        // 桁数チェック
        if (!InputChecker.lengthCheck(zoneNo, 1)) {
            return false;
        }

        // 範囲チェック
        if (zoneFlg) {
            // 全ゾーンを許可する場合
            if (Integer.parseInt(zoneNo) < 0 || Integer.parseInt(zoneNo) > 5) {
                return false;
            }
        } else {
            // 上記以外（許可しない）場合
            if (Integer.parseInt(zoneNo) < 1 || Integer.parseInt(zoneNo) > 5) {
                return false;
            }
        }

        return true;
    }


    /**
     * <p>[概 要] 温度情報グループＩＤの入力チェックを行います。</p>
     * <p>[詳 細] 必須チェック、数字チェック、桁数チェック を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ondgId 温度情報グループＩＤ
     * @return 正しい値なら true、そうでなければ false
     */
    private boolean isValidOndgId(String ondgId) {

        // 必須チェック
        if (!InputChecker.necessityCheck(ondgId)) {
            return false;
        }

        // 数字チェック
        if (!InputChecker.numericCheck(ondgId)) {
            return false;
        }

        // 桁数チェック
        if (ondgId.length() != 16) {
            return false;
        }

        return true;
    }


    /**
     * <p>[概 要] 繰り返し数の入力チェックを行います。</p>
     * <p>[詳 細] 必須チェック、数字チェック、桁数チェック、範囲チェック を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param roopCount 繰り返し数
     * @return 正しい値なら true、そうでなければ false
     */
    private boolean isValidRoopCount(String roopCount) {

        // 必須チェック
        if (!InputChecker.necessityCheck(roopCount)) {
            return false;
        }

        // 数字チェック
        if (!InputChecker.numericCheck(roopCount)) {
            return false;
        }

        // 桁数チェック
        if (!InputChecker.lengthCheck(roopCount, 3)) {
            return false;
        }

        // 範囲チェック
        if (Integer.parseInt(roopCount) < 1) {
            return false;
        }

        return true;
    }


    /**
     * <p>[概 要] ユニット番号の入力チェックを行います。</p>
     * <p>[詳 細] 必須チェック、数字チェック、桁数チェック、範囲チェック を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param unitNo ユニット番号
     * @return 正しい値なら true、そうでなければ false
     */
    private boolean isValidUnitNo(String unitNo) {

        // 必須チェック
        if (!InputChecker.necessityCheck(unitNo)) {
            return false;
        }

        // 数字チェック
        if (!InputChecker.numericCheck(unitNo)) {
            return false;
        }

        // 桁数チェック
        if (!InputChecker.lengthCheck(unitNo, 2)) {
            return false;
        }

        // 範囲チェック
        if (Integer.parseInt(unitNo) < 1 || Integer.parseInt(unitNo) > 20) {
            return false;
        }

        return true;
    }


    /**
     * <p>[概 要] ゾーン番号、ユニット番号の入力チェックを行います。</p>
     * <p>[詳 細] ゾーン番号、ユニット番号の並び順チェック を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param prevZoneNo 前回のゾーン番号
     * @param prevUnitNo 前回のユニット番号
     * @param zoneNo ゾーン番号
     * @param unitNo ユニット番号
     * @return 正しい値なら true、そうでなければ false
     */
    boolean isValidZoneNoUnitNo(String prevZoneNo, String prevUnitNo, String zoneNo, String unitNo) {

        // ゾーン番号
        if (prevZoneNo != null) {
            // 前回ありの場合
            if (Integer.parseInt(prevZoneNo) > Integer.parseInt(zoneNo)) {
                // 前回より小さなゾーン番号の場合

                return false;
            }
        }

        // ユニット番号
        if (prevZoneNo != null && prevUnitNo != null) {
            // 前回ありの場合
            if (Integer.parseInt(prevZoneNo) == Integer.parseInt(zoneNo)) {
                // ゾーンが変わっていない場合
                if (Integer.parseInt(prevUnitNo) > Integer.parseInt(unitNo)) {
                    // 前回より小さなユニット番号の場合

                    return false;
                }
            }
        }

        return true;
    }


    /**
     * <p>[概 要] 制御内容の入力チェックを行います。</p>
     * <p>[詳 細] 必須チェック、数字チェック、桁数チェック を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param seigyoNaiyo 制御内容
     * @return 正しい値なら true、そうでなければ false
     */
    private boolean isValidSeigyoNaiyo(String seigyoNaiyo) {

        // 必須チェック
        if (!InputChecker.necessityCheck(seigyoNaiyo)) {
            return false;
        }

        // 数字チェック
        if (!InputChecker.numericCheck(seigyoNaiyo)) {
            return false;
        }

        // 桁数チェック
        if (seigyoNaiyo.length() != 2) {
            return false;
        }

        return true;
    }


    /**
     * <p>[概 要] 強制フラグの入力チェックを行います。</p>
     * <p>[詳 細] 必須チェック、範囲チェック を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param compulActFlag 強制フラグ
     * @return 正しい値なら true、そうでなければ false
     */
    private boolean isValidCompulActFlag(String compulActFlag) {

        // 必須チェック
        if (!InputChecker.necessityCheck(compulActFlag)) {
            return false;
        }

        // 範囲チェック
        if (!COMPULACTFLAG_NORMAL.equals(compulActFlag)
                && !COMPULACTFLAG_COMPUL.equals(compulActFlag)) {
            return false;
        }

        return true;
    }


    /**
     * <p>[概 要] 要求デバイス元の入力チェックを行います。</p>
     * <p>[詳 細] 必須チェック、範囲チェック を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param divSbtFlag 要求デバイス元
     * @return 正しい値なら true、そうでなければ false
     */
    private boolean isValidDivSbtFlag(String divSbtFlag) {

        // 必須チェック
        if (!InputChecker.necessityCheck(divSbtFlag)) {
            return false;
        }

        // 数字チェック
        if (!InputChecker.numericCheck(divSbtFlag)) {
            return false;
        }

        // 桁数チェック
        if (divSbtFlag.getBytes().length != 1) {
            return false;
        }

        return true;
    }


    /**
     * <p>[概 要] 温度設定値の入力チェックを行います。</p>
     * <p>[詳 細] 必須チェック、範囲チェック を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ondoSet 温度設定値
     * @return 正しい値なら true、そうでなければ false
     */
    private boolean isValidOndoSet(String ondoSet) {

        // 必須チェック
        if (ondoSet == null) {
            return false;
        }

        // 数字チェック
        // 数字かスペース
        if (!ondoSet.trim().equals("")) {
            if (!InputChecker.numericCheck(ondoSet)) {
                return false;
            }
        }

        // 桁数チェック
        if (ondoSet.length() != 3) {
            return false;
        }

        return true;
    }


    /**
     * <p>[概 要] 「遠隔制御終了要求電文」要求管理ＩＤ＋遠隔制御設定ＩＤの存在チェックを行います。</p>
     * <p>[詳 細] 要求管理エンティティにアクセスを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param youkyukId 要求管理ＩＤ
     * @param enkseId 遠隔制御設定ＩＤ
     * @param conn DBコネクション
     * @return 要求管理エンティティに存在しているなら true、そうでなければ false
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private boolean isValidReqEndRemoteCtrlYoukyukIdEnkseId(String youkyukId, String enkseId, DBConnection conn)
            throws SQLException {

        // 検索条件
        where.clear();
        where.longColumn("A_YOUKYUK_ID").equal(Long.parseLong(youkyukId));
        where.longColumn("A_ENKSE_ID").equal(Long.parseLong(enkseId));
        where.longColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.REMOTE_CONTROL);
        // 検索実行、エラー判定
        if (SimpleSQLExecuter.selectCount(conn, "E_REQUEST", where, hintClauseSel) == 0) {
            return false;
        }

        return true;
    }


    /**
     * <p>[概 要] 「温度設定値取得開始要求電文」温度取得制御依頼済みチェックを行います。</p>
     * <p>[詳 細] 指定する監視装置のゾーン番号で温度取得制御依頼済みチェックを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sotiId 監視装置ＩＤ
     * @param zoneNo ゾーン番号
     * @param req 温度設定値取得開始要求電文
     * @param conn DBコネクション
     * @return 温度情報グループID（未制御の場合nullを返します）
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    String chkReqStartTemptSetupValGetSotiIdZoneNo(String sotiId, String zoneNo, ReqStartTemptSetupValGet req,
            DBConnection conn)
                    throws SQLException {

        String result = null;

        // conditionBO
        TemptSetupValGetReqConfirmBO conditionBO = new TemptSetupValGetReqConfirmBO();
        conditionBO.setSotiId(sotiId);
        conditionBO.setZoneNo(zoneNo);
        // DAO
        TemptSetupValGetReqConfirmDAO dao = new TemptSetupValGetReqConfirmDAO(req.getUserId());
        List resultList = (List) dao.select(conn, conditionBO);
        // エラー判定
        if (resultList.size() > 0) {
            // 取得できた場合
            TemptSetupValGetReqConfirmBO resultBO = (TemptSetupValGetReqConfirmBO) resultList.get(0);
            if (resultBO.getOndgId() != NullValueConstants.LONG_NULL) {
                // 温度情報グループIDがNULLでない場合に設定する
                result = Long.toString(resultBO.getOndgId());
            }
        }

        return result;
    }

    /**
     * <p>[概 要] 「温度設定値取得終了要求電文」温度情報グループＩＤの存在チェックを行います。</p>
     * <p>[詳 細] 温度情報エンティティにアクセスを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ondgId 温度情報グループＩＤ
     * @param conn DBコネクション
     * @return 温度情報エンティティに存在しているなら true、そうでなければ false
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private boolean isValidReqEndTemptSetupValGetOndgId(String ondgId, DBConnection conn)
            throws SQLException {

        // 検索条件
        where.clear();
        where.longColumn("A_ONDG_ID").equal(Long.parseLong(ondgId));
        // 検索実行、エラー判定
        if (SimpleSQLExecuter.selectCount(conn, "E_ONDO", where, hintClauseSel) == 0) {
            return false;
        }

        return true;
    }


    /**
     * <p>[概 要] 「ＭＡＣＳIV空調設備用遠隔制御要求電文」装置ＩＤのチェックを行います。</p>
     * <p>[詳 細] 装置ＩＤで指定する装置がＭＡＣＳIV装置であるかチェックします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sotiId 装置ＩＤ
     * @param req ＭＡＣＳIV空調設備用遠隔制御要求電文
     * @param conn DBコネクション
     * @return 正しい値なら true、そうでなければ false
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private boolean isValidReqDoAirconEquipRemoteCtrlSotiId(String sotiId, ReqDoAirconEquipRemoteCtrl req,
            DBConnection conn)
                    throws SQLException {

        int sotiKbnCd = NullValueConstants.INT_NULL;
        // conditionBO
        EquipDivGetBO conditionBO = new EquipDivGetBO();
        conditionBO.setSotiId(sotiId);
        // DAO
        EquipDivGetDAO dao = new EquipDivGetDAO(req.getUserId());
        List resultList = (List) dao.select(conn, conditionBO);
        // エラー判定
        if (resultList.size() > 0) {
            // 取得できた場合
            EquipDivGetBO resultBO = (EquipDivGetBO) resultList.get(0);
            sotiKbnCd = resultBO.getSotikbnCd();
        } else {
            // 取得できなかった場合
            return false;
        }

        String macsSotiKbn = null;
        // 汎用コードマスタ（ＭＡＣＳ装置区分判定コード取得）
        macsSotiKbn = MultipurpCodeManager.getMultipurpCode(conn,
                MultipurpCodeManager.MACS_EQUIPMENT_JUDGE_KBN, Integer.toString(sotiKbnCd),
                MultipurpCodeManager.CODE_PROP1);
        if (macsSotiKbn == null) {
            //  取得できなかったの場合
            return false;
        }

        // ＭＡＣＳ装置判定
        if (!MACS_EQUIPMENT_JUDGE_KBN_4.equals(macsSotiKbn)) {
            // ＭＡＣＳIV以外の場合
            return false;
        }

        return true;
    }


    /**
     * <p>[概 要] 「ＭＡＣＳⅣ空調設備用遠隔制御要求電文」電文長のチェックを行います。</p>
     * <p>[詳 細] 繰り返し数がゾーン番号、ユニット番号、制御内容の繰り返し数とあっているかチェックします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req ＭＡＣＳⅣ空調設備用遠隔制御要求電文
     * @return 正しい値なら true、そうでなければ false
     */
    private boolean isValidReqDoAirconEquipRemoteCtrlRoopCount(ReqDoAirconEquipRemoteCtrl req) {

        int roopCount = Integer.parseInt(req.getRoopCount());
        // ゾーン番号
        if (req.getZoneNo() == null || req.getZoneNo().length != roopCount) {
            return false;
        }
        // ユニット番号
        if (req.getUnitNo() == null || req.getUnitNo().length != roopCount) {
            return false;
        }
        // 制御内容
        if (req.getSeigyoNaiyo() == null || req.getSeigyoNaiyo().length != roopCount) {
            return false;
        }

        return true;
    }


    /**
     * <p>[概 要] 「ＭＡＣＳⅣ空調設備用遠隔制御要求電文」監視装置ＩＤ＋制御内容の存在チェックを行います。</p>
     * <p>[詳 細] 要求管理エンティティにアクセスを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sotiId 監視装置ＩＤ
     * @param seigyoNaiyo 制御内容
     * @param req ＭＡＣＳⅣ空調設備用遠隔制御要求電文
     * @param conn DBコネクション
     * @return 要求管理エンティティに存在しているなら true、そうでなければ false
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private boolean isValidReqDoAirconEquipRemoteCtrlSotiIdSeigyoNaiyo(String sotiId, String seigyoNaiyo,
            ReqDoAirconEquipRemoteCtrl req, DBConnection conn)
                    throws SQLException {

        // conditionBO
        CtrlItemExistConfirmBO conditionBO = new CtrlItemExistConfirmBO();
        conditionBO.setSotiId(sotiId);                                  // 監視装置ＩＤ
        conditionBO.setSeigyokomokuCd(Integer.parseInt(seigyoNaiyo));   // 制御内容
        // DAO
        CtrlItemExistConfirmDAO dao = new CtrlItemExistConfirmDAO(req.getUserId());
        List resultList = (List) dao.select(conn, conditionBO);

        // エラー判定
        if (resultList.size() <= 0) {
            // ０件の場合
            return false;
        }

        return true;
    }


    /**
     * <p>[概 要] 「ＭＡＣＳ空調設備用温度設定値変更要求電文」電文長のチェックを行います。</p>
     * <p>[詳 細] 繰り返し数がゾーン番号、ユニット番号、温度設定値の繰り返し数とあっているかチェックします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req ＭＡＣＳ空調設備用温度設定値変更要求電文
     * @return 正しい値なら true、そうでなければ false
     */
    private boolean isValidReqDoAirconEquipTemptSetupValChgRoopCount(ReqDoAirconEquipTemptSetupValChg req) {

        int roopCount = Integer.parseInt(req.getRoopCount());
        // ゾーン番号
        if (req.getZoneNo() == null || req.getZoneNo().length != roopCount) {
            return false;
        }
        // ユニット番号
        if (req.getUnitNo() == null || req.getUnitNo().length != roopCount) {
            return false;
        }
        // 温度設定値
        if (req.getOndoSet() == null || req.getOndoSet().length != roopCount) {
            return false;
        }

        return true;
    }


    /**
     * <p>[概 要] 「ＭＡＣＳ空調設備用温度設定値変更要求電文」運転状態変更可否のチェックを行います。</p>
     * <p>[詳 細] 要求管理エンティティ、温度情報エンティティにアクセスを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sotiId 監視装置ＩＤ
     * @param zoneNo ゾーン番号
     * @param unitNo ユニット番号
     * @param ondoSet 温度設定値
     * @param req ＭＡＣＳⅣ空調設備用温度設定値変更要求電文
     * @param conn DBコネクション
     * @return 温度変更可能なら true、そうでなければ false
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private boolean isValidReqDoAirconEquipRemoteCtrlTemptSetuoChgConfirm(String sotiId, String zoneNo,
            String unitNo, String ondoSet, ReqDoAirconEquipTemptSetupValChg req, DBConnection conn)
                    throws SQLException {

        // 温度設定値が空の場合はＯＫ
        if ("".equals(ondoSet.trim())) {
            return true;
        }

        // conditionBO
        AirconTemptSetupChgConfirmBO conditionBO = new AirconTemptSetupChgConfirmBO();
        conditionBO.setSotiId(sotiId); // 監視装置ＩＤ
        conditionBO.setZoneNo(zoneNo); // ゾーン番号
        conditionBO.setUnitNo(StringUtil.leftPadding(unitNo, "0", 2)); // ユニット番号
        // DAO
        AirconTemptSetupChgConfirmDAO dao = new AirconTemptSetupChgConfirmDAO(req.getUserId());
        List resultList = (List) dao.select(conn, conditionBO);

        // エラー判定
        if (resultList.size() == 0) {
            // ０件の場合
            return false;
        }

        return true;
    }


    /**
     * <p>[概 要] 「ＭＡＣＳ空調設備用温度設定値変更要求電文」温度設定値の存在チェックを行います。</p>
     * <p>[詳 細] 要求管理エンティティにアクセスを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param count 繰り返し数
     * @param req ＭＡＣＳⅣ空調設備用温度設定値変更要求電文
     * @param conn DBコネクション
     * @return 要求管理エンティティに存在しているなら true、そうでなければ false
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private boolean isValidReqDoAirconEquipTemptSetupValChgOndoSet(
            int count, ReqDoAirconEquipTemptSetupValChg req, DBConnection conn)
                    throws SQLException {

        // RMIからの温度が"   "の場合はチェックOKとする
        if (req.getOndoSet()[count].trim().equals("")) {
            return true;
        }

        // conditionBO
        MACSEquipTemptSetupValChgReqMsgContentsConfirmCondBO conditionBO
        = new MACSEquipTemptSetupValChgReqMsgContentsConfirmCondBO();
        conditionBO.setSotiId(req.getSotiId());         // 監視装置ＩＤ
        conditionBO.setZoneNo(req.getZoneNo()[count]);  // ゾーン番号
        conditionBO.setUnitNo(StringUtil.leftPadding(req.getUnitNo()[count], "0", 2));  // ユニット番号
        // DAO
        MACSEquipTemptSetupValChgReqMsgContentsConfirmCondDAO dao
        = new MACSEquipTemptSetupValChgReqMsgContentsConfirmCondDAO(req.getUserId());
        List resultList = (List) dao.select(conn, conditionBO);

        // エラー判定
        if (resultList.size() <= 0) {
            // ０件の場合
            return false;
        }

        // resultBO
        MACSEquipTemptSetupValChgReqMsgContentsConfirmCondBO resultBO
        = (MACSEquipTemptSetupValChgReqMsgContentsConfirmCondBO) resultList.get(0);
        // 下限値
        String lowlim = resultBO.getLowlim().trim();
        // 上限値
        String higlim = resultBO.getHiglim().trim();

        // 範囲チェック
        int ondSet = Integer.parseInt(req.getOndoSet()[count]);
        if (lowlim == null || lowlim.trim().equals("")
                || higlim == null || higlim.trim().equals("")) {
            return false;
        }
        try {
            if (Integer.parseInt(lowlim) > ondSet || Integer.parseInt(higlim) < ondSet) {
                return false;
            }
        } catch (NumberFormatException e) {
            // 上限値、下限値に対する数値変換エラー
            return false;
        }

        return true;
    }

    // CWK2-0034FC2 削除開始
    //    /**
    //     * <p>[概 要] 処理異常ログを出力します。</p>
    //     * <p>[詳 細] 特にありません。</p>
    //     * <p>[備 考] 特にありません。</p>
    //     * @param functionName 実行機能名
    //     * @param userId ユーザＩＤ
    //     * @param messageId メッセージＩＤ
    //     */
    //    protected void writeErrorLog(String functionName, String userId, String messageId) {
    //
    //        ErrorLogHelper logHelper = new ErrorLogHelper();
    //        logHelper.setExecutorName(functionName);
    //        logHelper.setUserId(userId);
    //        logHelper.setMessageId(messageId);
    //        logHelper.writeLog();
    //    }
    // CWK2-0034FC2 削除終了

    // CWK2-0024FC2 削除開始
    //    /**
    //     * <p>[概 要] 処理異常ログを出力します。</p>
    //     * <p>[詳 細] 特にありません。</p>
    //     * <p>[備 考] 特にありません。</p>
    //     * @param functionName 実行機能名
    //     * @param userId ユーザＩＤ
    //     * @param messageId メッセージＩＤ
    //     * @param message メッセージ埋め込み文字列
    //     */
    //    protected void writeErrorLog(String functionName, String userId, String messageId, String[] message) {
    //
    //        ErrorLogHelper logHelper = new ErrorLogHelper();
    //        logHelper.setExecutorName(functionName);
    //        logHelper.setUserId(userId);
    //        logHelper.setMessageId(messageId);
    //        logHelper.setMessageValues(message);
    //        logHelper.writeLog();
    //    }
    // CWK2-0024FC2 削除終了

    /**
     * <p>[概 要] 情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0024 FC2 対応により追加。</p>
     * @param functionName 実行機能名
     * @param userId ユーザＩＤ
     * @param messageId メッセージＩＤ
     * @param message メッセージ埋め込み文字列
     */
    protected void writeInformationLog(String functionName, String userId, String messageId, String[] message) {

        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(message);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0034 FC2 対応により追加。</p>
     * @param functionName 実行機能名
     * @param userId ユーザＩＤ
     * @param messageId メッセージＩＤ
     */
    protected void writeInformationLog(String functionName, String userId, String messageId) {

        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(messageId);
        logHelper.writeLog();
    }

}
/*
 * $Log: MACSAirconMainteSupportMsgConfirmProcBC.java,v $
 * Revision 1.4  2017/05/24 07:58:18  h-lee
 * III-V1-5-1 変更CDレビュー反映（1.JavaDocのインデント修正)
 *
 */
