package jp.co.ntt_f.ops.operation.bizcomponent.test.autoremotetest.autoremotetestcollect;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.SknJisCdConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.message.eis.node.AutoRemoteTestCollectEndBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.AbstractEquipStatManageBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.AutoRemoteTestScdulIdDeleteReplyBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.AutoRemoteTestScdulIdDeleteReqBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.EquipStatManageDistrbBC;
import jp.co.ntt_f.ops.operation.common.bizcomponent.checkinfochg.CheckInfoChgBC;
import jp.co.ntt_f.ops.operation.common.bizcomponent.checkinfochg.CheckInfoChgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 自動遠隔試験終了受付処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 自動遠隔試験終了受付処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/4/14 CWK2-0284PT 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 * @author 2006/4/14 藤本 薫 CWK2-0284PT バグ修正
 */
final class AutoRemoteTestEndAcceptBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AutoRemoteTestEndAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）：です。
     */
    private static final String FUNCTION_NAME = "自動遠隔試験終了受付処理";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "E0201";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(AutoRemoteTestEndAcceptBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "AutoRemoteTestEndAcceptBC";

    /**
     * 処理開始時のメッセージ ID です。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージ ID です。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AutoRemoteTestEndAcceptBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public AutoRemoteTestEndAcceptBC(BusinessComponentContext context) {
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

        AbstractNodeMessage req = (AbstractNodeMessage) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 開始ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 自動遠隔試験終了受付処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 自動遠隔試験終了受付処理に失敗した場合
     * @throws EscapeBusinessComponentException 自動遠隔試験終了受付処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        // 自動遠隔試験収集終了電文取得
        AutoRemoteTestCollectEndBO recvBO = (AutoRemoteTestCollectEndBO) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        if (MHH.isDebug()) {
            MHH.debug("自動遠隔試験収集終了電文：" + recvBO.toString());
        }
        try {
            // ＤＢコネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            if (recvBO.getSindanUmFlg().isAri()) {
                // 自動遠隔試験収集終了・診断情報有無が"あり"の場合
                if (MHH.isDebug()) {
                    MHH.debug("診断情報有無あり");
                }

                // パラメータセット
                CheckInfoChgBO paramBO = new CheckInfoChgBO();
                paramBO.setSotiId(recvBO.getSotiId().getValue());
                paramBO.setShindanG(recvBO.getShindanG().getValue());
                paramBO.setUserId(recvBO.getUserId());
                paramBO.setPersonalUserId(recvBO.getPersonalUserId().getValue());
                paramBO.setFunctionId(FUNCTION_ID);
                // CWK2-0284PT 追加行
                paramBO.setFunctionName(FUNCTION_NAME);
                if (MHH.isDebug()) {
                    MHH.debug("診断情報変換処理パラメータ：" + paramBO.toString());
                }
                 // コンテキストに格納
                context.put(CheckInfoChgBO.PARAM_KEY, paramBO);

                // 診断情報変換処理実行
                IBusinessComponent bc = new CheckInfoChgBC(context);
                bc.action();

            }

            // 自動遠隔試験スケジュールＩＤ取得
            AutoRemoteTestScdulIdGetBO getBO = new AutoRemoteTestScdulIdGetBO();
            getBO.setXferId(recvBO.getXferId().getValue());
            getBO.setSerialChNo(recvBO.getSerialChNo().getValue());
            getBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);

            AutoRemoteTestScdulIdGetDAO getDAO = new AutoRemoteTestScdulIdGetDAO(recvBO.getUserId());
            if (MHH.isDebug()) {
                MHH.debug("自動遠隔試験スケジュールＩＤ取得条件：" + getBO.toString());
            }

            // 検索結果は1レコードのみ
            List getList = (List) getDAO.select(conn, getBO);
            if (!getList.isEmpty()) {
                AutoRemoteTestScdulIdGetBO rsltBO = (AutoRemoteTestScdulIdGetBO) getList.get(0);
                if (MHH.isDebug()) {
                    MHH.debug("自動遠隔試験スケジュールＩＤ取得結果：" + rsltBO.toString());
                }

                // 自動遠隔試験スケジュール更新
                autoRemoteTestScdulUpd(conn, rsltBO.getAutoRemId(), SknJisCdConstants.END, recvBO);

                // 自動遠隔試験スケジュールID削除要求を編集する
                AutoRemoteTestScdulIdDeleteReqBO scdulIdDelReqBO
                                        = new AutoRemoteTestScdulIdDeleteReqBO();
                scdulIdDelReqBO.setOpcSbtCd(recvBO.getOpcSbtCd().getValue());
                scdulIdDelReqBO.setSenderFunctionId(FUNCTION_ID);
                scdulIdDelReqBO.setSenderFunctionName(FUNCTION_NAME);
                scdulIdDelReqBO.setYoukyuSbt(YoukyuSbtConstants.AUTOMATIC_REMOTE_TEST);
                scdulIdDelReqBO.setProcSbt(AbstractEquipStatManageBO.PROCSBT_DELETE);
                scdulIdDelReqBO.setAutoRemId(rsltBO.getAutoRemId());
                if (MHH.isDebug()) {
                    MHH.debug("自動遠隔試験スケジュールID削除要求：" + scdulIdDelReqBO.toString());
                }
                // コンテキストにセット
                context.put(AbstractEquipStatManageBO.PARAM_KEY, scdulIdDelReqBO);

                EquipStatManageDistrbBC equipStatManageDistrbBC
                                            = new EquipStatManageDistrbBC(context);
                equipStatManageDistrbBC.action();
                // 設備状態管理機能から自動遠隔試験スケジュールID削除応答を受信
                if (MHH.isDebug()) {
                    MHH.debug("自動遠隔試験スケジュールID削除応答："
                            + context.get(AutoRemoteTestScdulIdDeleteReplyBO.PARAM_KEY));
                }
            }

        } catch (SQLException e) {
            // データベース異常
            // ※ログは基盤で出力
            throw new BusinessComponentException(e.getMessage(), e);
        }

    }

    /**
     * <p>[概 要] 自動遠隔試験スケジュールテーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param autoRemId 自動遠隔試験スケジュールID
     * @param sknJisCd 試験状態CD
     * @param recvBO 自動遠隔試験収集終了電文
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void autoRemoteTestScdulUpd(DBConnection conn, String autoRemId,
                    int sknJisCd, AutoRemoteTestCollectEndBO recvBO)
                    throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("自動遠隔試験スケジュールテーブル更新");
        }
        UpdateClause updClause = new UpdateClause();

        updClause.intColumn("A_SKNJIS_CD").setValue(sknJisCd);
        updClause.intColumn("A_SINDANUM_FLG").setValue(recvBO.getSindanUmFlg().toDBValue());
        if (recvBO.getSindanUmFlg().isAri()) {
            updClause.stringColumn("A_SHINDAN_G").setValue(recvBO.getShindanG().getValue());
        }
        updClause.stringColumn("A_ERROR_CD").setValue(recvBO.getErrCd().toDBValue());
        updClause.timestampColumn("A_END_MDT").setValue(recvBO.getClockInfo().toDBValue());
        updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        updClause.stringColumn("A_REC_UPDATE_ID").setValue(FUNCTION_ID);
        // 更新条件
        WhereClause where = new WhereClause();
        where.stringColumn("A_AUTO_REM_ID").equal(autoRemId);
        // ヒント句
        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));
        // SQL発行
        SimpleSQLExecuter.update(conn, "E_AUTO_REMSIKEN", updClause, where, hint, true);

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

        AbstractNodeMessage req = (AbstractNodeMessage) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 終了ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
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
 * $Log: AutoRemoteTestEndAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
