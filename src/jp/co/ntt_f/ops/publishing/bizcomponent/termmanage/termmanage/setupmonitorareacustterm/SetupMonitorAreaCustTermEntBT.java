package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupmonitorareacustterm;

import java.sql.SQLException;
// CWK2-0163MA 追加行
import java.sql.Timestamp;
// CWK2-0023S後 追加開始
import java.util.ArrayList;
import java.util.List;
// CWK2-0023S後 追加終了
// CWK2-0127SP 修正開始
//import java.util.ArrayList;
// CWK2-0127SP 修正終了
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.message.eis.items.node.TermId;
import jp.co.ntt_f.ops.base.message.eis.items.node.UserKbnCd;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.bizcomponent.eventhistory.EventHistoryManageBO;
// CWK2-0163MA 追加行
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.LockTermBO;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
// CWK2-0163MA 追加行
import jp.co.ntt_f.ops.common.constants.TermManageFunctionIdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.util.db.EventHistoryUtil;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupmonitorareacustterm.SetupMonitorAreaCustTermBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractTermManageBT;
// CWK2-0127SP 修正開始
//import jp.co.ntt_f.ops.publishing.bizcomponent.support.supporthistory.supporthistory.ManyMaskInfoBO;
//import jp.co.ntt_f.ops.publishing.bizcomponent.support.supporthistory.supporthistory.ManyMaskInfoListBO;
// CWK2-0127SP 修正終了
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingrequest.InitialLoadingRequestBC;
// CWK2-0163MA 追加行
import jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo.AbstractDataReflectJudgeBC;
import jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo.ChatteringCancelCommonBC;
// CWK2-0163MA 追加行
import jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo.DataReflectJudgeBO;
import jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo.RemakeOktermKoAreaBC;
import jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo.LockTermBC;
import jp.co.ntt_f.ops.publishing.common.services.util.EditEventHistoryUtil;
// CWK2-0163MA 追加行
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
// CWK2-0127SP 修正開始
//import jp.co.ntt_f.ops.publishing.util.db.ManyMaskHistoryEntryUtil;
// CWk2-0127SP 修正終了
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視区域設定(お客様端末)登録処理ビジネストランザクションクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/04/10 CWK2-0048 SI4 対応。<br>
 *            2006/04/20 CWK2-0127 SP 対応。<br>
 *            2006/09/12 CWK2-0163 MA 対応。<br>
 *            2006/12/07 CWK2-0023 S後 対応。<br>
 *            2017/06/26 III-V1-5-1 変更。<br>
 *            2017/10/31 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.7 $</p>
 * @author 木下 章子
 * @author 2006/04/10 上間 祐芳 CWK2-0048 SI4 多発警報マスクが解除されないバグの対応
 * @author 2006/04/20 瀧宮 善正 CWK2-0127 SP バグ修正
 * @author 2006/09/12 瀧宮 善正 CWK2-0163 MA 機能改善
 * @author 2006/12/07 西田 淳 CWK2-0023S後 バグ修正
 * @author 2017/06/26 田頭 翼 III-V1-5-1 変更
 * @author 2017/10/31 田頭 翼 III-V1-5-1 変更
 */
public final class SetupMonitorAreaCustTermEntBT extends AbstractTermManageBT {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupMonitorAreaCustTermEntBT.java,v 1.7 2017/07/03 03:47:44 t.tagashira Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SETUP_MONITOR_AREA_CUST_TERM_ENT_BT";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * 接続の取得に失敗した場合に出力する画面用のメッセージ ID です。
     */
    private static final String C_CONNECTION_TIMEOUT_ERROR = "CZ00108";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    // CWK2-0163MA 追加開始
    /**
     * データ反映中の処理中断時に出力する画面用のメッセージIDです。
     */
    private static final String CANCEL_FOR_DATA_REFLECT = "CB12009";
    // CWK2-0163MA 追加終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupMonitorAreaCustTermEntBT.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public SetupMonitorAreaCustTermEntBT(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] メイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                          throws BusinessComponentException, EscapeBusinessComponentException {
        // データソースコントローラの取得
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        // データコネクション
        DBConnection conn = null;
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        SetupMonitorAreaCustTermBO bo = (SetupMonitorAreaCustTermBO)req;

        try {
            // コネクションの取得
            conn = dscProxy.getDBConnection(req.getOpcSbtCd());
            if (conn == null) {
                writeFatalLog(context);
                //エラー電文
                SetupMonitorAreaCustTermBO setupTermGroupResMessage = (SetupMonitorAreaCustTermBO)req;
                setupTermGroupResMessage.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
                setupTermGroupResMessage
                    .setDialogMessage(MessageHandlerUtil.getMessage(C_CONNECTION_TIMEOUT_ERROR));
                setupTermGroupResMessage.setProcessResult(ProcessResultConstants.ERROR);
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, setupTermGroupResMessage);
                throw new EscapeBusinessComponentException();
            }

