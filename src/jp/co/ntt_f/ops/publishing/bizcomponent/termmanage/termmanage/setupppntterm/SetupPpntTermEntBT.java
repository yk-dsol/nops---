package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupppntterm;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
// CWK2-0134MA 追加開始
import java.util.Collections;
import java.util.Comparator;
// CWK2-0134MA 追加終了

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupppntterm.SetupPpntTermBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractTermManageBT;
// CWK2-0129SP 修正開始
//import jp.co.ntt_f.ops.publishing.bizcomponent.support.supporthistory.supporthistory.ManyMaskInfoListBO;
// CWK2-0129SP 修正終了
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingrequest.InitialLoadingRequestBC;
import jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo.RemakeKtermKoAreaBC;
import jp.co.ntt_f.ops.publishing.common.services.util.EditEventHistoryUtil;
// CWK2-0129SP 修正開始
//import jp.co.ntt_f.ops.publishing.util.db.ManyMaskHistoryEntryUtil;
// CWK2-0129SP 修正終了
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.base.message.eis.items.node.TermId;
import jp.co.ntt_f.ops.base.message.eis.items.node.UserKbnCd;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.common.bizcomponent.eventhistory.EventHistoryManageBO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalLockBC;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.EventHistoryUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ピンポイント端末設定登録ビジネストランザクションクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2005/11/22 CWK2-0063PT 対応。
 *            2006/04/20 CWK2-0129SP 対応。
 *            2006/09/01 CWK2-0134MA 対応。
 *            2006/12/01 CWK2-0023S後 対応。
 *            2017/07/20 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $  </p>
 * @author 後藤 正樹
 * @author 2006/04/20 瀧宮 善正 CWK2-0129SP バグ修正
 * @author 2006/09/01 重井 真   CWK2-0134MA バグ修正
 * @author 2006/12/01 上間 祐芳 CWK2-0023S後 イベント履歴修正
 * @author 2017/07/20 田頭 翼 III-V1-5-1 変更
 */
public final class SetupPpntTermEntBT extends AbstractTermManageBT {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupPpntTermEntBT.java,v 1.2 2017/07/20 08:46:00 t.tagashira Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SETUP_PPNT_TERM_ENT_BT";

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

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupPpntTermEntBT.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public SetupPpntTermEntBT(BusinessComponentContext context) {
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
        SetupPpntTermBO bo = (SetupPpntTermBO)req;
        // CWK2-0134MA 追加行
        List beforeDetails = null;

        try {
            // コネクションの取得
            conn = dscProxy.getDBConnection(req.getOpcSbtCd());
            if (conn == null) {
                writeFatalLog(context);
                //エラー電文
                SetupPpntTermBO setupTermGroupResMessage = new SetupPpntTermBO();
                setupTermGroupResMessage = (SetupPpntTermBO)req;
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

            // 端末管理ロック処理実行
            TerminalLockBC terminalLockBC = new TerminalLockBC(context);
            terminalLockBC.action();

            // CWK2-0134MA 追加開始
            // ピンポイント設定テーブルから前回登録分の監視対象ビルを取得する
            SetupPpntTermSnapGetBC snapGetBC = new SetupPpntTermSnapGetBC(context);
            snapGetBC.action();
            beforeDetails = (List)context.get(SetupPpntTermSnapGetBC.SNAPSHOT_KEY);
            // CWK2-0134MA 追加終了

            // 登録処理実行
            SetupPpntTermEntBC entComponent = new SetupPpntTermEntBC(context);
            entComponent.action();

            // 監視端末用個別監視区域再作成処理実行
            RemakeKtermKoAreaBC remarkCompornent = new RemakeKtermKoAreaBC(context);
            remarkCompornent.action();

            // 検索処理実行
            SetupPpntTermInitBC initComponent = new SetupPpntTermInitBC(context);
            initComponent.action();

            conn.commit();

            // 初期ロード要求処理を実行
            context.put(InitialLoadingRequestBC.LOAD_REQ_USERKBN_CD, new UserKbnCd(bo.getUserKbnCd()));
            // III-V1-5-1 追加行
            context.put(InitialLoadingRequestBC.LOAD_REQ_TERM_ID, new TermId(bo.getTermId()));
            InitialLoadingRequestBC initLoadCompornent = new InitialLoadingRequestBC(context);
            initLoadCompornent.action();

            //操作履歴登録用の為、ブロック支店東西ＯＰＣ識別ＣＤ情報を取得する。
            EditEventHistoryUtil.putSitenOpssbtInfo(context, conn);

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
                    conn.close();
                } catch (SQLException e) {
                    writeWarningLog(context, e);
                }
            }
        }

