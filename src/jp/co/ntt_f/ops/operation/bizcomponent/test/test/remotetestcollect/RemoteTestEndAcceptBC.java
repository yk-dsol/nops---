package jp.co.ntt_f.ops.operation.bizcomponent.test.test.remotetestcollect;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.soap.AbstractSoapRequestMessage;
import jp.co.ntt_f.ops.base.message.soap.ISoapMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.RemoteTestManageIdDeleteReqBO;
import jp.co.ntt_f.ops.operation.soap.remotetestcollect.ReqRemoteTestEnd;
import jp.co.ntt_f.ops.operation.soap.remotetestcollect.ResRemoteTestEnd;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 遠隔試験終了受付処理を実行するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
public final class RemoteTestEndAcceptBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteTestEndAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名(処理名)です。
     */
    private static final String FUNCTION_NAME = RemoteTestCollectConstants.FUNCTION_NAME_END;

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "RemoteTestEndAcceptBC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(RemoteTestEndAcceptBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RemoteTestEndAcceptBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public RemoteTestEndAcceptBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        AbstractSoapRequestMessage reqMsg
            = (AbstractSoapRequestMessage)context.get(ISoapMessage.REQUEST_MESSAGE_KEY);

        RemoteTestCollectLogUtil.writeStartLog(FUNCTION_NAME, reqMsg.getUserId());
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        AbstractSoapRequestMessage reqMsg
            = (AbstractSoapRequestMessage)context.get(ISoapMessage.REQUEST_MESSAGE_KEY);

        RemoteTestCollectLogUtil.writeEndLog(FUNCTION_NAME, reqMsg.getUserId());
    }

    /**
     * <p>[概 要] 遠隔試験終了受付処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 遠隔試験終了要求電文を取得
        ReqRemoteTestEnd reqMsg = (ReqRemoteTestEnd)context.get(ISoapMessage.REQUEST_MESSAGE_KEY);
        // 遠隔試験終了応答電文を取得
        ResRemoteTestEnd resMsg = (ResRemoteTestEnd)context.get(ISoapMessage.RESPONSE_MESSAGE_KEY);

        try {

            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 激甚状態を取得
            if (RemoteTestCollectUtil.isChangeGekijin(conn, Integer.parseInt(reqMsg.getOpcSbtCd()))) {
                // 激甚切替／切戻中の場合
                // システム異常
                RemoteTestCollectLogUtil.writeErrorGekijin(FUNCTION_NAME, reqMsg.getUserId());
                resMsg.setStat(ResRemoteTestEnd.STAT_NORMAL);
                throw new EscapeBusinessComponentException();
            }

            // 試験状態取得
            SelectClause selClause = new SelectClause();
            selClause.column("A_SKNJIS_CD");
            WhereClause where = new WhereClause();
            where.longColumn("A_ENSKN_ID").equal(Long.parseLong(reqMsg.getEnsknId()));
            HintClause hint = new HintClause();
            hint.setComment(DBUtil.createSelHintComment(PG_NAME));
            Iterator it = SimpleSQLExecuter.select(conn, "E_REMSIKEN", selClause, where, hint).iterator();

            if (it.hasNext()) {

                int sknjisCd = ((BigDecimal)((HashMap)it.next()).get("A_SKNJIS_CD")).intValue();
                if (MHH.isDebug()) {
                    MHH.debug("試験状態CD：" + sknjisCd);
                }
            }

            // 設備状態管理機能に遠隔試験管理ID削除を依頼
            // 遠隔試験管理ID削除要求電文
            RemoteTestManageIdDeleteReqBO reqBO = new RemoteTestManageIdDeleteReqBO();
            reqBO.setOpcSbtCd(Integer.parseInt(reqMsg.getOpcSbtCd()));
            reqBO.setUserId(reqMsg.getUserId());
            reqBO.setPersonalUserId(reqMsg.getUserId());
            reqBO.setPersonalUserName(reqMsg.getUserName());
            reqBO.setCompanyNm(reqMsg.getCompanyNm());
            reqBO.setBusyoNm(reqMsg.getBusyoNm());
            reqBO.setSenderIpAddress(reqMsg.getIpAddress());
            reqBO.setEnsknId(Long.parseLong(reqMsg.getEnsknId()));
            // ※応答の内容は使用しない
            RemoteTestCollectUtil.requestManageIdDelete(context, reqBO);

            // 遠隔試験終了応答電文のステータスは「正常」のみ
            resMsg.setStat(ResRemoteTestEnd.STAT_NORMAL);

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);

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

}

/*
 * $Log: RemoteTestEndAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
