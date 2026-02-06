package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ContlKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.IraiStsCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrloutsdconnect.MacsAirconRemoteCtrlAcceptBC;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrloutsdconnect.MacsAirconTemptSetupValGetEndReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ＭＡＣＳ空調温度設定値取得終了要求処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 */
public final class MACSAirconTemptSetupValGetEndReqBC
        extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconTemptSetupValGetEndReqBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＭＡＣＳ空調遠隔制御";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "MACSAirconTemptSetupValGetEndReqBC";

    /**
     * ヒント句 (DELETE) です。
     */
    private static final String HINT_DEL = DBUtil.createDelHintComment(PG_NAME);

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(MACSAirconTemptSetupValGetEndReqBC.class);


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext コンポネントコンテキスト
     */
    public MACSAirconTemptSetupValGetEndReqBC(BusinessComponentContext componentContext) {

        super(componentContext);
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

        ReqMACSAirconTemptSetupValGetEndParamBO reqBO
        = (ReqMACSAirconTemptSetupValGetEndParamBO)
        context.get(ReqMACSAirconTemptSetupValGetEndParamBO.PARAM_KEY);

        if (MHH.isDebug()) {
            MHH.debug("ＭＡＣＳ空調温度設定値取得終了要求処理（開始）");
            MHH.debug(reqBO.toString());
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

        ReplyMACSAirconTemptSetupValGetEndParamBO replyBO
        = (ReplyMACSAirconTemptSetupValGetEndParamBO)
        context.get(ReplyMACSAirconTemptSetupValGetEndParamBO.PARAM_KEY);

        if (MHH.isDebug()) {
            MHH.debug("ＭＡＣＳ空調温度設定値取得終了要求処理（終了）");
            MHH.debug(replyBO.toString());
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
        // 共通パラメータ（要求）
        AbstractMACSAirconRemoteCtrlComponentReqParamBO reqCommonBO
                = (AbstractMACSAirconRemoteCtrlComponentReqParamBO)
                context.get(ReqMACSAirconTemptSetupValGetEndParamBO.PARAM_KEY);
        // 共通パラメータ（応答）
        AbstractMACSAirconRemoteCtrlComponentReplyParamBO replyCommonBO
                = (AbstractMACSAirconRemoteCtrlComponentReplyParamBO)
                context.get(ReplyMACSAirconTemptSetupValGetEndParamBO.PARAM_KEY);
        // 個別パラメータ（要求）
        ReqMACSAirconTemptSetupValGetEndParamBO reqBO
                = (ReqMACSAirconTemptSetupValGetEndParamBO)
                context.get(ReqMACSAirconTemptSetupValGetEndParamBO.PARAM_KEY);

        /*
         * ＭＡＣＳ空調遠隔制御（外部接続）
         * ＭＡＣＳ空調温度設定値取得終了要求電文
         */
        MacsAirconTemptSetupValGetEndReqBO macsAirconTemptSetupValGetEndReqBO
                = new MacsAirconTemptSetupValGetEndReqBO();
        // 東西OPC識別CD
        macsAirconTemptSetupValGetEndReqBO.setOpcSbtCd(reqCommonBO.getOpcSbtCd());
        // ユーザIDです。
        macsAirconTemptSetupValGetEndReqBO.setUserId(reqCommonBO.getUserId());
        // 個人ユーザID
        macsAirconTemptSetupValGetEndReqBO.setPersonalUserId(reqCommonBO.getPersonalUserId());
        // 個人氏名（漢字）
        macsAirconTemptSetupValGetEndReqBO.setPersonalUserName(reqCommonBO.getPersonalUserName());
        // 会社名
        macsAirconTemptSetupValGetEndReqBO.setCompanyNm(reqCommonBO.getCompanyNm());
        // 部署名
        macsAirconTemptSetupValGetEndReqBO.setBusyoNm(reqCommonBO.getBusyoNm());
        // 端末管理ID
        macsAirconTemptSetupValGetEndReqBO.setTermId(reqCommonBO.getTermId());
        // ユーザ区分CD
        macsAirconTemptSetupValGetEndReqBO.setUserKbnCd(reqCommonBO.getUserKbnCd());
        // 送信元機能ID
        macsAirconTemptSetupValGetEndReqBO.setSenderFunctionId(reqCommonBO.getSenderFunctionId());
        // 送信元機能名
        macsAirconTemptSetupValGetEndReqBO.setSenderFunctionName(reqCommonBO.getSenderFunctionName());
        // 送信元IPアドレス
        macsAirconTemptSetupValGetEndReqBO.setSenderIpAddress(reqCommonBO.getSenderIpAddress());
        // 振分区分（ＭＡＣＳ空調温度設定値取得終了要求）
        macsAirconTemptSetupValGetEndReqBO.setDistrbDiv(MacsAirconTemptSetupValGetEndReqBO.DISTRB_DIV);
        // 温度情報グループID
        macsAirconTemptSetupValGetEndReqBO.setOndgId(reqBO.getOndgId());
        context.put(MacsAirconTemptSetupValGetEndReqBO.PARAM_KEY, macsAirconTemptSetupValGetEndReqBO);

        try {
            // コンポーネント実行
            MacsAirconRemoteCtrlAcceptBC macsAirconRemoteCtrlAcceptBC
                    = new MacsAirconRemoteCtrlAcceptBC(context);
            macsAirconRemoteCtrlAcceptBC.action();
        } catch (EscapeBusinessComponentException e) {
            // 処理結果（正常）
            replyCommonBO.setProcessResult(ProcessResultConstants.NORMAL);
            // ステータス（正常）
            replyCommonBO.setStatus(AbstractMACSAirconRemoteCtrlComponentReplyParamBO.STAT_SUCCESS);
            // エラー内容（正常）
            replyCommonBO.setErrorNaiyo(AbstractMACSAirconRemoteCtrlComponentReplyParamBO.ERRORNAIYO_SUCCESS);

            throw e;
        }

        /*
         * 制御依頼温度取得情報の削除
         */
        try {
            WhereClause where = new WhereClause();
            HintClause hint = new HintClause();
            hint.setComment(HINT_DEL);

            // 要求管理削除
            where.clear();
            where.longColumn("A_YOUKYUK_ID").equal(reqBO.getYoukyukId());
            where.longColumn("A_CONTL_KBN").equal(ContlKbnCdConstants.TEMPT_GET);
            where.longColumn("A_IRAI_STS_CD").equal(IraiStsCdConstants.CONNECTION);
            SimpleSQLExecuter.delete(conn, "E_SEIGYO_REQ", where, hint);

            // 結果
            // エラー判定は行わない
        } catch (SQLException e) {
            // データベースアクセスエラー

            throw new BusinessComponentException(e.getMessage(), e);
        }

        // 処理結果（正常）
        replyCommonBO.setProcessResult(ProcessResultConstants.NORMAL);
        // ステータス（正常）
        replyCommonBO.setStatus(AbstractMACSAirconRemoteCtrlComponentReplyParamBO.STAT_SUCCESS);
        // エラー内容（正常）
        replyCommonBO.setErrorNaiyo(AbstractMACSAirconRemoteCtrlComponentReplyParamBO.ERRORNAIYO_SUCCESS);
    }

    /**
     * <p>[概 要] 機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機能名
     */
    public String getFunctionName() {

        return FUNCTION_NAME;
    }
}
/*
 * $Log: MACSAirconTemptSetupValGetEndReqBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
