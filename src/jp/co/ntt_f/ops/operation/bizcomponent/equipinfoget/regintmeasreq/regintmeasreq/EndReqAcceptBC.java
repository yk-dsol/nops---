package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasreq.regintmeasreq;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.SimpleSQLExecuterUtil;
import jp.co.ntt_f.ops.message.mdb.equipinfoget.regintmeasreq.regintmeasreq.EndReqBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.remotectrlsetupoutsdconnect.RemoteCtrlRelationDeleteBC;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.remotectrlsetupoutsdconnect.RemoteCtrlRelationDeleteBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 終了要求受付処理を実行するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
public final class EndReqAcceptBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EndReqAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "終了要求受付処理";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "EndReqAcceptBC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EndReqAcceptBC.class);

    /**
     * ヘルスチェック機能の機能IDです。
     */
    private static final String FUNTION_ID_HEALTHCHECK = "B0105";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext コンテキスト
     */
    public EndReqAcceptBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        RegIntMeasReqLogUtil.writeStartLog(FUNCTION_NAME, req.getUserId());
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        RegIntMeasReqLogUtil.writeEndLog(FUNCTION_NAME, req.getUserId());
    }

    /**
     * <p>[概 要] 終了要求受付処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 終了要求電文取得
        EndReqBO recvBO = (EndReqBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        try {

            // ＤＢコネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 要求管理情報
            Iterator it = new ArrayList().iterator();

            if (recvBO.getSotiId() == null) {
                // 要求管理情報取得
                it = getReqManageInfo(conn, recvBO);
            } else {
                // 一般遠隔制御・ＭＡＣＳ遠隔制御開始処理からの場合
                // 要求管理情報取得
                ReqSeigyoInfoDAO dao = new ReqSeigyoInfoDAO(recvBO.getUserId());
                it = dao.select(conn, recvBO).iterator();
            }

            List reqManageList = new ArrayList();
            while (it.hasNext()) {

                Map record = (Map)it.next();
                ReqManageInfoBO reqManageBO = new ReqManageInfoBO();
                reqManageBO.setYoukyukId(((BigDecimal)record.get("A_YOUKYUK_ID")).longValue());
                reqManageBO.setYoukyuSbt(((BigDecimal)record.get("A_YOUKYU_SBT")).intValue());
                reqManageBO.setGamenId((String)record.get("A_GAMEN_ID"));
                reqManageBO.setTeikanKid(SimpleSQLExecuterUtil.getLongNull(record.get("A_TEIKAN_KID")));
                reqManageBO.setUntngId(SimpleSQLExecuterUtil.getLongNull(record.get("A_UNTNG_ID")));
                reqManageBO.setEnkseId(SimpleSQLExecuterUtil.getLongNull(record.get("A_ENKSE_ID")));

                // 要求種別CDの判定
                switch (reqManageBO.getYoukyuSbt()) {

                case YoukyuSbtConstants.REG_INT_MEASUREMENT:
                    // 定間隔計測の場合
                    reqManageList.add(reqManageBO);
                    break;

                case YoukyuSbtConstants.OPE_STATE_INFO_COLLECT:
                    // 運転状態情報収集の場合
                    context.put(ReqManageInfoBO.PARAM_KEY, reqManageBO);
                    if (MHH.isDebug()) {
                        MHH.debug("要求管理情報：" + reqManageBO);
                    }
                    // 運転状態グループID削除要求処理
                    IBusinessComponent opeBC = new OpeStatGroupIdDeleteReqBC(context);
                    opeBC.action();
                    break;

                case YoukyuSbtConstants.REMOTE_CONTROL:
                    // 遠隔制御の場合
                    RemoteCtrlRelationDeleteBO deleteBO = new RemoteCtrlRelationDeleteBO();
                    deleteBO.setUserId(recvBO.getUserId());
                    deleteBO.setYoukyukId(((BigDecimal)record.get("A_YOUKYUK_ID")).longValue());
                    deleteBO.setOndgId(SimpleSQLExecuterUtil.getLongNull(record.get("A_ONDG_ID")));
                    context.put(RemoteCtrlRelationDeleteBO.PARAM_KEY, deleteBO);
                    if (MHH.isDebug()) {
                        MHH.debug("遠隔制御関係削除要求電文：" + deleteBO);
                    }
                    // 要求管理ID毎に遠隔制御関係削除処理を呼び出す
                    IBusinessComponent remoteBC = new RemoteCtrlRelationDeleteBC(context);
                    remoteBC.action();

                    context.put(ReqManageInfoBO.PARAM_KEY, reqManageBO);
                    if (MHH.isDebug()) {
                        MHH.debug("要求管理情報：" + reqManageBO);
                    }
                    // 遠隔制御設定ID削除要求処理実行
                    IBusinessComponent enkBC = new RemoteCtrlSetupIdDeleteReqBC(context);
                    enkBC.action();
                    break;

                default :
                    // 上記以外はありえない
                }
            }

            if (!reqManageList.isEmpty()) {
                // 定間隔計測管理ID削除要求処理実行
                context.put(ReqManageInfoBO.PARAM_KEY,
                           reqManageList.toArray(new ReqManageInfoBO[reqManageList.size()]));
                if (MHH.isDebug()) {
                    MHH.debug("要求管理情報のリスト：" + reqManageList);
                }
                IBusinessComponent regIntBC = new RegIntMeasManageIdDeleteReqBC(context);
                regIntBC.action();
            }

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);

        }

    }

    /**
     * <p>[概 要] 要求管理情報を取得して返します。</p>
     * <p>[詳 細] 要求管理テーブルを検索します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param recvBO 終了要求電文
     * @return 要求管理情報
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private Iterator getReqManageInfo(DBConnection conn, EndReqBO recvBO) throws SQLException {

        SelectClause selClause = new SelectClause();
        selClause.column("A_YOUKYUK_ID");
        selClause.column("A_YOUKYU_SBT");
        selClause.column("A_GAMEN_ID");
        selClause.column("A_TEIKAN_KID");
        selClause.column("A_UNTNG_ID");
        selClause.column("A_ENKSE_ID");
        selClause.column("A_ONDG_ID");

        WhereClause where = new WhereClause();
        where.stringColumn("A_TERM_ID").equal(recvBO.getTermId());
        where.intColumn("A_YOUKYU_SBT").in(new int[]{YoukyuSbtConstants.REG_INT_MEASUREMENT,
                                                      YoukyuSbtConstants.OPE_STATE_INFO_COLLECT,
                                                      YoukyuSbtConstants.REMOTE_CONTROL});
        OrderByClause order = new OrderByClause();
        order.column("A_YOUKYU_SBT").asc();
        order.column("A_GAMEN_ID").asc();

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));

        return SimpleSQLExecuter.select(conn, "E_REQUEST", selClause, where, order, hint).iterator();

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
 * $Log: EndReqAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
