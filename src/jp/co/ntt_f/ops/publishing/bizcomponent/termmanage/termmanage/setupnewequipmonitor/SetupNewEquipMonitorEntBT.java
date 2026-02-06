package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupnewequipmonitor;

import java.sql.SQLException;
//故障管理ID:0000550 追加行
import java.sql.Timestamp;
//CWK2-0161MA 削除行
//import java.util.ArrayList;
//CWK2-0023S後 追加行
import java.util.HashMap;
import java.util.List;
//CWK2-0023S後 追加行
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.message.eis.items.node.TermId;
import jp.co.ntt_f.ops.base.message.eis.items.node.UserKbnCd;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
//CWK2-0023S後 追加行
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
//CWK2-0161MA 削除行
//import jp.co.ntt_f.ops.common.bizcomponent.eventhistory.EventHistoryManageBO;
//CWK2-0023S後 追加行
import jp.co.ntt_f.ops.common.bizcomponent.eventhistory.EventHistoryManageBO;
//CWK2-0161MA 追加行
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.LockTermBO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalLockBC;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
//CWK2-0161MA 削除行
//import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
//CWK2-0023S後 追加行
import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.util.db.EventHistoryUtil;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupnewequipmonitor.SetupNewEquipMonitorBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractTermManageBT;
// CWK2-0128SP 修正開始
//import jp.co.ntt_f.ops.publishing.bizcomponent.support.supporthistory.supporthistory.ManyMaskInfoBO;
//import jp.co.ntt_f.ops.publishing.bizcomponent.support.supporthistory.supporthistory.ManyMaskInfoListBO;
// CWK2-0128SP 修正終了
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingrequest.InitialLoadingRequestBC;
import jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo.ChatteringCancelCommonBC;
// 故障管理ID:0000550 追加開始
import jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo.DataReflectJudgeBO;
import jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo.AbstractDataReflectJudgeBC;
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
// 故障管理ID:0000550 追加終了
import jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo.SelectUserDAO;
import jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo.UserBO;
//CWK2-0161MA 追加行
import jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo.LockTermBC;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingConstants;
import jp.co.ntt_f.ops.publishing.common.services.util.EditEventHistoryUtil;
// CWK2-0128SP 修正開始
//import jp.co.ntt_f.ops.publishing.util.db.ManyMaskHistoryEntryUtil;
// CWK2-0128SP 修正終了
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 新設中設備監視設定登録ビジネストランザクションクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2005/11/22 CWK2-0063PT 対応。<br>
 *            2006/04/20 CWK2-0128SP 対応。<br>
 *            2006/09/08 CWK2-0135MA 対応。<br>
 *            2006/09/12 CWK2-0161MA 対応。<br>
 *            2006/12/01 CWK2-0023S後 対応。<br>
 *            2010/04/15 故障管理ID:0000550 対応。<br>
 *            2017/06/26 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.4 $  </p>
 * @author 後藤 正樹
 * @author 2006/04/20 瀧宮 善正 CWK2-0128SP バグ修正
 * @author 2006/09/08 重井 真   CWK2-0135MA 故障対応
 * @author 2006/09/12 上間 祐芳 CWK2-0161MA 機能改善
 * @author 2006/12/01 上間 祐芳 CWK2-0023S後 イベント履歴修正
 * @author 2010/04/15 方 頴慧 故障管理ID:0000550 修正
 * @author 2017/06/26 陳 ろ III-V1-5-1 変更
 */
public final class SetupNewEquipMonitorEntBT extends AbstractTermManageBT {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupNewEquipMonitorEntBT.java,v 1.4 2017/07/20 08:46:00 t.tagashira Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SETUP_NEW_EQUIP_MINITOR_ENT_BT";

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

    // 故障管理ID:0000550 追加開始
    /**
     * データ反映中の処理中断時に出力する画面用のメッセージIDです。
     */
    private static final String CANCEL_FOR_DATA_REFLECT = "CB08006";
    // 故障管理ID:0000550 追加終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupNewEquipMonitorEntBT.class);

