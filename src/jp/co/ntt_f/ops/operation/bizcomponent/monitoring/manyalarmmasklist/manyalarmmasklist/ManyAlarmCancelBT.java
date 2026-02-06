package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.manyalarmmasklist.manyalarmmasklist;

import java.sql.SQLException;
import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
// CWK2-0010 MA 追加行
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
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
import jp.co.ntt_f.ops.message.cs.monitoring.manyalarmmasklist.manyalarmmasklist.ManyAlarmMaskListCancelReqMsgBO;
import jp.co.ntt_f.ops.message.cs.monitoring.manyalarmmasklist.manyalarmmasklist.ManyAlarmMaskListCancelRsltMsgBO;
// CWK2-0010 MA 追加開始
import jp.co.ntt_f.ops.operation.bizcomponent.monitoring.common.KeihorGetBC;
import jp.co.ntt_f.ops.operation.bizcomponent.monitoring.common.KeihorGetBO;
// CWK2-0010 MA 追加終了
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 多発警報マスク解除検索トランザクションです。</p>
 * <p>[詳 細] 多発警報マスク解除検索トランザクションを担うクラスです。</p>
 * <p>[備 考] シナリオクラスから呼び出されます。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/13 CWK2-0122 SP 対応。
 *            2006/07/28 CWK2-0010 MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 * @author 2006/04/13 橋本 浩一 CWK2-0122 SP バグ修正
 * @author 2006/07/28 原口 雅則 CWK2-0010 MA バグ修正
 */
