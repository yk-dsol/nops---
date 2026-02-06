package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termconnect;

import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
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
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.KTermSbtConstants;
import jp.co.ntt_f.ops.common.constants.TermPosCdConstants;
import jp.co.ntt_f.ops.common.constants.InitLoadKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.publishingconnect.PublishingConnectReqBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.ctrlexclus.CtrlExclusBC;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.ctrlexclus.CtrlExclusBO;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingConstants;
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;

/**
 * <p>[概 要] 監視端末接続処理のコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/6/13 CWK2-0126PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.5 $</p>
 * @author 戸谷 孝太郎
 * @author 2006/6/13 戸谷 孝太郎 CWK2-0126PT2 バグ修正
 * @see AbstractTermConnectBC
 */
public final class TermConnectMonitoringBC extends AbstractTermConnectBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TermConnectMonitoringBC.java,v 1.5 2017/06/19 09:11:10 t.tagashira Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視端末接続処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(TermConnectMonitoringBC.class);

    /**
     * コネクションです。
     */
    private DBConnection conn;

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "TermConnectMonitoringBC";

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD =
        DBUtil.createUpdHintComment(PGNAME);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public TermConnectMonitoringBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 監視端末接続処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }

        try {
            // コネクションの取得
            conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 電文を解析
            PublishingConnectReqBO reqMessage
                    = (PublishingConnectReqBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

            // 検索パラメータを設定
            TerminalBO termInfoSelTerm = new TerminalBO();

            termInfoSelTerm.setIpAddress(reqMessage.getSenderIpAddress());
            termInfoSelTerm.setTermSbt(reqMessage.getUserKbnCd());

            ArrayList resultAl = new ArrayList();

            // 接続OPCの端末管理を検索
            termInfoSelTerm.setReverseOpcAccessFlg(false);
            SelectTermDAO selTerm = new SelectTermDAO(FUNCTION_NAME, reqMessage.getPersonalUserId());
            resultAl = (ArrayList)selTerm.select(conn, termInfoSelTerm);

            // 再接続の場合
            if (reqMessage.getReconnectFlg()) {
                // 統制端末の場合
                if (reqMessage.getUserKbnCd() == UserDivCdConstants.REGULATION_TERMINAL_USER) {
                    // 排他制御を解除
                    cancelCtrl(reqMessage);
                }
            }

            TerminalBO termInfo;
            if (resultAl.size() > 0) {
                termInfo = (TerminalBO)resultAl.get(0);

                // ユーザ区分CDに差異がある場合
                if (termInfo.getTermSbt() != reqMessage.getUserKbnCd()) {
                    // 警報配信先を更新
                    updateHaisinsaki(reqMessage, termInfo);
                }

                // 接続OPCの端末管理を更新
                updateTerm(reqMessage, termInfo);

            } else {
                // 接続OPCの端末管理を新規登録
                insertTerm(reqMessage);
            }

            if (MHH.isDebug()) {
                MHH.debug("End " + this.getClass().getName());
            }

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }
    }

    /**
     * <p>[概 要] 排他制御を解除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMessage 要求電文
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void cancelCtrl(PublishingConnectReqBO reqMessage)
        throws BusinessComponentException, EscapeBusinessComponentException {

        //CWK2-0126PT2 修正開始
//        CtrlExclusBO ctrlExclusInfo = new CtrlExclusBO();
//        ctrlExclusInfo.setProcCd(CtrlExclusBO.CANCELPROC);
//        ctrlExclusInfo.setTermId(reqMessage.getTermId());
//        ctrlExclusInfo.setOpcSbtCd(reqMessage.getOpcSbtCd());
//        ctrlExclusInfo.setRecUpdateId(reqMessage.getPersonalUserId());
//        ctrlExclusInfo.setGamenCd(CtrlExclusBC.CTRLEXCLUS);
//        getBusinessComponentContext().put(CtrlExclusBO.CTRLEXCLUS, ctrlExclusInfo);
//
//        CtrlExclusBC ctrlExclusctrlExclusRegulationBC
//                = new CtrlExclusBC(getBusinessComponentContext());
//
//        ctrlExclusctrlExclusRegulationBC.action();

        // 統制排他制御情報を編集
        CtrlExclusBO ctrlExclusInfo = new CtrlExclusBO();
        ctrlExclusInfo.setProcCd(CtrlExclusBO.CANCELPROC);
        ctrlExclusInfo.setTermId(reqMessage.getTermId());
        ctrlExclusInfo.setOpcSbtCd(reqMessage.getOpcSbtCd());
        ctrlExclusInfo.setRecUpdateId(reqMessage.getPersonalUserId());

        CtrlExclusBC ctrlExclusctrlExclusRegulationBC
            = new CtrlExclusBC(getBusinessComponentContext());

        // 監視端末の統制権限を返却
        ctrlExclusInfo.setGamenCd(CtrlExclusBC.CTRLEXCLUS);
        getBusinessComponentContext().put(CtrlExclusBO.CTRLEXCLUS, ctrlExclusInfo);
        ctrlExclusctrlExclusRegulationBC.action();

        // お客様端末の統制権限を返却
        ctrlExclusInfo.setGamenCd(CtrlExclusBC.CTRLEXCLUSCUST);
        getBusinessComponentContext().put(CtrlExclusBO.CTRLEXCLUS, ctrlExclusInfo);
        ctrlExclusctrlExclusRegulationBC.action();
        //CWK2-0126PT2 修正終了
    }

    /**
     * <p>[概 要] 端末管理へ端末を新規登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMessage 要求電文
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void insertTerm(PublishingConnectReqBO reqMessage)
            throws BusinessComponentException {

        try {
            // 登録情報を設定
            TerminalBO termInfo = new TerminalBO();

            termInfo.setTermId(PublishingUtil.getZeroFillIpaddress(reqMessage.getSenderIpAddress()));
            termInfo.setTermNm(reqMessage.getSenderIpAddress());
            termInfo.setTermSbt(reqMessage.getUserKbnCd());
            termInfo.setKtermSbt(KTermSbtConstants.MONITORING);
            termInfo.setIpAddress(reqMessage.getSenderIpAddress());
            termInfo.setYobiTermId(PublishingConstants.DB_STRING_NULL);
            termInfo.setYobiTermSwId(PublishingConstants.DB_INT_NULL);
            termInfo.setInitLoadKbnCd(InitLoadKbnCdConstants.ALL);
            termInfo.setKansiFlg(KansiFlagConstants.BASIC);
            termInfo.setTermPosCd(TermPosCdConstants.BASIC);
            termInfo.setUserId(reqMessage.getUserId());
            termInfo.setRecUpdateId(reqMessage.getPersonalUserId());

            InsertTermDAO insTerm
                    = new InsertTermDAO(FUNCTION_NAME, termInfo.getRecUpdateId());

            // 接続OPCに端末登録
            termInfo.setReverseOpcAccessFlg(false);
            insTerm.insert(conn, termInfo);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }
    }

    /**
     * <p>[概 要] 端末管理を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMessage 要求電文
     * @param termInfo 端末情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void updateTerm(PublishingConnectReqBO reqMessage, TerminalBO termInfo)
            throws BusinessComponentException {

        try {
            // 更新情報を設定
            termInfo.setTermSbt(reqMessage.getUserKbnCd());
            termInfo.setYobiTermSwId(PublishingConstants.DB_INT_NULL);
            termInfo.setInitLoadKbnCd(InitLoadKbnCdConstants.ALL);

            if (termInfo.getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {
                termInfo.setTermPosCd(TermPosCdConstants.INDIVIDUAL);

            } else {
                termInfo.setTermPosCd(TermPosCdConstants.BASIC);
            }

            termInfo.setUserId(reqMessage.getUserId());
            termInfo.setRecUpdateId(reqMessage.getPersonalUserId());

            UpdateTermDAO updTerm
                = new UpdateTermDAO(FUNCTION_NAME, termInfo.getRecUpdateId());

            // 接続OPCの端末情報を更新
            termInfo.setReverseOpcAccessFlg(false);
            updTerm.update(conn, termInfo);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }
    }

    /**
     * <p>[概 要] 警報配信先を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMessage 要求電文
     * @param termInfo 端末情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void updateHaisinsaki(PublishingConnectReqBO reqMessage, TerminalBO termInfo)
            throws BusinessComponentException {

        HintClause hintClauseUpd = new HintClause();
        hintClauseUpd.clear();
        hintClauseUpd.setComment(HINT_UPD);

        UpdateClause updClause = new UpdateClause();
        updClause.clear();
        updClause.intColumn("A_USERKBN_CD").setValue(reqMessage.getUserKbnCd());
        updClause.stringColumn("A_REC_UPDATE_ID").setValue(reqMessage.getPersonalUserId());
        updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();

        WhereClause where = new WhereClause();
        where.clear();
        where.stringColumn("A_TERM_ID").equal(termInfo.getTermId());
        where.longColumn("A_USERKBN_CD").equal(termInfo.getTermSbt());

        try {
            SimpleSQLExecuter.update(conn, "E_HAISINSAKI", updClause, where, hintClauseUpd, false);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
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
 * $Log: TermConnectMonitoringBC.java,v $
 * Revision 1.5  2017/06/19 09:11:10  t.tagashira
 * 製造レビュー＿コメント票（様式）V4 - 端末接続処理関連（サーバ側）.xlsのNo.43の反映
 *
 */