            // トランザクション開始
            conn.setAutoCommit(false);
            // コネクションの格納
            context.put(DB_CONNECTION_KEY, conn);

            // CWK2-0163MA 追加開始
            // 処理開始日時取得
            Timestamp startTimestamp = PublishingUtil.getSysdate(conn);

            // 開始時チェック
            dataReflectJudge(context, req, DataReflectJudgeBO.Opportunity.START, null);

            // ロックパラメータ編集
            LockTermBO lockBO = new LockTermBO();
            lockBO.setTermId(bo.getTermManageId());
            lockBO.setUserkbnCd(new int[]{UserDivCdConstants.CUSTOMER_USER});
            lockBO.setReverseLockFlg(true);
            lockBO.setContinueFlg(false);
            context.put(LockTermBO.LOCK_INFO, lockBO);
            // CWK2-0163MA 追加終了

            // 東西端末管理ロック処理
            LockTermBC lockTerm = new LockTermBC(context);
            lockTerm.action();

            // 検索処理実行
            SetupMonitorAreaCustTermEntBC component = new SetupMonitorAreaCustTermEntBC(context);
            component.action();

            // 登録処理での結果を反映
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, context.get(ICsMessage.RESPONSE_MESSAGE_KEY));

            // お客様端末反映処理
            RemakeOktermKoAreaBC remake = new RemakeOktermKoAreaBC(context);
            remake.action();

            // 多発警報削除処理
            // CWK2-0048SI4 修正開始
            //context.put(ChatteringCancelCommonBC.USERKBN_KEY, new Integer(UserDivCdConstants.CUSTOMER_USER));
            context.put(ChatteringCancelCommonBC.CHATTERING_CANCEL_KIND_KEY,
                    new Integer(ChatteringCancelCommonBC.CHATTERING_CANCEL_OKTERM));
            // CWK2-0048SI4 修正終了
            ChatteringCancelCommonBC cancel = new ChatteringCancelCommonBC(context);
            cancel.action();

            // 検索処理実行
            SetupMonitorAreaCustTermInitBC initComponent = new SetupMonitorAreaCustTermInitBC(context);
            initComponent.action();

            // CWK2-0163MA 追加開始
            // 終了時チェック
            dataReflectJudge(context, req, DataReflectJudgeBO.Opportunity.END, startTimestamp);
            // CWK2-0163MA 追加終了

            conn.commit();

            // 初期ロード要求処理を実行
            context.put(InitialLoadingRequestBC.LOAD_REQ_TERM_ID, new TermId(bo.getTermManageId()));
            context.put(InitialLoadingRequestBC.LOAD_REQ_USERKBN_CD, new UserKbnCd(UserDivCdConstants.CUSTOMER_USER));
            InitialLoadingRequestBC initLoadCompornent = new InitialLoadingRequestBC(context);
            initLoadCompornent.action();

        } catch (SQLException e) {
            if (conn != null) {
                try {
                    // ロールバック
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (EscapeBusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw e;
        } catch (BusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw e;
        } finally {
            if (conn != null) {
                try {
                    closeDblinkCursor(context);
                    conn.close();
                } catch (SQLException e) {
                    writeWarningLog(context, e);
                }
            }
        }
        // CWK2-0127SP 修正開始
//        // 多発警報設定情報を対応履歴へ登録
//        ArrayList chatList = (ArrayList)context.get(ChatteringCancelCommonBC.MASKINFO_KEY);
//        if (chatList != null && chatList.size() > 0) {
//            ManyMaskInfoListBO maskListBo = new ManyMaskInfoListBO();

//            // 対応履歴登録用のビジネスオブジェクトに変換する
//            int listSize = chatList.size();
//            for (int cntList = 0; cntList < listSize; cntList++) {
//                maskListBo.addList((ManyMaskInfoBO)chatList.get(cntList));
//            }

//            // 東西OPC種別CDを設定
//            maskListBo.setOpcSbtCd(req.getOpcSbtCd());

//            if (MHH.isDebug()) {
//                // 登録情報デバッグログ
//                MHH.debug("多発解除情報：" + maskListBo.toString());
//            }
//            // 対応履歴へ登録情報を送る
//            ManyMaskHistoryEntryUtil.addManyMaskHistory(maskListBo);
//        }
        // CWK2-0127SP 修正終了

// CWK2-0023S後 修正開始
        // イベント履歴登録を行います。
        insertEventHistory(context, bo);
//        // イベント履歴登録機能
//        EventHistoryManageBO eventHistory = new EventHistoryManageBO(bo);
//
//        String[] contentsValues = {context.get("IP_ADDRESS").toString(),
//                                   bo.getTermManageName()};
//
//        eventHistory.setEventContentsValues(contentsValues);
//        eventHistory.setItemNumId("2");
//        eventHistory.setMessageId(bo.getMessageId());
//
//        // 操作履歴登録パラメータの東西ＯＰＣ識別ＣＤを編集する。
//        EditEventHistoryUtil.editOpssbtCd(eventHistory);
//        // 操作履歴登録処理（イベント履歴登録機能）の実行
//        EventHistoryUtil.addEventHistory(eventHistory);
// CWK2-0023S後 修正終了

    }

    /**
     * <p>[概 要] イベント履歴登録を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0023S後 修正により追加。</p>
     * @param context ビジネスコンポーネント間で共有するオブジェクト
     * @param bo 監視区域設定（お客様端末）ＣＳ電文
     */
    private void insertEventHistory(BusinessComponentContext context, SetupMonitorAreaCustTermBO bo) {
        List eventHistoryList = new ArrayList();
        String[] contentsValues = {
                (String)context.get("IP_ADDRESS"),
                bo.getTermManageName()};
        EventHistoryManageBO eventHistory = new EventHistoryManageBO(bo);
        eventHistory.setEventContentsValues(contentsValues);
        eventHistory.setItemNumId("2");
        eventHistory.setMessageId(bo.getMessageId());
        eventHistoryList.add(eventHistory);
        // III-V1-5-1 削除開始
        //// 通常運用時は対向ＯＰＣに対してもイベント履歴を追加する。
        //if (!EditEventHistoryUtil.isSvreOpretion()) {
        //    String dblinkNm = DataSourceControllerProxy.getInstance().getEastAndWestDbLinkName();
        // III-V1-5-1 削除開始
        // III-V1-5-1 修正開始
        //String dblinkNm = DataSourceControllerProxy.getInstance().getWestDbLinkName();
        // コネクションの取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        String dblinkNm = conn.getDbLinkName();
        // III-V1-5-1 修正終了
        EventHistoryManageBO eventHistoryOther = new EventHistoryManageBO(bo);
        eventHistoryOther.setEventContentsValues(contentsValues);
        eventHistoryOther.setItemNumId("2");
        eventHistoryOther.setMessageId(bo.getMessageId());
        eventHistoryOther.setDblinkNm(dblinkNm);
        eventHistoryList.add(eventHistoryOther);
        // III-V1-5-1 削除行
        //}
        EventHistoryUtil.addEventHistory(eventHistoryList);
    }

    /**
     * <p>[概 要] データ反映中判定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0163MA 対応により追加。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文
     * @param opportunity 判定契機
     * @param startTimestamp 処理開始日時
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void dataReflectJudge(BusinessComponentContext context,
            AbstractCsMessage req, int opportunity, Timestamp startTimestamp)
        throws BusinessComponentException, EscapeBusinessComponentException {

        DataReflectJudgeBO judgeBO = new DataReflectJudgeBO();
        SetupMonitorAreaCustTermBO bo = (SetupMonitorAreaCustTermBO)req;

        judgeBO.setTermId(bo.getTermManageId());
        judgeBO.setUserkbnCd(UserDivCdConstants.CUSTOMER_USER);
        judgeBO.setFunctionId(TermManageFunctionIdConstants.SETUP_MONITOR_AREA_CUST_TERM);
        judgeBO.setOpportunity(opportunity);
        judgeBO.setStartTimestamp(startTimestamp);
        context.put(DataReflectJudgeBO.PARAM_KEY, judgeBO);
        AbstractDataReflectJudgeBC startJudgeBC = AbstractDataReflectJudgeBC.getInstance(context);
        startJudgeBC.action();
        DataReflectJudgeBO result = (DataReflectJudgeBO)context.get(DataReflectJudgeBO.PARAM_KEY);
        if (result.getDataReflectJudgeResult() == DataReflectJudgeBO.Result.CANCEL) {
            SetupMonitorAreaCustTermBO res = new SetupMonitorAreaCustTermBO();
            res = (SetupMonitorAreaCustTermBO)req;
            res.setDialogMessageId(CANCEL_FOR_DATA_REFLECT);
            res.setDialogMessage(
                    MessageHandlerUtil.getMessage(CANCEL_FOR_DATA_REFLECT));
            res.setProcessResult(ProcessResultConstants.NORMAL);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
            throw new EscapeBusinessComponentException();
        }

    }

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    private void writeFatalLog(BusinessComponentContext context) {
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getPersonalUserId());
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
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getPersonalUserId());
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 機能名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }
}

/*
 * $Log: SetupMonitorAreaCustTermEntBT.java,v $
 * Revision 1.7  2017/07/03 03:47:44  t.tagashira
 * javadocの修正
 *
 */