    // III-V1-5-1 追加行
    /**
     * DBLINK名です。
     */
    private String dblinkName;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public SetupNewEquipMonitorEntBT(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] メイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/26 III-V1-5-1 変更。</p>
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
        SetupNewEquipMonitorBO bo = (SetupNewEquipMonitorBO)req;

        // CWK2-0023S後 追加開始
        // ユーザー情報
        UserBO userinfo = null;
        // CWK2-0023S後 追加終了

        // 故障管理ID:0000550 追加開始
        // 処理開始日時
        Timestamp startTimestamp = null;
        // 故障管理ID:0000550 追加終了
        try {
            // コネクションの取得
            conn = dscProxy.getDBConnection(req.getOpcSbtCd());
            if (conn == null) {
                writeFatalLog(context);
                //エラー電文
                SetupNewEquipMonitorBO setupTermGroupResMessage = new SetupNewEquipMonitorBO();
                setupTermGroupResMessage = (SetupNewEquipMonitorBO)req;
                setupTermGroupResMessage.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
                setupTermGroupResMessage
                    .setDialogMessage(MessageHandlerUtil.getMessage(C_CONNECTION_TIMEOUT_ERROR));
                setupTermGroupResMessage.setProcessResult(ProcessResultConstants.ERROR);
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, setupTermGroupResMessage);
                throw new EscapeBusinessComponentException();
            }

            // III-V1-5-1 追加行
            // DBLINK名を取得
            dblinkName = conn.getDbLinkName();
            // トランザクション開始
            conn.setAutoCommit(false);
            // コネクションの格納
            context.put(DB_CONNECTION_KEY, conn);
            // III-V1-5-1 追加行
            // 東西OPC識別CDの格納
            context.put(OPC_SBT_CD_KEY, new Integer(req.getOpcSbtCd()));


            // CWK2-0161MA 修正開始
//            // 監視状況表示画面から遷移した場合
//            if (bo.getCalledProcessId() == SetupNewEquipMonitorBO.STTN_MONITOR_TERM) {
//                // 端末管理ロック処理実行
//                TerminalLockBC terminalLockBC = new TerminalLockBC(context);
//                terminalLockBC.action();
//            }
            // 遷移元の画面を判定し、端末Enのロックを行う
            if (bo.getCalledProcessId() == SetupNewEquipMonitorBO.STTN_MONITOR_TERM) {
                // 監視状況表示画面から遷移した場合
                TerminalLockBC terminalLockBC = new TerminalLockBC(context);
                terminalLockBC.action();
            } else if (bo.getCalledProcessId() == SetupNewEquipMonitorBO.AREA_MESR_INFO_CUST_TERM) {
                // 監視区域表示（災対・情報表示・お客様監視）画面から遷移した場合

                // 故障管理ID:0000550 追加開始
                // 処理開始日時取得
                startTimestamp = PublishingUtil.getSysdate(conn);
                // 開始時チェック
                dataReflectJudge(context, req, DataReflectJudgeBO.Opportunity.START, null);
                // 故障管理ID:0000550 追加終了

                // ロックパラメータ編集
                LockTermBO lockBO = new LockTermBO();
                lockBO.setTermId(req.getTermId());
                lockBO.setUserkbnCd(new int[]{UserDivCdConstants.RESCUE_TERMINAL_USER,
                                               UserDivCdConstants.INFO_TERMINAL_USER,
                                               UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER});
                lockBO.setReverseLockFlg(true);
                lockBO.setContinueFlg(false);
                context.put(LockTermBO.LOCK_INFO, lockBO);

                // 東西端末管理ロック処理
                LockTermBC lockTerm = new LockTermBC(context);
                lockTerm.action();
            }
            // CWK2-0161MA 修正終了

            // CWK2-0135MA 追加開始
            // 更新前の新設中設備情報を取得し、コンテキストに設定する
            SetupNewEquipMonitorSnapGetBC snapBC = new SetupNewEquipMonitorSnapGetBC(context);
            snapBC.action();
            // CWK2-0135MA 追加終了

            // 登録処理実行
            SetupNewEquipMonitorEntBC entComponent = new SetupNewEquipMonitorEntBC(context);
            entComponent.action();