        // CWK2-0129SP 修正開始
//        // コンテキストからオブジェクトを取得
//        Object obj = context.get(RemakeKtermKoAreaBC.CANCEL_CHATTERING_INFO_REMAKE);

//        if (obj != null) {
//            // 多発警報解除情報を取得
//            ManyMaskInfoListBO maskListBo = (ManyMaskInfoListBO)obj;
//            // 対応履歴へ登録情報を送る
//            ManyMaskHistoryEntryUtil.addManyMaskHistory(maskListBo);
//        }
        // CWk2-0129SP 修正終了

        // CWK2-0134MA 修正開始
        // イベント履歴登録機能
//        EventHistoryManageBO eventHistory = null;
//        List eventHistoryList = new ArrayList();
//
//        ArrayList detail = (ArrayList)bo.getDetail();
//        String[] contentsValues = {bo.getSelectedTermId(),
//                                  bo.getSelectedTermNm()};
//        if (detail.isEmpty()) {
//
//            eventHistory = new EventHistoryManageBO(bo);
//            eventHistory.setItemNumId("2");
//            eventHistory.setMessageId(bo.getMessageId());
//            eventHistory.setEventContentsValues(contentsValues);
//
//            eventHistoryList.add(eventHistory);
//
//        } else {
//            for (int listLoop = 0; listLoop < detail.size(); listLoop++) {
//
//                eventHistory = new EventHistoryManageBO(bo);
//                SetupPpntTermBO data = (SetupPpntTermBO)detail.get(listLoop);
//
//                eventHistory.setItemNumId("2");
//                eventHistory.setMessageId(bo.getMessageId());
//                eventHistory.setEventContentsValues(contentsValues);
//                eventHistory.setSitenCd(data.getBlockCd());
//                eventHistory.setEigyoCd(data.getPrefCd());
//                eventHistory.setScCd(data.getScCd());
//                eventHistory.setBillId(data.getBillId());
//                eventHistory.setBillTaNm(data.getBillName());
//
//                eventHistoryList.add(eventHistory);
//            }
//        }
        // 操作履歴登録パラメータを作成する
        List eventHistoryList = createEventHistories(bo, beforeDetails);

        // 前回と今回で登録内容が同じだった場合は操作履歴の登録は不要となる
        if (eventHistoryList.isEmpty()) {
            MHH.debug("操作履歴の登録は不要のため処理を終了します");
            return;
        }
        // CWK2-0134MA 修正終了

        // CWK2-0023S後 修正開始
//        // 操作履歴登録パラメータリストを編集する。
//        EditEventHistoryUtil.editList(context, eventHistoryList);
//        // 操作履歴登録パラメータの東西ＯＰＣ識別ＣＤを編集する。
//        EditEventHistoryUtil.editOpssbtCd(eventHistoryList);
//        // 操作履歴登録処理（イベント履歴登録機能）の実行
//        EventHistoryUtil.addEventHistory(eventHistoryList);
        // 東西ＯＰＣ識別ＣＤで振り分け
        Map selectionEventHistoryMap = EditEventHistoryUtil.selectionEventHistoryList(context, eventHistoryList);

        // プライマリスキーマへ登録する操作履歴登録パラメータリストを取得。
        List primaryList = (List) selectionEventHistoryMap.get(EditEventHistoryUtil.SELECTIONEVENTHISTORY_PRIMARY_KEY);
        if (primaryList != null && !primaryList.isEmpty()) {
            // 操作履歴登録処理（イベント履歴登録機能）の実行
            EventHistoryUtil.addEventHistory(primaryList);
        }

        // セカンダリスキーマへ登録する操作履歴登録パラメータリストを取得
        List secondaryList = (List) selectionEventHistoryMap.get(EditEventHistoryUtil.SELECTIONEVENTHISTORY_SECONDARY_KEY);
        if (secondaryList != null && !secondaryList.isEmpty()) {
            // 操作履歴登録処理（イベント履歴登録機能）の実行
            EventHistoryUtil.addEventHistory(secondaryList);
        }
        // CWK2-0023S後 修正終了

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

