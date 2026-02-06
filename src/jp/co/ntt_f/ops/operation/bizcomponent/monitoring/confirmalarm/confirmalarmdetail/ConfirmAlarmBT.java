package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.confirmalarm.confirmalarmdetail;

import java.sql.SQLException;
import java.util.List;
import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.bizcomponent.eventhistory.EventHistoryManageBO;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.EventHistoryUtil;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorymanage.eventhistorymanage.MoniterinigEventHistoryBO;
import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmBO;
import jp.co.ntt_f.ops.operation.common.constants.ConfirmAlarmReqConstants;
// CWK2-0107 PT2 追加行
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 警報確認、及び警報履歴に登録・更新トランザクションです。</p>
 * <p>[詳 細] 警報確認、及び警報履歴に登録・更新トランザクションを担うクラスです。</p>
 * <p>[備 考] 非同期処理(Message-Driven Bean)クラスから呼び出されます。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2005/12/19 CWK2-0337 PT  対応。
 *            2006/04/13 CWK2-0121 SP  対応。
 *            2006/06/12 CWK2-0107 PT2 対応。
 *            2020/12/22 III-V2-2 変更。</p>
 * <p>Copyright(c) 2005,2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 橋本 浩一
 * @author 2006/04/13 橋本 浩一 CWK2-0121 SP  バグ修正
 * @author 2006/06/12 梶村 健太 CWK2-0107 PT2 バグ修正
 * @author 2020/12/22 陳 ろ III-V2-2 変更
 */