            // 登録処理での結果を反映
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, context.get(ICsMessage.RESPONSE_MESSAGE_KEY));

            // 検索処理実行
            SetupNewEquipMonitorInitBC initComponent = new SetupNewEquipMonitorInitBC(context);
            initComponent.action();

            // 多発警報削除処理（登録BC内でユーザ区分コンテキストキー設定済み）
            ChatteringCancelCommonBC cancel = new ChatteringCancelCommonBC(context);
            cancel.action();

            // 故障管理ID:0000550 追加開始
            if (bo.getCalledProcessId() == SetupNewEquipMonitorBO.AREA_MESR_INFO_CUST_TERM) {
                // 監視区域表示（災対・情報表示・お客様監視）画面から遷移した場合
                // 終了時チェック
                dataReflectJudge(context, req, DataReflectJudgeBO.Opportunity.END, startTimestamp);
            }
            // 故障管理ID:0000550 追加終了

            // CWK2-0023S後 削除開始
            //コミット
//            conn.commit();
            // CWK2-0023S後 削除終了

            // 初期ロード要求処理を実行
            if (bo.getUserKbnCd() == UserDivCdConstants.REGULATION_TERMINAL_USER) {
                context.put(InitialLoadingRequestBC.LOAD_REQ_USERKBN_CD, new UserKbnCd(bo.getUserKbnCd()));
                // III-V1-5-1 追加行
                context.put(InitialLoadingRequestBC.LOAD_REQ_TERM_ID, new TermId(bo.getTermId()));
                InitialLoadingRequestBC initLoadCompornent = new InitialLoadingRequestBC(context);
                initLoadCompornent.action();
            } else {
                context.put(InitialLoadingRequestBC.LOAD_REQ_TERM_ID, new TermId(bo.getTermId()));
                context.put(InitialLoadingRequestBC.LOAD_REQ_USERKBN_CD, new UserKbnCd(bo.getUserKbnCd()));
                InitialLoadingRequestBC initLoadCompornent = new InitialLoadingRequestBC(context);
                initLoadCompornent.action();
            }

            //操作履歴登録用の為、ブロック支店東西ＯＰＣ識別ＣＤ情報を取得する。
            EditEventHistoryUtil.putSitenOpssbtInfo(context, conn);

            // CWK2-0023S後 追加開始
            // ユーザー情報を取得
            userinfo = getUserInfo(conn, bo);

            //コミット
            conn.commit();
            // CWK2-0023S後 追加終了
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
        // CWK2-0128SP 修正開始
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
        // CWK2-0128SP 修正終了


        // CWK2-0135MA 修正開始
        // イベント履歴登録機能
//        EventHistoryManageBO eventHistory = null;
//        List eventHistoryList = new ArrayList();
//
//        ArrayList detail = (ArrayList)bo.getSetUpTableDetail();
//        String[] contentsValues = null;
//
//        if (bo.getSetteiCd() == SetteiCdConstants.ALL) {
//            String[] value = {"全設定"};
//            contentsValues = value;
//
//            eventHistory = new EventHistoryManageBO(bo);
//
//            eventHistory.setItemNumId("3");
//            eventHistory.setMessageId(bo.getMessageId());
//            eventHistory.setEventContentsValues(contentsValues);
//
//            eventHistoryList.add(eventHistory);
//
//        } else {
//            String[] value = {"個別設定"};
//            contentsValues = value;
//
//            // 削除（１件も登録されない場合）の場合
//            if (detail.isEmpty()) {
//                eventHistory = new EventHistoryManageBO(bo);
//
//                eventHistory.setItemNumId("3");
//                eventHistory.setMessageId(bo.getMessageId());
//                eventHistory.setEventContentsValues(contentsValues);
//
//                eventHistoryList.add(eventHistory);
//
//            } else {
//
//                // 登録の場合
//                for (int listLoop = 0; listLoop < detail.size(); listLoop++) {
//
//                    eventHistory = new EventHistoryManageBO(bo);
//                    SetupNewEquipMonitorBO data = (SetupNewEquipMonitorBO)detail.get(listLoop);
//
//                    eventHistory.setItemNumId("3");
//                    eventHistory.setMessageId(bo.getMessageId());
//                    eventHistory.setEventContentsValues(contentsValues);
//                    eventHistory.setSitenCd(data.getBlockCd());
//                    eventHistory.setEigyoCd(data.getPrefCd());
//                    eventHistory.setScCd(data.getScCd());
//                    eventHistory.setBillId(data.getBillId());
//                    eventHistory.setBillTaNm(data.getBillName());
//                    eventHistory.setSotiId(data.getSotiId());
//
//                    eventHistoryList.add(eventHistory);
//                }
//
//            }
//        }
        // 操作履歴登録パラメータを作成する
        SetupNewEquipMonitorEventMakeBC eventMakeBC
            = new SetupNewEquipMonitorEventMakeBC(context);
        eventMakeBC.action();

        List eventHistoryList
            = (List)context.get(SetupNewEquipMonitorEventMakeBC.EVENT_HISTORY_KEY);

        // 前回と今回で登録内容が同じだった場合は操作履歴の登録は不要となる
        if (eventHistoryList.isEmpty()) {
            MHH.debug("操作履歴の登録は不要のため処理を終了します");
            return;
        }
        // CWK2-0135MA 修正終了

        // CWK2-0023S後 修正開始
