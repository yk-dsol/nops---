package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.normalmonitorreq;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.message.soap.AbstractSoapRequestMessage;
import jp.co.ntt_f.ops.base.message.soap.ISoapMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
// CWK2-0048MA 削除行
//import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.SchemaManager;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.util.db.OperatingSiteStateManager;
import jp.co.ntt_f.ops.message.eis.node.DataReflectRequestBO;
import jp.co.ntt_f.ops.message.eis.node.group.DataReflectRequestGroup;
import jp.co.ntt_f.ops.message.eis.node.group.DataReflectRequestGroupList;
// CWK2-0258SI4 追加行
import jp.co.ntt_f.ops.operation.bizcomponent.datareflect.monitoringcomm.monitoringcomm.MonitoringSerevrDetermineBC;
import jp.co.ntt_f.ops.operation.bizcomponent.datareflect.monitoringcomm.monitoringcomm.MsgSendStartMonitoringBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.startreq.DataCreateRequestCommon;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.operation.soap.equip.DataCreateStartResponseDetailBO;
import jp.co.ntt_f.ops.operation.soap.equip.NormalMonitorRequestBO;
import jp.co.ntt_f.ops.operation.soap.equip.NormalMonitorRequestDetailBO;
import jp.co.ntt_f.ops.operation.soap.equip.NormalMonitorResponseBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 通常監視依頼要求のトランザクションコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/03/17 CWK2-0180SI4 対応。<br>
 *            2006/05/29 CWK2-0258SI4 対応。<br>
 *            2006/08/07 CWK2-0048MA  対応。<br>
 *            2017/06/23 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.5 $</p>
 * @author 胡 震鈺
 * @author 2006/04/27 中村 哲也 CWK2-0180SI4 対応(解析ログ出力)
 * @author 2006/05/29 西田 淳 CWK2-0258SI4 バグ対応
 * @author 2006/08/07 津崎 真一 CWK2-0048MA 対応(ログレベル修正)
 * @author 2017/06/23 陳 ろ III-V1-5-1 変更
 */