    /**
     * <p>[概 要] 操作履歴登録パラメータを生成します。</p>
     * <p>[詳 細] 前回登録分、および今回登録分の監視対象ビルから追加、または
     *            解除された監視対象ビルを判別し、その結果を元に操作履歴登録
     *            パラメータを生成します。</p>
     * <p>[備 考] 前回と今回で登録内容に差がない場合は空のリストを返します。</p>
     * <p>[履 歴] CWK2-0134MA 対応により追加。</p>
     * @param bo 今回登録分の監視対象ビルを格納した要求電文
     * @param beforeDetails 前回登録分の監視対象ビルを格納したリスト
     * @return 操作履歴登録パラメータを格納したリスト
     */
    private List createEventHistories(SetupPpntTermBO bo, List beforeDetails) {

        // 今回登録分の監視対象ビルを取得する
        List afterDetails = new ArrayList(bo.getDetail());

        // 今回登録分の監視対象ビルをビル ID の昇順でソートする
        sortAfterDetails(afterDetails);

        SetupPpntTermBO beforeDetail = null;
        SetupPpntTermBO afterDetail = null;
        String beforeBillId = null;
        String afterBillId = null;
        int beforeSize = beforeDetails.size();
        int afterSize = afterDetails.size();
        int beforeIndex = 0;
        int afterIndex = 0;

        // 前回登録分の監視対象ビルを１件先読みする(突合せの準備)
        if (beforeSize > 0) {
            beforeDetail = (SetupPpntTermBO)beforeDetails.get(beforeIndex);
            beforeBillId = beforeDetail.getBillId();
        }

        // 今回登録分の監視対象ビルを１件先読みする(突合せの準備)
        if (afterSize > 0) {
            afterDetail = (SetupPpntTermBO)afterDetails.get(afterIndex);
            afterBillId = afterDetail.getBillId();
        }

        // 操作履歴のコンテンツ内容に関する情報は一度編集しておけばよい
        String messageId = bo.getMessageId();
        String[] contentsValues = {bo.getSelectedTermId(), bo.getSelectedTermNm()};

        List eventHistories = new ArrayList();

        // ビル ID をキー(HIGH-VALUE は null)として、前回登録分と
        // 今回登録分の監視対象ビルで突合せ処理を実行する。
        // 操作履歴登録パラメータは、この突合せによって登録、または
        // 解除されたことが判明した監視対象ビルについてのみ作成する
        while ((beforeBillId != null) || (afterBillId != null)) {
            int result = 0;

            if (beforeBillId == null) {
                result = 1;
            } else if (afterBillId == null) {
                result = -1;
            } else {
                result = beforeBillId.compareTo(afterBillId);
            }

            SetupPpntTermBO detail = null;
            String itemNumId = null;
            boolean iterateBeforeDetails = false;
            boolean iterateAfterDetails = false;

            if (result < 0) {
                // 前回登録分にのみ存在する監視対象ビルは解除されたとみなす
                detail = beforeDetail;
                itemNumId = EventHistoryManageBO.ITEMNUMID_DELETE;
                iterateBeforeDetails = true;
            } else if (result > 0) {
                // 今回登録分にのみ存在する監視対象ビルは追加されたとみなす
                detail = afterDetail;
                itemNumId = EventHistoryManageBO.ITEMNUMID_INSERT;
                iterateAfterDetails = true;
            } else {
                // 前回登録分にも今回登録分にも存在する監視対象ビルは
                // 更新された(変動がなかった)とみなす
                iterateBeforeDetails = true;
                iterateAfterDetails = true;
            }

            if (detail != null) {
                EventHistoryManageBO eventHistory = new EventHistoryManageBO(bo);

                eventHistory.setItemNumId(itemNumId);
                eventHistory.setMessageId(messageId);
                eventHistory.setEventContentsValues(contentsValues);
                eventHistory.setSitenCd(detail.getBlockCd());
                eventHistory.setEigyoCd(detail.getPrefCd());
                eventHistory.setScCd(detail.getScCd());
                eventHistory.setBillId(detail.getBillId());
                eventHistory.setBillTaNm(detail.getBillName());

                eventHistories.add(eventHistory);
            }

            if (iterateBeforeDetails) {
                beforeIndex++;

                if (beforeIndex < beforeSize) {
                    beforeDetail = (SetupPpntTermBO)beforeDetails.get(beforeIndex);
                    beforeBillId = beforeDetail.getBillId();
                } else {
                    beforeDetail = null;
                    beforeBillId = null;
                }
            }

            if (iterateAfterDetails) {
                afterIndex++;

                if (afterIndex < afterSize) {
                    afterDetail = (SetupPpntTermBO)afterDetails.get(afterIndex);
                    afterBillId = afterDetail.getBillId();
                } else {
                    afterDetail = null;
                    afterBillId = null;
                }
            }
        }

        return eventHistories;

    }

    /**
     * <p>[概 要] 今回登録分の監視対象ビルをビル ID の昇順でソートします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] ソートについては java.util.Collections.sort メソッドによって行います。
     *            このため、引数に指定したリストの要素順が直接変更されます。</p>
     * <p>[履 歴] CWK2-0134MA 対応により追加。</p>
     * @param afterDetails 今回登録分の監視対象ビルが格納されたリスト
     */
    private void sortAfterDetails(List afterDetails) {

        if (afterDetails.size() > 1) {
            // ビル ID の自然順序付けを行うコンパレータを生成する
            Comparator c = new Comparator() {
                public int compare(Object o1, Object o2) {
                    SetupPpntTermBO bo1 = (SetupPpntTermBO)o1;
                    SetupPpntTermBO bo2 = (SetupPpntTermBO)o2;
                    return bo1.getBillId().compareTo(bo2.getBillId());
                }
            };

            Collections.sort(afterDetails, c);
        }

    }

}

/*
 * $Log: SetupPpntTermEntBT.java,v $
 * Revision 1.2  2017/07/20 08:46:00  t.tagashira
 * 初期ロード要求処理に必要な端末IDを追加
 *
 */