//        // 操作履歴登録パラメータリストを編集する。
//        EditEventHistoryUtil.editList(context, eventHistoryList);
//        // 操作履歴登録パラメータの東西ＯＰＣ識別ＣＤを編集する。
//        EditEventHistoryUtil.editOpssbtCd(eventHistoryList);
//        // 操作履歴登録処理（イベント履歴登録機能）の実行
//        EventHistoryUtil.addEventHistory(eventHistoryList);
        Map selectionEventHistoryMap = null;
        // 遷移元の画面を判定
        if (bo.getCalledProcessId() == SetupNewEquipMonitorBO.STTN_MONITOR_TERM) {
            // 監視状況表示画面から遷移した場合
            // 東西ＯＰＣ識別ＣＤでＢＯを振り分ける
            selectionEventHistoryMap = createEventHistoryMapSttnMonitorTerm(context, eventHistoryList);
        } else if (bo.getCalledProcessId() == SetupNewEquipMonitorBO.AREA_MESR_INFO_CUST_TERM) {
            // 監視区域表示（災対・情報表示・お客様監視）画面から遷移した場合
            // 東西ＯＰＣ識別ＣＤでＢＯを振り分ける
            selectionEventHistoryMap = createEventHistoryMapMesrInfoCustTerm(context, eventHistoryList, userinfo);
        }

        // プライマリスキーマへ登録する操作履歴登録パラメータリストを取得
        List primaryList = (List)selectionEventHistoryMap.get(EditEventHistoryUtil.SELECTIONEVENTHISTORY_PRIMARY_KEY);
        if (primaryList != null && !primaryList.isEmpty()) {
            // 操作履歴登録処理（イベント履歴登録機能）の実行
            EventHistoryUtil.addEventHistory(primaryList);
        }

        // セカンダリスキーマへ登録する操作履歴登録パラメータリストを取得
        List secondaryList = (List) selectionEventHistoryMap .get(EditEventHistoryUtil.SELECTIONEVENTHISTORY_SECONDARY_KEY);
        if (secondaryList != null && !secondaryList.isEmpty()) {
            // 操作履歴登録処理（イベント履歴登録機能）の実行
            EventHistoryUtil.addEventHistory(secondaryList);
        }
        // CWK2-0023S後 修正終了

    }

    /**
     * <p>[概 要] イベント履歴登録先スキーマの振り分けたリストをプライマリ・セカンダリ毎にマップに設定（監視端末用)。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] CWK2-0023S後対応により追加。<br>
     *            2017/06/26 III-V1-5-1 変更。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param eventHistoryList 操作履歴登録パラメータリスト
     * @return 振り分けたListを格納したマップ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private Map createEventHistoryMapSttnMonitorTerm(BusinessComponentContext context, List eventHistoryList) throws BusinessComponentException {
        Map selectionEventHistoryMap = new HashMap();
        // III-V1-5-1 削除開始
        //SetupNewEquipMonitorBO bo = (SetupNewEquipMonitorBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        //// 新設中設備デフォルト設定の値を取得
        //int afterSetteiCd = bo.getSetteiCdRadio();
        // III-V1-5-1 削除終了

        // III-V1-5-1 削除行
        //// 激甚運用中判定
        //if (!EditEventHistoryUtil.isSvreOpretion()) {
        // 通常運用中の場合
        // 新設中設備デフォルト設定の値が全表示または、個別表示どちらの場合でも共通
        // プライマリスキーマへ登録する操作履歴登録パラメータリストを設定
        selectionEventHistoryMap.put(EditEventHistoryUtil.SELECTIONEVENTHISTORY_PRIMARY_KEY, eventHistoryList);
        // III-V1-5-1 削除開始
        //} else {
            //// 激甚運用中の場合
            //if (afterSetteiCd == SetteiCdConstants.ALL || ((EventHistoryManageBO) eventHistoryList.get(0)).getBillId() == null) {
                //// 全表示の場合かまたはビル以下の情報が存在しない場合
                //// 配信ＳＶのプライマリの東西ＯＰＣ識別ＣＤを設定
                //EditEventHistoryUtil.editOpssbtCd(eventHistoryList);

                //// プライマリスキーマへ登録する操作履歴登録パラメータリストを設定
                //selectionEventHistoryMap.put(EditEventHistoryUtil.SELECTIONEVENTHISTORY_PRIMARY_KEY, eventHistoryList);

            //} else if (afterSetteiCd == SetteiCdConstants.INDIVIDUAL) {
                //// 個別表示の場合
                //// ビル以下のデータが存在する場合は個別表示としてあつかう

                //// 東西ＯＰＣ識別ＣＤでＢＯを振り分ける
                //selectionEventHistoryMap = EditEventHistoryUtil.selectionEventHistoryList(context, eventHistoryList);

            //}
        //}
        // III-V1-5-1 削除終了
        return selectionEventHistoryMap;
    }

    /**
     * <p>[概 要] イベント履歴登録先スキーマの振り分けたリストをプライマリ・セカンダリ毎にマップに設定（災対系端末用)。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] CWK2-0023S後対応により追加。<br>
     *            2017/06/26 III-V1-5-1 変更。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param eventHistoryList 操作履歴登録パラメータリスト
     * @param userinfo ユーザー情報
     * @return 振り分けたListを格納したマップ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private Map createEventHistoryMapMesrInfoCustTerm(BusinessComponentContext context, List eventHistoryList, UserBO userinfo) throws BusinessComponentException {
        Map selectionEventHistoryMap = new HashMap();
        SetupNewEquipMonitorBO bo = (SetupNewEquipMonitorBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // 新設中設備デフォルト設定の値を取得
        int afterSetteiCd = bo.getSetteiCdRadio();

        // III-V1-5-1 削除行
        // データソースをコントロールするプロキシクラスを取得
        //DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();

        // III-V1-5-1 削除行
        //// 激甚運用中判定
        //if (!EditEventHistoryUtil.isSvreOpretion()) {
        // 通常運用中の場合
        // 新設中設備デフォルト設定の値が全表示か個別表示かを判定
        if (afterSetteiCd == SetteiCdConstants.ALL || ((EventHistoryManageBO) eventHistoryList.get(0)).getBillId() == null) {
            // 全表示の場合かまたはビル以下の情報が存在しない場合

            // 全国災対の場合リモートサイト登録用のBOを作成
            if (userinfo.getSitenCd() == PublishingConstants.DB_INT_NULL
                    || userinfo.getSitenCd() == 0) {
                // DB名のみ異なるリモートサイト用の操作履歴登録パラメータを生成する
                EventHistoryManageBO eventistorybo = (EventHistoryManageBO) eventHistoryList.get(0);
                EventHistoryManageBO remoteeventistorybo = new EventHistoryManageBO(eventistorybo);
                remoteeventistorybo.setBillId(eventistorybo.getBillId());
                remoteeventistorybo.setBillRid(eventistorybo.getBillRid());
                remoteeventistorybo.setBillTaNm(eventistorybo.getBillTaNm());
                // DBリンク名の設定
                // III-V1-5-1 変更行
                //remoteeventistorybo.setDblinkNm(dscProxy.getEastAndWestDbLinkName());
                remoteeventistorybo.setDblinkNm(dblinkName);
                remoteeventistorybo.setEigyoCd(eventistorybo.getEigyoCd());
                remoteeventistorybo.setEigyoRid(eventistorybo.getEigyoRid());
                remoteeventistorybo.setEventContentsValues(eventistorybo.getEventContentsValues());
                remoteeventistorybo.setEventNaiyo(eventistorybo.getEventNaiyo());
                remoteeventistorybo.setEventSbt(eventistorybo.getEventSbt());
                remoteeventistorybo.setFloorCd(eventistorybo.getFloorCd());
                remoteeventistorybo.setFloorNm(eventistorybo.getFloorNm());
                remoteeventistorybo.setFloorTaNm(eventistorybo.getFloorTaNm());
                remoteeventistorybo.setItemNumId(eventistorybo.getItemNumId());
                remoteeventistorybo.setKeihouNm(eventistorybo.getKeihouNm());
                remoteeventistorybo.setKeihousbtNm(eventistorybo.getKeihousbtNm());
                remoteeventistorybo.setKsouchiRid(eventistorybo.getKsouchiRid());
                remoteeventistorybo.setScCd(eventistorybo.getScCd());
                remoteeventistorybo.setScRid(eventistorybo.getScRid());
                remoteeventistorybo.setSisnjgshCd(eventistorybo.getSisnjgshCd());
                remoteeventistorybo.setSisnjgshRid(eventistorybo.getSisnjgshRid());
                remoteeventistorybo.setSisnkaiBiCd(eventistorybo.getSisnkaiBiCd());
                remoteeventistorybo.setSisnkaiBkRid(eventistorybo.getSisnkaiBkRid());
                remoteeventistorybo.setSisnkaiCd(eventistorybo.getSisnkaiCd());
                remoteeventistorybo.setSisnkaiRid(eventistorybo.getSisnkaiRid());
                remoteeventistorybo.setSisnkaiSoRid(eventistorybo.getSisnkaiSoRid());
                remoteeventistorybo.setSisnkaiSotaCd(eventistorybo.getSisnkaiSotaCd());
                remoteeventistorybo.setSisnkaiTaNm(eventistorybo.getSisnkaiTaNm());
                remoteeventistorybo.setSitenCd(eventistorybo.getSitenCd());
                remoteeventistorybo.setSitenRid(eventistorybo.getSitenRid());
                remoteeventistorybo.setSotiId(eventistorybo.getSotiId());
                remoteeventistorybo.setTaioubunruiNm(eventistorybo.getTaioubunruiNm());
                remoteeventistorybo.setTaiouSotNm(eventistorybo.getTaiouSotNm());
                remoteeventistorybo.setUserkbnNm(eventistorybo.getUserkbnNm());

                eventHistoryList.add(remoteeventistorybo);
            }

            // プライマリスキーマへ登録する操作履歴登録パラメータリストを設定
            selectionEventHistoryMap.put(EditEventHistoryUtil.SELECTIONEVENTHISTORY_PRIMARY_KEY, eventHistoryList);

        } else if (afterSetteiCd == SetteiCdConstants.INDIVIDUAL) {
            // 個別表示の場合
            // 操作履歴登録パラメータリスト内にあるリモートサイト設備のBOにのみDBリンク名称を設定する
            // III-V1-5-1 変更行
            //EditEventHistoryUtil.editList(context, eventHistoryList);
            EditEventHistoryUtil.editList(context, eventHistoryList, dblinkName);

            // プライマリスキーマへ登録する操作履歴登録パラメータリストを設定
            selectionEventHistoryMap.put(EditEventHistoryUtil.SELECTIONEVENTHISTORY_PRIMARY_KEY, eventHistoryList);

        }
        // III-V1-5-1 削除開始
        //} else {
            //// 激甚運用中の場合
            //// 新設中設備デフォルト設定の値が全表示か個別表示かを判定
            //if (afterSetteiCd == SetteiCdConstants.ALL || ((EventHistoryManageBO) eventHistoryList.get(0)).getBillId() == null) {
                //// 全表示の場合かまたはビル以下の情報が存在しない場合

                //// 配信SVのプライマリの東西ＯＰＣ識別ＣＤ取得
                //int entryOpssbtCd = dscProxy.getPrimaryOpcSbtCd();

                //// 操作履歴登録パラメータの取得
                //EventHistoryManageBO eventHistory = (EventHistoryManageBO) eventHistoryList.get(0);

                //// 操作履歴登録パラメータと配信SVの東西ＯＰＣ識別ＣＤを比較し登録先スキーマの判定をおこなう
                //if (entryOpssbtCd == eventHistory.getOpcSbtCd()) {
                    //// プライマリスキーマへ登録する操作履歴登録パラメータリストを設定
                    //selectionEventHistoryMap.put(EditEventHistoryUtil.SELECTIONEVENTHISTORY_PRIMARY_KEY, eventHistoryList);
                //} else {
                    //// セカンダリスキーマへ登録する操作履歴登録パラメータリストを設定
                    //selectionEventHistoryMap.put(EditEventHistoryUtil.SELECTIONEVENTHISTORY_SECONDARY_KEY, eventHistoryList);
                //}
            //} else if (afterSetteiCd == SetteiCdConstants.INDIVIDUAL) {
                //// 個別表示の場合

                //// ビル以下のデータが存在する場合は個別表示の解除としてあつかう
                //// 操作履歴登録パラメータを東西ＯＰＣ識別ＣＤでＢＯを振り分けたリストを設定
                //selectionEventHistoryMap = EditEventHistoryUtil.selectionEventHistoryList(context, eventHistoryList);

            //}
        //}
        // III-V1-5-1 削除終了
        return selectionEventHistoryMap;
    }

    /**
     * <p>[概 要] ユーザ検索を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param bo 新設中設備監視設定画面のCS間メッセージ
     * @return ユーザの項目を保持するビジネスオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private UserBO getUserInfo(DBConnection conn, SetupNewEquipMonitorBO bo)
        throws BusinessComponentException, EscapeBusinessComponentException {
        ISelectDataAccessObject dao = new SelectUserDAO(getFunctionName(), null);
        UserBO userBO = new UserBO();
        userBO.setTermId(bo.getTermId());
        userBO.setUserkbnCd(bo.getUserKbnCd());
        try {
            List result = (List)dao.select(conn, userBO);
            if (result.size() > 0) {
                return (UserBO)result.get(0);
            }
        } catch (SQLException e) {
            if (MHH.isDebug()) {
                MHH.debug("ユーザー情報取得失敗");
            }
            throw new BusinessComponentException(e.getMessage(), e);
        }
        return null;
    }

    /**
     * <p>[概 要] データ反映中判定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 故障管理ID:0000550 追加。</p>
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
        // データ反映中判定入力パラメータを設定
        judgeBO.setTermId(req.getTermId());
        judgeBO.setUserkbnCd(req.getUserKbnCd());
        judgeBO.setOpportunity(opportunity);
        judgeBO.setStartTimestamp(startTimestamp);
        context.put(DataReflectJudgeBO.PARAM_KEY, judgeBO);
        AbstractDataReflectJudgeBC startJudgeBC = AbstractDataReflectJudgeBC.getInstance(context);
        startJudgeBC.action();
        DataReflectJudgeBO result = (DataReflectJudgeBO)context.get(DataReflectJudgeBO.PARAM_KEY);
        if (result.getDataReflectJudgeResult() == DataReflectJudgeBO.Result.CANCEL) {
            // データ反映中判定処理結果が「処理中断」の場合
            SetupNewEquipMonitorBO res = new SetupNewEquipMonitorBO();
            res = (SetupNewEquipMonitorBO)req;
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
     * @see jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent#getFunctionName()
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }
}

/*
 * $Log: SetupNewEquipMonitorEntBT.java,v $
 * Revision 1.4  2017/07/20 08:46:00  t.tagashira
 * 初期ロード要求処理に必要な端末IDを追加
 *
 */

