package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.SimpleSQLExecuterUtil;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.remotectrlsetupoutsdconnect.RemoteCtrlEndReqBC;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.remotectrlsetupoutsdconnect.RemoteCtrlSetupEndReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 遠隔制御終了処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2006/06/28 CWK2-0178 PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 * @author 2006/06/28 瀧宮 善正 CWK2-0178 PT2 故障対応
 */
public final class MACSAirconRemoteCtrlEndBC
        extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconRemoteCtrlEndBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＭＡＣＳ空調遠隔制御";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(MACSAirconRemoteCtrlEndBC.class);

    /**
     * 制御依頼情報が残っている場合に出力する画面用メッセージＩＤです。
     */
    public static final String INFO_REMAIN_ERROR = "CD04014";

    /**
     * DB検索結果なしのメッセージIDです。
     */
    public static final String ERR_DB = "LZ00108";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "MACSAirconRemoteCtrlEndBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PG_NAME);


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext コンポネントコンテキスト
     */
    public MACSAirconRemoteCtrlEndBC(BusinessComponentContext componentContext) {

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

        ReqMACSAirconRemoteCtrlEndParamBO reqBO
                = (ReqMACSAirconRemoteCtrlEndParamBO)
                context.get(ReqMACSAirconRemoteCtrlEndParamBO.PARAM_KEY);

        if (MHH.isDebug()) {
            MHH.debug("遠隔制御終了処理（開始）");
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

        ReplyMACSAirconRemoteCtrlEndParamBO replyBO
                = (ReplyMACSAirconRemoteCtrlEndParamBO)
                context.get(ReplyMACSAirconRemoteCtrlEndParamBO.PARAM_KEY);

        if (MHH.isDebug()) {
            MHH.debug("遠隔制御終了処理（終了）");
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

        // ＤＢコネクション
        DBConnection conn
                = (DBConnection) context.get(DB_CONNECTION_KEY);
        // 共通パラメータ（要求）
        AbstractMACSAirconRemoteCtrlComponentReqParamBO reqCommonBO
                = (AbstractMACSAirconRemoteCtrlComponentReqParamBO)
                context.get(ReqMACSAirconRemoteCtrlEndParamBO.PARAM_KEY);
        // 共通パラメータ（応答）
        AbstractMACSAirconRemoteCtrlComponentReplyParamBO replyCommonBO
                = (AbstractMACSAirconRemoteCtrlComponentReplyParamBO)
                context.get(ReplyMACSAirconRemoteCtrlEndParamBO.PARAM_KEY);
        // 個別パラメータ（要求）
        ReqMACSAirconRemoteCtrlEndParamBO reqBO
                = (ReqMACSAirconRemoteCtrlEndParamBO)
                context.get(ReqMACSAirconRemoteCtrlEndParamBO.PARAM_KEY);

        long enkseId = NullValueConstants.LONG_NULL;

        try {
            // 要求管理テーブルから遠隔制御設定ID取得
            enkseId = enkseIdGet(conn, reqBO.getYoukyukId());
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        //CWK2-0178PT2 削除開始
//        // 要求管理のデータが取得できなかった場合
//        if (enkseId == NullValueConstants.LONG_NULL) {
//            ErrorLogHelper logHelper = new ErrorLogHelper();
//            String table = "E_REQUEST";
//            String key = "A_YOUKYUK_ID = " + reqBO.getYoukyukId()
//                            + ", A_YOUKYU_SBT = " + YoukyuSbtConstants.REMOTE_CONTROL;
//            logHelper.setExecutorName(FUNCTION_NAME);
//            logHelper.setUserId(reqCommonBO.getUserId());
//            logHelper.setMessageId(ERR_DB);
//            logHelper.setMessageValues(new Object[] {table, key});
//            logHelper.writeLog();
//            throw new EscapeBusinessComponentException();
//        }
        //CWK2-0178PT2 削除終了

        /*
         * 遠隔制御設定（外部接続）
         * 遠隔制御設定終了要求電文
         */
        RemoteCtrlSetupEndReqBO remoteCtrlSetupEndReqBO = new RemoteCtrlSetupEndReqBO();
        // 東西OPC識別CD
        remoteCtrlSetupEndReqBO.setOpcSbtCd(reqCommonBO.getOpcSbtCd());
        // ユーザID
        remoteCtrlSetupEndReqBO.setUserId(reqCommonBO.getUserId());
        // 個人ユーザID
        remoteCtrlSetupEndReqBO.setPersonalUserId(reqCommonBO.getPersonalUserId());
        // 個人氏名（漢字）
        remoteCtrlSetupEndReqBO.setPersonalUserName(reqCommonBO.getPersonalUserName());
        // 会社名
        remoteCtrlSetupEndReqBO.setCompanyNm(reqCommonBO.getCompanyNm());
        // 部署名
        remoteCtrlSetupEndReqBO.setBusyoNm(reqCommonBO.getBusyoNm());
        // 端末管理ID
        remoteCtrlSetupEndReqBO.setTermId(reqCommonBO.getTermId());
        // ユーザ区分CD
        remoteCtrlSetupEndReqBO.setUserKbnCd(reqCommonBO.getUserKbnCd());
        // 送信元機能ID
        remoteCtrlSetupEndReqBO.setSenderFunctionId(reqCommonBO.getSenderFunctionId());
        // 送信元機能名
        remoteCtrlSetupEndReqBO.setSenderFunctionName(reqCommonBO.getSenderFunctionName());
        // 送信元IPアドレス
        remoteCtrlSetupEndReqBO.setSenderIpAddress(reqCommonBO.getSenderIpAddress());
        // 画面ID
        remoteCtrlSetupEndReqBO.setGamenId(reqCommonBO.getGamenId());
        // セッションID
        remoteCtrlSetupEndReqBO.setSessionId(reqCommonBO.getSessId());
        // 起動元区分
        remoteCtrlSetupEndReqBO.setBootKbn(reqBO.getStartKbn());
        // 遠隔制御設定ID
        remoteCtrlSetupEndReqBO.setEnkseId(enkseId);
        // 保守Web識別フラグ です。
        remoteCtrlSetupEndReqBO.setHWebFlg(reqBO.getHwebFlg());
        // 再処理フラグ です。
        remoteCtrlSetupEndReqBO.setReProcFlg(reqBO.getReProcFlg());
        context.put(RemoteCtrlSetupEndReqBO.PARAM_KEY, remoteCtrlSetupEndReqBO);

        // コンポーネント実行
        try {
            RemoteCtrlEndReqBC remoteCtrlEndReqBC = new RemoteCtrlEndReqBC(context);
            remoteCtrlEndReqBC.action();
        } catch (EscapeBusinessComponentException e) {

            throw new BusinessComponentException(e.getMessage(), e);
        }

        // 処理結果（正常）
        replyCommonBO.setProcessResult(ProcessResultConstants.NORMAL);
        // ステータス
        replyCommonBO.setStatus(AbstractMACSAirconRemoteCtrlComponentReplyParamBO.STAT_SUCCESS);
        // エラー内容
        replyCommonBO.setErrorNaiyo(AbstractMACSAirconRemoteCtrlComponentReplyParamBO.ERRORNAIYO_SUCCESS);
    }

    /**
     * <p>[概 要] 要求管理の遠隔制御設定IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param youkyukId 要求管理ID
     * @return 遠隔制御設定ID取得結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private long enkseIdGet(DBConnection conn, long youkyukId)
                    throws SQLException {
        WhereClause where = new WhereClause();
        SelectClause selClause = new SelectClause();
        OrderByClause ordClause = new OrderByClause();
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT_SEL);
        // 項目
        selClause.column("A_ENKSE_ID");

        // 検索条件
        where.longColumn("A_YOUKYUK_ID").equal(youkyukId);
        where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.REMOTE_CONTROL);
        // 処理実行
        Iterator it = SimpleSQLExecuter.select(conn, "E_REQUEST", selClause, where,
                        ordClause, hintClauseSel).iterator();
        HashMap data = null;
        long enkseId = NullValueConstants.LONG_NULL;
        if (it.hasNext()) {
            data = (HashMap) it.next();
            enkseId = SimpleSQLExecuterUtil.getLongNull(data.get("A_ENKSE_ID"));
        }
        return enkseId;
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
 * $Log: MACSAirconRemoteCtrlEndBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
