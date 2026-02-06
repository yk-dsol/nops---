package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr;

import java.sql.SQLException;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.items.common.CenterDivId;
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisUserId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.JyotaiSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.StatusFlgConstants;
import jp.co.ntt_f.ops.common.util.db.MediationServerResolver;
import jp.co.ntt_f.ops.measurement.bizcomponent.base.AbstractMeasurementBusinessComponent;
import jp.co.ntt_f.ops.message.eis.node.FixtimeMeasExtrEndReqBO;
import jp.co.ntt_f.ops.message.eis.node.items.TeijiYoukyuId;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

/**
 * <p>[概 要] 定時計測採取終了処理を実行するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/30 CWK2-0106 PT 対応。
 *            2006/03/09 CWK2-0305 PT 対応。
 *            2006/10/05 CWK2-0144 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/03/09 藤本 薫 CWK2-0305 PT バグ修正
 * @author 2006/10/05 野崎 啓史 CWK2-0144 FC2 故障対応
 */
public final class FixtimeMeasExtrEndBC extends AbstractMeasurementBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasExtrEndBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名(処理名)です。
     */
    private static final String FUNCTION_NAME = "定時計測採取終了処理";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "FixtimeMeasExtrEndBC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
                = MessageHandlerUtil.getMessageHandlingHelper(FixtimeMeasExtrEndBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public FixtimeMeasExtrEndBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public FixtimeMeasExtrEndBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] パラメータとして使用する独自の電文のユーザIDは、基盤では取得できないため、
     *            業務でオーバーライドして出力します。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 初期処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理の実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        FixtimeMeasExtrEndBO reqBO = (FixtimeMeasExtrEndBO)context.get(FixtimeMeasExtrEndBO.PARAM_KEY);

        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(reqBO.getUserId());
        logHelper.setMessageId("LZ00106");
        logHelper.setMessageValues(new String[]{FUNCTION_NAME});
        logHelper.writeLog();

    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] パラメータとして使用する独自の電文のユーザIDは、基盤では取得できないため、
     *            業務でオーバーライドして出力します。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        FixtimeMeasExtrEndBO reqBO = (FixtimeMeasExtrEndBO)context.get(FixtimeMeasExtrEndBO.PARAM_KEY);

        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(reqBO.getUserId());
        logHelper.setMessageId("LZ00107");
        logHelper.setMessageValues(new String[]{FUNCTION_NAME});
        logHelper.writeLog();

    }

    /**
     * <p>[概 要] 定時計測採取終了処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 定時計測採取終了依頼を取得
        FixtimeMeasExtrEndBO reqBO = (FixtimeMeasExtrEndBO)context.get(FixtimeMeasExtrEndBO.PARAM_KEY);
        if (MHH.isDebug()) {
            MHH.debug("定時計測採取終了依頼：" + reqBO);
        }

        try {

            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 定時計測スケジュール更新
            updateFixtimeMeasScdul(conn, reqBO);

            // 定時計測要求ID情報取得
            FixtimeMeasReqIdGetBO condBO = new FixtimeMeasReqIdGetBO();
            condBO.setTeijiScheId(reqBO.getTeijiScheId());
            condBO.setJyotaisbtFlg(JyotaiSbtFlgConstants.MID);
            // CWK2-0305PT 削除開始
            // condBO.setYokyuPosFlg(YokyuPosFlgConstants.ADD);
            // condBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
            // condBO.setSotiIfCd(SotiIfCdConstants.SNMP);
            // CWK2-0305PT 削除終了

            FixtimeMeasReqIdGetDAO getDAO = new FixtimeMeasReqIdGetDAO(reqBO.getUserId());
            Iterator it = getDAO.select(conn, condBO).iterator();

            if (!it.hasNext()) {
                // 要求IDが取得できない場合
                // 処理終了
                return;
            }

            while (it.hasNext()) {
                // 定時計測採取終了要求送信処理
                FixtimeMeasReqIdGetBO reqIdBO = (FixtimeMeasReqIdGetBO)it.next();
                // CWK2-0144FC2 修正開始
                //sendFixtimeMeasExtrEndReqBO(conn, reqIdBO, reqBO);
                if (!sendFixtimeMeasExtrEndReqBO(conn, reqIdBO, reqBO)) {
                    if (MHH.isDebug()) {
                        MHH.debug("通信SVのIPが取得出来なかったため処理終了。");
                    }
                    return;
                }
                // CWK2-0144FC2 修正終了
            }

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);

        } catch (ComwareEisConnectionException e) {
            // EIS通信異常
            // 致命的エラーログ出力
            FixtimeMeasExtrLogUtil.writeFatalLogComm(FUNCTION_NAME, reqBO.getUserId(), e);
            // CWK2-0144FC2 修正行
            //throw new EscapeBusinessComponentException();
            return;
        }
    }

    /**
     * <p>[概 要] 定時計測スケジュールテーブルを「記録完了」に更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqBO 定時計測採取終了依頼
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void updateFixtimeMeasScdul(DBConnection conn, FixtimeMeasExtrEndBO reqBO) throws SQLException {

        UpdateClause updClause = new UpdateClause();

        String recUpdateId = FixtimeMeasExtrUtil.getRecUpdateId(reqBO.getUserId());

        if (reqBO.getScheSetId() != null) {
            // スケジュール停止要求の場合
            updClause.timestampColumn("A_SCHE_STOP_MDT").setSysdate();
            updClause.stringColumn("A_SCHE_SET_ID").setValue(reqBO.getScheSetId());
            updClause.stringColumn("A_SCHE_SET_MDT").setValue(reqBO.getScheSetMdt());
            updClause.timestampColumn("A_SCHE_MDT").setSysdate();
        }
        updClause.intColumn("A_SCHE_TASK_ID").setNull();
        updClause.intColumn("A_STATUS").setValue(StatusFlgConstants.FIN);
        updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        updClause.stringColumn("A_REC_UPDATE_ID").setValue(recUpdateId);

        WhereClause where = new WhereClause();
        where.longColumn("A_TEIJI_SCHE_ID").equal(reqBO.getTeijiScheId());

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createUpdHintComment(PG_NAME));

        SimpleSQLExecuter.update(conn, "E_TEIIJ_TIME_LINE", updClause, where, hint, true);

    }

    /**
     * <p>[概 要] 定時計測採取終了要求電文を通信サーバに送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqIdBO 定時計測要求ID情報
     * @param reqBO 定時計測採取終了依頼
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws ComwareEisConnectionException サーバ・EIS間通信でエラーが発生した場合
     * @return 送信成否
     */
    // CWK2-0144FC2 修正行
    //private void sendFixtimeMeasExtrEndReqBO(DBConnection conn, FixtimeMeasReqIdGetBO reqIdBO,
    private boolean sendFixtimeMeasExtrEndReqBO(DBConnection conn, FixtimeMeasReqIdGetBO reqIdBO,
                         FixtimeMeasExtrEndBO reqBO) throws SQLException, ComwareEisConnectionException {

        // 定時計測採取終了要求電文
        FixtimeMeasExtrEndReqBO sendBO = new FixtimeMeasExtrEndReqBO();

        // ヘッダ部(保持している情報のみ設定)
        // ※クライアントID、送信元IPアドレス、総電文長は、基盤側で設定
        sendBO.setOpcSbtCd(new OpcSbtCd(reqBO.getOpcSbtCd()));
        sendBO.setEisUserId(new EisUserId(reqBO.getUserId()));
        sendBO.setSenderFunctionId(new SenderFunctionId(FixtimeMeasExtrConstants.FUNCTION_ID));
        sendBO.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

        // センタ接続装置ID
        sendBO.setCenterDivId(new CenterDivId(reqIdBO.getCenterDivId()));
        // 定時計測要求ID
        sendBO.setTeijiYoukyuId(new TeijiYoukyuId(reqIdBO.getTeijiYoukyuId()));

        // 通信サーバのIPアドレスを取得
        String ipAddress = MediationServerResolver.resolveByCenterDivId(conn, reqIdBO.getCenterDivId());

        // CWK2-0144FC2 追加開始
        if (ipAddress == null) {
            FixtimeMeasExtrLogUtil.writeErrorLogNoServerIp(
                    FUNCTION_NAME, sendBO.getUserId(), reqIdBO.getCenterDivId());
            return false;
        }
        // CWK2-0144FC2 追加終了

        // 電文送信
        sendMessage(ipAddress, sendBO);

        // CWK2-0144FC2 追加行
        return true;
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
 * $Log: FixtimeMeasExtrEndBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