public class ConfirmAlarmBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    // CWK2-0107 PT2 追加開始
    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(ConfirmAlarmBT.class);
    // CWK2-0107 PT2 追加終了

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報確認、警報履歴登録・更新非同期BT処理";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージＩＤです。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * 接続の取得に失敗した場合に出力する画面用のメッセージ ID です。
     */
    private static final String C_CONNECTION_TIMEOUT_ERROR = "CZ00108";

    /**
     * システムエラーの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_LOG = "LZ00104";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ConfirmAlarmBT() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public ConfirmAlarmBT(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] トランザクションのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2020/12/22 III-V2-2 変更。</p>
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

        // 要求電文の取得
        AbstractCsMessage req = (AbstractCsMessage) context
                        .get(ICsMessage.REQUEST_MESSAGE_KEY);
        try {
            // コネクションの取得
            conn = dscProxy.getDBConnection(req.getOpcSbtCd());
            if (conn == null) {

                writeFatalLog(context);
                // エラー情報を結果電文へ格納
                req.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
                req.setDialogMessage(MessageHandlerUtil
                                .getMessage(C_CONNECTION_TIMEOUT_ERROR));
                req.setProcessResult(ProcessResultConstants.ERROR);
                // 結果電文をコンポーネントコンテキストに格納
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, req);
                throw new EscapeBusinessComponentException();
            }

            // 自動コミットモードをOFFに設定
            conn.setAutoCommit(false);

            // コネクションの格納
            context.put(DB_CONNECTION_KEY, conn);
            // 検索処理実行
            // III-V2-2 追加開始
            if ((ConfirmAlarmReqConstants.FUNCTION_ID).equals(req.getSenderFunctionId())) {
                // WJシステムからの場合
                ConfirmAlarmByWJBC confirmAlarmBYWJBC = new ConfirmAlarmByWJBC(context);
                confirmAlarmBYWJBC.action();
            } else {
                // WJシステム以外（画面）からの場合
            // III-V2-2 追加終了
                ConfirmAlarmBC confirmAlarmBC = new ConfirmAlarmBC(context);
                confirmAlarmBC.action();
            // III-V2-2 追加行
            }
            // コミット
            conn.commit();
            conn.close();
            conn = null;

            // 結果電文をコンポーネントコンテキストに格納
            ConfirmAlarmBO resConfirmAlarm = (ConfirmAlarmBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
            if (resConfirmAlarm.isProcessResultNormal()) {
                // 画面からの要求
                ConfirmAlarmBO reqConfirmAlarm = (ConfirmAlarmBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

                // イベント履歴リストの取得
                List eventList = reqConfirmAlarm.getEventList();

                // 応答電文の取得
                AbstractCsMessage rsltCsMessage = (AbstractCsMessage) context
                                .get(ICsMessage.RESPONSE_MESSAGE_KEY);

                // イベント履歴登録処理起動
                addEventHistory(context,
                        rsltCsMessage,
                        eventList);

                // CWK2-0121 SP 削除開始
                // // 警報確認履歴追加処理
                // alarmConfirmHistoryEntryBC(context);
                // CWK2-0121 SP 削除終了
            }
        } catch (SQLException sqlEx) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    writeErrorLog(context, rbEx);
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            writeErrorLog(context, sqlEx);
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        } catch (BusinessComponentException bcEx) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    writeErrorLog(context, rbEx);
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            writeErrorLog(context, bcEx);
            throw bcEx;
        } catch (EscapeBusinessComponentException escEx) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rbEx) {
                    writeErrorLog(context, rbEx);
                    throw new BusinessComponentException(rbEx.getMessage(), rbEx);
                }
            }
            writeErrorLog(context, escEx);
            throw escEx;
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    writeWarningLog(context, e);
                    throw new BusinessComponentException(e.getMessage(), e);
                }
            }
        }
    }

    /**
     * <p>[概 要] イベント履歴登録処理起動を行ないます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @param rsltCsMessage 応答電文
     * @param eventList イベント履歴リスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void addEventHistory(BusinessComponentContext context,
            AbstractCsMessage rsltCsMessage,
            List eventList)
    throws BusinessComponentException, EscapeBusinessComponentException {
        try {
            // 画面から取得したイベント履歴リストの件数分だけ更新処理を行います。
            for (int i = 0; i < eventList.size(); i++) {
                MoniterinigEventHistoryBO eventHistoryCL = (MoniterinigEventHistoryBO)eventList.get(i);
                // イベント履歴管理機能実行
                EventHistoryManageBO bo = new EventHistoryManageBO(rsltCsMessage);

                // 項番IDを設定
                bo.setItemNumId(eventHistoryCL.getItemNumId());
                // ブロック支店CDを設定
                bo.setSitenCd(eventHistoryCL.getSitenCd());
                // 県域支店CDを設定
                bo.setEigyoCd(eventHistoryCL.getEigyoCd());
                // サービスセンタを設定
                bo.setScCd(eventHistoryCL.getScCd());
                // ビルIDを設定
                bo.setBillId(eventHistoryCL.getBillId());
                // ビル名称
                bo.setBillTaNm(eventHistoryCL.getBillTaNm());
                // 資産管理会社CD（ビル）
                bo.setSisnkaiBiCd(eventHistoryCL.getSisnkaiBiCd());
                // CWK2-0107 PT2 追加開始
                // 資産管理会社CD（装置・混在）
                bo.setSisnkaiSotaCd(eventHistoryCL.getSisnkaiSotaCd());
                // CWK2-0107 PT2 追加終了
                // 資産管理会社名称（混在）
                bo.setSisnkaiTaNm(eventHistoryCL.getSisnkaiTaNm());
                // CWK2-0107 PT2 修正開始
                // 資産管理事業所CD
                //bo.setSisnkaiBiCd(eventHistoryCL.getSisnkaiBiCd());
                bo.setSisnjgshCd(eventHistoryCL.getSisnjgshCd());
                // CWK2-0107 PT2 修正終了
                // 設置フロアCD
                bo.setFloorCd(eventHistoryCL.getFloorCd());
                // 設置フロア名称
                bo.setFloorNm(eventHistoryCL.getFloorNm());
                // 監視装置IDを設定
                bo.setSotiId(eventHistoryCL.getSotiId());
                //警報種別名称
                bo.setKeihousbtNm(eventHistoryCL.getKeihousbtNm());
                //警報内容名称
                bo.setKeihouNm(eventHistoryCL.getKeihouNm());
                // 対応分類名称
                bo.setTaioubunruiNm(eventHistoryCL.getTaioubunruiNm());
                // イベント内容
                String[] strEventMessage = new String[1];
                strEventMessage[0] = eventHistoryCL.getEventNaiyo();
                bo.setEventContentsValues(strEventMessage);

                // CWK2-0107 PT2 追加開始
                if (MHH.isDebug()) {
                    MHH.debug("イベント履歴登録処理パラメータ：" + bo.toString());
                }
                // CWK2-0107 PT2 追加終了

                // イベント履歴登録処理起動
                EventHistoryUtil.addEventHistory(bo);
            }
        } catch (Exception ex) {
            writeErrorLog(context, ex);
        }
    }

    // CWK2-0121 SP 削除開始
    // /**
    //  * <p>[概 要] 警報確認履歴追加処理を行ないます。</p>
    //  * <p>[詳 細] 特にありません。</p>
    //  * <p>[備 考] 特にありません。</p>
    //  * @param context コンテキスト
    //  * @throws BusinessComponentException 業務ロジック実行に失敗した場合
    //  * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
    //  */
    // private void alarmConfirmHistoryEntryBC(BusinessComponentContext context)
    // throws BusinessComponentException, EscapeBusinessComponentException {
    //     try {
    //         // 検索処理実行
    //         AlarmConfirmHistoryEntryBC alarmConfirmHistoryEntryBC = new AlarmConfirmHistoryEntryBC(context);
    //         alarmConfirmHistoryEntryBC.action();
    //     } catch (Exception ex) {
    //         writeErrorLog(context, ex);
    //     }
    // }
    // CWK2-0121 SP 削除終了

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @param ex 異常ログの出力原因となった例外
     */
    private void writeErrorLog(BusinessComponentContext context,
            Exception ex) {
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageId(SYSTEM_ERROR_LOG);
        AbstractCsMessage req = (AbstractCsMessage) context
                        .get(ICsMessage.REQUEST_MESSAGE_KEY);
        logHelper.setUserId(req.getUserId());
        logHelper.setException(ex);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    private void writeFatalLog(BusinessComponentContext context) {
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        AbstractCsMessage req = (AbstractCsMessage) context
                        .get(ICsMessage.REQUEST_MESSAGE_KEY);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(CONNECTION_TIMEOUT_ERROR);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @param ex 警告ログの出力原因となった例外
     */
    private void writeWarningLog(BusinessComponentContext context,
            Exception ex) {
        AbstractCsMessage req = (AbstractCsMessage) context
                        .get(ICsMessage.REQUEST_MESSAGE_KEY);
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(ex);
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
 * $Log$
 */