public final class NormalMonitorBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NormalMonitorBT.java,v 1.5 2017/07/05 05:21:08 chin Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(NormalMonitorBT.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "通常監視依頼要求機能";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public NormalMonitorBT(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/23 III-V1-5-1 変更。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("▲" + FUNCTION_NAME + " 開始▲");
        }

        NormalMonitorRequestBO req = (NormalMonitorRequestBO) context.get(ISoapMessage.REQUEST_MESSAGE_KEY);

        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        // 激甚チェック＆東西OPC識別取得
        NormalMonitorRequestDetailBO[] detail = req.getDetailBO();

        DBConnection con = null;
        int opcSbtCd = -1;
        // III-V1-5-1 変更行
        //int gekijin  = -1;
        boolean isOperatingSite;
        try {
            con = dscProxy.getPrimaryDBConnection();

            EwOpcBO bo = new EwOpcBO();
            bo.setOpcSbtCd(dscProxy.getPrimaryOpcSbtCd());
            bo.setSotiId(detail[0].getDataCreateId());

            BusinessComponentContext cont = new BusinessComponentContext();
            cont.put(DB_CONNECTION_KEY, con);
            cont.put(ISoapMessage.REQUEST_MESSAGE_KEY, bo);

            // III-V1-5-1 変更行
            //GekijinSelectBC bc = new GekijinSelectBC(cont);
            OpcSbtCdSelectBC bc = new OpcSbtCdSelectBC(cont);
            bc.action();
            EwOpcBO resBo = (EwOpcBO) cont.get(ISoapMessage.RESPONSE_MESSAGE_KEY);

            // III-V1-5-1 削除開始
            //if (resBo.isEwOpcNoRecord()) {
                //NormalMonitorResponseBO response =
                    //(NormalMonitorResponseBO) context.get(ISoapMessage.RESPONSE_MESSAGE_KEY);
                //response.setReturnCd(NormalMonitorResponseBO.DB_ABNORMAL);
                //return;
            //} else if (resBo.isSotiNoRecord()) {
                //NormalMonitorResponseBO response =
                    //(NormalMonitorResponseBO) context.get(ISoapMessage.RESPONSE_MESSAGE_KEY);
                //response.setReturnCd(NormalMonitorResponseBO.DB_ABNORMAL);
                //return;
            //} else if (resBo.getGekijinFlg() == GekijinFlgConstants.CHANGE_DELIVERY
                            //|| resBo.getGekijinFlg() == GekijinFlgConstants.RETURN_RECEIPT) {
                //NormalMonitorResponseBO response =
                    //(NormalMonitorResponseBO) context.get(ISoapMessage.RESPONSE_MESSAGE_KEY);
                //response.setReturnCd(NormalMonitorResponseBO.GEKIJIN);
                //return;
            //} else {
                //opcSbtCd = resBo.getOpcSbtCd();
                //gekijin  = resBo.getGekijinFlg();
            //}
            //} else {
                //// 特定失敗 ← 激甚状態で、且つ東西ともに該当装置IDなし
                //NormalMonitorResponseBO response =
                    //(NormalMonitorResponseBO) context.get(ISoapMessage.RESPONSE_MESSAGE_KEY);
                //response.setReturnCd(NormalMonitorResponseBO.DB_ABNORMAL);
                //return;
            //}
            // III-V1-5-1 削除終了
            // III-V1-5-1 追加開始
            // 自サーバが運用中サイトサーバかをチェック
            isOperatingSite = OperatingSiteStateManager.isOperatingSite(con);
            if (isOperatingSite) {
                if (MHH.isDebug()) {
                    MHH.debug("通常運用中...");
                }
                if (resBo.isSotiNoRecord()) {
                    NormalMonitorResponseBO response = (NormalMonitorResponseBO) context
                            .get(ISoapMessage.RESPONSE_MESSAGE_KEY);
                    response.setReturnCd(NormalMonitorResponseBO.DB_ABNORMAL);
                    return;
                } else {
                    opcSbtCd = resBo.getOpcSbtCd();
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("運用中サイトチェックエラー");
                }
                // 『８：運用サイト異常』を返す
                NormalMonitorResponseBO response = (NormalMonitorResponseBO) context
                        .get(ISoapMessage.RESPONSE_MESSAGE_KEY);
                response.setReturnCd(DataCreateRequestCommon.STATUS_8);
                return;
            }
            // III-V1-5-1 追加終了
            if (MHH.isDebug()) {
                MHH.debug("★判定後東西OPC識別CD：" + opcSbtCd);
            }
        } catch (SQLException e) {
            if (con != null) {
                try {
                    con.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            if (con != null) {
                try {
                    con.close();
                } catch (SQLException e) {
                    writeWarningLog(context, e);
                }
            }
        }

        // 実処理開始
        DBConnection conn = null;
        try {
            // DBの接続先は激甚チェック時に取得した接続先
            req.setOpcSbtCd(Integer.toString(opcSbtCd));
            conn = dscProxy.getDBConnection(opcSbtCd);
            if (conn == null) {
                writeFatalLog(context);
                throw new EscapeBusinessComponentException();
            }
            context.put(DB_CONNECTION_KEY, conn);
            // スキーマ名の取得
            AbstractSchemaBO schemaBo = SchemaManager.getInstance().getSchemaBO(Integer.parseInt(req.getOpcSbtCd()));
            context.put(AbstractSchemaBO.PARAM_KEY, schemaBo);

            // BC実行
            NormalMonitorBC bc = new NormalMonitorBC(context);
            bc.action();

            NormalMonitorResponseBO response = (NormalMonitorResponseBO) context.get(ISoapMessage.RESPONSE_MESSAGE_KEY);
            if (response.getReturnCd().equals(DataCreateRequestCommon.STATUS_9)) {
                if (MHH.isDebug()) {
                    MHH.debug("レコードが存在しないデータを発見。処理を中止します。");
                }
                // III-V1-5-1 変更開始
                //if (gekijin == GekijinFlgConstants.CHANGE_RECEIPT || gekijin == GekijinFlgConstants.RETURN_DELIVERY) {
                    //response.setReturnCd(NormalMonitorResponseBO.GEKIJIN);
                //} else {
                    //response.setReturnCd(NormalMonitorResponseBO.DB_ABNORMAL);
                //}
                // 自サーバが運用中サイトサーバかをチェック
                if (isOperatingSite) {
                    if (MHH.isDebug()) {
                        MHH.debug("通常運用中...");
                    }
                    // 『９：DB異常』を返す
                    response.setReturnCd(NormalMonitorResponseBO.DB_ABNORMAL);
                } else {
                    if (MHH.isDebug()) {
                        MHH.debug("運用中サイトチェックエラー");
                    }
                    // 『８：運用サイト異常異常』を返す
                    response.setReturnCd(DataCreateRequestCommon.STATUS_8);
                }
                // III-V1-5-1 変更終了

                throw new EscapeBusinessComponentException();
            }

            conn.commit();
            if (MHH.isDebug()) {
                MHH.debug("★コミット");
            }

// CWK2-0048MA 修正開始
////          CWK2-0180SI4 追加開始（データ反映更新イベントエラー解析用ログ出力処理）
//            writeInfoDataSaEvent(conn, context);
////          CWK2-0180SI4 追加終了
            if (MHH.isDebug()) {
                writeDebugDataSaEvent(conn, context);
            }
// CWK2-0048MA 修正終了

// CWK2-0258SI4 追加開始
            // 監視サーバ特定処理
            IBusinessComponent monitoringSerevrDetermineBC = new MonitoringSerevrDetermineBC(context);
            monitoringSerevrDetermineBC.action();
            conn.commit();
// CWK2-0258SI4 追加終了
            // データ反映依頼格納電文を監視サーバーに送信
            IBusinessComponent sendMsgBc = new MsgSendStartMonitoringBC(context);
            sendMsgBc.action();

            if (MHH.isDebug()) {
                MHH.debug("▼" + FUNCTION_NAME + " 終了▼");
            }
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (BusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw e;
        } catch (EscapeBusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new EscapeBusinessComponentException();
                }
            }
            throw e;
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    writeWarningLog(context, e);
                }
            }
       }
    }

    /**
     * <p>[概 要] データ反映更新イベントエラー解析用ログを出力します。</p>
     * <p>[詳 細] データ反映更新イベントよりエラー解析用の情報を取得します。</p>
     * <p>[履 歴] CWK2-0180SI4対応により追加。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn    DBコネクション
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     */
// CWK2-0048MA 修正開始
    //private void writeInfoDataSaEvent(DBConnection conn, BusinessComponentContext context)
    //        throws SQLException, BusinessComponentException, EscapeBusinessComponentException {
    private void writeDebugDataSaEvent(DBConnection conn, BusinessComponentContext context)
             throws SQLException, BusinessComponentException, EscapeBusinessComponentException {
// CWK2-0048MA 修正終了
        // EISデータ反映要求電文を取得します。
        DataReflectRequestBO reqBo = (DataReflectRequestBO)context.get(DataReflectRequestBO.MESSAGE_ID.toString());
        if (conn == null) {
            throw new EscapeBusinessComponentException();
        }
        AbstractSchemaBO schemaBo = SchemaManager.getInstance().getSchemaBO(reqBo.getOpcSbtCd().getValue());

// CWK2-0048MA 削除開始
        //String userId = reqBo == null ? null : reqBo.getUserId();
        //InformationLogHelper infoLogHelper = new InformationLogHelper();
        //infoLogHelper.setExecutorName(FUNCTION_NAME);
        //infoLogHelper.setUserId(userId);
        //infoLogHelper.setMessageId("LA00099");
// CWK2-0048MA 削除終了

        /*
         * -- SQLイメージ
         * SELECT A_DATA_SA_EVENT_ID             -- データ反映更新イベントＩＤ num(16)
         *        A_DATA_SAKUSEI_ID,             -- データ作成要求管理ＩＤ num(16)
         *        A_DATA_SASBT_CD,               -- データ作成識別ＣＤ num(1)
         *        A_DATA_SATBL_CD,               -- データ作成対象ＩＤ char(32)
         *        A_DATA_SAKBN_CD                -- データ反映区分ＣＤ num(3)
         *   FROM E_DATA_SA_EVENT                -- データ反映更新イベントテーブル
         *  WHERE A_DATA_SAKUSEI_ID IN (?, ?, ?) -- データ作成要求管理ID num(16)
         */
        SelectClause select = new SelectClause();
        select.column("A_DATA_SA_EVENT_ID");   // データ反映更新イベントＩＤ num(16)
        select.column("A_DATA_SAKUSEI_ID");    // データ作成要求管理ＩＤ num(16)
        select.column("A_DATA_SASBT_CD");      // データ作成識別ＣＤ num(1)
        select.column("A_DATA_SATBL_ID");      // データ作成対象ＩＤ char(32)
        select.column("A_DATA_SAKBN_CD");      // データ反映区分ＣＤ num(3)

        WhereClause where = new WhereClause();
        // IN句にあてる条件を設定します。
        DataReflectRequestGroupList gList = ((DataReflectRequestBO)reqBo).getGroupList();
        DataReflectRequestGroup group = null;

        long[] inList = new long[gList.size()];
        for (int index = 0; index < gList.size(); index++) {
            group = (DataReflectRequestGroup)gList.get(index);
            // データ作成要求管理ＩＤ
            inList[index] = group.getDataSakuseiId().getValue();
        }

        where.longColumn("A_DATA_SAKUSEI_ID").in(inList); // データ作成要求管理ID num(16)
        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment("NormalMonitorBT"));
        // Order句を設定します。
        OrderByClause order = new OrderByClause();
        order.clear();
        order.column("A_DATA_SAKUSEI_ID").asc();
        order.column("A_DATA_SAKBN_CD").asc();
        order.column("A_DATA_SA_EVENT_ID").asc();

        List result = (List)SimpleSQLExecuter.select(
                conn, schemaBo.getKanshiSchemaNm() + ".E_DATA_SA_EVENT", select, where, order, hint);

        if (result != null) {
            StringBuffer row = null;
            Map rowMap = null;
            for (int i = 0; i < result.size(); i++) {
                rowMap = (Map)result.get(i);
                row = new StringBuffer();
                row.append("データ反映更新イベントＩＤ：")
                    .append(rowMap.get("A_DATA_SA_EVENT_ID")).append("  ");
                row.append("データ反映要求管理ＩＤ：")
                    .append(rowMap.get("A_DATA_SAKUSEI_ID")).append("  ");
                row.append("データ作成識別ＣＤ：")
                    .append(rowMap.get("A_DATA_SASBT_CD")).append("  ");
                row.append("データ作成対象ＩＤ：")
                    .append(rowMap.get("A_DATA_SATBL_ID")).append("  ");
                row.append("データ反映区分ＣＤ：")
                    .append(rowMap.get("A_DATA_SAKBN_CD")).append("  ");

                // 取得した情報をログ出力します。
// CWK2-0048MA 修正開始
                //infoLogHelper.setMessageValues(new Object[] {row.toString()});
                //infoLogHelper.writeLog();
                MHH.debug(row.toString());
// CWK2-0048MA 修正終了
            }
            // 取得した件数をログ出力します。
// CWK2-0048MA 修正開始
            //infoLogHelper.setMessageValues(new Object[] {"取得した件数：" + result.size()});
            //infoLogHelper.writeLog();
            MHH.debug("取得した件数：" + result.size() + "|" + FUNCTION_NAME);
// CWK2-0048MA 修正終了
        }
    }

    /**
     * <p>[概 要] エラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] CWK2-0180SI4対応により追加。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージID
     * @param context 共有オブジェクト格納オブジェクト
     * @param values メッセージのプレースホルダに埋め込む値の配列
     */
    private static void writeErrorLogMsg(String messageId, BusinessComponentContext context, String[] values) {
        AbstractCsMessage req = (AbstractCsMessage)
                            context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        if (req != null) {
            logHelper.setUserId(req.getUserId());
        }
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(values);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    private void writeFatalLog(BusinessComponentContext context) {
        AbstractSoapRequestMessage req = (AbstractSoapRequestMessage) context.get(ISoapMessage.REQUEST_MESSAGE_KEY);
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(CONNECTION_TIMEOUT_ERROR);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(BusinessComponentContext context, Exception e) {
        AbstractSoapRequestMessage req = (AbstractSoapRequestMessage) context.get(ISoapMessage.REQUEST_MESSAGE_KEY);
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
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
 * $Log: NormalMonitorBT.java,v $
 * Revision 1.5  2017/07/05 05:21:08  chin
 * III-V1-5-1 変更 CDレビュー反映（余計なチェック処理を削除する）
 *
 */