public class ManyAlarmCancelBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ManyAlarmCancelBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "多発警報マスク解除処理トランザクション";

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
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(ManyAlarmCancelBT.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ManyAlarmCancelBT() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public ManyAlarmCancelBT(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] トランザクションのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        // 多発警報マスク解除処理
        // データソースコントローラの取得
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        // データコネクション
        DBConnection conn = null;

        // 要求電文の取得
        AbstractCsMessage req = (AbstractCsMessage) context
                        .get(ICsMessage.REQUEST_MESSAGE_KEY);
        try {
            if (MHH.isDebug()) {
                MHH.debug("dsc Proxy getDBConnection Start");
            }
            // コネクションの取得
            conn = dscProxy.getDBConnection(req.getOpcSbtCd());
            if (conn == null) {
                writeFatalLog(context);
                // 電文にエラーメッセージをセット
                ManyAlarmMaskListCancelRsltMsgBO rslt = new ManyAlarmMaskListCancelRsltMsgBO(req);
                // エラー情報を結果電文へ格納
                rslt.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
                rslt.setDialogMessage(MessageHandlerUtil
                                .getMessage(C_CONNECTION_TIMEOUT_ERROR));
                rslt.setProcessResult(ProcessResultConstants.ERROR);
                // 結果電文をコンポーネントコンテキストに格納
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, rslt);
                throw new EscapeBusinessComponentException();
            }

            // 自動コミットモードをOFFに設定
            conn.setAutoCommit(false);

            // コネクションの格納
            context.put(DB_CONNECTION_KEY, conn);
            if (MHH.isDebug()) {
                MHH.debug("dsc Proxy getDBConnection Get OK");
            }
            // 検索処理実行
            ManyAlarmCancelBC manyAlarmCancelBC = new ManyAlarmCancelBC(context);
            if (MHH.isDebug()) {
                MHH.debug("ManyAlarmCancelBT action Start");
            }
            manyAlarmCancelBC.action();
            if (MHH.isDebug()) {
                MHH.debug("ManyAlarmCancelBT action End");
            }
            // コミット
            conn.commit();

            // CWK2-0010 MA 追加開始
            // 要求電文の取得
            ManyAlarmMaskListCancelReqMsgBO cancelReqMsg =
                (ManyAlarmMaskListCancelReqMsgBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

            KeihorGetBO request = new KeihorGetBO();
            request.setUserId(cancelReqMsg.getUserId());
            request.setKeihoId(Long.decode(cancelReqMsg.getGenId()).longValue());

            context.put(KeihorGetBO.REQUEST_PARAM_KEY, request);

            IBusinessComponent bc = new KeihorGetBC(context);
            bc.action();

            conn.commit();
            // CWK2-0010 MA 追加終了

            conn.close();
            conn = null;

            // イベント履歴登録処理起動
            addEventHistory(context, req);

            // CWK2-0122 SP 削除開始
            // // 多発警報情報の対応履歴追加処理
            // manyMaskHistoryEntryBC(context);
            // CWK2-0122 SP 削除終了

        } catch (EscapeBusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    writeWarningLog(context, e);
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw e;
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    writeWarningLog(context, e);
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (BusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    writeWarningLog(context, e);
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
     * @param req 要求電文
     */
    private void addEventHistory(BusinessComponentContext context,
            AbstractCsMessage req) {
        try {
            if (MHH.isDebug()) {
                MHH.debug("addEventHistory ManyAlarmCancelBT action Start");
            }
            // CWK2-0010 MA 削除開始
            //// 要求電文の取得
            //ManyAlarmMaskListCancelReqMsgBO cancelReqMsg = (ManyAlarmMaskListCancelReqMsgBO) context
            //                .get(ICsMessage.REQUEST_MESSAGE_KEY);
            //if (cancelReqMsg.getManualProcFlag()) {
            // CWK2-0010 MA 削除開始
                // 応答電文の取得
                AbstractCsMessage rsltCsMessage = (AbstractCsMessage) context
                                .get(ICsMessage.RESPONSE_MESSAGE_KEY);
                // イベント履歴管理機能実行
                EventHistoryManageBO bo = new EventHistoryManageBO(rsltCsMessage);

                // CWK2-0010 MA 追加開始
                KeihorGetBO response = (KeihorGetBO) context.get(KeihorGetBO.RESPONSE_PARAM_KEY);
                // CWK2-0010 MA 追加終了

                // 項番ＩＤ
                bo.setItemNumId(EventHistoryManageBO.ITEMNUMID_INSERT);

                // CWK2-0010 MA 追加開始
                // ブロック支店CD
                bo.setSitenCd(response.getSitenCd());
                // 県域支店CD
                bo.setEigyoCd(response.getEigyoCd());
                // サービスセンタCD
                bo.setScCd(response.getScCd());
                // ビルID
                bo.setBillId(response.getBillId());
                // 設置フロアCD
                bo.setFloorCd(response.getFloorCd());
                // 設置フロア名称
                bo.setFloorNm(response.getFloorNm());
                // 監視装置ID
                bo.setSotiId(response.getSotiId());
                // 対応装置名称
                bo.setTaiouSotNm(response.getSotNm());
                // 資産管理会社CD（ビル）
                bo.setSisnkaiBiCd(response.getSisnkaiBlCd());
                // 資産管理会社CD（装置）
                bo.setSisnkaiSotaCd(response.getSisnkaiSoCd());
                // 設備資産管理事業所
                bo.setSisnjgshCd(response.getSisnjgshCd());
                // 警報内容名称
                bo.setKeihouNm(response.getKeihouNm());
                // 警報種別名称
                bo.setKeihousbtNm(response.getKeihousbtNm());
                // 対応分類名称
                bo.setTaioubunruiNm(response.getTaioubunruiNm());
                // CWK2-0010 MA 追加終了

                // CWK2-0010 MA 削除開始
                //// 警報種別名称
                //bo.setKeihousbtNm(cancelReqMsg.getKeihousbtNm());
                //// 警報内容
                //bo.setKeihouNm(cancelReqMsg.getKeihouNm());
                // CWK2-0010 MA 削除終了
                // イベント内容
                String[] strEventMessage = new String[1];
                strEventMessage[0] = req.getSenderFunctionName();
                bo.setEventContentsValues(strEventMessage);

                // CWK2-0010 MA 追加開始
                if (MHH.isDebug()) {
                    MHH.debug("操作履歴登録パラメータ：" + bo.toString());
                }
                // CWK2-0010 MA 追加終了

                // イベント履歴登録処理起動
                EventHistoryUtil.addEventHistory(bo);
            // CWK2-0010 MA 削除開始
            //}
            // CWK2-0010 MA 削除終了
            if (MHH.isDebug()) {
                MHH.debug("addEventHistory ManyAlarmCancelBT action End");
            }
        } catch (Exception ex) {
            if (MHH.isDebug()) {
                MHH.debug("addEventHistory ManyAlarmCancelBT:Exception: " + ex.toString());
            }
            writeErrorLog(context, ex);
        }
    }

    // CWK2-0122 SP 削除開始
    // /**
    //  * <p>[概 要] 多発警報情報の対応履歴追加処理を行ないます。</p>
    //  * <p>[詳 細] 特にありません。</p>
    //  * <p>[備 考] 特にありません。</p>
    //  * @param context コンテキスト
    //  */
    // private void manyMaskHistoryEntryBC(BusinessComponentContext context) {
    //     try {
    //         // 検索処理実行
    //         ManyMaskHistoryCancelBC manyMaskHistoryCancelBC = new ManyMaskHistoryCancelBC(context);
    //         if (MHH.isDebug()) {
    //             MHH.debug("ManyMaskHistoryCancelBC action Start");
    //         }
    //         manyMaskHistoryCancelBC.action();
    //         if (MHH.isDebug()) {
    //             MHH.debug("ManyMaskHistoryCancelBC action End");
    //         }
    //      } catch (Exception ex) {
    //          if (MHH.isDebug()) {
    //              MHH.debug("ManyMaskHistoryCancelBC action Error" + ex.toString());
    //          }
    //          writeErrorLog(context, ex);
    //      }
    // }
    // CWK2-0122 SP 削除終了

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
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(BusinessComponentContext context, Exception e) {
        AbstractCsMessage req = (AbstractCsMessage) context
                        .get(ICsMessage.REQUEST_MESSAGE_KEY);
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
 * $Log: ManyAlarmCancelBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

